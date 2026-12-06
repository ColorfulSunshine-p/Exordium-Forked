package dev.tr7zw.exordium.mixin;

// Modified in 2026 for Exordium Forked (GPL-3.0-only): from 26.2 on the GUI draws into
// GameRenderer.mainRenderTarget() instead of Minecraft.getMainRenderTarget().

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import com.mojang.blaze3d.pipeline.RenderTarget;

import dev.tr7zw.exordium.ExordiumModBase;
import net.minecraft.client.renderer.GameRenderer;

@Mixin(GameRenderer.class)
public class GameRendererMixin {

    //? if >= 26.2 {
    /*
    @Inject(method = "mainRenderTarget", at = @At("HEAD"), cancellable = true)
    private void mainRenderTargetWrapper(CallbackInfoReturnable<RenderTarget> ci) {
        if (ExordiumModBase.instance == null) {
            return; // Mod not initialized yet, so no temporary screen overwrite
        }
        RenderTarget target = ExordiumModBase.instance.getTemporaryScreenOverwrite();
        if (target != null) {
            ci.setReturnValue(target);
            ci.cancel();
        }
    }
    *///? }

}
