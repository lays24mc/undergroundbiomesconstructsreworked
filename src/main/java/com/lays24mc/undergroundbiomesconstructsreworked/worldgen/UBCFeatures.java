package com.lays24mc.undergroundbiomesconstructsreworked.worldgen;

import com.lays24mc.undergroundbiomesconstructsreworked.UndergroundBiomesConstructsReworked;
import com.lays24mc.undergroundbiomesconstructsreworked.worldgen.feature.RegionalStoneFeature;
import com.mojang.serialization.MapCodec;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class UBCFeatures {

    public static final DeferredRegister<MapCodec<? extends Feature>> FEATURES =
            DeferredRegister.create(Registries.FEATURE_TYPE, UndergroundBiomesConstructsReworked.MODID);

    public static final DeferredHolder<MapCodec<? extends Feature>, MapCodec<RegionalStoneFeature>> REGIONAL_STONE =
            FEATURES.register("regional_stone", () -> RegionalStoneFeature.CODEC);

    public static final DeferredHolder<MapCodec<? extends Feature>, MapCodec<StrataFeature>> STRATA =
            FEATURES.register("strata", () -> StrataFeature.CODEC);
}
