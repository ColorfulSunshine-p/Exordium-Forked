package dev.tr7zw.exordium.components;

// Modified in 2026 for Exordium Forked (GPL-3.0-only): 26.2 moved the main render target,
// the screen field and changed blitAndBlendToTexture to take a depth view as well.

import java.util.function.Supplier;

import com.mojang.blaze3d.pipeline.RenderTarget;

import dev.tr7zw.exordium.ExordiumModBase;
import dev.tr7zw.exordium.util.PacingTracker;
import dev.tr7zw.exordium.versionless.config.Config;
import net.minecraft.client.Minecraft;

public final class BufferInstance {

    private final BufferedComponent buffer;
    private final PacingTracker pacing = new PacingTracker();
    private final Supplier<Config.ComponentSettings> settings;

    private boolean isCapturing = false;

    public BufferInstance(Supplier<Config.ComponentSettings> settings) {
        this.buffer = new BufferedComponent();
        this.settings = settings;
    }

    public boolean enabled() {
        //? if >= 26.2 {
        /*
        boolean noScreen = Minecraft.getInstance().gui.screen() == null;
        *///? } else {

        boolean noScreen = Minecraft.getInstance().screen == null;
        //? }
        return noScreen && settings.get().isEnabled() && ExordiumModBase.instance.isInitialized();
    }

    /**
     * Tries to render the buffer. Returns false if the buffer was not rendered and
     * the normal render logic should be used.
     *
     * @return
     */
    public boolean renderBuffer() {
        if (!enabled()) {
            // not enabled, skip
            return false;
        }
        boolean updateFrame = pacing.isCooldownOver();

        pacing.clearFlag();
        if (updateFrame) {
            // start capturing
            isCapturing = true;
            buffer.captureComponent();
            return false;
        }
        // we just render this buffered component
        presentBufferedFrame(getMainTarget());
        return true;
    }

    public boolean skipGuiRendering() {
        return enabled() && !pacing.isCooldownOver();
    }

    /**
     * This method should be called after the render logic, no matter if the buffer
     * or normal render logic was used.
     *
     */
    public void postRender() {
        if (!isCapturing) {
            // we were not capturing, so nothing to do
            return;
        }
        isCapturing = false;
        pacing.setCooldown(System.currentTimeMillis() + (1000 / settings.get().getMaxFps()));
        buffer.finishCapture();
        presentBufferedFrame(getMainTarget());
    }

    private RenderTarget getMainTarget() {
        //? if >= 26.2 {
        /*
        return Minecraft.getInstance().gameRenderer.mainRenderTarget();
        *///? } else {

        return Minecraft.getInstance().getMainRenderTarget();
        //? }
    }

    private void presentBufferedFrame(RenderTarget mainTarget) {
        //? if >= 26.2 {
        /*
        buffer.getGuiTarget().blitAndBlendToTexture(mainTarget.getColorTextureView(),
                mainTarget.getDepthTextureView());
        *///? } else {

        buffer.getGuiTarget().blitAndBlendToTexture(mainTarget.getColorTextureView());
        //? }
    }

}
