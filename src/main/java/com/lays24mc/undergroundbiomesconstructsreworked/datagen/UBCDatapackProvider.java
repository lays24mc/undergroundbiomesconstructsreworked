package com.lays24mc.undergroundbiomesconstructsreworked.datagen;

import com.lays24mc.undergroundbiomesconstructsreworked.UndergroundBiomesConstructsReworked;
import com.lays24mc.undergroundbiomesconstructsreworked.worldgen.UBCBiomeModifiers;
import com.lays24mc.undergroundbiomesconstructsreworked.worldgen.UBCConfiguredFeatures;
import com.lays24mc.undergroundbiomesconstructsreworked.worldgen.UBCPlacedFeatures;
import com.lays24mc.undergroundbiomesconstructsreworked.worldgen.UBCStrata;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.DatapackBuiltinEntriesProvider;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

import java.util.Set;
import java.util.concurrent.CompletableFuture;

public class UBCDatapackProvider extends DatapackBuiltinEntriesProvider {
    public static final RegistrySetBuilder BUILDER = new RegistrySetBuilder()
            .add(Registries.CONFIGURED_FEATURE, ctx -> { UBCConfiguredFeatures.bootstrap(ctx); UBCStrata.bootstrapConfigured(ctx); })
            .add(Registries.PLACED_FEATURE, ctx -> { UBCPlacedFeatures.bootstrap(ctx); UBCStrata.bootstrapPlaced(ctx); })
            .add(NeoForgeRegistries.Keys.BIOME_MODIFIERS, ctx -> { UBCBiomeModifiers.bootstrap(ctx); UBCStrata.bootstrapBiomeModifiers(ctx); });

    public UBCDatapackProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries){
        super(output, registries, BUILDER, Set.of(UndergroundBiomesConstructsReworked.MODID));
    }
}
