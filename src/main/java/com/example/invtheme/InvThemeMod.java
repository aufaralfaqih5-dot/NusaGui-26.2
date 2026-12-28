package com.example.invtheme;

import net.fabricmc.api.ClientModInitializer;

public class InvThemeMod implements ClientModInitializer {
    public static final String MOD_ID = "invtheme";

    @Override
    public void onInitializeClient() {
        ColorConfig.load();
    }
}
