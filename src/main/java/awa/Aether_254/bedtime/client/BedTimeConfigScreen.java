package awa.Aether_254.bedtime.client;

import awa.Aether_254.bedtime.BedTimeConfig;
import me.shedaniel.clothconfig2.api.ConfigBuilder;
import me.shedaniel.clothconfig2.api.ConfigCategory;
import me.shedaniel.clothconfig2.api.ConfigEntryBuilder;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.neoforged.fml.ModContainer;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;

public final class BedTimeConfigScreen {
    private BedTimeConfigScreen() {
    }

    public static void register(ModContainer container) {
        container.registerExtensionPoint(IConfigScreenFactory.class, (mod, parent) -> create(parent));
    }

    private static Screen create(Screen parent) {
        BedTimeConfig.Data config = BedTimeConfig.get();
        ConfigBuilder builder = ConfigBuilder.create().setParentScreen(parent)
            .setTitle(Component.literal("BedTime"));
        ConfigCategory category = builder.getOrCreateCategory(Component.literal("Sleep report"));
        ConfigEntryBuilder entries = builder.entryBuilder();
        category.addEntry(entries.startBooleanToggle(Component.literal("Enabled"), config.enabled)
            .setDefaultValue(true).setSaveConsumer(value -> config.enabled = value).build());
        category.addEntry(entries.startBooleanToggle(Component.literal("Include skipped night duration"),
                config.includeSkippedNight).setDefaultValue(true)
            .setSaveConsumer(value -> config.includeSkippedNight = value).build());
        category.addEntry(entries.startBooleanToggle(Component.literal("Show in action bar"), config.actionBar)
            .setDefaultValue(false).setSaveConsumer(value -> config.actionBar = value).build());
        builder.setSavingRunnable(BedTimeConfig::save);
        return builder.build();
    }
}
