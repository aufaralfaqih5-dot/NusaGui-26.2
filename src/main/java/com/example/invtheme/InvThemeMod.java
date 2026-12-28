package com.example.invtheme;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.minecraft.client.KeyMapping;

public class InvThemeMod implements ClientModInitializer {
    public static final String MOD_ID = "invtheme";

    private static KeyMapping openColorKey;

    @Override
    public void onInitializeClient() {
        ColorConfig.load();

        openColorKey = new KeyMapping(
                "key.invtheme.open_color",
                InputConstants.Type.KEYSYM,
                -1,
                KeyMapping.Category.MISC
        );
        KeyMappingHelper.registerKeyMapping(openColorKey);

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openColorKey.consumeClick()) {
                client.setScreenAndShow(new ColorPickerScreen(null));
            }
        });
    }
}
