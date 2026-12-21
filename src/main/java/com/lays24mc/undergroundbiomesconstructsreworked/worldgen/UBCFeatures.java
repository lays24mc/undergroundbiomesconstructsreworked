package com.lays24mc.undergroundbiomesconstructsreworked.worldgen;

import com.lays24mc.undergroundbiomesconstructsreworked.UndergroundBiomesConstructsReworked;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class UBCFeatures {
    public static final DeferredRegister<Feature<?>> FEATURES =
            DeferredRegister.create(Registries.FEATURE, UndergroundBiomesConstructsReworked.MODID);

    public static final DeferredHolder<Feature<?>, StrataFeature> STRATA =
            FEATURES.register("strata", StrataFeature::new);

    public static void register(IEventBus bus) {
        FEATURES.register(bus);
    }
}
