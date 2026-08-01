package dev.sansel.mod.item;

import dev.sansel.mod.SanseLsTutorialMod;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;

import dev.sansel.mod.item.SanselStick;

public class ModItems {
    public static final Item SANSEL_STICK = registerItem("sansel_stick", new SanselStick(new Item.Properties()));

    private static Item registerItem(String name, Item item) {
        return Registry.register(BuiltInRegistries.ITEM, SanseLsTutorialMod.id(name), item);
    }

    public static void registerModItems() {
        SanseLsTutorialMod.LOGGER.info("Registering mod items for " + SanseLsTutorialMod.MOD_ID);

        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.INGREDIENTS).register(entries -> {
            entries.accept(ModItems.SANSEL_STICK);
        });
    }
}