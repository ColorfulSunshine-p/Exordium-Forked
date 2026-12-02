package dev.tr7zw.exordium.components;

// Modified in 2026 for Exordium Forked (GPL-3.0-only): 26.2 added explicit GpuFormats and
// 26.3 moved them to Renderpearl; clear colors became Vector4fc.

import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.pipeline.TextureTarget;
import com.mojang.blaze3d.systems.RenderSystem;

import dev.tr7zw.exordium.ExordiumModBase;
import dev.tr7zw.exordium.util.ScreenTracker;
import lombok.Getter;

public class BufferedComponent {

    @Getter
    private final RenderTarget guiTarget = createTarget();
    private final ScreenTracker screenTracker = new ScreenTracker(guiTarget);

    private static RenderTarget createTarget() {
        //? if >= 26.3 {
        /*
        return new TextureTarget("BufferedComponent", 100, 100,
                com.mojang.renderpearl.api.GpuFormat.RGBA8_UNORM,
                com.mojang.renderpearl.api.GpuFormat.D32_FLOAT);
        *///? } else if >= 26.2 {
        /*
        return new TextureTarget("BufferedComponent", 100, 100, true,
                com.mojang.blaze3d.GpuFormat.RGBA8_UNORM);
        *///? } else {

        return new TextureTarget("BufferedComponent", 100, 100, true);
        //? }
    }

    public void captureComponent() {
        if (screenTracker.hasChanged()) {
            screenTracker.updateState();
        }
        //? if >= 26.2 {
        /*
        RenderSystem.getDevice().createCommandEncoder().clearColorAndDepthTextures(guiTarget.getColorTexture(),
                new org.joml.Vector4f(0, 0, 0, 0), guiTarget.getDepthTexture(), 1.0);
        *///? } else {

        RenderSystem.getDevice().createCommandEncoder().clearColorAndDepthTextures(guiTarget.getColorTexture(), 0,
                guiTarget.getDepthTexture(), 1.0);
        //? }
        ExordiumModBase.instance.setTemporaryScreenOverwrite(guiTarget);
    }

    public void finishCapture() {
        ExordiumModBase.instance.setTemporaryScreenOverwrite(null);
    }

}
