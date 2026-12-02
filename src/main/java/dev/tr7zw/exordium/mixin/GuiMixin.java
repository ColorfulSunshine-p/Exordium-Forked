package dev.tr7zw.exordium.mixin;

// Modified in 2026 for Exordium Forked (GPL-3.0-only): 26.2 moved HUD extraction from Gui to Hud.

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import dev.tr7zw.exordium.ExordiumModBase;
import dev.tr7zw.exordium.compat.CustomRenderHook;
import dev.tr7zw.transition.mc.ComponentProvider;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;

//? if >= 26.2 {

import net.minecraft.client.gui.Hud;

//? } else {
/*
import net.minecraft.client.gui.Gui;
*///? }

//? if >= 26.2 {

@Mixin(value = Hud.class, priority = 1500)
//? } else {
/*
@Mixin(value = Gui.class, priority = 1500)
*///? }
public class GuiMixin {

    @Inject(method = "extractRenderState", at = @At("HEAD"), cancellable = true)
    public void extractRenderState(GuiGraphicsExtractor guiGraphics, DeltaTracker deltaTracker, CallbackInfo ci) {
        if (ExordiumModBase.instance != null && ExordiumModBase.instance.getMainBuffer().skipGuiRendering()) {
            // Trick minecraft into thinking we rendered something, so it still runs the GuiRenderer logic
            guiGraphics.text(Minecraft.getInstance().font, ComponentProvider.literal("Missingno."), 10, 10, -1);
            for (CustomRenderHook hook : ExordiumModBase.instance.getCustomRenderHooks()) {
                hook.render(guiGraphics, deltaTracker);
            }
            ci.cancel();
        }
    }

}
