package com.puregraywolf.goldenappletree.datagen;

import java.util.concurrent.CompletableFuture;

import com.puregraywolf.goldenappletree.block.ModBlocks;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootSubProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.predicates.LootItemRandomChanceCondition;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;

public class GoldenAppleTreeLootTableProvider extends FabricBlockLootSubProvider {
    public GoldenAppleTreeLootTableProvider(FabricPackOutput dataOutput,
            CompletableFuture<HolderLookup.Provider> registryLookup) {
        super(dataOutput, registryLookup);
    }

    @Override
    public void generate() {
        dropSelf(ModBlocks.GOLDEN_OAK_LOG);
        dropSelf(ModBlocks.GOLDEN_OAK_SAPLING);

        add(
                ModBlocks.GOLDEN_OAK_LEAVES,
                createOakLeavesDrops(
                        ModBlocks.GOLDEN_OAK_LEAVES,
                        ModBlocks.GOLDEN_OAK_SAPLING,
                        0.05F,
                        0.0625F,
                        0.083333336F,
                        0.1F)

                        .withPool(
                                LootPool.lootPool()
                                        .setRolls(ContextIntProviders.between(1, 1))
                                        .add(
                                                LootItem.lootTableItem(Items.GOLDEN_APPLE)
                                                        .when(LootItemRandomChanceCondition.randomChance(0.01F))))
                        .withPool(
                                LootPool.lootPool()
                                        .setRolls(ContextIntProviders.between(1, 1))
                                        .add(
                                                LootItem.lootTableItem(Items.ENCHANTED_GOLDEN_APPLE)
                                                        .when(LootItemRandomChanceCondition.randomChance(0.001F)))));

    }
}
