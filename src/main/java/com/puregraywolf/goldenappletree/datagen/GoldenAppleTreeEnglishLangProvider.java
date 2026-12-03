package com.puregraywolf.goldenappletree.datagen;

import java.util.concurrent.CompletableFuture;

import com.puregraywolf.goldenappletree.block.ModBlocks;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider;
import net.minecraft.core.HolderLookup;

public class GoldenAppleTreeEnglishLangProvider extends FabricLanguageProvider {
  public GoldenAppleTreeEnglishLangProvider(FabricPackOutput dataOutput,
      CompletableFuture<HolderLookup.Provider> registryLookup) {
    // Specifying en_us is optional, as it's the default language code
    super(dataOutput, "en_us", registryLookup);
  }

  @Override
  public void generateTranslations(HolderLookup.Provider holderLookup, TranslationBuilder translationBuilder) {
    translationBuilder.add(ModBlocks.GOLDEN_OAK_LOG, "Golden Oak Log");
    translationBuilder.add(ModBlocks.GOLDEN_OAK_LEAVES, "Golden Oak Leaves");
    translationBuilder.add(ModBlocks.GOLDEN_OAK_SAPLING, "Golden Oak Sapling");
  }
}
