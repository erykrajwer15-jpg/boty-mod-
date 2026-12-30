package com.example.botymod;

import com.mojang.authlib.GameProfile;
import net.minecraft.network.ClientConnection;
import net.minecraft.network.NetworkSide;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.network.ServerPlayNetworkHandler;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.Vec3d;

import java.net.SocketAddress;

/**
 * Tworzy ServerPlayerEntity i "podpina" go do serwera tak, jakby byl prawdziwym
 * graczem - ale bez prawdziwego polaczenia sieciowego (stoi w miejscu, nic nie robi,
 * dopoki sam nie dodasz mu jakiejs logiki ruchu/AI).
 *
 * Jesli po otwarciu projektu w IDE (IntelliJ + plugin Minecraft Development
 * jest tu bardzo pomocny) zobaczysz bledy kompilacji w tym pliku - to najpewniej
 * dlatego, ze dokladna sygnatura konstruktora ServerPlayerEntity albo metody
 * PlayerManager#onPlayerConnect zmienila sie miedzy wersjami Minecrafta.
 * Trzeba wtedy dopasowac wywolanie do sygnatury podpowiadanej przez IDE
 * dla wersji 1.20.1 (Yarn mappings) ustawionej w gradle.properties.
 */
public class FakePlayerFactory {

    public static ServerPlayerEntity create(
            MinecraftServer server,
            ServerWorld world,
            GameProfile profile,
            Vec3d pos,
            float yaw
    ) {
        ServerPlayerEntity player = new ServerPlayerEntity(server, world, profile, null);
        player.refreshPositionAndAngles(pos.x, pos.y, pos.z, yaw, 0.0f);
        return player;
    }

    public static void connect(
            MinecraftServer server,
            FakeClientConnection connection,
            ServerPlayerEntity player
    ) {
        ServerPlayNetworkHandler handler = new ServerPlayNetworkHandler(server, connection, player, null);
        connection.setPacketListener(handler);
        server.getPlayerManager().onPlayerConnect(connection, player, null);
    }
}
