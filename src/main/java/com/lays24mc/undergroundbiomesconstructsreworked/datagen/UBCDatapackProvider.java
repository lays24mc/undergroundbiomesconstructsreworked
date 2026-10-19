package com.lays24mc.undergroundbiomesconstructsreworked.datagen;

import com.lays24mc.undergroundbiomesconstructsreworked.worldgen.UBCBiomeModifiers;
import com.lays24mc.undergroundbiomesconstructsreworked.worldgen.UBCConfiguredFeatures;
import com.lays24mc.undergroundbiomesconstructsreworked.worldgen.UBCPlacedFeatures;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.recipes.RecipeProvider;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

public class UBCDatapackProvider {

    public static final RegistrySetBuilder WORLD_BUILDER = new RegistrySetBuilder()
            .add(Registries.FEATURE, UBCConfiguredFeatures::bootstrap)
            .add(Registries.PLACED_FEATURE, UBCPlacedFeatures::bootstrap)
            .add(NeoForgeRegistries.Keys.BIOME_MODIFIERS, UBCBiomeModifiers::bootstrap);

    public static final RegistrySetBuilder RELOADABLE_BUILDER = new RegistrySetBuilder()
            .add(RecipeProvider.asBootstrap(UBCRecipeProvider::new));
}
