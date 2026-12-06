package dev.tr7zw.exordium.config;

// Modified in 2026 for Exordium Forked (GPL-3.0-only): 26.2 moved setScreen from Minecraft to Gui.
// Reset now updates the live settings object and rebuilds the screen so widgets show the defaults.
// Changes are applied on Done, and the FPS slider is read-only/greyed while the mod is disabled.

import java.util.ArrayList;
import java.util.List;

import dev.tr7zw.exordium.ExordiumModBase;
import dev.tr7zw.exordium.versionless.config.Config;
import dev.tr7zw.transition.mc.ComponentProvider;
import dev.tr7zw.trender.gui.client.AbstractConfigScreen;
import dev.tr7zw.trender.gui.client.BackgroundPainter;
import dev.tr7zw.trender.gui.widget.WButton;
import dev.tr7zw.trender.gui.widget.WGridPanel;
import dev.tr7zw.trender.gui.widget.WListPanel;
import dev.tr7zw.trender.gui.widget.WTabPanel;
import dev.tr7zw.trender.gui.widget.WToggleButton;
import dev.tr7zw.trender.gui.widget.data.Insets;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.CommonComponents;

public class ExordiumConfigScreen extends AbstractConfigScreen {

    private final Screen lastScreen;
    private Boolean pendingEnabled = null;
    private Integer pendingMaxFps = null;

    public ExordiumConfigScreen(Screen lastScreen) {
        super(ComponentProvider.translatable("text.exordium.title"), lastScreen);
        this.lastScreen = lastScreen;

        List<OptionInstance> options = new ArrayList<>();

        addSettings(options, ExordiumModBase.instance.config.globalSettings, "global");

        WGridPanel root = new WGridPanel(8);
        root.setBackgroundPainter(BackgroundPainter.VANILLA);
        root.setInsets(Insets.ROOT_PANEL);
        setRootPanel(root);

        WTabPanel wTabPanel = new WTabPanel();

        var generalOptionList = createOptionList(options);
        generalOptionList.setGap(-1);
        generalOptionList.setSize(14 * 20, 9 * 20);
        wTabPanel.add(generalOptionList,
                b -> b.title(ComponentProvider.translatable("text.exordium.tab.general_options")));

        wTabPanel.layout();
        root.add(wTabPanel, 0, 2);

        WButton doneButton = new WButton(CommonComponents.GUI_DONE);
        doneButton.setOnClick(() -> {
            save();
            //? if >= 26.2 {
            /*
            Minecraft.getInstance().gui.setScreen(lastScreen);
            *///? } else {

            Minecraft.getInstance().setScreen(lastScreen);
            //? }
        });
        root.add(doneButton, 0, 27, 6, 2);

        WButton resetButton = new WButton(ComponentProvider.translatable("controls.reset"));
        resetButton.setOnClick(() -> {
            reset();
            // Rebuild the screen: TRender widgets cache their values at creation time.
            //? if >= 26.2 {
            /*
            Minecraft.getInstance().gui.setScreen(new ExordiumConfigScreen(lastScreen).createScreen());
            *///? } else {

            Minecraft.getInstance().setScreen(new ExordiumConfigScreen(lastScreen).createScreen());
            //? }
        });
        root.add(resetButton, 37, 27, 6, 2);

        root.setBackgroundPainter(BackgroundPainter.VANILLA);

        root.validate(this);
        root.setHost(this);
    }

    @Override
    public WListPanel<OptionInstance, WGridPanel> createOptionList(List<OptionInstance> options) {
        // Build the rows ourselves: WListPanel creates them lazily, so replacing the
        // slider after super.createOptionList() would be too early.
        return new WListPanel<>(options, WGridPanel::new, this::configureOption);
    }

    private void configureOption(OptionInstance option, WGridPanel row) {
        row.setInsets(new Insets(0, 2, 0, 0));
        if (option instanceof OptionInstance.Toggle toggle) {
            WToggleButton button = new WToggleButton(ComponentProvider.translatable(toggle.translationKey()));
            button.setToggle(toggle.current().get());
            button.setOnRefresh(() -> button.setToggle(toggle.current().get()));
            button.setOnToggle(toggle.update());
            row.add(button, 0, 0, 10, 1);
        } else if (option instanceof OptionInstance.IntOption intOption) {
            DisabledAwareIntSlider slider = new DisabledAwareIntSlider(intOption.min(), intOption.max(),
                    () -> !ExordiumModBase.instance.config.globalSettings.isEnabled());
            slider.setValue(intOption.current().getAsInt());
            slider.setValueChangeListener(intOption.update());
            slider.setLabelUpdater(
                    value -> ComponentProvider.translatable(intOption.translationKey()).append(": " + value));
            slider.setOnRefresh(() -> {
                slider.setValue(intOption.current().getAsInt());
                slider.setLabel(slider.getLabelUpdater().updateLabel(slider.getValue()));
            });
            slider.setIgnoreScrolling(true);
            row.add(slider, 0, 0, 10, 1);
        }
    }

    private void addSettings(List<OptionInstance> options, Config.ComponentSettings settings, String name) {
        options.add(getOnOffOption("text.exordium.setting." + name + ".enabled", () -> settings.isEnabled(),
                b -> pendingEnabled = b));
        options.add(getIntOption("text.exordium.setting." + name + ".fps", 5, 240, () -> settings.getMaxFps(),
                v -> pendingMaxFps = v));
    }

    @Override
    public void save() {
        if (pendingEnabled != null) {
            ExordiumModBase.instance.config.globalSettings.setEnabled(pendingEnabled);
            pendingEnabled = null;
        }
        if (pendingMaxFps != null) {
            ExordiumModBase.instance.config.globalSettings.setMaxFps(pendingMaxFps);
            pendingMaxFps = null;
        }
        ExordiumModBase.instance.writeConfig();
    }

    @Override
    public void reset() {
        pendingEnabled = null;
        pendingMaxFps = null;
        // Mutate the live object: the option widgets hold suppliers bound to it.
        Config defaults = new Config();
        Config current = ExordiumModBase.instance.config;
        current.globalSettings.setEnabled(defaults.globalSettings.isEnabled());
        current.globalSettings.setMaxFps(defaults.globalSettings.getMaxFps());
        ExordiumModBase.instance.writeConfig();
    }

}
