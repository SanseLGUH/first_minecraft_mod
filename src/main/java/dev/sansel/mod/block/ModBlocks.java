package dev.sansel.mod.block;

import dev.sansel.mod.SanseLsTutorialMod;
import dev.sansel.mod.item.ModItems;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;

public class ModBlocks {
	public static final Block SANSEL_BLOCK = registerBlock("sansel_block",
			new Block(BlockBehaviour.Properties.of()
					.mapColor(MapColor.STONE)
					.strength(3.0f, 3.0f)
					.requiresCorrectToolForDrops()));

	private static Block registerBlock(String name, Block block) {
		registerBlockItem(name, block);
		return Registry.register( BuiltInRegistries.BLOCK, SanseLsTutorialMod.id(name), block );
	}

	private static void registerBlockItem(String name, Block block) {
		Registry.register(
				BuiltInRegistries.ITEM,
				SanseLsTutorialMod.id(name),
				new BlockItem(block, new Item.Properties())
		);
	}

	public static void registerModBlocks() {
		SanseLsTutorialMod.LOGGER.info("Registering mod blocks for " + SanseLsTutorialMod.MOD_ID);

		ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.NATURAL_BLOCKS).register(entries -> {
			entries.accept(ModBlocks.SANSEL_BLOCK);
		});
	}
}