package com.puregraywolf.goldenappletree.datagen;

import com.puregraywolf.goldenappletree.block.ModBlocks;

import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.model.TexturedModel;

public class GoldenAppleTreeModelProvider extends FabricModelProvider {
  public GoldenAppleTreeModelProvider(FabricPackOutput output) {
    super(output);
  }

  @Override
  public void generateBlockStateModels(BlockModelGenerators blockStateModelGenerator) {
    blockStateModelGenerator.createTrivialCube(ModBlocks.GOLDEN_OAK_LEAVES);
    blockStateModelGenerator.createCrossBlock(ModBlocks.GOLDEN_OAK_SAPLING, BlockModelGenerators.PlantType.NOT_TINTED);

    blockStateModelGenerator.createTrivialBlock(ModBlocks.GOLDEN_OAK_LOG, TexturedModel.COLUMN_ALT);
  }

  @Override
  public void generateItemModels(ItemModelGenerators itemModelGenerator) {
  }

  @Override
  public String getName() {
    return "GoldenAppleTreeModelProvider";
  }
}
