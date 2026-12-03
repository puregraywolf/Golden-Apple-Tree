package com.puregraywolf.goldenappletree.datagen;

import java.util.concurrent.CompletableFuture;

import com.puregraywolf.goldenappletree.block.ModBlockIds;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.BlockItemTags;

public class GoldenAppleTreeBlockTagProvider extends FabricTagsProvider.BlockTagsProvider {
  public GoldenAppleTreeBlockTagProvider(FabricPackOutput output,
      CompletableFuture<HolderLookup.Provider> registriesFuture) {
    super(output, registriesFuture);
  }

  @Override
  protected void addTags(HolderLookup.Provider wrapperLookup) {
    builder(BlockTags.LOGS)
        .add(ModBlockIds.GOLDEN_OAK_LOG);

    builder(BlockItemTags.LOGS_THAT_BURN)
        .add(ModBlockIds.GOLDEN_OAK_LOG);

    builder(BlockTags.LEAVES)
        .add(ModBlockIds.GOLDEN_OAK_LEAVES);

    builder(BlockTags.SAPLINGS)
        .add(ModBlockIds.GOLDEN_OAK_SAPLING);
  }
}
