package com.example.invtheme;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class ColorPickerScreen extends Screen {
    private static final int[] PRESETS = {
            0xCC1E1E2E, 0xCC2A2A3E, 0xCC331111, 0xCC113322, 0xCC333333
    };

    private final Screen parent;
    private int invIndex = 0;
    private int hotIndex = 0;

    public ColorPickerScreen(Screen parent) {
        super(Component.literal("Atur Warna"));
        this.parent = parent;
    }

    @Override
    protected void init() {
        int cx = this.width / 2;
        int cy = this.height / 2;

        this.addRenderableWidget(Button.builder(Component.literal("Ganti warna inventory"), b -> {
            invIndex = (invIndex + 1) % PRESETS.length;
            ColorConfig.get().inventoryColor = PRESETS[invIndex];
            ColorConfig.save();
        }).bounds(cx - 90, cy - 40, 180, 20).build());

        this.addRenderableWidget(Button.builder(Component.literal("Ganti warna hotbar"), b -> {
            hotIndex = (hotIndex + 1) % PRESETS.length;
            ColorConfig.get().hotbarColor = PRESETS[hotIndex];
            ColorConfig.save();
        }).bounds(cx - 90, cy - 10, 180, 20).build());

        this.addRenderableWidget(Button.builder(Component.literal("Kembali"),
                b -> this.minecraft.setScreenAndShow(parent)).bounds(cx - 90, cy + 20, 180, 20).build());
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor g, int mouseX, int mouseY, float delta) {
        super.extractRenderState(g, mouseX, mouseY, delta);

        int cx = this.width / 2;
        int cy = this.height / 2;

        g.text(this.font, "Atur Warna", cx - 40, cy - 60, 0xFFFFFFFF, true);

        g.fill(cx + 100, cy - 40, cx + 120, cy - 20, ColorConfig.get().inventoryColor);
        g.fill(cx + 100, cy - 10, cx + 120, cy + 10, ColorConfig.get().hotbarColor);
    }

    @Override
    public void onClose() {
        this.minecraft.setScreenAndShow(parent);
    }
}
