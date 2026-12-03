package com.puregraywolf.goldenappletree.block;

import com.puregraywolf.goldenappletree.GoldenAppleTree;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.Block;

// #region first_block
public class ModBlockIds {
	// #endregion first_block

	// #region blocks
	public static final ResourceKey<Block> GOLDEN_OAK_LOG = create("golden_oak_log");
	public static final ResourceKey<Block> GOLDEN_OAK_LEAVES = create("golden_oak_leaves");
	public static final ResourceKey<Block> GOLDEN_OAK_SAPLING = create("golden_oak_sapling");

	// #endregion blocks

	// #region first_block
	private static ResourceKey<Block> create(String name) {
		Identifier id = GoldenAppleTree.id(name);
		return ResourceKey.create(Registries.BLOCK, id);
	}
	// #endregion first_block

	// #region first_block
}
// #endregion first_block
