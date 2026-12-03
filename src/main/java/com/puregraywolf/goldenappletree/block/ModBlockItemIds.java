package com.puregraywolf.goldenappletree.block;

import net.minecraft.references.BlockItemId;
import net.minecraft.resources.Identifier;

import com.puregraywolf.goldenappletree.GoldenAppleTree;

// #region first_block
public class ModBlockItemIds {
	// #endregion first_block

	// #region block
	public static final BlockItemId GOLDEN_OAK_LOG = create("golden_oak_log");
	public static final BlockItemId GOLDEN_OAK_LEAVES = create("golden_oak_leaves");
	public static final BlockItemId GOLDEN_OAK_SAPLING = create("golden_oak_sapling");
	// #endregion block

	// #region first_block
	private static BlockItemId create(String name) {
		Identifier id = GoldenAppleTree.id(name);
		return BlockItemId.create(id, id);
	}
	// #endregion first_block

	// #region first_block
}
// #endregion first_block
