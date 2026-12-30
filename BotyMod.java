package com.example.botymod;

import com.mojang.brigadier.arguments.IntegerArgumentType;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.server.command.CommandManager;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.text.Text;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Glowna klasa moda. Rejestruje komende:
 *   /boty <ilosc>
 * ktora tworzy podana liczbe fikcyjnych graczy (botow) w miejscu gracza
 * wywolujacego komende.
 *
 * Gorny limit pojedynczego wywolania to 1000 - to tylko zabezpieczenie
 * przed przypadkowym wpisaniem ogromnej liczby i zawieszeniem serwera.
 * Mozna go zmienic w kodzie ponizej (MAX_PER_CALL).
 */
public class BotyMod implements ModInitializer {

    public static final String MOD_ID = "boty-mod";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    private static final int MAX_PER_CALL = 1000;

    @Override
    public void onInitialize() {
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) ->
            dispatcher.register(CommandManager.literal("boty")
                .requires(source -> source.hasPermissionLevel(2)) // tylko OP/admin
                .then(CommandManager.argument("ilosc", IntegerArgumentType.integer(1, MAX_PER_CALL))
                    .executes(context -> {
                        int count = IntegerArgumentType.getInteger(context, "ilosc");
                        ServerCommandSource source = context.getSource();

                        int spawned = FakePlayerManager.spawnBots(source, count);

                        source.sendFeedback(
                            () -> Text.literal("Stworzono " + spawned + " bot(ow)."),
                            true
                        );
                        return spawned;
                    })
                )
            )
        );

        LOGGER.info("Boty Mod zaladowany - komenda /boty <ilosc> jest dostepna.");
    }
}
