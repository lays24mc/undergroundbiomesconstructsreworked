package com.lays24mc.undergroundbiomesconstructsreworked.datagen;


import com.lays24mc.undergroundbiomesconstructsreworked.UndergroundBiomesConstructsReworked;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.neoforged.neoforge.data.event.GatherDataEvent;

import java.util.Set;
import java.util.concurrent.CompletableFuture;

//@EventBusSubscriber(modid = MoreWorldConstructs.MOD_ID, bus = EventBusSubscriber.Bus.MOD)
@EventBusSubscriber(modid = UndergroundBiomesConstructsReworked.MODID)
public class DataGenerators {
    @SubscribeEvent
    public static void gatherClientData(GatherDataEvent.Client event) {
        PackOutput packOutput = event.getGenerator().getPackOutput();
        CompletableFuture<HolderLookup.Provider> lookupProvider = event.getReloadableLookupProvider();

        event.createWorldRegistryObjects(UBCDatapackProvider.WORLD_BUILDER, Set.of(UndergroundBiomesConstructsReworked.MODID));
        event.createReloadableRegistryObjects(UBCDatapackProvider.RELOADABLE_BUILDER, Set.of(UndergroundBiomesConstructsReworked.MODID));

        BlockTagsProvider blockTagsProvider = new UBCBlockTagProvider(packOutput, lookupProvider);
        event.addProvider(blockTagsProvider);
        event.addProvider(new UBCItemTagProvider(packOutput, lookupProvider));
        event.addProvider(new UBCModelProvider(packOutput));
    }

    @SubscribeEvent
    public static void gatherServerData(GatherDataEvent.Server event) {
        PackOutput packOutput = event.getGenerator().getPackOutput();
        CompletableFuture<HolderLookup.Provider> lookupProvider = event.getReloadableLookupProvider();

        event.createWorldRegistryObjects(UBCDatapackProvider.WORLD_BUILDER, Set.of(UndergroundBiomesConstructsReworked.MODID));
        event.createReloadableRegistryObjects(UBCDatapackProvider.RELOADABLE_BUILDER, Set.of(UndergroundBiomesConstructsReworked.MODID));

        BlockTagsProvider blockTagsProvider = new UBCBlockTagProvider(packOutput, lookupProvider);
        event.addProvider(blockTagsProvider);
        event.addProvider(new UBCItemTagProvider(packOutput, lookupProvider));

        event.addProvider(new UBCModelProvider(packOutput));
    }
}
