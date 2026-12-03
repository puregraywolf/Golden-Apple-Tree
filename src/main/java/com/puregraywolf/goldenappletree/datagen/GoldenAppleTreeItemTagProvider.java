package com.puregraywolf.goldenappletree.datagen;

import java.util.concurrent.CompletableFuture;

import com.puregraywolf.goldenappletree.block.ModBlockItemIds;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.tags.BlockItemTags;

public class GoldenAppleTreeItemTagProvider extends FabricTagsProvider.ItemTagsProvider {
  public GoldenAppleTreeItemTagProvider(FabricPackOutput output,
      CompletableFuture<HolderLookup.Provider> registriesFuture) {
    super(output, registriesFuture);
  }

  @Override
  protected void addTags(HolderLookup.Provider wrapperLookup) {
    builder(BlockItemTags.LOGS)
        .add(ModBlockItemIds.GOLDEN_OAK_LOG);

    builder(BlockItemTags.LOGS_THAT_BURN)
        .add(ModBlockItemIds.GOLDEN_OAK_LOG);

    builder(BlockItemTags.LEAVES)
        .add(ModBlockItemIds.GOLDEN_OAK_LEAVES);

    builder(BlockItemTags.SAPLINGS)
        .add(ModBlockItemIds.GOLDEN_OAK_SAPLING);
  }
}
