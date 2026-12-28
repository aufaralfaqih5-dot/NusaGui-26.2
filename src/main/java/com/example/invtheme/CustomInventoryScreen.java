package com.example.invtheme;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.screen.PlayerScreenHandler;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.text.Text;

/**
 * Screen inventory custom. Panel digambar sendiri.
 * CATATAN: nama class dan method mengikuti Mojang mapping, dan belum diverifikasi untuk 26.2.
 */
public class CustomInventoryScreen extends HandledScreen<PlayerScreenHandler> {

    private TextFieldWidget footerField;

    public CustomInventoryScreen(PlayerScreenHandler handler, PlayerInventory inventory, Text title) {
        super(handler, inventory, title);
        this.backgroundWidth = 176;
        this.backgroundHeight = 166;
    }

    @Override
    protected void init() {
        super.init();

        this.addDrawableChild(ButtonWidget.builder(Text.literal("🎨"),
                        btn -> this.client.setScreen(new ColorPickerScreen(this)))
                .dimensions(this.x - 24, this.y + 8, 20, 20)
                .build());

        footerField = new TextFieldWidget(this.textRenderer, this.x, this.y + this.backgroundHeight + 6, 176, 16, Text.literal("Teks"));
        footerField.setText(ColorConfig.get().footerText);
        footerField.setChangedListener(s -> { ColorConfig.get().footerText = s; ColorConfig.save(); });
        this.addDrawableChild(footerField);
    }

    @Override
    protected void drawBackground(DrawContext ctx, float delta, int mouseX, int mouseY) {
        ctx.fill(this.x, this.y, this.x + this.backgroundWidth, this.y + this.backgroundHeight, ColorConfig.get().inventoryColor);
        ctx.fill(this.x + 7, this.y + 142, this.x + 169, this.y + 160, ColorConfig.get().hotbarColor);
    }

    @Override
    public void render(DrawContext ctx, int mouseX, int mouseY, float delta) {
        super.render(ctx, mouseX, mouseY, delta);
        if (footerField != null && !footerField.getText().isEmpty()) {
            ctx.drawTextWithShadow(this.textRenderer, footerField.getText(), this.x, this.y + this.backgroundHeight + 26, 0xFFFFFFFF);
        }
    }
}
