package dev.tr7zw.exordium.mixin;

// Modified in 2026 for Exordium Forked (GPL-3.0-only): 26.2 changed GuiRenderer#render/draw signatures.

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

    @Inject(method = "draw", at = @At("HEAD"), cancellable = true)
    private void drawWrapper(CallbackInfo ci) {
        if (this.draws.isEmpty() || ExordiumModBase.instance == null) {
            return;
        }
        BufferInstance buffer = ExordiumModBase.instance.getMainBuffer();
        if (buffer.renderBuffer()) {
            // We already presented our buffered frame; skip the vanilla GUI draw pass.
            ci.cancel();
        }
        buffer.postRender();
    }

}
