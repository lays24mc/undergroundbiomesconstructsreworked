package com.lays24mc.undergroundbiomesconstructsreworked.worldgen;

import com.lays24mc.undergroundbiomesconstructsreworked.UndergroundBiomesConstructsReworked;
import com.lays24mc.undergroundbiomesconstructsreworked.block.*;
import net.minecraft.core.HolderSet;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BiomeTags;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.placement.BiomeFilter;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.minecraft.world.level.levelgen.structure.templatesystem.TagMatchTest;
import net.neoforged.neoforge.common.world.BiomeModifier;
import net.neoforged.neoforge.common.world.BiomeModifiers;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

import java.util.List;

import static com.lays24mc.undergroundbiomesconstructsreworked.worldgen.StrataConfiguration.Entry;

public class UBCStrata {
    public static final ResourceKey<ConfiguredFeature<?, ?>> SEDIMENTARY_STRATA_KEY =
            ResourceKey.create(Registries.CONFIGURED_FEATURE, id("sedimentary_strata"));
    public static final ResourceKey<PlacedFeature> SEDIMENTARY_STRATA_PLACED_KEY =
            ResourceKey.create(Registries.PLACED_FEATURE, id("sedimentary_strata_placed"));
    public static final ResourceKey<BiomeModifier> ADD_SEDIMENTARY_STRATA =
            ResourceKey.create(NeoForgeRegistries.Keys.BIOME_MODIFIERS, id("add_sedimentary_strata"));

    public static void bootstrapConfigured(BootstrapContext<ConfiguredFeature<?, ?>> context) {
        context.register(SEDIMENTARY_STRATA_KEY, new ConfiguredFeature<>(UBCFeatures.STRATA.get(),
                new StrataConfiguration(
                        new TagMatchTest(BlockTags.STONE_ORE_REPLACEABLES),
                        List.of(
                                new Entry(Blocks.AIR.defaultBlockState(), 24), // air = leave vanilla stone untouched
                                new Entry(LimestoneBlocks.LIMESTONE_BLOCK.get().defaultBlockState(), 4),
                                new Entry(ShaleBlocks.SHALE_BLOCK.get().defaultBlockState(), 3),
                                new Entry(SiltstoneBlocks.SILTSTONE_BLOCK.get().defaultBlockState(), 3),
                                new Entry(ChalkBlocks.CHALK_BLOCK.get().defaultBlockState(), 2),
                                new Entry(DolomiteBlocks.DOLOMITE_BLOCK.get().defaultBlockState(), 2),
                                new Entry(GreywackeBlocks.GREYWACKE_BLOCK.get().defaultBlockState(), 2),
                                new Entry(ChertBlocks.CHERT_BLOCK.get().defaultBlockState(), 1)
                        ),
                        -16,      // min_y
                        512,      // max_y (clamped to the dimension height)
                        6.0f,     // thickness of one layer cell
                        8.0f,     // warp_amplitude
                        48.0f,    // warp_scale
                        0.04f,    // dip_x
                        -0.03f,   // dip_z
                        400.0f,   // province_scale
                        0.5f,     // coverage
                        200.0f    // coverage_scale
                )));
    }

    public static void bootstrapPlaced(BootstrapContext<PlacedFeature> context) {
        var configured = context.lookup(Registries.CONFIGURED_FEATURE);
        context.register(SEDIMENTARY_STRATA_PLACED_KEY, new PlacedFeature(
                configured.getOrThrow(SEDIMENTARY_STRATA_KEY),
                List.of(BiomeFilter.biome())));
    }

    public static void bootstrapBiomeModifiers(BootstrapContext<BiomeModifier> context) {
        var placed = context.lookup(Registries.PLACED_FEATURE);
        var biomes = context.lookup(Registries.BIOME);
        context.register(ADD_SEDIMENTARY_STRATA, new BiomeModifiers.AddFeaturesBiomeModifier(
                biomes.getOrThrow(BiomeTags.IS_OVERWORLD),
                HolderSet.direct(placed.getOrThrow(SEDIMENTARY_STRATA_PLACED_KEY)),
                GenerationStep.Decoration.UNDERGROUND_STRUCTURES));
    }

    private static ResourceLocation id(String name) {
        return ResourceLocation.fromNamespaceAndPath(UndergroundBiomesConstructsReworked.MODID, name);
    }
}
