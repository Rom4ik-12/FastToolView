package com.example.fasttoolview;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class FastToolViewMod implements ModInitializer {
    public static final String MOD_ID = "fasttoolview";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        com.example.fasttoolview.config.ModConfig.load();
        LOGGER.info("FastToolView initialized!");
    }
}
