package dev.tr7zw.exordium.mixin;

// Modified in 2026 for Exordium Forked (GPL-3.0-only): the capture must be finished AFTER
// the vanilla draw pass, otherwise the buffer is presented before the HUD was drawn into it.

import java.util.List;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import dev.tr7zw.exordium.ExordiumModBase;
import dev.tr7zw.exordium.components.BufferInstance;
import net.minecraft.client.gui.render.GuiRenderer;

@Mixin(GuiRenderer.class)
public class GuiRendererMixin {

    // Raw List avoids importing the version-specific nested Draw type (moved with Renderpearl in 26.3).
    @Shadow
    private List<?> draws;

    // 26.1 renders via draw(GpuBufferSlice), 26.2+ via draw(). Finish the capture
    // directly after that call, while the render target override is still in effect.
    //? if <= 26.1 {
    /*
    @Inject(method = "render", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/render/GuiRenderer;draw(Lcom/mojang/blaze3d/buffers/GpuBufferSlice;)V", shift = At.Shift.AFTER))
    *///? } else {

    @Inject(method = "render", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/render/GuiRenderer;draw()V", shift = At.Shift.AFTER))
    //? }
    private void postRender(CallbackInfo ci) {
        if (ExordiumModBase.instance != null) {
            ExordiumModBase.instance.getMainBuffer().postRender();
        }
    }

    @Inject(method = "draw", at = @At("HEAD"), cancellable = true)
    private void drawWrapper(CallbackInfo ci) {
        if (ExordiumModBase.instance == null || this.draws.isEmpty()) {
            return;
        }
        BufferInstance buffer = ExordiumModBase.instance.getMainBuffer();
        if (buffer.renderBuffer()) {
            // We already presented our buffered frame; skip the vanilla GUI draw pass.
            ci.cancel();
        }
    }

}
