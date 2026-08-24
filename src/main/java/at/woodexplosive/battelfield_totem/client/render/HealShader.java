package at.woodexplosive.battelfield_totem.client.render;

import at.woodexplosive.battelfield_totem.BattelfieldTotem;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.util.math.ColorHelper;

public class HealShader {
    public static final float DECAY_PER_TICK = 0.02f;
    public static float blurIntensity = 0f;
    private static float healAlpha = 0f;
    public static int delay = 0;

    public static void triggerBlur() {
        blurIntensity = 1f;
        healAlpha = 1f;
        delay = 0;
    }

    public static void register() {
        if (delay > 0) {
            delay--;
            return;
        }
        if (blurIntensity > 0f) blurIntensity -= DECAY_PER_TICK;
        if (healAlpha > 0f) healAlpha -= DECAY_PER_TICK;
        else if (healAlpha < 0f) healAlpha = 0f;
    }

    public static void hudElement(DrawContext context, RenderTickCounter tickCounter) {
        if (delay > 0) {
            return;
        }
        if (healAlpha <= 0f) return;

        int width = context.getScaledWindowWidth();
        int height = context.getScaledWindowHeight();

        int color = ColorHelper.fromFloats(healAlpha, 1f, 1f, 1f);

        context.drawTexture(
                RenderPipelines.GUI_TEXTURED,
                BattelfieldTotem.id("textures/misc/heal_vignette.png"),
                0, 0,
                0f, 0f,
                width, height,
                256, 256, 256, 256,
                color
        );
    }
}
