package com.puregraywolf.goldenappletree.block;

import java.util.function.Function;

import com.puregraywolf.goldenappletree.worldgen.GoldenLeavesBlock;
import com.puregraywolf.goldenappletree.worldgen.GoldenSaplingBlock;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.references.BlockItemId;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.fabricmc.fabric.api.registry.FlammableBlockRegistry;

// #region first_block
// #region first_block_item
// #region static_initialization
public class ModBlocks {
	// #endregion static_initialization
	// #endregion first_block
	// #endregion first_block_item

	public static final Block GOLDEN_OAK_LOG = register(
			ModBlockItemIds.GOLDEN_OAK_LOG,
			RotatedPillarBlock::new,
			BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LOG)
					.lightLevel(state -> 15));

	public static final Block GOLDEN_OAK_LEAVES = register(
			ModBlockItemIds.GOLDEN_OAK_LEAVES,
			GoldenLeavesBlock::new,
			BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LEAVES)
					.lightLevel(state -> 15));

	public static final Block GOLDEN_OAK_SAPLING = register(
			ModBlockItemIds.GOLDEN_OAK_SAPLING,
			GoldenSaplingBlock::new,
			BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SAPLING)
					.lightLevel(state -> 15));

	// #region first_block
	private static Block register(ResourceKey<Block> id, Function<BlockBehaviour.Properties, Block> blockFactory,
			BlockBehaviour.Properties properties) {
		// Create the block instance
		Block block = blockFactory.apply(properties.setId(id));

		return Registry.register(BuiltInRegistries.BLOCK, id, block);
	}
	// #endregion first_block

	// #region first_block_item
	private static Block register(BlockItemId id, Function<BlockBehaviour.Properties, Block> blockFactory,
			BlockBehaviour.Properties properties) {
		// Create the block instance
		Block block = register(id.block(), blockFactory, properties);

		// Create the block item instance
		BlockItem blockItem = new BlockItem(block, new Item.Properties().useBlockDescriptionPrefix().setId(id.item()));
		Registry.register(BuiltInRegistries.ITEM, id.item(), blockItem);

		return block;
	}
	// #endregion first_block_item

	// #region static_initialization
	public static void initialize() {
		// #endregion static_initialization
		setupItemGroups();
		// #region static_initialization
		FlammableBlockRegistry registry = FlammableBlockRegistry.getDefaultInstance();

		registry.add(GOLDEN_OAK_LOG, 5, 5);
		registry.add(GOLDEN_OAK_LEAVES, 60, 30);
	}
	// #endregion static_initialization

	public static void setupItemGroups() {
		// #region add_to_creative_tab
		CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.BUILDING_BLOCKS).register((creativeTab) -> {
			creativeTab.accept(ModBlocks.GOLDEN_OAK_SAPLING.asItem());
			creativeTab.accept(ModBlocks.GOLDEN_OAK_LEAVES.asItem());
			creativeTab.accept(ModBlocks.GOLDEN_OAK_LOG.asItem());
		});
		// #endregion add_to_creative_tab
	}

	// #region first_block
	// #region first_block_item
	// #region static_initialization
}
// #endregion static_initialization
// #endregion first_block
// #endregion first_block_item
