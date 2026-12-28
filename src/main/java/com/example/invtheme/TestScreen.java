package com.example.invtheme;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public class TestScreen extends Screen {
    public TestScreen() {
        super(Text.literal("Test"));
    }

    @Override
    protected void init() {
        this.addDrawableChild(ButtonWidget.builder(Text.literal("Tutup"),
                b -> this.close())
                .dimensions(this.width / 2 - 40, this.height / 2, 80, 20)
                .build());
    }

    @Override
    public void render(DrawContext ctx, int mouseX, int mouseY, float delta) {
        super.render(ctx, mouseX, mouseY, delta);
        ctx.drawCenteredTextWithShadow(this.textRenderer, "Layar test berhasil", this.width / 2, this.height / 2 - 30, 0xFFFFFFFF);
    }
}
