package dev.tr7zw.exordium.config;

import dev.tr7zw.exordium.ExordiumModBase;
import dev.tr7zw.exordium.versionless.config.Config;
import net.minecraft.client.OptionInstance;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.StringWidget;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;

public class ExordiumConfigScreen extends Screen {

    private final Screen parent;

    public ExordiumConfigScreen(Screen parent) {
        super(Component.translatable("text.exordium.title"));
        this.parent = parent;
    }

    @Override
    protected void init() {
        Config.ComponentSettings settings = ExordiumModBase.instance.config.globalSettings;
        int left = width / 2 - 140;
        int top = height / 2 - 30;
        addRenderableWidget(new StringWidget(left, top - 26, 280, 16, title, font));

        OptionInstance<Boolean> enabled = OptionInstance.createBoolean("text.exordium.setting.global.enabled",
                OptionInstance.cachedConstantTooltip(Component.translatable("text.exordium.setting.global.enabled.tooltip")),
                settings.isEnabled(), settings::setEnabled);
        OptionInstance<Integer> fps = new OptionInstance<>("text.exordium.setting.global.fps",
                OptionInstance.cachedConstantTooltip(Component.translatable("text.exordium.setting.global.fps.tooltip")),
                (label, value) -> CommonComponents.optionNameValue(label, Component.literal(value.toString())),
                new OptionInstance.IntRange(5, 240), settings.getMaxFps(), settings::setMaxFps);
        addRenderableWidget(enabled.createButton(minecraft.options, left, top, 280));
        addRenderableWidget(fps.createButton(minecraft.options, left, top + 24, 280));

        addRenderableWidget(Button.builder(CommonComponents.GUI_DONE, button -> onClose())
                .bounds(left, top + 60, 138, 20).build());
        addRenderableWidget(Button.builder(Component.translatable("controls.reset"), button -> {
            ExordiumModBase.instance.config = new Config();
            ExordiumModBase.instance.writeConfig();
            rebuildWidgets();
        }).bounds(left + 142, top + 60, 138, 20).build());
    }

    @Override
    public void onClose() {
        ExordiumModBase.instance.writeConfig();
        //? if >= 26.3 {
        /*
        minecraft.gui.setScreen(parent);
        *///? } else {
        minecraft.setScreen(parent);
        //? }
    }

}
