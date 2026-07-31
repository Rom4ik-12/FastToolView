package com.example.fasttoolview.config;

import me.shedaniel.clothconfig2.api.ConfigBuilder;
import me.shedaniel.clothconfig2.api.ConfigCategory;
import me.shedaniel.clothconfig2.api.ConfigEntryBuilder;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

public class FastToolViewConfigScreen {

    public static Screen create(Screen parent) {
        ModConfig config = ModConfig.get();

        ConfigBuilder builder = ConfigBuilder.create()
                .setParentScreen(parent)
                .setTitle(Text.literal("FastToolView - Настройки"));

        ConfigCategory general = builder.getOrCreateCategory(Text.literal("Основные"));
        ConfigEntryBuilder entryBuilder = builder.entryBuilder();

        // 1. Instant Switch Toggle
        general.addEntry(entryBuilder.startBooleanToggle(Text.literal("Мгновенная смена предметов"), config.instant)
                .setDefaultValue(true)
                .setTooltip(Text.literal("Убирает анимацию убирания/доставания предмета"))
                .setSaveConsumer(newValue -> config.instant = newValue)
                .build());

        // 2. Speed Multiplier (0.1x to 10.0x)
        general.addEntry(entryBuilder.startFloatField(Text.literal("Множитель скорости анимации"), config.speed)
                .setDefaultValue(2.0f)
                .setMin(0.1f)
                .setMax(10.0f)
                .setTooltip(Text.literal("Ускоряет анимацию убирания предмета (работает, если отключена мгновенная смена)"))
                .setSaveConsumer(newValue -> config.speed = newValue)
                .build());

        builder.setSavingRunnable(ModConfig::save);

        return builder.build();
    }
}
