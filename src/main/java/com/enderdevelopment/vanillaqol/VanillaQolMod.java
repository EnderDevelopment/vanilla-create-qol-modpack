package com.enderdevelopment.vanillaqol;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Main mod entrypoint. Registers the QoL commands (/home, /sethome, /back, /spawn).
 */
public class VanillaQolMod implements ModInitializer {
    public static final String MOD_ID = "vanillaqol";
    public static final Logger LOGGER = LoggerFactory.getLogger("VanillaQol");

    @Override
    public void onInitialize() {
        LOGGER.info("Vanilla QoL initializing");
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {
            HomeCommand.register(dispatcher);
            BackCommand.register(dispatcher);
            SpawnCommand.register(dispatcher);
        });
        LOGGER.info("Vanilla QoL commands registered");
    }
}
