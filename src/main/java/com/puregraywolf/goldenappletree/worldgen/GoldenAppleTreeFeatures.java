package com.puregraywolf.goldenappletree.worldgen;

import java.util.List;

import com.puregraywolf.goldenappletree.GoldenAppleTree;
import com.puregraywolf.goldenappletree.block.ModBlocks;

import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BlockStateProviders;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.valueproviders.ConstantInt;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.TreeFeature;
import net.minecraft.world.level.levelgen.feature.featuresize.TwoLayersFeatureSize;
import net.minecraft.world.level.levelgen.feature.foliageplacers.BlobFoliagePlacer;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import net.minecraft.world.level.levelgen.feature.treedecorators.LeaveVineDecorator;
import net.minecraft.world.level.levelgen.feature.treedecorators.TrunkVineDecorator;
import net.minecraft.world.level.levelgen.feature.trunkplacers.DarkOakTrunkPlacer;
import net.minecraft.world.level.levelgen.feature.trunkplacers.StraightTrunkPlacer;;

public class GoldenAppleTreeFeatures {

        public static final ResourceKey<Feature> GOLDEN_APPLE_TREE_FEATURE_KEY = ResourceKey.create(
                        Registries.FEATURE,
                        GoldenAppleTree.id("golden_apple_tree"));

        public static final ResourceKey<Feature> ELDEN_GOLDEN_APPLE_TREE_FEATURE_KEY = ResourceKey.create(
                        Registries.FEATURE,
                        GoldenAppleTree.id("elden_golden_apple_tree"));

        public static void configure(BootstrapContext<Feature> context) {

                TreeFeature goldenAppleTree = new TreeFeature.Builder(
                                // Trunk / Logs
                                BlockStateProvider.of(ModBlocks.GOLDEN_OAK_LOG),
                                new StraightTrunkPlacer(4, 2, 0),
                                // Leaves
                                BlockStateProvider.of(ModBlocks.GOLDEN_OAK_LEAVES),
                                new BlobFoliagePlacer(ConstantInt.of(2), ConstantInt.of(0), 3),

                                new TwoLayersFeatureSize(0, 0, 0),
                                // Block underneath the tree
                                context.lookup(Registries.BLOCK_STATE_PROVIDER)
                                                .getOrThrow(BlockStateProviders.SOIL_BENEATH_TREE))
                                .build();
                // #endregion datagen_world_tree_feature_config

                TreeFeature eldenGoldenAppleTree = new TreeFeature.Builder(
                                // Trunk / Logs
                                BlockStateProvider.of(ModBlocks.GOLDEN_OAK_LOG),
                                new DarkOakTrunkPlacer(32, 24, 24),
                                // Leaves
                                BlockStateProvider.of(ModBlocks.GOLDEN_OAK_LEAVES),
                                new BlobFoliagePlacer(ConstantInt.of(16), ConstantInt.of(1), 16),

                                new TwoLayersFeatureSize(0, 0, 0),
                                // Block underneath the tree
                                context.lookup(Registries.BLOCK_STATE_PROVIDER)
                                                .getOrThrow(BlockStateProviders.SOIL_BENEATH_TREE))
                                .decorators(List.of(TrunkVineDecorator.INSTANCE, new LeaveVineDecorator(0.25F)))
                                .build();

                // #endregion datagen_world_tree_feature_config

                context.register(GOLDEN_APPLE_TREE_FEATURE_KEY, goldenAppleTree);

                context.register(ELDEN_GOLDEN_APPLE_TREE_FEATURE_KEY, eldenGoldenAppleTree);
        }
}
