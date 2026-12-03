package com.puregraywolf.goldenappletree.datagen;

import java.util.concurrent.CompletableFuture;

import com.puregraywolf.goldenappletree.block.ModBlocks;

import net.minecraft.advancements.Advancement;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.level.block.Blocks;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;

public class GoldenAppleTreeRecipeProvider extends FabricRecipeProvider {
  public GoldenAppleTreeRecipeProvider(FabricPackOutput output,
      CompletableFuture<HolderLookup.Provider> registriesFuture) {
    super(output, registriesFuture);
  }

  @Override
  protected RecipeProvider createRecipeProvider(HolderLookup.Provider registries,
      BootstrapContext<Recipe<?>> recipeContext, BootstrapContext<Advancement> advancementContext) {
    return new RecipeProvider(recipeContext, advancementContext) {
      @Override
      public void buildRecipes() {
        HolderLookup.RegistryLookup<Item> itemLookup = registries.lookupOrThrow(Registries.ITEM);

        shaped(RecipeCategory.MISC, ModBlocks.GOLDEN_OAK_SAPLING)
            .pattern("ggg")
            .pattern("gsg")
            .pattern("ggg")
            .define('g', Items.GOLD_BLOCK) // 'l' means "any log"
            .define('s', Items.OAK_SAPLING)
            .group("sapling") // Put it in a group called "multi_bench" - groups are shown in one slot in the
                              // recipe book
            .unlockedBy(getHasName(Items.CRAFTING_TABLE), has(Items.CRAFTING_TABLE))
            .save(output);

        shapeless(RecipeCategory.BUILDING_BLOCKS, Blocks.PALE_OAK_LOG, 4) // You can also specify an int to produce more
            // than one
            .requires(ModBlocks.GOLDEN_OAK_LOG) // You can also specify an int to require more than one, or a tag to
                                                // accept multiple things
            // Create an advancement that gives you the recipe
            .unlockedBy(getHasName(ModBlocks.GOLDEN_OAK_LOG), has(ModBlocks.GOLDEN_OAK_LOG))
            .save(output);

        shapeless(RecipeCategory.BUILDING_BLOCKS, Blocks.PALE_OAK_LEAVES, 4) // You can also specify an int to produce
                                                                             // more
            // than one
            .requires(ModBlocks.GOLDEN_OAK_LEAVES) // You can also specify an int to require more than one, or a tag to
            // accept multiple things
            // Create an advancement that gives you the recipe
            .unlockedBy(getHasName(ModBlocks.GOLDEN_OAK_LEAVES), has(ModBlocks.GOLDEN_OAK_LEAVES))
            .save(output);

        shapeless(RecipeCategory.BUILDING_BLOCKS, Blocks.PALE_OAK_SAPLING, 4) // You can also specify an int to produce
                                                                              // more
            // than one
            .requires(ModBlocks.GOLDEN_OAK_SAPLING) // You can also specify an int to require more than one, or a tag to
            // accept multiple things
            // Create an advancement that gives you the recipe
            .unlockedBy(getHasName(ModBlocks.GOLDEN_OAK_SAPLING), has(ModBlocks.GOLDEN_OAK_SAPLING))
            .save(output);

      }
    };
  }

  @Override
  public String getName() {
    return "GoldenAppleTreeRecipeProvider";
  }
}
