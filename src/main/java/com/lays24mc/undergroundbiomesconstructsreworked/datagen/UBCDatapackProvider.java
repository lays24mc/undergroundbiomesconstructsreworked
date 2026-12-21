package com.lays24mc.undergroundbiomesconstructsreworked.datagen;

import com.lays24mc.undergroundbiomesconstructsreworked.worldgen.UBCBiomeModifiers;
import com.lays24mc.undergroundbiomesconstructsreworked.worldgen.UBCConfiguredFeatures;
import com.lays24mc.undergroundbiomesconstructsreworked.worldgen.UBCPlacedFeatures;
import com.lays24mc.undergroundbiomesconstructsreworked.worldgen.UBCStrata;
import net.minecraft.core.registries.Registries;
import net.neoforged.neoforge.data.event.GatherDataRegistryEntriesEvent;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

public class UBCDatapackProvider {

    /** Registers all datapack registry entries (world generation + recipes) of this mod for data generation. */
    public static void gather(GatherDataRegistryEntriesEvent event) {
        event.add(Registries.FEATURE, ctx -> { UBCConfiguredFeatures.bootstrap(ctx); UBCStrata.bootstrapConfigured(ctx); })
                .add(Registries.PLACED_FEATURE, ctx -> { UBCPlacedFeatures.bootstrap(ctx); UBCStrata.bootstrapPlaced(ctx); })
                .add(NeoForgeRegistries.Keys.BIOME_MODIFIERS, ctx -> { UBCBiomeModifiers.bootstrap(ctx); UBCStrata.bootstrapBiomeModifiers(ctx); })
                .recipe(UBCRecipeProvider::new);
    }
}
