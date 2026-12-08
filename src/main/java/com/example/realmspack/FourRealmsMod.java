package com.example.realmspack;

import net.fabricmc.api.ModInitializer;

public final class FourRealmsMod implements ModInitializer {
    public static final String MOD_ID = "realmspack";

    @Override
    public void onInitialize() {
        ModItems.init();
        ModCommands.init();
        ModEvents.init();
    }
}
