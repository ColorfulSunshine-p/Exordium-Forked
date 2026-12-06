package dev.tr7zw.exordium.config;

// Added in 2026 for Exordium Forked (GPL-3.0-only): the FPS slider stays visible but
// becomes read-only and greyed out while the mod is disabled.

import java.util.function.BooleanSupplier;

import dev.tr7zw.trender.gui.client.RenderContext;
import dev.tr7zw.trender.gui.widget.WLabeledIntSlider;
import dev.tr7zw.trender.gui.widget.data.InputResult;

public class DisabledAwareIntSlider extends WLabeledIntSlider {

    private final BooleanSupplier disabled;

    public DisabledAwareIntSlider(int min, int max, BooleanSupplier disabled) {
        super(min, max);
        this.disabled = disabled;
    }

    private boolean isDisabled() {
        return disabled.getAsBoolean();
    }

    @Override
    public InputResult onMouseDown(int mouseX, int mouseY, int button) {
        return isDisabled() ? InputResult.IGNORED : super.onMouseDown(mouseX, mouseY, button);
    }

    @Override
    public InputResult onMouseDrag(int mouseX, int mouseY, int button, double deltaX, double deltaY) {
        return isDisabled() ? InputResult.IGNORED : super.onMouseDrag(mouseX, mouseY, button, deltaX, deltaY);
    }

    @Override
    public InputResult onMouseUp(int mouseX, int mouseY, int button) {
        return isDisabled() ? InputResult.IGNORED : super.onMouseUp(mouseX, mouseY, button);
    }

    @Override
    public InputResult onClick(int mouseX, int mouseY, int button) {
        return isDisabled() ? InputResult.IGNORED : super.onClick(mouseX, mouseY, button);
    }

    @Override
    public InputResult onMouseScroll(int mouseX, int mouseY, double deltaX, double deltaY) {
        return isDisabled() ? InputResult.IGNORED : super.onMouseScroll(mouseX, mouseY, deltaX, deltaY);
    }

    @Override
    public InputResult onKeyPressed(int keyCode, int scanCode, int modifiers) {
        return isDisabled() ? InputResult.IGNORED : super.onKeyPressed(keyCode, scanCode, modifiers);
    }

    @Override
    public InputResult onKeyReleased(int keyCode, int scanCode, int modifiers) {
        return isDisabled() ? InputResult.IGNORED : super.onKeyReleased(keyCode, scanCode, modifiers);
    }

    @Override
    public void paint(RenderContext context, int x, int y, int mouseX, int mouseY) {
        super.paint(context, x, y, mouseX, mouseY);
        if (isDisabled()) {
            context.fill(x, y, x + getWidth(), y + getHeight(), 0x80333333);
        }
    }

}
