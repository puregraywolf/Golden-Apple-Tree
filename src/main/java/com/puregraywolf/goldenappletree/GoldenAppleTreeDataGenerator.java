package com.puregraywolf.goldenappletree;

import com.puregraywolf.goldenappletree.datagen.GoldenAppleTreeBlockTagProvider;
import com.puregraywolf.goldenappletree.datagen.GoldenAppleTreeEnglishLangProvider;
import com.puregraywolf.goldenappletree.datagen.GoldenAppleTreeItemTagProvider;
import com.puregraywolf.goldenappletree.datagen.GoldenAppleTreeLootTableProvider;
import com.puregraywolf.goldenappletree.datagen.GoldenAppleTreeModelProvider;
import com.puregraywolf.goldenappletree.datagen.GoldenAppleTreeRecipeProvider;
import com.puregraywolf.goldenappletree.datagen.GoldenAppleTreeWorldgenProvider;
import com.puregraywolf.goldenappletree.worldgen.GoldenAppleTreeFeatures;

import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;

public class GoldenAppleTreeDataGenerator implements DataGeneratorEntrypoint {
	@Override
	public void onInitializeDataGenerator(FabricDataGenerator fabricDataGenerator) {
		FabricDataGenerator.Pack pack = fabricDataGenerator.createPack();
		pack.addProvider(GoldenAppleTreeModelProvider::new);
		pack.addProvider(GoldenAppleTreeLootTableProvider::new);
		pack.addProvider(GoldenAppleTreeBlockTagProvider::new);
		pack.addProvider(GoldenAppleTreeItemTagProvider::new);
		pack.addProvider(GoldenAppleTreeWorldgenProvider::new);
		pack.addProvider(GoldenAppleTreeRecipeProvider::new);
		pack.addProvider(GoldenAppleTreeEnglishLangProvider::new);
	}

	@Override
	public void buildRegistry(RegistrySetBuilder registryBuilder) {
		registryBuilder.add(Registries.FEATURE, GoldenAppleTreeFeatures::configure);
	}
}
