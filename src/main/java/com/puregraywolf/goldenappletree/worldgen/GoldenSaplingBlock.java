package com.puregraywolf.goldenappletree.worldgen;

import net.minecraft.util.random.WeightedList;
import net.minecraft.world.level.block.SaplingBlock;
import net.minecraft.world.level.block.grower.TreeGrower;

public class GoldenSaplingBlock extends SaplingBlock {

  public GoldenSaplingBlock(Properties properties) {
    super(GOLDEN_TREE_GROWER, properties);
  }

  private static final TreeGrower GOLDEN_TREE_GROWER = new TreeGrower(
      "goldenAppleTree",
      WeightedList.of(GoldenAppleTreeFeatures.GOLDEN_APPLE_TREE_FEATURE_KEY),
      WeightedList.of(GoldenAppleTreeFeatures.ELDEN_GOLDEN_APPLE_TREE_FEATURE_KEY),
      WeightedList.of(),
      GoldenAppleTreeFeatures.GOLDEN_APPLE_TREE_FEATURE_KEY);
}
