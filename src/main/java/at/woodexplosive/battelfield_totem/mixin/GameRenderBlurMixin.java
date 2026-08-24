package at.woodexplosive.battelfield_totem.mixin;

import at.woodexplosive.battelfield_totem.BattelfieldTotem;
import at.woodexplosive.battelfield_totem.client.render.HealShader;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.PostEffectPass;
import net.minecraft.client.gl.PostEffectProcessor;
import net.minecraft.client.render.CameraOverride;
import net.minecraft.client.render.DefaultFramebufferSet;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.util.Identifier;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Map;

@Mixin(GameRenderer.class)
public abstract class GameRenderBlurMixin {

    @Shadow
    protected abstract void setPostProcessor(Identifier id);

    @Shadow
    private @Nullable CameraOverride cameraOverride;
    @Unique
    private static final Identifier BLUR_SHADER = BattelfieldTotem.id("blur");

    @Inject(method = "render", at = @At("HEAD"))
    private void injectHealBlur(CallbackInfo ci) {
        if (HealShader.delay > 0) {
            return;
        }
        GameRenderer renderer = (GameRenderer) (Object) this;
        Identifier currentShader = renderer.getPostProcessorId();

        if (HealShader.blurIntensity > 0f && currentShader == null) {
            this.setPostProcessor(BLUR_SHADER);
        } else if (HealShader.blurIntensity <= 0f && BLUR_SHADER.equals(currentShader)) {
            renderer.clearPostProcessor();
        }

        if (BLUR_SHADER.equals(renderer.getPostProcessorId())) {
            PostEffectProcessor processor = MinecraftClient.getInstance().getShaderLoader().loadPostEffect(BLUR_SHADER, DefaultFramebufferSet.MAIN_ONLY);
            if (processor == null) return;
            for (PostEffectPass pass : ((PostEffectProcessorAccessor) processor).getPasses()) {
                Map<String, GpuBuffer> uniformBuffers = ((PostEffectPassAccessor) pass).getUniformBuffers();
                GpuBuffer buffer = uniformBuffers.get("BlurConfig");
                if (buffer == null) continue;
                ByteBuffer byteBuffer = ByteBuffer.allocateDirect((int) buffer.size()).order(ByteOrder.LITTLE_ENDIAN);
                float radius = Math.round((5.0f * HealShader.blurIntensity) * 2f) / 2f;
                byteBuffer.putFloat(0, radius);

                if ((buffer.usage() & GpuBuffer.USAGE_COPY_DST) == 0) {
                    GpuBuffer writeable = RenderSystem.getDevice().createBuffer(
                            () -> "battelfield_totem/blur_radius",
                            GpuBuffer.USAGE_UNIFORM | GpuBuffer.USAGE_COPY_DST,
                            byteBuffer
                    );
                    buffer.close();
                    uniformBuffers.put("BlurConfig", writeable);
                } else {
                    RenderSystem.getDevice().createCommandEncoder().writeToBuffer(buffer.slice(), byteBuffer);
                }
            }
        }
    }
}
