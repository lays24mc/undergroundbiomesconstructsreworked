package com.lays24mc.undergroundbiomesconstructsreworked.datagen;

import com.lays24mc.undergroundbiomesconstructsreworked.UndergroundBiomesConstructsReworked;
import com.lays24mc.undergroundbiomesconstructsreworked.block.BlackGraniteBlocks;
import com.lays24mc.undergroundbiomesconstructsreworked.block.BlueschistBlocks;
import com.lays24mc.undergroundbiomesconstructsreworked.block.ChalkBlocks;
import com.lays24mc.undergroundbiomesconstructsreworked.block.ChertBlocks;
import com.lays24mc.undergroundbiomesconstructsreworked.block.DaciteBlocks;
import com.lays24mc.undergroundbiomesconstructsreworked.block.DolomiteBlocks;
import com.lays24mc.undergroundbiomesconstructsreworked.block.EclogiteBlocks;
import com.lays24mc.undergroundbiomesconstructsreworked.block.GabbroBlocks;
import com.lays24mc.undergroundbiomesconstructsreworked.block.GneissBlocks;
import com.lays24mc.undergroundbiomesconstructsreworked.block.GreenschistBlocks;
import com.lays24mc.undergroundbiomesconstructsreworked.block.GreywackeBlocks;
import com.lays24mc.undergroundbiomesconstructsreworked.block.KomatiiteBlocks;
import com.lays24mc.undergroundbiomesconstructsreworked.block.LigniteBlocks;
import com.lays24mc.undergroundbiomesconstructsreworked.block.LimestoneBlocks;
import com.lays24mc.undergroundbiomesconstructsreworked.block.MarbleBlocks;
import com.lays24mc.undergroundbiomesconstructsreworked.block.MigmatiteBlocks;
import com.lays24mc.undergroundbiomesconstructsreworked.block.QuartziteBlocks;
import com.lays24mc.undergroundbiomesconstructsreworked.block.RedGraniteBlocks;
import com.lays24mc.undergroundbiomesconstructsreworked.block.RhyoliteBlocks;
import com.lays24mc.undergroundbiomesconstructsreworked.block.ShaleBlocks;
import com.lays24mc.undergroundbiomesconstructsreworked.block.SiltstoneBlocks;
import com.lays24mc.undergroundbiomesconstructsreworked.block.SoapstoneBlocks;
import com.lays24mc.undergroundbiomesconstructsreworked.item.UBCItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.data.ItemTagsProvider;
import net.neoforged.neoforge.registries.DeferredBlock;

import java.util.concurrent.CompletableFuture;

public class UBCItemTagProvider extends ItemTagsProvider {
    public UBCItemTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, lookupProvider, UndergroundBiomesConstructsReworked.MODID);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        tag(ItemTags.COALS)
                .add(UBCItems.LIGNITE_COAL.getKey());

        // Mirror Tags.Blocks.STONES (UBCBlockTagProvider) onto the item tag:
        // crafting Ingredients (e.g. expandableflowerpots' stone-pot recipe)
        // match ItemStacks, so "#c:stones" there resolves against this item
        // tag, not the block one - registerSimpleBlockItem() gives every
        // block item the same registry name as its block, so the item key
        // is just the block key reinterpreted in the item registry.
        tag(Tags.Items.STONES)
                .add(itemKey(SoapstoneBlocks.SOAPSTONE_BLOCK))
                .add(itemKey(RhyoliteBlocks.RHYOLITE_BLOCK))
                .add(itemKey(RedGraniteBlocks.RED_GRANITE_BLOCK))
                .add(itemKey(QuartziteBlocks.QUARTZITE_BLOCK))
                .add(itemKey(MigmatiteBlocks.MIGMATITE_BLOCK))
                .add(itemKey(MarbleBlocks.MARBLE_BLOCK))
                .add(itemKey(LimestoneBlocks.LIMESTONE_BLOCK))
                .add(itemKey(SiltstoneBlocks.SILTSTONE_BLOCK))
                .add(itemKey(BlueschistBlocks.BLUESCHIST_BLOCK))
                .add(itemKey(GreenschistBlocks.GREENSCHIST_BLOCK))
                .add(itemKey(ChalkBlocks.CHALK_BLOCK))
                .add(itemKey(ShaleBlocks.SHALE_BLOCK))
                .add(itemKey(ChertBlocks.CHERT_BLOCK))
                .add(itemKey(LigniteBlocks.LIGNITE_BLOCK))
                .add(itemKey(DolomiteBlocks.DOLOMITE_BLOCK))
                .add(itemKey(EclogiteBlocks.ECLOGITE_BLOCK))
                .add(itemKey(GreywackeBlocks.GREYWACKE_BLOCK))
                .add(itemKey(KomatiiteBlocks.KOMATIITE_BLOCK))
                .add(itemKey(DaciteBlocks.DACITE_BLOCK))
                .add(itemKey(BlackGraniteBlocks.BLACK_GRANITE_BLOCK))
                .add(itemKey(GabbroBlocks.GABBRO_BLOCK))
                .add(itemKey(GneissBlocks.GNEISS_BLOCK));

        // Same mirroring as above, for Tags.Blocks.COBBLESTONES_NORMAL.
        tag(Tags.Items.COBBLESTONES_NORMAL)
                .add(itemKey(BlackGraniteBlocks.BLACK_GRANITE_COBBLE_BLOCK))
                .add(itemKey(BlueschistBlocks.BLUESCHIST_COBBLE_BLOCK))
                .add(itemKey(DaciteBlocks.DACITE_COBBLE_BLOCK))
                .add(itemKey(GabbroBlocks.GABBRO_COBBLE_BLOCK))
                .add(itemKey(GneissBlocks.GNEISS_COBBLE_BLOCK))
                .add(itemKey(GreenschistBlocks.GREENSCHIST_COBBLE_BLOCK))
                .add(itemKey(KomatiiteBlocks.KOMATIITE_COBBLE_BLOCK))
                .add(itemKey(MarbleBlocks.MARBLE_COBBLE_BLOCK))
                .add(itemKey(MigmatiteBlocks.MIGMATITE_COBBLE_BLOCK))
                .add(itemKey(QuartziteBlocks.QUARTZITE_COBBLE_BLOCK))
                .add(itemKey(RedGraniteBlocks.RED_GRANITE_COBBLE_BLOCK))
                .add(itemKey(RhyoliteBlocks.RHYOLITE_COBBLE_BLOCK))
                .add(itemKey(SoapstoneBlocks.SOAPSTONE_COBBLE_BLOCK));
    }

    private static ResourceKey<Item> itemKey(DeferredBlock<Block> block) {
        return ResourceKey.create(Registries.ITEM, block.getId());
    }
}
