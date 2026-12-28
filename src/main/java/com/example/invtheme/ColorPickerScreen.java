package com.example.invtheme;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.text.Text;

/** Pengaturan warna sederhana: input hex untuk inventory dan hotbar. */
public class ColorPickerScreen extends Screen {
    private final Screen parent;
    private TextFieldWidget invField;
    private TextFieldWidget hotField;

    public ColorPickerScreen(Screen parent) {
        super(Text.literal("Atur Warna"));
        this.parent = parent;
    }

    @Override
    protected void init() {
        int cx = this.width / 2;
        int cy = this.height / 2;

        invField = new TextFieldWidget(this.textRenderer, cx - 80, cy - 30, 160, 20, Text.literal("Inventory"));
        invField.setText(String.format("#%08X", ColorConfig.get().inventoryColor));
        this.addDrawableChild(invField);

        hotField = new TextFieldWidget(this.textRenderer, cx - 80, cy, 160, 20, Text.literal("Hotbar"));
        hotField.setText(String.format("#%08X", ColorConfig.get().hotbarColor));
        this.addDrawableChild(hotField);

        this.addDrawableChild(ButtonWidget.builder(Text.literal("Simpan"), b -> {
            int inv = ColorConfig.parseHex(invField.getText());
            int hot = ColorConfig.parseHex(hotField.getText());
            if (inv != -1) ColorConfig.get().inventoryColor = inv;
            if (hot != -1) ColorConfig.get().hotbarColor = hot;
            ColorConfig.save();
            this.client.setScreen(parent);
        }).dimensions(cx - 80, cy + 30, 78, 20).build());

        this.addDrawableChild(ButtonWidget.builder(Text.literal("Kembali"),
                b -> this.client.setScreen(parent)).dimensions(cx + 2, cy + 30, 78, 20).build());
    }

    @Override
    public void render(DrawContext ctx, int mouseX, int mouseY, float delta) {
        super.render(ctx, mouseX, mouseY, delta);
        int cx = this.width / 2;
        int cy = this.height / 2;
        ctx.drawCenteredTextWithShadow(this.textRenderer, "Format: #AARRGGBB atau #RRGGBB", cx, cy - 50, 0xFFFFFFFF);
    }
}
