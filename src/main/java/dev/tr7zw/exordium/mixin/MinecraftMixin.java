package dev.tr7zw.exordium.mixin;

// Modified in 2026 for Exordium Forked (GPL-3.0-only): the archived-mod boot warning was removed,
// and the render-target override is only needed on 26.1 (26.2+ reads GameRenderer.mainRenderTarget directly).

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import com.mojang.blaze3d.pipeline.RenderTarget;

import dev.tr7zw.exordium.ExordiumModBase;
import net.minecraft.client.Minecraft;

/**
 * While rendering the hud/screen, other mods might also use custom render
 * targets. This Mixin ensures that they switch back to the buffer from this mod
 * instead of the vanilla screen.
 *
 * @author tr7zw
 *
 */
@Mixin(Minecraft.class)
public class MinecraftMixin {

    //? if >= 26.2 {
    /*
    *///? } else {

    @Inject(method = "getMainRenderTarget", at = @At("HEAD"), cancellable = true)
    public void getMainRenderTarget(CallbackInfoReturnable<RenderTarget> ci) {
        if (ExordiumModBase.instance == null) {
            return; // Mod not initialized yet, so no temporary screen overwrite
        }
        RenderTarget target = ExordiumModBase.instance.getTemporaryScreenOverwrite();
        if (target != null) {
            ci.setReturnValue(target);
            ci.cancel();
        }
    }
    //? }

}
