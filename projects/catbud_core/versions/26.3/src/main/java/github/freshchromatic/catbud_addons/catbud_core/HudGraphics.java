package github.freshchromatic.catbud_addons.catbud_core;

import com.mojang.renderpearl.api.pipeline.RenderPipeline;

import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.resources.Identifier;

import org.joml.Matrix3x2fStack;

public final class HudGraphics {

    private final GuiGraphicsExtractor graphics;

    public HudGraphics(GuiGraphicsExtractor graphics) {
        this.graphics = graphics;
    }

    public void text(Font font, net.minecraft.network.chat.Component text, int x, int y, int color) {
        if ((color >>> 24) != 0) {
            graphics.text(font, text, x, y, color, false);
        }
    }

    public void texture(Identifier texture, int x, int y, int width, int height) {
        graphics.blit(net.minecraft.client.renderer.RenderPipelines.GUI_TEXTURED, texture, x, y, 0, 0, width, height,
            16, 16, 16, 16);
    }

    public Matrix3x2fStack pose() {
        return graphics.pose();
    }

    public void fill(int x1, int y1, int x2, int y2, int color) {
        graphics.fill(x1, y1, x2, y2, color);
    }

    public void centeredText(Font font, String text, int x, int y, int color) {
        graphics.centeredText(font, text, x, y, color);
    }

    public void blit(RenderPipeline pipeline, Identifier texture, int x, int y, float u, float v, int w, int h, int tw, int th, int color) {
        graphics.blit(pipeline, texture, x, y, u, v, w, h, tw, th, color);
    }

    public void blitTextured(Identifier texture, int x, int y, float u, float v, int w, int h, int tw, int th, int color) {
        graphics.blit(net.minecraft.client.renderer.RenderPipelines.GUI_TEXTURED, texture, x, y, u, v, w, h, tw, th, color);
    }
}
