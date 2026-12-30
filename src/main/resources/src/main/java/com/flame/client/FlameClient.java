package com.flame.client;

import net.fabricmc.api.ClientModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class FlameClient implements ClientModInitializer {

    public static final String MOD_ID = "flameclient";

    public static final Logger LOGGER =
            LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitializeClient() {

        LOGGER.info("🔥 FLAME CLIENT LOADED!");
        LOGGER.info("Minecraft: 1.21.11");
        LOGGER.info("Version: 1.0.0");

    }
}
