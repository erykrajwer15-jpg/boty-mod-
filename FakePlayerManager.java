package com.example.botymod;

import com.mojang.authlib.GameProfile;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.Vec3d;

import java.util.UUID;

/**
 * Odpowiada za tworzenie fikcyjnych graczy ("botow") stojacych w miejscu.
 *
 * WAZNA UWAGA TECHNICZNA:
 * Fabric, w odroznieniu od np. Forge, nie udostepnia gotowej klasy "FakePlayer"
 * w swoim publicznym API. Trzeba recznie stworzyc ServerPlayerEntity, podpiac
 * mu "udawane" polaczenie sieciowe (ClientConnection) oraz ServerPlayNetworkHandler,
 * a nastepnie dodac go do swiata przez PlayerManager - dokladnie tak, jak robi to
 * znany mod Carpet (open-source, warto zerknac na jego implementacje klasy
 * EntityPlayerMPFake jako punkt odniesienia, jesli ponizszy kod trzeba bedzie
 * dostosowac do innej wersji Minecrafta/Yarn mappings).
 *
 * Dokladne nazwy metod/konstruktorow w ponizszym kodzie odpowiadaja mappingom
 * Yarn dla Minecrafta 1.20.1. Jesli zmienisz wersje gry, bardzo prawdopodobne,
 * ze te nazwy sie zmienia i trzeba je bedzie poprawic w swoim IDE (podpowiedzi
 * autouzupelniania / czerwone podkreslenia Ci to pokaza).
 */
public class FakePlayerManager {

    public static int spawnBots(ServerCommandSource source, int count) {
        MinecraftServer server = source.getServer();
        ServerWorld world = source.getWorld();
        Vec3d pos = source.getPosition();
        float yaw = source.getRotation().x;

        int spawned = 0;
        int existingPlayers = world.getPlayers().size();

        for (int i = 0; i < count; i++) {
            String name = "Bot" + (existingPlayers + i + 1);
            if (name.length() > 16) {
                name = name.substring(0, 16);
            }

            try {
                GameProfile profile = new GameProfile(UUID.randomUUID(), name);

                FakeClientConnection connection = new FakeClientConnection();

                ServerPlayerEntity fakePlayer = FakePlayerFactory.create(
                        server, world, profile, pos, yaw
                );

                FakePlayerFactory.connect(server, connection, fakePlayer);

                spawned++;
            } catch (Exception e) {
                BotyMod.LOGGER.error("Nie udalo sie stworzyc bota '{}'", name, e);
                // Przerywamy petle, zeby nie zasypac logow identycznym bledem
                // dla kazdego kolejnego bota, jesli API sie nie zgadza.
                break;
            }
        }

        return spawned;
    }
}
