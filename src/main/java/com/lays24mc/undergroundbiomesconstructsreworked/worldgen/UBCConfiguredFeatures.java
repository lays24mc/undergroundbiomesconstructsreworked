package com.lays24mc.undergroundbiomesconstructsreworked.worldgen;

import com.electronwill.nightconfig.core.file.FileConfig;
import com.lays24mc.undergroundbiomesconstructsreworked.UndergroundBiomesConstructsReworked;
import com.lays24mc.undergroundbiomesconstructsreworked.block.*;
import com.lays24mc.undergroundbiomesconstructsreworked.worldgen.feature.RegionalStoneFeature;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.Mth;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.VerticalAnchor;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.BlockReplacement;
import net.minecraft.world.level.levelgen.feature.OreFeature;
import net.minecraft.world.level.levelgen.structure.templatesystem.BlockMatchTest;
import net.minecraft.world.level.levelgen.structure.templatesystem.RuleTest;
import net.minecraft.world.level.levelgen.structure.templatesystem.TagMatchTest;

import java.util.List;

public class UBCConfiguredFeatures {

    /**
     * ConfiguredFeature ResourceKeys
     */

    public static final ResourceKey<Feature> OVERWORLD_SOAPSTONE_BLOCK_KEY = registerKey("soapstone_block");
    public static final ResourceKey<Feature> OVERWORLD_SOAPSTONE_COAL_ORE_KEY = registerKey("soapstone_coal_ore");
    public static final ResourceKey<Feature> OVERWORLD_SOAPSTONE_COPPER_ORE_SMALL_KEY = registerKey("soapstone_copper_ore_small");
    public static final ResourceKey<Feature> OVERWORLD_SOAPSTONE_COPPER_ORE_LARGE_KEY = registerKey("soapstone_copper_ore_large");
    public static final ResourceKey<Feature> OVERWORLD_SOAPSTONE_IRON_ORE_KEY = registerKey("soapstone_iron_ore");
    public static final ResourceKey<Feature> OVERWORLD_SOAPSTONE_IRON_ORE_SMALL_KEY = registerKey("soapstone_iron_ore_small");
    public static final ResourceKey<Feature> OVERWORLD_SOAPSTONE_GOLD_ORE_KEY = registerKey("soapstone_gold_ore");
    public static final ResourceKey<Feature> OVERWORLD_SOAPSTONE_GOLD_ORE_EXTRA_KEY = registerKey("soapstone_gold_ore_extra");
    public static final ResourceKey<Feature> OVERWORLD_SOAPSTONE_REDSTONE_ORE_KEY = registerKey("soapstone_redstone_ore");
    public static final ResourceKey<Feature> OVERWORLD_SOAPSTONE_REDSTONE_ORE_LOWER_KEY = registerKey("soapstone_redstone_ore_lower");
    public static final ResourceKey<Feature> OVERWORLD_SOAPSTONE_LAPIS_ORE_KEY = registerKey("soapstone_lapis_ore");

    public static final ResourceKey<Feature> OVERWORLD_RHYOLITE_BLOCK_KEY = registerKey("rhyolite_block");
    public static final ResourceKey<Feature> OVERWORLD_RHYOLITE_COAL_ORE_KEY = registerKey("rhyolite_coal_ore");
    public static final ResourceKey<Feature> OVERWORLD_RHYOLITE_COPPER_ORE_SMALL_KEY = registerKey("rhyolite_copper_ore_small");
    public static final ResourceKey<Feature> OVERWORLD_RHYOLITE_COPPER_ORE_LARGE_KEY = registerKey("rhyolite_copper_ore_large");
    public static final ResourceKey<Feature> OVERWORLD_RHYOLITE_IRON_ORE_KEY = registerKey("rhyolite_iron_ore");
    public static final ResourceKey<Feature> OVERWORLD_RHYOLITE_IRON_ORE_SMALL_KEY = registerKey("rhyolite_iron_ore_small");
    public static final ResourceKey<Feature> OVERWORLD_RHYOLITE_GOLD_ORE_KEY = registerKey("rhyolite_gold_ore");
    public static final ResourceKey<Feature> OVERWORLD_RHYOLITE_GOLD_ORE_EXTRA_KEY = registerKey("rhyolite_gold_ore_extra");
    public static final ResourceKey<Feature> OVERWORLD_RHYOLITE_REDSTONE_ORE_KEY = registerKey("rhyolite_redstone_ore");
    public static final ResourceKey<Feature> OVERWORLD_RHYOLITE_REDSTONE_ORE_LOWER_KEY = registerKey("rhyolite_redstone_ore_lower");
    public static final ResourceKey<Feature> OVERWORLD_RHYOLITE_LAPIS_ORE_KEY = registerKey("rhyolite_lapis_ore");

    public static final ResourceKey<Feature> OVERWORLD_RED_GRANITE_BLOCK_KEY = registerKey("red_granite_block");
    public static final ResourceKey<Feature> OVERWORLD_RED_GRANITE_IRON_ORE_KEY = registerKey("red_granite_iron_ore");
    public static final ResourceKey<Feature> OVERWORLD_RED_GRANITE_IRON_ORE_SMALL_KEY = registerKey("red_granite_iron_ore_small");
    public static final ResourceKey<Feature> OVERWORLD_RED_GRANITE_GOLD_ORE_KEY = registerKey("red_granite_gold_ore");
    public static final ResourceKey<Feature> OVERWORLD_RED_GRANITE_GOLD_ORE_LOWER_KEY = registerKey("red_granite_gold_ore_lower");
    public static final ResourceKey<Feature> OVERWORLD_RED_GRANITE_REDSTONE_ORE_KEY = registerKey("red_granite_redstone_ore");
    public static final ResourceKey<Feature> OVERWORLD_RED_GRANITE_REDSTONE_ORE_LOWER_KEY = registerKey("red_granite_redstone_ore_lower");
    public static final ResourceKey<Feature> OVERWORLD_RED_GRANITE_LAPIS_ORE_KEY = registerKey("red_granite_lapis_ore");
    public static final ResourceKey<Feature> OVERWORLD_RED_GRANITE_LAPIS_ORE_BURIED_KEY = registerKey("red_granite_lapis_ore_buried");
    public static final ResourceKey<Feature> OVERWORLD_RED_GRANITE_DIAMOND_ORE_SMALL_KEY = registerKey("red_granite_diamond_ore_small");
    public static final ResourceKey<Feature> OVERWORLD_RED_GRANITE_DIAMOND_ORE_LARGE_KEY = registerKey("red_granite_diamond_ore_large");
    public static final ResourceKey<Feature> OVERWORLD_RED_GRANITE_DIAMOND_ORE_BURIED_KEY = registerKey("red_granite_diamond_ore_buried");
    public static final ResourceKey<Feature> OVERWORLD_RED_GRANITE_DIAMOND_ORE_MEDIUM_KEY = registerKey("red_granite_diamond_ore_medium");
    public static final ResourceKey<Feature> OVERWORLD_RED_GRANITE_EMERALD_ORE_KEY = registerKey("red_granite_emerald_ore");

    public static final ResourceKey<Feature> OVERWORLD_QUARTZITE_BLOCK_KEY = registerKey("quartzite_block");
    public static final ResourceKey<Feature> OVERWORLD_QUARTZITE_IRON_ORE_KEY = registerKey("quartzite_iron_ore");
    public static final ResourceKey<Feature> OVERWORLD_QUARTZITE_IRON_ORE_SMALL_KEY = registerKey("quartzite_iron_ore_small");
    public static final ResourceKey<Feature> OVERWORLD_QUARTZITE_GOLD_ORE_KEY = registerKey("quartzite_gold_ore");
    public static final ResourceKey<Feature> OVERWORLD_QUARTZITE_GOLD_ORE_LOWER_KEY = registerKey("quartzite_gold_ore_lower");
    public static final ResourceKey<Feature> OVERWORLD_QUARTZITE_REDSTONE_ORE_KEY = registerKey("quartzite_redstone_ore");
    public static final ResourceKey<Feature> OVERWORLD_QUARTZITE_REDSTONE_ORE_LOWER_KEY = registerKey("quartzite_redstone_ore_lower");
    public static final ResourceKey<Feature> OVERWORLD_QUARTZITE_LAPIS_ORE_KEY = registerKey("quartzite_lapis_ore");
    public static final ResourceKey<Feature> OVERWORLD_QUARTZITE_LAPIS_ORE_BURIED_KEY = registerKey("quartzite_lapis_ore_buried");
    public static final ResourceKey<Feature> OVERWORLD_QUARTZITE_DIAMOND_ORE_SMALL_KEY = registerKey("quartzite_diamond_ore_small");
    public static final ResourceKey<Feature> OVERWORLD_QUARTZITE_DIAMOND_ORE_LARGE_KEY = registerKey("quartzite_diamond_ore_large");
    public static final ResourceKey<Feature> OVERWORLD_QUARTZITE_DIAMOND_ORE_BURIED_KEY = registerKey("quartzite_diamond_ore_buried");
    public static final ResourceKey<Feature> OVERWORLD_QUARTZITE_DIAMOND_ORE_MEDIUM_KEY = registerKey("quartzite_diamond_ore_medium");
    public static final ResourceKey<Feature> OVERWORLD_QUARTZITE_EMERALD_ORE_KEY = registerKey("quartzite_emerald_ore");

    public static final ResourceKey<Feature> OVERWORLD_MIGMATITE_BLOCK_KEY = registerKey("migmatite_block");
    public static final ResourceKey<Feature> OVERWORLD_MIGMATITE_IRON_ORE_KEY = registerKey("migmatite_iron_ore");
    public static final ResourceKey<Feature> OVERWORLD_MIGMATITE_IRON_ORE_SMALL_KEY = registerKey("migmatite_iron_ore_small");
    public static final ResourceKey<Feature> OVERWORLD_MIGMATITE_GOLD_ORE_KEY = registerKey("migmatite_gold_ore");
    public static final ResourceKey<Feature> OVERWORLD_MIGMATITE_GOLD_ORE_LOWER_KEY = registerKey("migmatite_gold_ore_lower");
    public static final ResourceKey<Feature> OVERWORLD_MIGMATITE_REDSTONE_ORE_LOWER_KEY = registerKey("migmatite_redstone_ore_lower");
    public static final ResourceKey<Feature> OVERWORLD_MIGMATITE_REDSTONE_ORE_KEY = registerKey("migmatite_redstone_ore");
    public static final ResourceKey<Feature> OVERWORLD_MIGMATITE_LAPIS_ORE_KEY = registerKey("migmatite_lapis_ore");
    public static final ResourceKey<Feature> OVERWORLD_MIGMATITE_LAPIS_ORE_BURIED_KEY = registerKey("migmatite_lapis_ore_buried");
    public static final ResourceKey<Feature> OVERWORLD_MIGMATITE_DIAMOND_ORE_SMALL_KEY = registerKey("migmatite_diamond_ore_small");
    public static final ResourceKey<Feature> OVERWORLD_MIGMATITE_DIAMOND_ORE_LARGE_KEY = registerKey("migmatite_diamond_ore_large");
    public static final ResourceKey<Feature> OVERWORLD_MIGMATITE_DIAMOND_ORE_BURIED_KEY = registerKey("migmatite_diamond_ore_buried");
    public static final ResourceKey<Feature> OVERWORLD_MIGMATITE_DIAMOND_ORE_MEDIUM_KEY = registerKey("migmatite_diamond_ore_medium");
    public static final ResourceKey<Feature> OVERWORLD_MIGMATITE_EMERALD_ORE_KEY = registerKey("migmatite_emerald_ore");

    public static final ResourceKey<Feature> OVERWORLD_MARBLE_BLOCK_KEY = registerKey("marble_block");
    public static final ResourceKey<Feature> OVERWORLD_MARBLE_IRON_ORE_KEY = registerKey("marble_iron_ore");
    public static final ResourceKey<Feature> OVERWORLD_MARBLE_IRON_ORE_SMALL_KEY = registerKey("marble_iron_ore_small");
    public static final ResourceKey<Feature> OVERWORLD_MARBLE_GOLD_ORE_KEY = registerKey("marble_gold_ore");
    public static final ResourceKey<Feature> OVERWORLD_MARBLE_GOLD_ORE_LOWER_KEY = registerKey("marble_gold_ore_lower");
    public static final ResourceKey<Feature> OVERWORLD_MARBLE_REDSTONE_ORE_LOWER_KEY = registerKey("marble_redstone_ore_lower");
    public static final ResourceKey<Feature> OVERWORLD_MARBLE_REDSTONE_ORE_KEY = registerKey("marble_redstone_ore");
    public static final ResourceKey<Feature> OVERWORLD_MARBLE_LAPIS_ORE_KEY = registerKey("marble_lapis_ore");
    public static final ResourceKey<Feature> OVERWORLD_MARBLE_LAPIS_ORE_BURIED_KEY = registerKey("marble_lapis_ore_buried");
    public static final ResourceKey<Feature> OVERWORLD_MARBLE_DIAMOND_ORE_SMALL_KEY = registerKey("marble_diamond_ore_small");
    public static final ResourceKey<Feature> OVERWORLD_MARBLE_DIAMOND_ORE_LARGE_KEY = registerKey("marble_diamond_ore_large");
    public static final ResourceKey<Feature> OVERWORLD_MARBLE_DIAMOND_ORE_BURIED_KEY = registerKey("marble_diamond_ore_buried");
    public static final ResourceKey<Feature> OVERWORLD_MARBLE_DIAMOND_ORE_MEDIUM_KEY = registerKey("marble_diamond_ore_medium");
    public static final ResourceKey<Feature> OVERWORLD_MARBLE_EMERALD_ORE_KEY = registerKey("marble_emerald_ore");

    public static final ResourceKey<Feature> OVERWORLD_LIMESTONE_BLOCK_KEY = registerKey("limestone_block");
    public static final ResourceKey<Feature> OVERWORLD_LIMESTONE_COAL_ORE_KEY = registerKey("limestone_coal_ore");
    public static final ResourceKey<Feature> OVERWORLD_LIMESTONE_COPPER_ORE_SMALL_KEY = registerKey("limestone_copper_ore_small");
    public static final ResourceKey<Feature> OVERWORLD_LIMESTONE_COPPER_ORE_LARGE_KEY = registerKey("limestone_copper_ore_large");
    public static final ResourceKey<Feature> OVERWORLD_LIMESTONE_IRON_ORE_KEY = registerKey("limestone_iron_ore");
    public static final ResourceKey<Feature> OVERWORLD_LIMESTONE_IRON_ORE_SMALL_KEY = registerKey("limestone_iron_ore_small");
    public static final ResourceKey<Feature> OVERWORLD_LIMESTONE_GOLD_ORE_KEY = registerKey("limestone_gold_ore");
    public static final ResourceKey<Feature> OVERWORLD_LIMESTONE_GOLD_ORE_EXTRA_KEY = registerKey("limestone_gold_ore_extra");
    public static final ResourceKey<Feature> OVERWORLD_LIMESTONE_REDSTONE_ORE_KEY = registerKey("limestone_redstone_ore");
    public static final ResourceKey<Feature> OVERWORLD_LIMESTONE_REDSTONE_ORE_LOWER_KEY = registerKey("limestone_redstone_ore_lower");
    public static final ResourceKey<Feature> OVERWORLD_LIMESTONE_LAPIS_ORE_KEY = registerKey("limestone_lapis_ore");

    public static final ResourceKey<Feature> OVERWORLD_SILTSTONE_BLOCK_KEY = registerKey("siltstone_block");
    public static final ResourceKey<Feature> OVERWORLD_SILTSTONE_COAL_ORE_KEY = registerKey("siltstone_coal_ore");
    public static final ResourceKey<Feature> OVERWORLD_SILTSTONE_COPPER_ORE_SMALL_KEY = registerKey("siltstone_copper_ore_small");
    public static final ResourceKey<Feature> OVERWORLD_SILTSTONE_COPPER_ORE_LARGE_KEY = registerKey("siltstone_copper_ore_large");
    public static final ResourceKey<Feature> OVERWORLD_SILTSTONE_IRON_ORE_KEY = registerKey("siltstone_iron_ore");
    public static final ResourceKey<Feature> OVERWORLD_SILTSTONE_IRON_ORE_SMALL_KEY = registerKey("siltstone_iron_ore_small");
    public static final ResourceKey<Feature> OVERWORLD_SILTSTONE_GOLD_ORE_KEY = registerKey("siltstone_gold_ore");
    public static final ResourceKey<Feature> OVERWORLD_SILTSTONE_GOLD_ORE_EXTRA_KEY = registerKey("siltstone_gold_ore_extra");
    public static final ResourceKey<Feature> OVERWORLD_SILTSTONE_REDSTONE_ORE_KEY = registerKey("siltstone_redstone_ore");
    public static final ResourceKey<Feature> OVERWORLD_SILTSTONE_REDSTONE_ORE_LOWER_KEY = registerKey("siltstone_redstone_ore_lower");
    public static final ResourceKey<Feature> OVERWORLD_SILTSTONE_LAPIS_ORE_KEY = registerKey("siltstone_lapis_ore");

    public static final ResourceKey<Feature> OVERWORLD_BLUESCHIST_BLOCK_KEY = registerKey("blueschist_block");
    public static final ResourceKey<Feature> OVERWORLD_BLUESCHIST_COAL_ORE_KEY = registerKey("blueschist_coal_ore");
    public static final ResourceKey<Feature> OVERWORLD_BLUESCHIST_COPPER_ORE_SMALL_KEY = registerKey("blueschist_copper_ore_small");
    public static final ResourceKey<Feature> OVERWORLD_BLUESCHIST_COPPER_ORE_LARGE_KEY = registerKey("blueschist_copper_ore_large");
    public static final ResourceKey<Feature> OVERWORLD_BLUESCHIST_IRON_ORE_KEY = registerKey("blueschist_iron_ore");
    public static final ResourceKey<Feature> OVERWORLD_BLUESCHIST_IRON_ORE_SMALL_KEY = registerKey("blueschist_iron_ore_small");
    public static final ResourceKey<Feature> OVERWORLD_BLUESCHIST_GOLD_ORE_KEY = registerKey("blueschist_gold_ore");
    public static final ResourceKey<Feature> OVERWORLD_BLUESCHIST_GOLD_ORE_EXTRA_KEY = registerKey("blueschist_gold_ore_extra");
    public static final ResourceKey<Feature> OVERWORLD_BLUESCHIST_REDSTONE_ORE_KEY = registerKey("blueschist_redstone_ore");
    public static final ResourceKey<Feature> OVERWORLD_BLUESCHIST_REDSTONE_ORE_LOWER_KEY = registerKey("blueschist_redstone_ore_lower");
    public static final ResourceKey<Feature> OVERWORLD_BLUESCHIST_LAPIS_ORE_KEY = registerKey("blueschist_lapis_ore");

    public static final ResourceKey<Feature> OVERWORLD_GREENSCHIST_BLOCK_KEY = registerKey("greenschist_block");
    public static final ResourceKey<Feature> OVERWORLD_GREENSCHIST_COAL_ORE_KEY = registerKey("greenschist_coal_ore");
    public static final ResourceKey<Feature> OVERWORLD_GREENSCHIST_COPPER_ORE_SMALL_KEY = registerKey("greenschist_copper_ore_small");
    public static final ResourceKey<Feature> OVERWORLD_GREENSCHIST_COPPER_ORE_LARGE_KEY = registerKey("greenschist_copper_ore_large");
    public static final ResourceKey<Feature> OVERWORLD_GREENSCHIST_IRON_ORE_KEY = registerKey("greenschist_iron_ore");
    public static final ResourceKey<Feature> OVERWORLD_GREENSCHIST_IRON_ORE_SMALL_KEY = registerKey("greenschist_iron_ore_small");
    public static final ResourceKey<Feature> OVERWORLD_GREENSCHIST_GOLD_ORE_KEY = registerKey("greenschist_gold_ore");
    public static final ResourceKey<Feature> OVERWORLD_GREENSCHIST_GOLD_ORE_EXTRA_KEY = registerKey("greenschist_gold_ore_extra");
    public static final ResourceKey<Feature> OVERWORLD_GREENSCHIST_REDSTONE_ORE_KEY = registerKey("greenschist_redstone_ore");
    public static final ResourceKey<Feature> OVERWORLD_GREENSCHIST_REDSTONE_ORE_LOWER_KEY = registerKey("greenschist_redstone_ore_lower");
    public static final ResourceKey<Feature> OVERWORLD_GREENSCHIST_LAPIS_ORE_KEY = registerKey("greenschist_lapis_ore");

    public static final ResourceKey<Feature> OVERWORLD_CHALK_BLOCK_KEY = registerKey("chalk_block");
    public static final ResourceKey<Feature> OVERWORLD_CHALK_COAL_ORE_KEY = registerKey("chalk_coal_ore");
    public static final ResourceKey<Feature> OVERWORLD_CHALK_COPPER_ORE_SMALL_KEY = registerKey("chalk_copper_ore_small");
    public static final ResourceKey<Feature> OVERWORLD_CHALK_COPPER_ORE_LARGE_KEY = registerKey("chalk_copper_ore_large");
    public static final ResourceKey<Feature> OVERWORLD_CHALK_IRON_ORE_KEY = registerKey("chalk_iron_ore");
    public static final ResourceKey<Feature> OVERWORLD_CHALK_IRON_ORE_SMALL_KEY = registerKey("chalk_iron_ore_small");
    public static final ResourceKey<Feature> OVERWORLD_CHALK_GOLD_ORE_KEY = registerKey("chalk_gold_ore");
    public static final ResourceKey<Feature> OVERWORLD_CHALK_GOLD_ORE_EXTRA_KEY = registerKey("chalk_gold_ore_extra");
    public static final ResourceKey<Feature> OVERWORLD_CHALK_REDSTONE_ORE_KEY = registerKey("chalk_redstone_ore");
    public static final ResourceKey<Feature> OVERWORLD_CHALK_REDSTONE_ORE_LOWER_KEY = registerKey("chalk_redstone_ore_lower");
    public static final ResourceKey<Feature> OVERWORLD_CHALK_LAPIS_ORE_KEY = registerKey("chalk_lapis_ore");

    public static final ResourceKey<Feature> OVERWORLD_SHALE_BLOCK_KEY = registerKey("shale_block");
    public static final ResourceKey<Feature> OVERWORLD_SHALE_COAL_ORE_KEY = registerKey("shale_coal_ore");
    public static final ResourceKey<Feature> OVERWORLD_SHALE_COPPER_ORE_SMALL_KEY = registerKey("shale_copper_ore_small");
    public static final ResourceKey<Feature> OVERWORLD_SHALE_COPPER_ORE_LARGE_KEY = registerKey("shale_copper_ore_large");
    public static final ResourceKey<Feature> OVERWORLD_SHALE_IRON_ORE_KEY = registerKey("shale_iron_ore");
    public static final ResourceKey<Feature> OVERWORLD_SHALE_IRON_ORE_SMALL_KEY = registerKey("shale_iron_ore_small");
    public static final ResourceKey<Feature> OVERWORLD_SHALE_GOLD_ORE_KEY = registerKey("shale_gold_ore");
    public static final ResourceKey<Feature> OVERWORLD_SHALE_GOLD_ORE_EXTRA_KEY = registerKey("shale_gold_ore_extra");
    public static final ResourceKey<Feature> OVERWORLD_SHALE_REDSTONE_ORE_KEY = registerKey("shale_redstone_ore");
    public static final ResourceKey<Feature> OVERWORLD_SHALE_REDSTONE_ORE_LOWER_KEY = registerKey("shale_redstone_ore_lower");
    public static final ResourceKey<Feature> OVERWORLD_SHALE_LAPIS_ORE_KEY = registerKey("shale_lapis_ore");

    public static final ResourceKey<Feature> OVERWORLD_CHERT_BLOCK_KEY = registerKey("chert_block");
    public static final ResourceKey<Feature> OVERWORLD_CHERT_COAL_ORE_KEY = registerKey("chert_coal_ore");
    public static final ResourceKey<Feature> OVERWORLD_CHERT_COPPER_ORE_SMALL_KEY = registerKey("chert_copper_ore_small");
    public static final ResourceKey<Feature> OVERWORLD_CHERT_COPPER_ORE_LARGE_KEY = registerKey("chert_copper_ore_large");
    public static final ResourceKey<Feature> OVERWORLD_CHERT_IRON_ORE_KEY = registerKey("chert_iron_ore");
    public static final ResourceKey<Feature> OVERWORLD_CHERT_IRON_ORE_SMALL_KEY = registerKey("chert_iron_ore_small");
    public static final ResourceKey<Feature> OVERWORLD_CHERT_GOLD_ORE_KEY = registerKey("chert_gold_ore");
    public static final ResourceKey<Feature> OVERWORLD_CHERT_GOLD_ORE_EXTRA_KEY = registerKey("chert_gold_ore_extra");
    public static final ResourceKey<Feature> OVERWORLD_CHERT_REDSTONE_ORE_KEY = registerKey("chert_redstone_ore");
    public static final ResourceKey<Feature> OVERWORLD_CHERT_REDSTONE_ORE_LOWER_KEY = registerKey("chert_redstone_ore_lower");
    public static final ResourceKey<Feature> OVERWORLD_CHERT_LAPIS_ORE_KEY = registerKey("chert_lapis_ore");

    public static final ResourceKey<Feature> OVERWORLD_LIGNITE_BLOCK_KEY = registerKey("lignite_block");
    public static final ResourceKey<Feature> OVERWORLD_LIGNITE_COAL_ORE_KEY = registerKey("lignite_coal_ore");
    public static final ResourceKey<Feature> OVERWORLD_LIGNITE_COPPER_ORE_SMALL_KEY = registerKey("lignite_copper_ore_small");
    public static final ResourceKey<Feature> OVERWORLD_LIGNITE_COPPER_ORE_LARGE_KEY = registerKey("lignite_copper_ore_large");
    public static final ResourceKey<Feature> OVERWORLD_LIGNITE_IRON_ORE_KEY = registerKey("lignite_iron_ore");
    public static final ResourceKey<Feature> OVERWORLD_LIGNITE_IRON_ORE_SMALL_KEY = registerKey("lignite_iron_ore_small");
    public static final ResourceKey<Feature> OVERWORLD_LIGNITE_GOLD_ORE_KEY = registerKey("lignite_gold_ore");
    public static final ResourceKey<Feature> OVERWORLD_LIGNITE_GOLD_ORE_EXTRA_KEY = registerKey("lignite_gold_ore_extra");
    public static final ResourceKey<Feature> OVERWORLD_LIGNITE_REDSTONE_ORE_KEY = registerKey("lignite_redstone_ore");
    public static final ResourceKey<Feature> OVERWORLD_LIGNITE_REDSTONE_ORE_LOWER_KEY = registerKey("lignite_redstone_ore_lower");
    public static final ResourceKey<Feature> OVERWORLD_LIGNITE_LAPIS_ORE_KEY = registerKey("lignite_lapis_ore");

    public static final ResourceKey<Feature> OVERWORLD_DOLOMITE_BLOCK_KEY = registerKey("dolomite_block");
    public static final ResourceKey<Feature> OVERWORLD_DOLOMITE_COAL_ORE_KEY = registerKey("dolomite_coal_ore");
    public static final ResourceKey<Feature> OVERWORLD_DOLOMITE_COPPER_ORE_SMALL_KEY = registerKey("dolomite_copper_ore_small");
    public static final ResourceKey<Feature> OVERWORLD_DOLOMITE_COPPER_ORE_LARGE_KEY = registerKey("dolomite_copper_ore_large");
    public static final ResourceKey<Feature> OVERWORLD_DOLOMITE_IRON_ORE_KEY = registerKey("dolomite_iron_ore");
    public static final ResourceKey<Feature> OVERWORLD_DOLOMITE_IRON_ORE_SMALL_KEY = registerKey("dolomite_iron_ore_small");
    public static final ResourceKey<Feature> OVERWORLD_DOLOMITE_GOLD_ORE_KEY = registerKey("dolomite_gold_ore");
    public static final ResourceKey<Feature> OVERWORLD_DOLOMITE_GOLD_ORE_EXTRA_KEY = registerKey("dolomite_gold_ore_extra");
    public static final ResourceKey<Feature> OVERWORLD_DOLOMITE_REDSTONE_ORE_KEY = registerKey("dolomite_redstone_ore");
    public static final ResourceKey<Feature> OVERWORLD_DOLOMITE_REDSTONE_ORE_LOWER_KEY = registerKey("dolomite_redstone_ore_lower");
    public static final ResourceKey<Feature> OVERWORLD_DOLOMITE_LAPIS_ORE_KEY = registerKey("dolomite_lapis_ore");

    public static final ResourceKey<Feature> OVERWORLD_ECLOGITE_BLOCK_KEY = registerKey("eclogite_block");
    public static final ResourceKey<Feature> OVERWORLD_ECLOGITE_COAL_ORE_KEY = registerKey("eclogite_coal_ore");
    public static final ResourceKey<Feature> OVERWORLD_ECLOGITE_COPPER_ORE_SMALL_KEY = registerKey("eclogite_copper_ore_small");
    public static final ResourceKey<Feature> OVERWORLD_ECLOGITE_COPPER_ORE_LARGE_KEY = registerKey("eclogite_copper_ore_large");
    public static final ResourceKey<Feature> OVERWORLD_ECLOGITE_IRON_ORE_KEY = registerKey("eclogite_iron_ore");
    public static final ResourceKey<Feature> OVERWORLD_ECLOGITE_IRON_ORE_SMALL_KEY = registerKey("eclogite_iron_ore_small");
    public static final ResourceKey<Feature> OVERWORLD_ECLOGITE_GOLD_ORE_KEY = registerKey("eclogite_gold_ore");
    public static final ResourceKey<Feature> OVERWORLD_ECLOGITE_GOLD_ORE_EXTRA_KEY = registerKey("eclogite_gold_ore_extra");
    public static final ResourceKey<Feature> OVERWORLD_ECLOGITE_REDSTONE_ORE_KEY = registerKey("eclogite_redstone_ore");
    public static final ResourceKey<Feature> OVERWORLD_ECLOGITE_REDSTONE_ORE_LOWER_KEY = registerKey("eclogite_redstone_ore_lower");
    public static final ResourceKey<Feature> OVERWORLD_ECLOGITE_LAPIS_ORE_KEY = registerKey("eclogite_lapis_ore");

    public static final ResourceKey<Feature> OVERWORLD_GREYWACKE_BLOCK_KEY = registerKey("greywacke_block");
    public static final ResourceKey<Feature> OVERWORLD_GREYWACKE_COAL_ORE_KEY = registerKey("greywacke_coal_ore");
    public static final ResourceKey<Feature> OVERWORLD_GREYWACKE_COPPER_ORE_SMALL_KEY = registerKey("greywacke_copper_ore_small");
    public static final ResourceKey<Feature> OVERWORLD_GREYWACKE_COPPER_ORE_LARGE_KEY = registerKey("greywacke_copper_ore_large");
    public static final ResourceKey<Feature> OVERWORLD_GREYWACKE_IRON_ORE_KEY = registerKey("greywacke_iron_ore");
    public static final ResourceKey<Feature> OVERWORLD_GREYWACKE_IRON_ORE_SMALL_KEY = registerKey("greywacke_iron_ore_small");
    public static final ResourceKey<Feature> OVERWORLD_GREYWACKE_GOLD_ORE_KEY = registerKey("greywacke_gold_ore");
    public static final ResourceKey<Feature> OVERWORLD_GREYWACKE_GOLD_ORE_EXTRA_KEY = registerKey("greywacke_gold_ore_extra");
    public static final ResourceKey<Feature> OVERWORLD_GREYWACKE_REDSTONE_ORE_KEY = registerKey("greywacke_redstone_ore");
    public static final ResourceKey<Feature> OVERWORLD_GREYWACKE_REDSTONE_ORE_LOWER_KEY = registerKey("greywacke_redstone_ore_lower");
    public static final ResourceKey<Feature> OVERWORLD_GREYWACKE_LAPIS_ORE_KEY = registerKey("greywacke_lapis_ore");

    public static final ResourceKey<Feature> OVERWORLD_KOMATIITE_BLOCK_KEY = registerKey("komatiite_block");
    public static final ResourceKey<Feature> OVERWORLD_KOMATIITE_COAL_ORE_KEY = registerKey("komatiite_coal_ore");
    public static final ResourceKey<Feature> OVERWORLD_KOMATIITE_COPPER_ORE_SMALL_KEY = registerKey("komatiite_copper_ore_small");
    public static final ResourceKey<Feature> OVERWORLD_KOMATIITE_COPPER_ORE_LARGE_KEY = registerKey("komatiite_copper_ore_large");
    public static final ResourceKey<Feature> OVERWORLD_KOMATIITE_IRON_ORE_KEY = registerKey("komatiite_iron_ore");
    public static final ResourceKey<Feature> OVERWORLD_KOMATIITE_IRON_ORE_SMALL_KEY = registerKey("komatiite_iron_ore_small");
    public static final ResourceKey<Feature> OVERWORLD_KOMATIITE_GOLD_ORE_KEY = registerKey("komatiite_gold_ore");
    public static final ResourceKey<Feature> OVERWORLD_KOMATIITE_GOLD_ORE_EXTRA_KEY = registerKey("komatiite_gold_ore_extra");
    public static final ResourceKey<Feature> OVERWORLD_KOMATIITE_REDSTONE_ORE_KEY = registerKey("komatiite_redstone_ore");
    public static final ResourceKey<Feature> OVERWORLD_KOMATIITE_REDSTONE_ORE_LOWER_KEY = registerKey("komatiite_redstone_ore_lower");
    public static final ResourceKey<Feature> OVERWORLD_KOMATIITE_LAPIS_ORE_KEY = registerKey("komatiite_lapis_ore");

    public static final ResourceKey<Feature> OVERWORLD_DACITE_BLOCK_KEY = registerKey("dacite_block");
    public static final ResourceKey<Feature> OVERWORLD_DACITE_COAL_ORE_KEY = registerKey("dacite_coal_ore");
    public static final ResourceKey<Feature> OVERWORLD_DACITE_COPPER_ORE_SMALL_KEY = registerKey("dacite_copper_ore_small");
    public static final ResourceKey<Feature> OVERWORLD_DACITE_COPPER_ORE_LARGE_KEY = registerKey("dacite_copper_ore_large");
    public static final ResourceKey<Feature> OVERWORLD_DACITE_IRON_ORE_KEY = registerKey("dacite_iron_ore");
    public static final ResourceKey<Feature> OVERWORLD_DACITE_IRON_ORE_SMALL_KEY = registerKey("dacite_iron_ore_small");
    public static final ResourceKey<Feature> OVERWORLD_DACITE_GOLD_ORE_KEY = registerKey("dacite_gold_ore");
    public static final ResourceKey<Feature> OVERWORLD_DACITE_GOLD_ORE_EXTRA_KEY = registerKey("dacite_gold_ore_extra");
    public static final ResourceKey<Feature> OVERWORLD_DACITE_REDSTONE_ORE_KEY = registerKey("dacite_redstone_ore");
    public static final ResourceKey<Feature> OVERWORLD_DACITE_REDSTONE_ORE_LOWER_KEY = registerKey("dacite_redstone_ore_lower");
    public static final ResourceKey<Feature> OVERWORLD_DACITE_LAPIS_ORE_KEY = registerKey("dacite_lapis_ore");

    public static final ResourceKey<Feature> OVERWORLD_BLACK_GRANITE_BLOCK_KEY = registerKey("black_granite_block");
    public static final ResourceKey<Feature> OVERWORLD_BLACK_GRANITE_IRON_ORE_KEY = registerKey("black_granite_iron_ore");
    public static final ResourceKey<Feature> OVERWORLD_BLACK_GRANITE_IRON_ORE_SMALL_KEY = registerKey("black_granite_iron_ore_small");
    public static final ResourceKey<Feature> OVERWORLD_BLACK_GRANITE_GOLD_ORE_KEY = registerKey("black_granite_gold_ore");
    public static final ResourceKey<Feature> OVERWORLD_BLACK_GRANITE_GOLD_ORE_LOWER_KEY = registerKey("black_granite_gold_ore_lower");
    public static final ResourceKey<Feature> OVERWORLD_BLACK_GRANITE_REDSTONE_ORE_LOWER_KEY = registerKey("black_granite_redstone_ore_lower");
    public static final ResourceKey<Feature> OVERWORLD_BLACK_GRANITE_REDSTONE_ORE_KEY = registerKey("black_granite_redstone_ore");
    public static final ResourceKey<Feature> OVERWORLD_BLACK_GRANITE_LAPIS_ORE_KEY = registerKey("black_granite_lapis_ore");
    public static final ResourceKey<Feature> OVERWORLD_BLACK_GRANITE_LAPIS_ORE_BURIED_KEY = registerKey("black_granite_lapis_ore_buried");
    public static final ResourceKey<Feature> OVERWORLD_BLACK_GRANITE_DIAMOND_ORE_SMALL_KEY = registerKey("black_granite_diamond_ore_small");
    public static final ResourceKey<Feature> OVERWORLD_BLACK_GRANITE_DIAMOND_ORE_LARGE_KEY = registerKey("black_granite_diamond_ore_large");
    public static final ResourceKey<Feature> OVERWORLD_BLACK_GRANITE_DIAMOND_ORE_BURIED_KEY = registerKey("black_granite_diamond_ore_buried");
    public static final ResourceKey<Feature> OVERWORLD_BLACK_GRANITE_DIAMOND_ORE_MEDIUM_KEY = registerKey("black_granite_diamond_ore_medium");
    public static final ResourceKey<Feature> OVERWORLD_BLACK_GRANITE_EMERALD_ORE_KEY = registerKey("black_granite_emerald_ore");

    public static final ResourceKey<Feature> OVERWORLD_GABBRO_BLOCK_KEY = registerKey("gabbro_block");
    public static final ResourceKey<Feature> OVERWORLD_GABBRO_IRON_ORE_KEY = registerKey("gabbro_iron_ore");
    public static final ResourceKey<Feature> OVERWORLD_GABBRO_IRON_ORE_SMALL_KEY = registerKey("gabbro_iron_ore_small");
    public static final ResourceKey<Feature> OVERWORLD_GABBRO_GOLD_ORE_KEY = registerKey("gabbro_gold_ore");
    public static final ResourceKey<Feature> OVERWORLD_GABBRO_GOLD_ORE_LOWER_KEY = registerKey("gabbro_gold_ore_lower");
    public static final ResourceKey<Feature> OVERWORLD_GABBRO_REDSTONE_ORE_LOWER_KEY = registerKey("gabbro_redstone_ore_lower");
    public static final ResourceKey<Feature> OVERWORLD_GABBRO_REDSTONE_ORE_KEY = registerKey("gabbro_redstone_ore");
    public static final ResourceKey<Feature> OVERWORLD_GABBRO_LAPIS_ORE_KEY = registerKey("gabbro_lapis_ore");
    public static final ResourceKey<Feature> OVERWORLD_GABBRO_LAPIS_ORE_BURIED_KEY = registerKey("gabbro_lapis_ore_buried");
    public static final ResourceKey<Feature> OVERWORLD_GABBRO_DIAMOND_ORE_SMALL_KEY = registerKey("gabbro_diamond_ore_small");
    public static final ResourceKey<Feature> OVERWORLD_GABBRO_DIAMOND_ORE_LARGE_KEY = registerKey("gabbro_diamond_ore_large");
    public static final ResourceKey<Feature> OVERWORLD_GABBRO_DIAMOND_ORE_BURIED_KEY = registerKey("gabbro_diamond_ore_buried");
    public static final ResourceKey<Feature> OVERWORLD_GABBRO_DIAMOND_ORE_MEDIUM_KEY = registerKey("gabbro_diamond_ore_medium");
    public static final ResourceKey<Feature> OVERWORLD_GABBRO_EMERALD_ORE_KEY = registerKey("gabbro_emerald_ore");

    public static final ResourceKey<Feature> OVERWORLD_GNEISS_BLOCK_KEY = registerKey("gneiss_block");
    public static final ResourceKey<Feature> OVERWORLD_GNEISS_IRON_ORE_KEY = registerKey("gneiss_iron_ore");
    public static final ResourceKey<Feature> OVERWORLD_GNEISS_IRON_ORE_SMALL_KEY = registerKey("gneiss_iron_ore_small");
    public static final ResourceKey<Feature> OVERWORLD_GNEISS_GOLD_ORE_KEY = registerKey("gneiss_gold_ore");
    public static final ResourceKey<Feature> OVERWORLD_GNEISS_GOLD_ORE_LOWER_KEY = registerKey("gneiss_gold_ore_lower");
    public static final ResourceKey<Feature> OVERWORLD_GNEISS_REDSTONE_ORE_LOWER_KEY = registerKey("gneiss_redstone_ore_lower");
    public static final ResourceKey<Feature> OVERWORLD_GNEISS_REDSTONE_ORE_KEY = registerKey("gneiss_redstone_ore");
    public static final ResourceKey<Feature> OVERWORLD_GNEISS_LAPIS_ORE_KEY = registerKey("gneiss_lapis_ore");
    public static final ResourceKey<Feature> OVERWORLD_GNEISS_LAPIS_ORE_BURIED_KEY = registerKey("gneiss_lapis_ore_buried");
    public static final ResourceKey<Feature> OVERWORLD_GNEISS_DIAMOND_ORE_SMALL_KEY = registerKey("gneiss_diamond_ore_small");
    public static final ResourceKey<Feature> OVERWORLD_GNEISS_DIAMOND_ORE_LARGE_KEY = registerKey("gneiss_diamond_ore_large");
    public static final ResourceKey<Feature> OVERWORLD_GNEISS_DIAMOND_ORE_BURIED_KEY = registerKey("gneiss_diamond_ore_buried");
    public static final ResourceKey<Feature> OVERWORLD_GNEISS_DIAMOND_ORE_MEDIUM_KEY = registerKey("gneiss_diamond_ore_medium");
    public static final ResourceKey<Feature> OVERWORLD_GNEISS_EMERALD_ORE_KEY = registerKey("gneiss_emerald_ore");

    public static void bootstrap(BootstrapContext<Feature> context){

        RuleTest stoneReplaceables = new TagMatchTest(BlockTags.STONE_ORE_REPLACEABLES);
        RuleTest deepslateReplaceables = new TagMatchTest(BlockTags.DEEPSLATE_ORE_REPLACEABLES);

        FileConfig config = FileConfig.of("config/undergroundbiomesconstructsreworked-server.toml");
        config.load();

        List<BlockReplacement> soapstoneCopperTargets = List.of(
                BlockReplacement.replace(new BlockMatchTest(SoapstoneBlocks.SOAPSTONE_BLOCK.get()),
                        SoapstoneBlocks.SOAPSTONE_COPPER_ORE.get().defaultBlockState()));

        List<BlockReplacement> soapstoneCoalTargets = List.of(
                BlockReplacement.replace(new BlockMatchTest(SoapstoneBlocks.SOAPSTONE_BLOCK.get()),
                        SoapstoneBlocks.SOAPSTONE_COAL_ORE.get().defaultBlockState()));

        List<BlockReplacement> soapstoneIronTargets = List.of(
                BlockReplacement.replace(new BlockMatchTest(SoapstoneBlocks.SOAPSTONE_BLOCK.get()),
                        SoapstoneBlocks.SOAPSTONE_IRON_ORE.get().defaultBlockState()));

        List<BlockReplacement> soapstoneGoldTargets = List.of(
                BlockReplacement.replace(new BlockMatchTest(SoapstoneBlocks.SOAPSTONE_BLOCK.get()),
                        SoapstoneBlocks.SOAPSTONE_GOLD_ORE.get().defaultBlockState()));

        List<BlockReplacement> soapstoneRedstoneTargets = List.of(
                BlockReplacement.replace(new BlockMatchTest(SoapstoneBlocks.SOAPSTONE_BLOCK.get()),
                        SoapstoneBlocks.SOAPSTONE_REDSTONE_ORE.get().defaultBlockState()));

        List<BlockReplacement> soapstoneLapisTargets = List.of(
                BlockReplacement.replace(new BlockMatchTest(SoapstoneBlocks.SOAPSTONE_BLOCK.get()),
                        SoapstoneBlocks.SOAPSTONE_LAPIS_ORE.get().defaultBlockState()));

        register(context, OVERWORLD_SOAPSTONE_BLOCK_KEY, regionalStoneConfig(stoneReplaceables, SoapstoneBlocks.SOAPSTONE_BLOCK.get().defaultBlockState(),
                        VerticalAnchor.absolute(-32), VerticalAnchor.absolute(64),
                        config.getIntOrElse("shouldGenerateSoapstone", 2), "soapstone"));
        register(context, OVERWORLD_SOAPSTONE_COAL_ORE_KEY, new OreFeature(soapstoneCoalTargets, 17));
        register(context, OVERWORLD_SOAPSTONE_COPPER_ORE_SMALL_KEY, new OreFeature(soapstoneCopperTargets, 10));
        register(context, OVERWORLD_SOAPSTONE_COPPER_ORE_LARGE_KEY, new OreFeature(soapstoneCopperTargets, 20));
        register(context, OVERWORLD_SOAPSTONE_IRON_ORE_KEY, new OreFeature(soapstoneIronTargets, 9));
        register(context, OVERWORLD_SOAPSTONE_IRON_ORE_SMALL_KEY, new OreFeature(soapstoneIronTargets, 4));
        register(context, OVERWORLD_SOAPSTONE_GOLD_ORE_KEY, new OreFeature(soapstoneGoldTargets, 9));
        register(context, OVERWORLD_SOAPSTONE_GOLD_ORE_EXTRA_KEY, new OreFeature(soapstoneGoldTargets, 4, 0.5f));
        register(context, OVERWORLD_SOAPSTONE_REDSTONE_ORE_KEY, new OreFeature(soapstoneRedstoneTargets, 8));
        register(context, OVERWORLD_SOAPSTONE_REDSTONE_ORE_LOWER_KEY, new OreFeature(soapstoneRedstoneTargets, 8));
        register(context, OVERWORLD_SOAPSTONE_LAPIS_ORE_KEY, new OreFeature(soapstoneLapisTargets, 7));

        List<BlockReplacement> rhyoliteCopperTargets = List.of(
                BlockReplacement.replace(new BlockMatchTest(RhyoliteBlocks.RHYOLITE_BLOCK.get()),
                        RhyoliteBlocks.RHYOLITE_COPPER_ORE.get().defaultBlockState()));

        List<BlockReplacement> rhyoliteCoalTargets = List.of(
                BlockReplacement.replace(new BlockMatchTest(RhyoliteBlocks.RHYOLITE_BLOCK.get()),
                        RhyoliteBlocks.RHYOLITE_COAL_ORE.get().defaultBlockState()));

        List<BlockReplacement> rhyoliteIronTargets = List.of(
                BlockReplacement.replace(new BlockMatchTest(RhyoliteBlocks.RHYOLITE_BLOCK.get()),
                        RhyoliteBlocks.RHYOLITE_IRON_ORE.get().defaultBlockState()));

        List<BlockReplacement> rhyoliteGoldTargets = List.of(
                BlockReplacement.replace(new BlockMatchTest(RhyoliteBlocks.RHYOLITE_BLOCK.get()),
                        RhyoliteBlocks.RHYOLITE_GOLD_ORE.get().defaultBlockState()));

        List<BlockReplacement> rhyoliteRedstoneTargets = List.of(
                BlockReplacement.replace(new BlockMatchTest(RhyoliteBlocks.RHYOLITE_BLOCK.get()),
                        RhyoliteBlocks.RHYOLITE_REDSTONE_ORE.get().defaultBlockState()));

        List<BlockReplacement> rhyoliteLapisTargets = List.of(
                BlockReplacement.replace(new BlockMatchTest(RhyoliteBlocks.RHYOLITE_BLOCK.get()),
                        RhyoliteBlocks.RHYOLITE_LAPIS_ORE.get().defaultBlockState()));

        register(context, OVERWORLD_RHYOLITE_BLOCK_KEY, regionalStoneConfig(stoneReplaceables, RhyoliteBlocks.RHYOLITE_BLOCK.get().defaultBlockState(),
                        VerticalAnchor.absolute(0), VerticalAnchor.absolute(192),
                        config.getIntOrElse("shouldGenerateRyholite", 3), "rhyolite"));
        register(context, OVERWORLD_RHYOLITE_COAL_ORE_KEY, new OreFeature(rhyoliteCoalTargets, 17));
        register(context, OVERWORLD_RHYOLITE_COPPER_ORE_SMALL_KEY, new OreFeature(rhyoliteCopperTargets, 10));
        register(context, OVERWORLD_RHYOLITE_COPPER_ORE_LARGE_KEY, new OreFeature(rhyoliteCopperTargets, 20));
        register(context, OVERWORLD_RHYOLITE_IRON_ORE_KEY, new OreFeature(rhyoliteIronTargets, 9));
        register(context, OVERWORLD_RHYOLITE_IRON_ORE_SMALL_KEY, new OreFeature(rhyoliteIronTargets, 4));
        register(context, OVERWORLD_RHYOLITE_GOLD_ORE_KEY, new OreFeature(rhyoliteGoldTargets, 9));
        register(context, OVERWORLD_RHYOLITE_GOLD_ORE_EXTRA_KEY, new OreFeature(rhyoliteGoldTargets, 4, 0.5f));
        register(context, OVERWORLD_RHYOLITE_REDSTONE_ORE_KEY, new OreFeature(rhyoliteRedstoneTargets, 8));
        register(context, OVERWORLD_RHYOLITE_REDSTONE_ORE_LOWER_KEY, new OreFeature(rhyoliteRedstoneTargets, 8));
        register(context, OVERWORLD_RHYOLITE_LAPIS_ORE_KEY, new OreFeature(rhyoliteLapisTargets, 7));

        List<BlockReplacement> redgraniteIronTargets = List.of(
                BlockReplacement.replace(new BlockMatchTest(QuartziteBlocks.QUARTZITE_BLOCK.get()),
                        QuartziteBlocks.QUARTZITE_IRON_ORE.get().defaultBlockState()));

        List<BlockReplacement> redgraniteGoldTargets = List.of(
                BlockReplacement.replace(new BlockMatchTest(RedGraniteBlocks.RED_GRANITE_BLOCK.get()),
                        RedGraniteBlocks.RED_GRANITE_GOLD_ORE.get().defaultBlockState()));

        List<BlockReplacement> redgraniteRedstoneTargets = List.of(
                BlockReplacement.replace(new BlockMatchTest(RedGraniteBlocks.RED_GRANITE_BLOCK.get()),
                        RedGraniteBlocks.RED_GRANITE_REDSTONE_ORE.get().defaultBlockState()));

        List<BlockReplacement> redgraniteLapisTargets = List.of(
                BlockReplacement.replace(new BlockMatchTest(SoapstoneBlocks.SOAPSTONE_BLOCK.get()),
                        SoapstoneBlocks.SOAPSTONE_LAPIS_ORE.get().defaultBlockState()));

        List<BlockReplacement> redgraniteDiamondTargets = List.of(
                BlockReplacement.replace(new BlockMatchTest(RedGraniteBlocks.RED_GRANITE_BLOCK.get()),
                        RedGraniteBlocks.RED_GRANITE_DIAMOND_ORE.get().defaultBlockState()));

        List<BlockReplacement> redgraniteEmeraldTargets = List.of(
                BlockReplacement.replace(new BlockMatchTest(RedGraniteBlocks.RED_GRANITE_BLOCK.get()),
                        RedGraniteBlocks.RED_GRANITE_EMERALD_ORE.get().defaultBlockState()));

        register(context, OVERWORLD_RED_GRANITE_BLOCK_KEY, regionalStoneConfig(deepslateReplaceables, RedGraniteBlocks.RED_GRANITE_BLOCK.get().defaultBlockState(),
                        VerticalAnchor.absolute(-64), VerticalAnchor.absolute(-16),
                        config.getIntOrElse("shouldGenerateRedGranite", 3), "red_granite"));
        register(context, OVERWORLD_RED_GRANITE_IRON_ORE_KEY, new OreFeature(redgraniteIronTargets, 9));
        register(context, OVERWORLD_RED_GRANITE_IRON_ORE_SMALL_KEY, new OreFeature(redgraniteIronTargets, 4));
        register(context, OVERWORLD_RED_GRANITE_GOLD_ORE_KEY, new OreFeature(redgraniteGoldTargets, 9));
        register(context, OVERWORLD_RED_GRANITE_GOLD_ORE_LOWER_KEY, new OreFeature(redgraniteGoldTargets, 4, 0.5f));
        register(context, OVERWORLD_RED_GRANITE_REDSTONE_ORE_LOWER_KEY, new OreFeature(redgraniteRedstoneTargets, 8));
        register(context, OVERWORLD_RED_GRANITE_REDSTONE_ORE_KEY, new OreFeature(redgraniteRedstoneTargets, 8));
        register(context, OVERWORLD_RED_GRANITE_LAPIS_ORE_KEY, new OreFeature(redgraniteLapisTargets, 7));
        register(context, OVERWORLD_RED_GRANITE_LAPIS_ORE_BURIED_KEY, new OreFeature(redgraniteLapisTargets, 7, 1.0F));
        register(context, OVERWORLD_RED_GRANITE_DIAMOND_ORE_SMALL_KEY, new OreFeature(redgraniteDiamondTargets, 4, 0.5F));
        register(context, OVERWORLD_RED_GRANITE_DIAMOND_ORE_LARGE_KEY, new OreFeature(redgraniteDiamondTargets, 12, 0.7F));
        register(context, OVERWORLD_RED_GRANITE_DIAMOND_ORE_BURIED_KEY, new OreFeature(redgraniteDiamondTargets, 8, 1.0F));
        register(context, OVERWORLD_RED_GRANITE_DIAMOND_ORE_MEDIUM_KEY, new OreFeature(redgraniteDiamondTargets, 8, 0.5F));
        register(context, OVERWORLD_RED_GRANITE_EMERALD_ORE_KEY, new OreFeature(redgraniteEmeraldTargets, 3));

        register(context, OVERWORLD_QUARTZITE_BLOCK_KEY, regionalStoneConfig(deepslateReplaceables, QuartziteBlocks.QUARTZITE_BLOCK.get().defaultBlockState(),
                        VerticalAnchor.absolute(-64), VerticalAnchor.absolute(-32),
                        config.getIntOrElse("shouldGenerateQuartzite", 2), "quartzite"));

        List<BlockReplacement> quartziteIronTargets = List.of(
                BlockReplacement.replace(new BlockMatchTest(QuartziteBlocks.QUARTZITE_BLOCK.get()),
                        QuartziteBlocks.QUARTZITE_IRON_ORE.get().defaultBlockState()));

        List<BlockReplacement> quartziteGoldTargets = List.of(
                BlockReplacement.replace(new BlockMatchTest(QuartziteBlocks.QUARTZITE_BLOCK.get()),
                        QuartziteBlocks.QUARTZITE_GOLD_ORE.get().defaultBlockState()));

        List<BlockReplacement> quartziteRedstoneTargets = List.of(
                BlockReplacement.replace(new BlockMatchTest(QuartziteBlocks.QUARTZITE_BLOCK.get()),
                        QuartziteBlocks.QUARTZITE_REDSTONE_ORE.get().defaultBlockState()));

        List<BlockReplacement> quartziteLapisTargets = List.of(
                BlockReplacement.replace(new BlockMatchTest(SoapstoneBlocks.SOAPSTONE_BLOCK.get()),
                        SoapstoneBlocks.SOAPSTONE_LAPIS_ORE.get().defaultBlockState()));

        List<BlockReplacement> quartziteDiamondTargets = List.of(
                BlockReplacement.replace(new BlockMatchTest(QuartziteBlocks.QUARTZITE_BLOCK.get()),
                        QuartziteBlocks.QUARTZITE_DIAMOND_ORE.get().defaultBlockState()));

        List<BlockReplacement> quartziteEmeraldTargets = List.of(
                BlockReplacement.replace(new BlockMatchTest(QuartziteBlocks.QUARTZITE_BLOCK.get()),
                        QuartziteBlocks.QUARTZITE_EMERALD_ORE.get().defaultBlockState()));

        register(context, OVERWORLD_QUARTZITE_IRON_ORE_KEY, new OreFeature(quartziteIronTargets, 9));
        register(context, OVERWORLD_QUARTZITE_IRON_ORE_SMALL_KEY, new OreFeature(quartziteIronTargets, 4));
        register(context, OVERWORLD_QUARTZITE_GOLD_ORE_KEY, new OreFeature(quartziteGoldTargets, 9));
        register(context, OVERWORLD_QUARTZITE_GOLD_ORE_LOWER_KEY, new OreFeature(quartziteGoldTargets, 4, 0.5f));
        register(context, OVERWORLD_QUARTZITE_REDSTONE_ORE_LOWER_KEY, new OreFeature(quartziteRedstoneTargets, 8));
        register(context, OVERWORLD_QUARTZITE_REDSTONE_ORE_KEY, new OreFeature(quartziteRedstoneTargets, 8));

        register(context, OVERWORLD_QUARTZITE_LAPIS_ORE_KEY, new OreFeature(quartziteLapisTargets, 7));
        register(context, OVERWORLD_QUARTZITE_LAPIS_ORE_BURIED_KEY, new OreFeature(quartziteLapisTargets, 7, 1.0F));
        register(context, OVERWORLD_QUARTZITE_DIAMOND_ORE_SMALL_KEY, new OreFeature(quartziteDiamondTargets, 4, 0.5F));
        register(context, OVERWORLD_QUARTZITE_DIAMOND_ORE_LARGE_KEY, new OreFeature(quartziteDiamondTargets, 12, 0.7F));
        register(context, OVERWORLD_QUARTZITE_DIAMOND_ORE_BURIED_KEY, new OreFeature(quartziteDiamondTargets, 8, 1.0F));
        register(context, OVERWORLD_QUARTZITE_DIAMOND_ORE_MEDIUM_KEY, new OreFeature(quartziteDiamondTargets, 8, 0.5F));
        register(context, OVERWORLD_QUARTZITE_EMERALD_ORE_KEY, new OreFeature(quartziteEmeraldTargets, 3));

        register(context, OVERWORLD_MIGMATITE_BLOCK_KEY, regionalStoneConfig(deepslateReplaceables, MigmatiteBlocks.MIGMATITE_BLOCK.get().defaultBlockState(),
                        VerticalAnchor.absolute(-64), VerticalAnchor.absolute(-24),
                        config.getIntOrElse("shouldGenerateMigmatite", 2), "migmatite"));

        List<BlockReplacement> migmatiteIronTargets = List.of(
                BlockReplacement.replace(new BlockMatchTest(MigmatiteBlocks.MIGMATITE_BLOCK.get()),
                        MigmatiteBlocks.MIGMATITE_IRON_ORE.get().defaultBlockState()));

        List<BlockReplacement> migmatiteGoldTargets = List.of(
                BlockReplacement.replace(new BlockMatchTest(MigmatiteBlocks.MIGMATITE_BLOCK.get()),
                        MigmatiteBlocks.MIGMATITE_GOLD_ORE.get().defaultBlockState()));

        List<BlockReplacement> migmatiteRedstoneTargets = List.of(
                BlockReplacement.replace(new BlockMatchTest(MigmatiteBlocks.MIGMATITE_BLOCK.get()),
                        MigmatiteBlocks.MIGMATITE_REDSTONE_ORE.get().defaultBlockState()));

        List<BlockReplacement> migmatiteLapisTargets = List.of(
                BlockReplacement.replace(new BlockMatchTest(SoapstoneBlocks.SOAPSTONE_BLOCK.get()),
                        SoapstoneBlocks.SOAPSTONE_LAPIS_ORE.get().defaultBlockState()));

        List<BlockReplacement> migmatiteDiamondTargets = List.of(
                BlockReplacement.replace(new BlockMatchTest(MigmatiteBlocks.MIGMATITE_BLOCK.get()),
                        MigmatiteBlocks.MIGMATITE_DIAMOND_ORE.get().defaultBlockState()));

        List<BlockReplacement> migmatiteEmeraldTargets = List.of(
                BlockReplacement.replace(new BlockMatchTest(MigmatiteBlocks.MIGMATITE_BLOCK.get()),
                        MigmatiteBlocks.MIGMATITE_EMERALD_ORE.get().defaultBlockState()));

        register(context, OVERWORLD_MIGMATITE_IRON_ORE_KEY, new OreFeature(migmatiteIronTargets, 9));
        register(context, OVERWORLD_MIGMATITE_IRON_ORE_SMALL_KEY, new OreFeature(migmatiteIronTargets, 4));
        register(context, OVERWORLD_MIGMATITE_GOLD_ORE_KEY, new OreFeature(migmatiteGoldTargets, 9));
        register(context, OVERWORLD_MIGMATITE_GOLD_ORE_LOWER_KEY, new OreFeature(migmatiteGoldTargets, 4, 0.5f));
        register(context, OVERWORLD_MIGMATITE_REDSTONE_ORE_LOWER_KEY, new OreFeature(migmatiteRedstoneTargets, 8));
        register(context, OVERWORLD_MIGMATITE_REDSTONE_ORE_KEY, new OreFeature(migmatiteRedstoneTargets, 8));
        register(context, OVERWORLD_MIGMATITE_LAPIS_ORE_KEY, new OreFeature(migmatiteLapisTargets, 7));
        register(context, OVERWORLD_MIGMATITE_LAPIS_ORE_BURIED_KEY, new OreFeature(migmatiteLapisTargets, 7, 1.0F));
        register(context, OVERWORLD_MIGMATITE_DIAMOND_ORE_SMALL_KEY, new OreFeature(migmatiteDiamondTargets, 4, 0.5F));
        register(context, OVERWORLD_MIGMATITE_DIAMOND_ORE_LARGE_KEY, new OreFeature(migmatiteDiamondTargets, 12, 0.7F));
        register(context, OVERWORLD_MIGMATITE_DIAMOND_ORE_BURIED_KEY, new OreFeature(migmatiteDiamondTargets, 8, 1.0F));
        register(context, OVERWORLD_MIGMATITE_DIAMOND_ORE_MEDIUM_KEY, new OreFeature(migmatiteDiamondTargets, 8, 0.5F));
        register(context, OVERWORLD_MIGMATITE_EMERALD_ORE_KEY, new OreFeature(migmatiteEmeraldTargets, 3));

        register(context, OVERWORLD_MARBLE_BLOCK_KEY, regionalStoneConfig(deepslateReplaceables, MarbleBlocks.MARBLE_BLOCK.get().defaultBlockState(),
                        VerticalAnchor.absolute(-48), VerticalAnchor.absolute(-8),
                        config.getIntOrElse("shouldGenerateMarble", 3), "marble"));

        List<BlockReplacement> marbleIronTargets = List.of(
                BlockReplacement.replace(new BlockMatchTest(MarbleBlocks.MARBLE_BLOCK.get()),
                        MarbleBlocks.MARBLE_IRON_ORE.get().defaultBlockState()));

        List<BlockReplacement> marbleGoldTargets = List.of(
                BlockReplacement.replace(new BlockMatchTest(MarbleBlocks.MARBLE_BLOCK.get()),
                        MarbleBlocks.MARBLE_GOLD_ORE.get().defaultBlockState()));

        List<BlockReplacement> marbleRedstoneTargets = List.of(
                BlockReplacement.replace(new BlockMatchTest(MarbleBlocks.MARBLE_BLOCK.get()),
                        MarbleBlocks.MARBLE_REDSTONE_ORE.get().defaultBlockState()));

        List<BlockReplacement> marbleLapisTargets = List.of(
                BlockReplacement.replace(new BlockMatchTest(SoapstoneBlocks.SOAPSTONE_BLOCK.get()),
                        SoapstoneBlocks.SOAPSTONE_LAPIS_ORE.get().defaultBlockState()));

        List<BlockReplacement> marbleDiamondTargets = List.of(
                BlockReplacement.replace(new BlockMatchTest(MarbleBlocks.MARBLE_BLOCK.get()),
                        MarbleBlocks.MARBLE_DIAMOND_ORE.get().defaultBlockState()));

        List<BlockReplacement> marbleEmeraldTargets = List.of(
                BlockReplacement.replace(new BlockMatchTest(MarbleBlocks.MARBLE_BLOCK.get()),
                        MarbleBlocks.MARBLE_EMERALD_ORE.get().defaultBlockState()));

        register(context, OVERWORLD_MARBLE_IRON_ORE_KEY, new OreFeature(marbleIronTargets, 9));
        register(context, OVERWORLD_MARBLE_IRON_ORE_SMALL_KEY, new OreFeature(marbleIronTargets, 4));
        register(context, OVERWORLD_MARBLE_GOLD_ORE_KEY, new OreFeature(marbleGoldTargets, 9));
        register(context, OVERWORLD_MARBLE_GOLD_ORE_LOWER_KEY, new OreFeature(marbleGoldTargets, 4, 0.5f));
        register(context, OVERWORLD_MARBLE_REDSTONE_ORE_LOWER_KEY, new OreFeature(marbleRedstoneTargets, 8));
        register(context, OVERWORLD_MARBLE_REDSTONE_ORE_KEY, new OreFeature(marbleRedstoneTargets, 8));
        register(context, OVERWORLD_MARBLE_LAPIS_ORE_KEY, new OreFeature(marbleLapisTargets, 7));
        register(context, OVERWORLD_MARBLE_LAPIS_ORE_BURIED_KEY, new OreFeature(marbleLapisTargets, 7, 1.0F));
        register(context, OVERWORLD_MARBLE_DIAMOND_ORE_SMALL_KEY, new OreFeature(marbleDiamondTargets, 4, 0.5F));
        register(context, OVERWORLD_MARBLE_DIAMOND_ORE_LARGE_KEY, new OreFeature(marbleDiamondTargets, 12, 0.7F));
        register(context, OVERWORLD_MARBLE_DIAMOND_ORE_BURIED_KEY, new OreFeature(marbleDiamondTargets, 8, 1.0F));
        register(context, OVERWORLD_MARBLE_DIAMOND_ORE_MEDIUM_KEY, new OreFeature(marbleDiamondTargets, 8, 0.5F));
        register(context, OVERWORLD_MARBLE_EMERALD_ORE_KEY, new OreFeature(marbleEmeraldTargets, 3));

        List<BlockReplacement> limestoneCopperTargets = List.of(
                BlockReplacement.replace(new BlockMatchTest(LimestoneBlocks.LIMESTONE_BLOCK.get()),
                        LimestoneBlocks.LIMESTONE_COPPER_ORE.get().defaultBlockState()));

        List<BlockReplacement> limestoneCoalTargets = List.of(
                BlockReplacement.replace(new BlockMatchTest(LimestoneBlocks.LIMESTONE_BLOCK.get()),
                        LimestoneBlocks.LIMESTONE_COAL_ORE.get().defaultBlockState()));

        List<BlockReplacement> limestoneIronTargets = List.of(
                BlockReplacement.replace(new BlockMatchTest(LimestoneBlocks.LIMESTONE_BLOCK.get()),
                        LimestoneBlocks.LIMESTONE_IRON_ORE.get().defaultBlockState()));

        List<BlockReplacement> limestoneGoldTargets = List.of(
                BlockReplacement.replace(new BlockMatchTest(LimestoneBlocks.LIMESTONE_BLOCK.get()),
                        LimestoneBlocks.LIMESTONE_GOLD_ORE.get().defaultBlockState()));

        List<BlockReplacement> limestoneRedstoneTargets = List.of(
                BlockReplacement.replace(new BlockMatchTest(LimestoneBlocks.LIMESTONE_BLOCK.get()),
                        LimestoneBlocks.LIMESTONE_REDSTONE_ORE.get().defaultBlockState()));

        List<BlockReplacement> limestoneLapisTargets = List.of(
                BlockReplacement.replace(new BlockMatchTest(LimestoneBlocks.LIMESTONE_BLOCK.get()),
                        LimestoneBlocks.LIMESTONE_LAPIS_ORE.get().defaultBlockState()));

        register(context, OVERWORLD_LIMESTONE_BLOCK_KEY, regionalStoneConfig(stoneReplaceables, LimestoneBlocks.LIMESTONE_BLOCK.get().defaultBlockState(),
                        VerticalAnchor.absolute(-16), VerticalAnchor.absolute(128),
                        config.getIntOrElse("shouldGenerateLimestone", 3), "limestone"));
        register(context, OVERWORLD_LIMESTONE_COAL_ORE_KEY, new OreFeature(limestoneCoalTargets, 17));
        register(context, OVERWORLD_LIMESTONE_COPPER_ORE_SMALL_KEY, new OreFeature(limestoneCopperTargets, 10));
        register(context, OVERWORLD_LIMESTONE_COPPER_ORE_LARGE_KEY, new OreFeature(limestoneCopperTargets, 20));
        register(context, OVERWORLD_LIMESTONE_IRON_ORE_KEY, new OreFeature(limestoneIronTargets, 9));
        register(context, OVERWORLD_LIMESTONE_IRON_ORE_SMALL_KEY, new OreFeature(limestoneIronTargets, 4));
        register(context, OVERWORLD_LIMESTONE_GOLD_ORE_KEY, new OreFeature(limestoneGoldTargets, 9));
        register(context, OVERWORLD_LIMESTONE_GOLD_ORE_EXTRA_KEY, new OreFeature(limestoneGoldTargets, 4, 0.5f));
        register(context, OVERWORLD_LIMESTONE_REDSTONE_ORE_KEY, new OreFeature(limestoneRedstoneTargets, 8));
        register(context, OVERWORLD_LIMESTONE_REDSTONE_ORE_LOWER_KEY, new OreFeature(limestoneRedstoneTargets, 8));
        register(context, OVERWORLD_LIMESTONE_LAPIS_ORE_KEY, new OreFeature(limestoneLapisTargets, 7));

        List<BlockReplacement> siltstoneCopperTargets = List.of(
                BlockReplacement.replace(new BlockMatchTest(SiltstoneBlocks.SILTSTONE_BLOCK.get()),
                        SiltstoneBlocks.SILTSTONE_COPPER_ORE.get().defaultBlockState()));

        List<BlockReplacement> siltstoneCoalTargets = List.of(
                BlockReplacement.replace(new BlockMatchTest(SiltstoneBlocks.SILTSTONE_BLOCK.get()),
                        SiltstoneBlocks.SILTSTONE_COAL_ORE.get().defaultBlockState()));

        List<BlockReplacement> siltstoneIronTargets = List.of(
                BlockReplacement.replace(new BlockMatchTest(SiltstoneBlocks.SILTSTONE_BLOCK.get()),
                        SiltstoneBlocks.SILTSTONE_IRON_ORE.get().defaultBlockState()));

        List<BlockReplacement> siltstoneGoldTargets = List.of(
                BlockReplacement.replace(new BlockMatchTest(SiltstoneBlocks.SILTSTONE_BLOCK.get()),
                        SiltstoneBlocks.SILTSTONE_GOLD_ORE.get().defaultBlockState()));

        List<BlockReplacement> siltstoneRedstoneTargets = List.of(
                BlockReplacement.replace(new BlockMatchTest(SiltstoneBlocks.SILTSTONE_BLOCK.get()),
                        SiltstoneBlocks.SILTSTONE_REDSTONE_ORE.get().defaultBlockState()));

        List<BlockReplacement> siltstoneLapisTargets = List.of(
                BlockReplacement.replace(new BlockMatchTest(SiltstoneBlocks.SILTSTONE_BLOCK.get()),
                        SiltstoneBlocks.SILTSTONE_LAPIS_ORE.get().defaultBlockState()));

        register(context, OVERWORLD_SILTSTONE_BLOCK_KEY, regionalStoneConfig(stoneReplaceables, SiltstoneBlocks.SILTSTONE_BLOCK.get().defaultBlockState(),
                        VerticalAnchor.absolute(0), VerticalAnchor.absolute(96),
                        config.getIntOrElse("shouldGenerateSiltstone", 3), "siltstone"));
        register(context, OVERWORLD_SILTSTONE_COAL_ORE_KEY, new OreFeature(siltstoneCoalTargets, 17));
        register(context, OVERWORLD_SILTSTONE_COPPER_ORE_SMALL_KEY, new OreFeature(siltstoneCopperTargets, 10));
        register(context, OVERWORLD_SILTSTONE_COPPER_ORE_LARGE_KEY, new OreFeature(siltstoneCopperTargets, 20));
        register(context, OVERWORLD_SILTSTONE_IRON_ORE_KEY, new OreFeature(siltstoneIronTargets, 9));
        register(context, OVERWORLD_SILTSTONE_IRON_ORE_SMALL_KEY, new OreFeature(siltstoneIronTargets, 4));
        register(context, OVERWORLD_SILTSTONE_GOLD_ORE_KEY, new OreFeature(siltstoneGoldTargets, 9));
        register(context, OVERWORLD_SILTSTONE_GOLD_ORE_EXTRA_KEY, new OreFeature(siltstoneGoldTargets, 4, 0.5f));
        register(context, OVERWORLD_SILTSTONE_REDSTONE_ORE_KEY, new OreFeature(siltstoneRedstoneTargets, 8));
        register(context, OVERWORLD_SILTSTONE_REDSTONE_ORE_LOWER_KEY, new OreFeature(siltstoneRedstoneTargets, 8));
        register(context, OVERWORLD_SILTSTONE_LAPIS_ORE_KEY, new OreFeature(siltstoneLapisTargets, 7));

        List<BlockReplacement> blueschistCopperTargets = List.of(
                BlockReplacement.replace(new BlockMatchTest(BlueschistBlocks.BLUESCHIST_BLOCK.get()),
                        BlueschistBlocks.BLUESCHIST_COPPER_ORE.get().defaultBlockState()));

        List<BlockReplacement> blueschistCoalTargets = List.of(
                BlockReplacement.replace(new BlockMatchTest(BlueschistBlocks.BLUESCHIST_BLOCK.get()),
                        BlueschistBlocks.BLUESCHIST_COAL_ORE.get().defaultBlockState()));

        List<BlockReplacement> blueschistIronTargets = List.of(
                BlockReplacement.replace(new BlockMatchTest(BlueschistBlocks.BLUESCHIST_BLOCK.get()),
                        BlueschistBlocks.BLUESCHIST_IRON_ORE.get().defaultBlockState()));

        List<BlockReplacement> blueschistGoldTargets = List.of(
                BlockReplacement.replace(new BlockMatchTest(BlueschistBlocks.BLUESCHIST_BLOCK.get()),
                        BlueschistBlocks.BLUESCHIST_GOLD_ORE.get().defaultBlockState()));

        List<BlockReplacement> blueschistRedstoneTargets = List.of(
                BlockReplacement.replace(new BlockMatchTest(BlueschistBlocks.BLUESCHIST_BLOCK.get()),
                        BlueschistBlocks.BLUESCHIST_REDSTONE_ORE.get().defaultBlockState()));

        List<BlockReplacement> blueschistLapisTargets = List.of(
                BlockReplacement.replace(new BlockMatchTest(BlueschistBlocks.BLUESCHIST_BLOCK.get()),
                        BlueschistBlocks.BLUESCHIST_LAPIS_ORE.get().defaultBlockState()));

        register(context, OVERWORLD_BLUESCHIST_BLOCK_KEY, regionalStoneConfig(stoneReplaceables, BlueschistBlocks.BLUESCHIST_BLOCK.get().defaultBlockState(),
                        VerticalAnchor.absolute(-48), VerticalAnchor.absolute(32),
                        config.getIntOrElse("shouldGenerateBlueschist", 2), "blueschist"));
        register(context, OVERWORLD_BLUESCHIST_COAL_ORE_KEY, new OreFeature(blueschistCoalTargets, 17));
        register(context, OVERWORLD_BLUESCHIST_COPPER_ORE_SMALL_KEY, new OreFeature(blueschistCopperTargets, 10));
        register(context, OVERWORLD_BLUESCHIST_COPPER_ORE_LARGE_KEY, new OreFeature(blueschistCopperTargets, 20));
        register(context, OVERWORLD_BLUESCHIST_IRON_ORE_KEY, new OreFeature(blueschistIronTargets, 9));
        register(context, OVERWORLD_BLUESCHIST_IRON_ORE_SMALL_KEY, new OreFeature(blueschistIronTargets, 4));
        register(context, OVERWORLD_BLUESCHIST_GOLD_ORE_KEY, new OreFeature(blueschistGoldTargets, 9));
        register(context, OVERWORLD_BLUESCHIST_GOLD_ORE_EXTRA_KEY, new OreFeature(blueschistGoldTargets, 4, 0.5f));
        register(context, OVERWORLD_BLUESCHIST_REDSTONE_ORE_KEY, new OreFeature(blueschistRedstoneTargets, 8));
        register(context, OVERWORLD_BLUESCHIST_REDSTONE_ORE_LOWER_KEY, new OreFeature(blueschistRedstoneTargets, 8));
        register(context, OVERWORLD_BLUESCHIST_LAPIS_ORE_KEY, new OreFeature(blueschistLapisTargets, 7));

        List<BlockReplacement> greenschistCopperTargets = List.of(
                BlockReplacement.replace(new BlockMatchTest(GreenschistBlocks.GREENSCHIST_BLOCK.get()),
                        GreenschistBlocks.GREENSCHIST_COPPER_ORE.get().defaultBlockState()));

        List<BlockReplacement> greenschistCoalTargets = List.of(
                BlockReplacement.replace(new BlockMatchTest(GreenschistBlocks.GREENSCHIST_BLOCK.get()),
                        GreenschistBlocks.GREENSCHIST_COAL_ORE.get().defaultBlockState()));

        List<BlockReplacement> greenschistIronTargets = List.of(
                BlockReplacement.replace(new BlockMatchTest(GreenschistBlocks.GREENSCHIST_BLOCK.get()),
                        GreenschistBlocks.GREENSCHIST_IRON_ORE.get().defaultBlockState()));

        List<BlockReplacement> greenschistGoldTargets = List.of(
                BlockReplacement.replace(new BlockMatchTest(GreenschistBlocks.GREENSCHIST_BLOCK.get()),
                        GreenschistBlocks.GREENSCHIST_GOLD_ORE.get().defaultBlockState()));

        List<BlockReplacement> greenschistRedstoneTargets = List.of(
                BlockReplacement.replace(new BlockMatchTest(GreenschistBlocks.GREENSCHIST_BLOCK.get()),
                        GreenschistBlocks.GREENSCHIST_REDSTONE_ORE.get().defaultBlockState()));

        List<BlockReplacement> greenschistLapisTargets = List.of(
                BlockReplacement.replace(new BlockMatchTest(GreenschistBlocks.GREENSCHIST_BLOCK.get()),
                        GreenschistBlocks.GREENSCHIST_LAPIS_ORE.get().defaultBlockState()));

        register(context, OVERWORLD_GREENSCHIST_BLOCK_KEY, regionalStoneConfig(stoneReplaceables, GreenschistBlocks.GREENSCHIST_BLOCK.get().defaultBlockState(),
                        VerticalAnchor.absolute(-32), VerticalAnchor.absolute(48),
                        config.getIntOrElse("shouldGenerateGreenschist", 2), "greenschist"));
        register(context, OVERWORLD_GREENSCHIST_COAL_ORE_KEY, new OreFeature(greenschistCoalTargets, 17));
        register(context, OVERWORLD_GREENSCHIST_COPPER_ORE_SMALL_KEY, new OreFeature(greenschistCopperTargets, 10));
        register(context, OVERWORLD_GREENSCHIST_COPPER_ORE_LARGE_KEY, new OreFeature(greenschistCopperTargets, 20));
        register(context, OVERWORLD_GREENSCHIST_IRON_ORE_KEY, new OreFeature(greenschistIronTargets, 9));
        register(context, OVERWORLD_GREENSCHIST_IRON_ORE_SMALL_KEY, new OreFeature(greenschistIronTargets, 4));
        register(context, OVERWORLD_GREENSCHIST_GOLD_ORE_KEY, new OreFeature(greenschistGoldTargets, 9));
        register(context, OVERWORLD_GREENSCHIST_GOLD_ORE_EXTRA_KEY, new OreFeature(greenschistGoldTargets, 4, 0.5f));
        register(context, OVERWORLD_GREENSCHIST_REDSTONE_ORE_KEY, new OreFeature(greenschistRedstoneTargets, 8));
        register(context, OVERWORLD_GREENSCHIST_REDSTONE_ORE_LOWER_KEY, new OreFeature(greenschistRedstoneTargets, 8));
        register(context, OVERWORLD_GREENSCHIST_LAPIS_ORE_KEY, new OreFeature(greenschistLapisTargets, 7));

        List<BlockReplacement> chalkCopperTargets = List.of(
                BlockReplacement.replace(new BlockMatchTest(ChalkBlocks.CHALK_BLOCK.get()),
                        ChalkBlocks.CHALK_COPPER_ORE.get().defaultBlockState()));

        List<BlockReplacement> chalkCoalTargets = List.of(
                BlockReplacement.replace(new BlockMatchTest(ChalkBlocks.CHALK_BLOCK.get()),
                        ChalkBlocks.CHALK_COAL_ORE.get().defaultBlockState()));

        List<BlockReplacement> chalkIronTargets = List.of(
                BlockReplacement.replace(new BlockMatchTest(ChalkBlocks.CHALK_BLOCK.get()),
                        ChalkBlocks.CHALK_IRON_ORE.get().defaultBlockState()));

        List<BlockReplacement> chalkGoldTargets = List.of(
                BlockReplacement.replace(new BlockMatchTest(ChalkBlocks.CHALK_BLOCK.get()),
                        ChalkBlocks.CHALK_GOLD_ORE.get().defaultBlockState()));

        List<BlockReplacement> chalkRedstoneTargets = List.of(
                BlockReplacement.replace(new BlockMatchTest(ChalkBlocks.CHALK_BLOCK.get()),
                        ChalkBlocks.CHALK_REDSTONE_ORE.get().defaultBlockState()));

        List<BlockReplacement> chalkLapisTargets = List.of(
                BlockReplacement.replace(new BlockMatchTest(ChalkBlocks.CHALK_BLOCK.get()),
                        ChalkBlocks.CHALK_LAPIS_ORE.get().defaultBlockState()));

        register(context, OVERWORLD_CHALK_BLOCK_KEY, regionalStoneConfig(stoneReplaceables, ChalkBlocks.CHALK_BLOCK.get().defaultBlockState(),
                        VerticalAnchor.absolute(32), VerticalAnchor.absolute(192),
                        config.getIntOrElse("shouldGenerateChalk", 3), "chalk"));
        register(context, OVERWORLD_CHALK_COAL_ORE_KEY, new OreFeature(chalkCoalTargets, 17));
        register(context, OVERWORLD_CHALK_COPPER_ORE_SMALL_KEY, new OreFeature(chalkCopperTargets, 10));
        register(context, OVERWORLD_CHALK_COPPER_ORE_LARGE_KEY, new OreFeature(chalkCopperTargets, 20));
        register(context, OVERWORLD_CHALK_IRON_ORE_KEY, new OreFeature(chalkIronTargets, 9));
        register(context, OVERWORLD_CHALK_IRON_ORE_SMALL_KEY, new OreFeature(chalkIronTargets, 4));
        register(context, OVERWORLD_CHALK_GOLD_ORE_KEY, new OreFeature(chalkGoldTargets, 9));
        register(context, OVERWORLD_CHALK_GOLD_ORE_EXTRA_KEY, new OreFeature(chalkGoldTargets, 4, 0.5f));
        register(context, OVERWORLD_CHALK_REDSTONE_ORE_KEY, new OreFeature(chalkRedstoneTargets, 8));
        register(context, OVERWORLD_CHALK_REDSTONE_ORE_LOWER_KEY, new OreFeature(chalkRedstoneTargets, 8));
        register(context, OVERWORLD_CHALK_LAPIS_ORE_KEY, new OreFeature(chalkLapisTargets, 7));

        List<BlockReplacement> shaleCopperTargets = List.of(
                BlockReplacement.replace(new BlockMatchTest(ShaleBlocks.SHALE_BLOCK.get()),
                        ShaleBlocks.SHALE_COPPER_ORE.get().defaultBlockState()));

        List<BlockReplacement> shaleCoalTargets = List.of(
                BlockReplacement.replace(new BlockMatchTest(ShaleBlocks.SHALE_BLOCK.get()),
                        ShaleBlocks.SHALE_COAL_ORE.get().defaultBlockState()));

        List<BlockReplacement> shaleIronTargets = List.of(
                BlockReplacement.replace(new BlockMatchTest(ShaleBlocks.SHALE_BLOCK.get()),
                        ShaleBlocks.SHALE_IRON_ORE.get().defaultBlockState()));

        List<BlockReplacement> shaleGoldTargets = List.of(
                BlockReplacement.replace(new BlockMatchTest(ShaleBlocks.SHALE_BLOCK.get()),
                        ShaleBlocks.SHALE_GOLD_ORE.get().defaultBlockState()));

        List<BlockReplacement> shaleRedstoneTargets = List.of(
                BlockReplacement.replace(new BlockMatchTest(ShaleBlocks.SHALE_BLOCK.get()),
                        ShaleBlocks.SHALE_REDSTONE_ORE.get().defaultBlockState()));

        List<BlockReplacement> shaleLapisTargets = List.of(
                BlockReplacement.replace(new BlockMatchTest(ShaleBlocks.SHALE_BLOCK.get()),
                        ShaleBlocks.SHALE_LAPIS_ORE.get().defaultBlockState()));

        register(context, OVERWORLD_SHALE_BLOCK_KEY, regionalStoneConfig(stoneReplaceables, ShaleBlocks.SHALE_BLOCK.get().defaultBlockState(),
                        VerticalAnchor.absolute(-16), VerticalAnchor.absolute(64),
                        config.getIntOrElse("shouldGenerateShale", 3), "shale"));
        register(context, OVERWORLD_SHALE_COAL_ORE_KEY, new OreFeature(shaleCoalTargets, 17));
        register(context, OVERWORLD_SHALE_COPPER_ORE_SMALL_KEY, new OreFeature(shaleCopperTargets, 10));
        register(context, OVERWORLD_SHALE_COPPER_ORE_LARGE_KEY, new OreFeature(shaleCopperTargets, 20));
        register(context, OVERWORLD_SHALE_IRON_ORE_KEY, new OreFeature(shaleIronTargets, 9));
        register(context, OVERWORLD_SHALE_IRON_ORE_SMALL_KEY, new OreFeature(shaleIronTargets, 4));
        register(context, OVERWORLD_SHALE_GOLD_ORE_KEY, new OreFeature(shaleGoldTargets, 9));
        register(context, OVERWORLD_SHALE_GOLD_ORE_EXTRA_KEY, new OreFeature(shaleGoldTargets, 4, 0.5f));
        register(context, OVERWORLD_SHALE_REDSTONE_ORE_KEY, new OreFeature(shaleRedstoneTargets, 8));
        register(context, OVERWORLD_SHALE_REDSTONE_ORE_LOWER_KEY, new OreFeature(shaleRedstoneTargets, 8));
        register(context, OVERWORLD_SHALE_LAPIS_ORE_KEY, new OreFeature(shaleLapisTargets, 7));

        List<BlockReplacement> chertCopperTargets = List.of(
                BlockReplacement.replace(new BlockMatchTest(ChertBlocks.CHERT_BLOCK.get()),
                        ChertBlocks.CHERT_COPPER_ORE.get().defaultBlockState()));

        List<BlockReplacement> chertCoalTargets = List.of(
                BlockReplacement.replace(new BlockMatchTest(ChertBlocks.CHERT_BLOCK.get()),
                        ChertBlocks.CHERT_COAL_ORE.get().defaultBlockState()));

        List<BlockReplacement> chertIronTargets = List.of(
                BlockReplacement.replace(new BlockMatchTest(ChertBlocks.CHERT_BLOCK.get()),
                        ChertBlocks.CHERT_IRON_ORE.get().defaultBlockState()));

        List<BlockReplacement> chertGoldTargets = List.of(
                BlockReplacement.replace(new BlockMatchTest(ChertBlocks.CHERT_BLOCK.get()),
                        ChertBlocks.CHERT_GOLD_ORE.get().defaultBlockState()));

        List<BlockReplacement> chertRedstoneTargets = List.of(
                BlockReplacement.replace(new BlockMatchTest(ChertBlocks.CHERT_BLOCK.get()),
                        ChertBlocks.CHERT_REDSTONE_ORE.get().defaultBlockState()));

        List<BlockReplacement> chertLapisTargets = List.of(
                BlockReplacement.replace(new BlockMatchTest(ChertBlocks.CHERT_BLOCK.get()),
                        ChertBlocks.CHERT_LAPIS_ORE.get().defaultBlockState()));

        register(context, OVERWORLD_CHERT_BLOCK_KEY, regionalStoneConfig(stoneReplaceables, ChertBlocks.CHERT_BLOCK.get().defaultBlockState(),
                        VerticalAnchor.absolute(-32), VerticalAnchor.absolute(16),
                        config.getIntOrElse("shouldGenerateChert", 2), "chert"));
        register(context, OVERWORLD_CHERT_COAL_ORE_KEY, new OreFeature(chertCoalTargets, 17));
        register(context, OVERWORLD_CHERT_COPPER_ORE_SMALL_KEY, new OreFeature(chertCopperTargets, 10));
        register(context, OVERWORLD_CHERT_COPPER_ORE_LARGE_KEY, new OreFeature(chertCopperTargets, 20));
        register(context, OVERWORLD_CHERT_IRON_ORE_KEY, new OreFeature(chertIronTargets, 9));
        register(context, OVERWORLD_CHERT_IRON_ORE_SMALL_KEY, new OreFeature(chertIronTargets, 4));
        register(context, OVERWORLD_CHERT_GOLD_ORE_KEY, new OreFeature(chertGoldTargets, 9));
        register(context, OVERWORLD_CHERT_GOLD_ORE_EXTRA_KEY, new OreFeature(chertGoldTargets, 4, 0.5f));
        register(context, OVERWORLD_CHERT_REDSTONE_ORE_KEY, new OreFeature(chertRedstoneTargets, 8));
        register(context, OVERWORLD_CHERT_REDSTONE_ORE_LOWER_KEY, new OreFeature(chertRedstoneTargets, 8));
        register(context, OVERWORLD_CHERT_LAPIS_ORE_KEY, new OreFeature(chertLapisTargets, 7));

        List<BlockReplacement> ligniteCopperTargets = List.of(
                BlockReplacement.replace(new BlockMatchTest(LigniteBlocks.LIGNITE_BLOCK.get()),
                        LigniteBlocks.LIGNITE_COPPER_ORE.get().defaultBlockState()));

        List<BlockReplacement> ligniteCoalTargets = List.of(
                BlockReplacement.replace(new BlockMatchTest(LigniteBlocks.LIGNITE_BLOCK.get()),
                        LigniteBlocks.LIGNITE_COAL_ORE.get().defaultBlockState()));

        List<BlockReplacement> ligniteIronTargets = List.of(
                BlockReplacement.replace(new BlockMatchTest(LigniteBlocks.LIGNITE_BLOCK.get()),
                        LigniteBlocks.LIGNITE_IRON_ORE.get().defaultBlockState()));

        List<BlockReplacement> ligniteGoldTargets = List.of(
                BlockReplacement.replace(new BlockMatchTest(LigniteBlocks.LIGNITE_BLOCK.get()),
                        LigniteBlocks.LIGNITE_GOLD_ORE.get().defaultBlockState()));

        List<BlockReplacement> ligniteRedstoneTargets = List.of(
                BlockReplacement.replace(new BlockMatchTest(LigniteBlocks.LIGNITE_BLOCK.get()),
                        LigniteBlocks.LIGNITE_REDSTONE_ORE.get().defaultBlockState()));

        List<BlockReplacement> ligniteLapisTargets = List.of(
                BlockReplacement.replace(new BlockMatchTest(LigniteBlocks.LIGNITE_BLOCK.get()),
                        LigniteBlocks.LIGNITE_LAPIS_ORE.get().defaultBlockState()));

        register(context, OVERWORLD_LIGNITE_BLOCK_KEY, regionalStoneConfig(stoneReplaceables, LigniteBlocks.LIGNITE_BLOCK.get().defaultBlockState(),
                        VerticalAnchor.absolute(0), VerticalAnchor.absolute(128),
                        config.getIntOrElse("shouldGenerateLignite", 3), "lignite"));
        register(context, OVERWORLD_LIGNITE_COAL_ORE_KEY, new OreFeature(ligniteCoalTargets, 17));
        register(context, OVERWORLD_LIGNITE_COPPER_ORE_SMALL_KEY, new OreFeature(ligniteCopperTargets, 10));
        register(context, OVERWORLD_LIGNITE_COPPER_ORE_LARGE_KEY, new OreFeature(ligniteCopperTargets, 20));
        register(context, OVERWORLD_LIGNITE_IRON_ORE_KEY, new OreFeature(ligniteIronTargets, 9));
        register(context, OVERWORLD_LIGNITE_IRON_ORE_SMALL_KEY, new OreFeature(ligniteIronTargets, 4));
        register(context, OVERWORLD_LIGNITE_GOLD_ORE_KEY, new OreFeature(ligniteGoldTargets, 9));
        register(context, OVERWORLD_LIGNITE_GOLD_ORE_EXTRA_KEY, new OreFeature(ligniteGoldTargets, 4, 0.5f));
        register(context, OVERWORLD_LIGNITE_REDSTONE_ORE_KEY, new OreFeature(ligniteRedstoneTargets, 8));
        register(context, OVERWORLD_LIGNITE_REDSTONE_ORE_LOWER_KEY, new OreFeature(ligniteRedstoneTargets, 8));
        register(context, OVERWORLD_LIGNITE_LAPIS_ORE_KEY, new OreFeature(ligniteLapisTargets, 7));

        List<BlockReplacement> dolomiteCopperTargets = List.of(
                BlockReplacement.replace(new BlockMatchTest(DolomiteBlocks.DOLOMITE_BLOCK.get()),
                        DolomiteBlocks.DOLOMITE_COPPER_ORE.get().defaultBlockState()));

        List<BlockReplacement> dolomiteCoalTargets = List.of(
                BlockReplacement.replace(new BlockMatchTest(DolomiteBlocks.DOLOMITE_BLOCK.get()),
                        DolomiteBlocks.DOLOMITE_COAL_ORE.get().defaultBlockState()));

        List<BlockReplacement> dolomiteIronTargets = List.of(
                BlockReplacement.replace(new BlockMatchTest(DolomiteBlocks.DOLOMITE_BLOCK.get()),
                        DolomiteBlocks.DOLOMITE_IRON_ORE.get().defaultBlockState()));

        List<BlockReplacement> dolomiteGoldTargets = List.of(
                BlockReplacement.replace(new BlockMatchTest(DolomiteBlocks.DOLOMITE_BLOCK.get()),
                        DolomiteBlocks.DOLOMITE_GOLD_ORE.get().defaultBlockState()));

        List<BlockReplacement> dolomiteRedstoneTargets = List.of(
                BlockReplacement.replace(new BlockMatchTest(DolomiteBlocks.DOLOMITE_BLOCK.get()),
                        DolomiteBlocks.DOLOMITE_REDSTONE_ORE.get().defaultBlockState()));

        List<BlockReplacement> dolomiteLapisTargets = List.of(
                BlockReplacement.replace(new BlockMatchTest(DolomiteBlocks.DOLOMITE_BLOCK.get()),
                        DolomiteBlocks.DOLOMITE_LAPIS_ORE.get().defaultBlockState()));

        register(context, OVERWORLD_DOLOMITE_BLOCK_KEY, regionalStoneConfig(stoneReplaceables, DolomiteBlocks.DOLOMITE_BLOCK.get().defaultBlockState(),
                        VerticalAnchor.absolute(-32), VerticalAnchor.absolute(64),
                        config.getIntOrElse("shouldGenerateDolomite", 2), "dolomite"));
        register(context, OVERWORLD_DOLOMITE_COAL_ORE_KEY, new OreFeature(dolomiteCoalTargets, 17));
        register(context, OVERWORLD_DOLOMITE_COPPER_ORE_SMALL_KEY, new OreFeature(dolomiteCopperTargets, 10));
        register(context, OVERWORLD_DOLOMITE_COPPER_ORE_LARGE_KEY, new OreFeature(dolomiteCopperTargets, 20));
        register(context, OVERWORLD_DOLOMITE_IRON_ORE_KEY, new OreFeature(dolomiteIronTargets, 9));
        register(context, OVERWORLD_DOLOMITE_IRON_ORE_SMALL_KEY, new OreFeature(dolomiteIronTargets, 4));
        register(context, OVERWORLD_DOLOMITE_GOLD_ORE_KEY, new OreFeature(dolomiteGoldTargets, 9));
        register(context, OVERWORLD_DOLOMITE_GOLD_ORE_EXTRA_KEY, new OreFeature(dolomiteGoldTargets, 4, 0.5f));
        register(context, OVERWORLD_DOLOMITE_REDSTONE_ORE_KEY, new OreFeature(dolomiteRedstoneTargets, 8));
        register(context, OVERWORLD_DOLOMITE_REDSTONE_ORE_LOWER_KEY, new OreFeature(dolomiteRedstoneTargets, 8));
        register(context, OVERWORLD_DOLOMITE_LAPIS_ORE_KEY, new OreFeature(dolomiteLapisTargets, 7));

        List<BlockReplacement> eclogiteCopperTargets = List.of(
                BlockReplacement.replace(new BlockMatchTest(EclogiteBlocks.ECLOGITE_BLOCK.get()),
                        EclogiteBlocks.ECLOGITE_COPPER_ORE.get().defaultBlockState()));

        List<BlockReplacement> eclogiteCoalTargets = List.of(
                BlockReplacement.replace(new BlockMatchTest(EclogiteBlocks.ECLOGITE_BLOCK.get()),
                        EclogiteBlocks.ECLOGITE_COAL_ORE.get().defaultBlockState()));

        List<BlockReplacement> eclogiteIronTargets = List.of(
                BlockReplacement.replace(new BlockMatchTest(EclogiteBlocks.ECLOGITE_BLOCK.get()),
                        EclogiteBlocks.ECLOGITE_IRON_ORE.get().defaultBlockState()));

        List<BlockReplacement> eclogiteGoldTargets = List.of(
                BlockReplacement.replace(new BlockMatchTest(EclogiteBlocks.ECLOGITE_BLOCK.get()),
                        EclogiteBlocks.ECLOGITE_GOLD_ORE.get().defaultBlockState()));

        List<BlockReplacement> eclogiteRedstoneTargets = List.of(
                BlockReplacement.replace(new BlockMatchTest(EclogiteBlocks.ECLOGITE_BLOCK.get()),
                        EclogiteBlocks.ECLOGITE_REDSTONE_ORE.get().defaultBlockState()));

        List<BlockReplacement> eclogiteLapisTargets = List.of(
                BlockReplacement.replace(new BlockMatchTest(EclogiteBlocks.ECLOGITE_BLOCK.get()),
                        EclogiteBlocks.ECLOGITE_LAPIS_ORE.get().defaultBlockState()));

        register(context, OVERWORLD_ECLOGITE_BLOCK_KEY, regionalStoneConfig(stoneReplaceables, EclogiteBlocks.ECLOGITE_BLOCK.get().defaultBlockState(),
                        VerticalAnchor.absolute(-48), VerticalAnchor.absolute(0),
                        config.getIntOrElse("shouldGenerateEclogite", 2), "eclogite"));
        register(context, OVERWORLD_ECLOGITE_COAL_ORE_KEY, new OreFeature(eclogiteCoalTargets, 17));
        register(context, OVERWORLD_ECLOGITE_COPPER_ORE_SMALL_KEY, new OreFeature(eclogiteCopperTargets, 10));
        register(context, OVERWORLD_ECLOGITE_COPPER_ORE_LARGE_KEY, new OreFeature(eclogiteCopperTargets, 20));
        register(context, OVERWORLD_ECLOGITE_IRON_ORE_KEY, new OreFeature(eclogiteIronTargets, 9));
        register(context, OVERWORLD_ECLOGITE_IRON_ORE_SMALL_KEY, new OreFeature(eclogiteIronTargets, 4));
        register(context, OVERWORLD_ECLOGITE_GOLD_ORE_KEY, new OreFeature(eclogiteGoldTargets, 9));
        register(context, OVERWORLD_ECLOGITE_GOLD_ORE_EXTRA_KEY, new OreFeature(eclogiteGoldTargets, 4, 0.5f));
        register(context, OVERWORLD_ECLOGITE_REDSTONE_ORE_KEY, new OreFeature(eclogiteRedstoneTargets, 8));
        register(context, OVERWORLD_ECLOGITE_REDSTONE_ORE_LOWER_KEY, new OreFeature(eclogiteRedstoneTargets, 8));
        register(context, OVERWORLD_ECLOGITE_LAPIS_ORE_KEY, new OreFeature(eclogiteLapisTargets, 7));

        List<BlockReplacement> greywackeCopperTargets = List.of(
                BlockReplacement.replace(new BlockMatchTest(GreywackeBlocks.GREYWACKE_BLOCK.get()),
                        GreywackeBlocks.GREYWACKE_COPPER_ORE.get().defaultBlockState()));

        List<BlockReplacement> greywackeCoalTargets = List.of(
                BlockReplacement.replace(new BlockMatchTest(GreywackeBlocks.GREYWACKE_BLOCK.get()),
                        GreywackeBlocks.GREYWACKE_COAL_ORE.get().defaultBlockState()));

        List<BlockReplacement> greywackeIronTargets = List.of(
                BlockReplacement.replace(new BlockMatchTest(GreywackeBlocks.GREYWACKE_BLOCK.get()),
                        GreywackeBlocks.GREYWACKE_IRON_ORE.get().defaultBlockState()));

        List<BlockReplacement> greywackeGoldTargets = List.of(
                BlockReplacement.replace(new BlockMatchTest(GreywackeBlocks.GREYWACKE_BLOCK.get()),
                        GreywackeBlocks.GREYWACKE_GOLD_ORE.get().defaultBlockState()));

        List<BlockReplacement> greywackeRedstoneTargets = List.of(
                BlockReplacement.replace(new BlockMatchTest(GreywackeBlocks.GREYWACKE_BLOCK.get()),
                        GreywackeBlocks.GREYWACKE_REDSTONE_ORE.get().defaultBlockState()));

        List<BlockReplacement> greywackeLapisTargets = List.of(
                BlockReplacement.replace(new BlockMatchTest(GreywackeBlocks.GREYWACKE_BLOCK.get()),
                        GreywackeBlocks.GREYWACKE_LAPIS_ORE.get().defaultBlockState()));

        register(context, OVERWORLD_GREYWACKE_BLOCK_KEY, regionalStoneConfig(stoneReplaceables, GreywackeBlocks.GREYWACKE_BLOCK.get().defaultBlockState(),
                        VerticalAnchor.absolute(-16), VerticalAnchor.absolute(96),
                        config.getIntOrElse("shouldGenerateGreywacke", 2), "greywacke"));
        register(context, OVERWORLD_GREYWACKE_COAL_ORE_KEY, new OreFeature(greywackeCoalTargets, 17));
        register(context, OVERWORLD_GREYWACKE_COPPER_ORE_SMALL_KEY, new OreFeature(greywackeCopperTargets, 10));
        register(context, OVERWORLD_GREYWACKE_COPPER_ORE_LARGE_KEY, new OreFeature(greywackeCopperTargets, 20));
        register(context, OVERWORLD_GREYWACKE_IRON_ORE_KEY, new OreFeature(greywackeIronTargets, 9));
        register(context, OVERWORLD_GREYWACKE_IRON_ORE_SMALL_KEY, new OreFeature(greywackeIronTargets, 4));
        register(context, OVERWORLD_GREYWACKE_GOLD_ORE_KEY, new OreFeature(greywackeGoldTargets, 9));
        register(context, OVERWORLD_GREYWACKE_GOLD_ORE_EXTRA_KEY, new OreFeature(greywackeGoldTargets, 4, 0.5f));
        register(context, OVERWORLD_GREYWACKE_REDSTONE_ORE_KEY, new OreFeature(greywackeRedstoneTargets, 8));
        register(context, OVERWORLD_GREYWACKE_REDSTONE_ORE_LOWER_KEY, new OreFeature(greywackeRedstoneTargets, 8));
        register(context, OVERWORLD_GREYWACKE_LAPIS_ORE_KEY, new OreFeature(greywackeLapisTargets, 7));

        List<BlockReplacement> komatiiteCopperTargets = List.of(
                BlockReplacement.replace(new BlockMatchTest(KomatiiteBlocks.KOMATIITE_BLOCK.get()),
                        KomatiiteBlocks.KOMATIITE_COPPER_ORE.get().defaultBlockState()));

        List<BlockReplacement> komatiiteCoalTargets = List.of(
                BlockReplacement.replace(new BlockMatchTest(KomatiiteBlocks.KOMATIITE_BLOCK.get()),
                        KomatiiteBlocks.KOMATIITE_COAL_ORE.get().defaultBlockState()));

        List<BlockReplacement> komatiiteIronTargets = List.of(
                BlockReplacement.replace(new BlockMatchTest(KomatiiteBlocks.KOMATIITE_BLOCK.get()),
                        KomatiiteBlocks.KOMATIITE_IRON_ORE.get().defaultBlockState()));

        List<BlockReplacement> komatiiteGoldTargets = List.of(
                BlockReplacement.replace(new BlockMatchTest(KomatiiteBlocks.KOMATIITE_BLOCK.get()),
                        KomatiiteBlocks.KOMATIITE_GOLD_ORE.get().defaultBlockState()));

        List<BlockReplacement> komatiiteRedstoneTargets = List.of(
                BlockReplacement.replace(new BlockMatchTest(KomatiiteBlocks.KOMATIITE_BLOCK.get()),
                        KomatiiteBlocks.KOMATIITE_REDSTONE_ORE.get().defaultBlockState()));

        List<BlockReplacement> komatiiteLapisTargets = List.of(
                BlockReplacement.replace(new BlockMatchTest(KomatiiteBlocks.KOMATIITE_BLOCK.get()),
                        KomatiiteBlocks.KOMATIITE_LAPIS_ORE.get().defaultBlockState()));

        register(context, OVERWORLD_KOMATIITE_BLOCK_KEY, regionalStoneConfig(stoneReplaceables, KomatiiteBlocks.KOMATIITE_BLOCK.get().defaultBlockState(),
                        VerticalAnchor.absolute(-32), VerticalAnchor.absolute(32),
                        config.getIntOrElse("shouldGenerateKomatiite", 2), "komatiite"));
        register(context, OVERWORLD_KOMATIITE_COAL_ORE_KEY, new OreFeature(komatiiteCoalTargets, 17));
        register(context, OVERWORLD_KOMATIITE_COPPER_ORE_SMALL_KEY, new OreFeature(komatiiteCopperTargets, 10));
        register(context, OVERWORLD_KOMATIITE_COPPER_ORE_LARGE_KEY, new OreFeature(komatiiteCopperTargets, 20));
        register(context, OVERWORLD_KOMATIITE_IRON_ORE_KEY, new OreFeature(komatiiteIronTargets, 9));
        register(context, OVERWORLD_KOMATIITE_IRON_ORE_SMALL_KEY, new OreFeature(komatiiteIronTargets, 4));
        register(context, OVERWORLD_KOMATIITE_GOLD_ORE_KEY, new OreFeature(komatiiteGoldTargets, 9));
        register(context, OVERWORLD_KOMATIITE_GOLD_ORE_EXTRA_KEY, new OreFeature(komatiiteGoldTargets, 4, 0.5f));
        register(context, OVERWORLD_KOMATIITE_REDSTONE_ORE_KEY, new OreFeature(komatiiteRedstoneTargets, 8));
        register(context, OVERWORLD_KOMATIITE_REDSTONE_ORE_LOWER_KEY, new OreFeature(komatiiteRedstoneTargets, 8));
        register(context, OVERWORLD_KOMATIITE_LAPIS_ORE_KEY, new OreFeature(komatiiteLapisTargets, 7));

        List<BlockReplacement> daciteCopperTargets = List.of(
                BlockReplacement.replace(new BlockMatchTest(DaciteBlocks.DACITE_BLOCK.get()),
                        DaciteBlocks.DACITE_COPPER_ORE.get().defaultBlockState()));

        List<BlockReplacement> daciteCoalTargets = List.of(
                BlockReplacement.replace(new BlockMatchTest(DaciteBlocks.DACITE_BLOCK.get()),
                        DaciteBlocks.DACITE_COAL_ORE.get().defaultBlockState()));

        List<BlockReplacement> daciteIronTargets = List.of(
                BlockReplacement.replace(new BlockMatchTest(DaciteBlocks.DACITE_BLOCK.get()),
                        DaciteBlocks.DACITE_IRON_ORE.get().defaultBlockState()));

        List<BlockReplacement> daciteGoldTargets = List.of(
                BlockReplacement.replace(new BlockMatchTest(DaciteBlocks.DACITE_BLOCK.get()),
                        DaciteBlocks.DACITE_GOLD_ORE.get().defaultBlockState()));

        List<BlockReplacement> daciteRedstoneTargets = List.of(
                BlockReplacement.replace(new BlockMatchTest(DaciteBlocks.DACITE_BLOCK.get()),
                        DaciteBlocks.DACITE_REDSTONE_ORE.get().defaultBlockState()));

        List<BlockReplacement> daciteLapisTargets = List.of(
                BlockReplacement.replace(new BlockMatchTest(DaciteBlocks.DACITE_BLOCK.get()),
                        DaciteBlocks.DACITE_LAPIS_ORE.get().defaultBlockState()));

        register(context, OVERWORLD_DACITE_BLOCK_KEY, regionalStoneConfig(stoneReplaceables, DaciteBlocks.DACITE_BLOCK.get().defaultBlockState(),
                        VerticalAnchor.absolute(0), VerticalAnchor.absolute(128),
                        config.getIntOrElse("shouldGenerateDacite", 3), "dacite"));
        register(context, OVERWORLD_DACITE_COAL_ORE_KEY, new OreFeature(daciteCoalTargets, 17));
        register(context, OVERWORLD_DACITE_COPPER_ORE_SMALL_KEY, new OreFeature(daciteCopperTargets, 10));
        register(context, OVERWORLD_DACITE_COPPER_ORE_LARGE_KEY, new OreFeature(daciteCopperTargets, 20));
        register(context, OVERWORLD_DACITE_IRON_ORE_KEY, new OreFeature(daciteIronTargets, 9));
        register(context, OVERWORLD_DACITE_IRON_ORE_SMALL_KEY, new OreFeature(daciteIronTargets, 4));
        register(context, OVERWORLD_DACITE_GOLD_ORE_KEY, new OreFeature(daciteGoldTargets, 9));
        register(context, OVERWORLD_DACITE_GOLD_ORE_EXTRA_KEY, new OreFeature(daciteGoldTargets, 4, 0.5f));
        register(context, OVERWORLD_DACITE_REDSTONE_ORE_KEY, new OreFeature(daciteRedstoneTargets, 8));
        register(context, OVERWORLD_DACITE_REDSTONE_ORE_LOWER_KEY, new OreFeature(daciteRedstoneTargets, 8));
        register(context, OVERWORLD_DACITE_LAPIS_ORE_KEY, new OreFeature(daciteLapisTargets, 7));

        register(context, OVERWORLD_BLACK_GRANITE_BLOCK_KEY, regionalStoneConfig(deepslateReplaceables, BlackGraniteBlocks.BLACK_GRANITE_BLOCK.get().defaultBlockState(),
                        VerticalAnchor.absolute(-64), VerticalAnchor.absolute(-8),
                        config.getIntOrElse("shouldGenerateBlackGranite", 3), "black_granite"));

        List<BlockReplacement> blackGraniteIronTargets = List.of(
                BlockReplacement.replace(new BlockMatchTest(BlackGraniteBlocks.BLACK_GRANITE_BLOCK.get()),
                        BlackGraniteBlocks.BLACK_GRANITE_IRON_ORE.get().defaultBlockState()));

        List<BlockReplacement> blackGraniteGoldTargets = List.of(
                BlockReplacement.replace(new BlockMatchTest(BlackGraniteBlocks.BLACK_GRANITE_BLOCK.get()),
                        BlackGraniteBlocks.BLACK_GRANITE_GOLD_ORE.get().defaultBlockState()));

        List<BlockReplacement> blackGraniteRedstoneTargets = List.of(
                BlockReplacement.replace(new BlockMatchTest(BlackGraniteBlocks.BLACK_GRANITE_BLOCK.get()),
                        BlackGraniteBlocks.BLACK_GRANITE_REDSTONE_ORE.get().defaultBlockState()));

        List<BlockReplacement> blackGraniteLapisTargets = List.of(
                BlockReplacement.replace(new BlockMatchTest(SoapstoneBlocks.SOAPSTONE_BLOCK.get()),
                        SoapstoneBlocks.SOAPSTONE_LAPIS_ORE.get().defaultBlockState()));

        List<BlockReplacement> blackGraniteDiamondTargets = List.of(
                BlockReplacement.replace(new BlockMatchTest(BlackGraniteBlocks.BLACK_GRANITE_BLOCK.get()),
                        BlackGraniteBlocks.BLACK_GRANITE_DIAMOND_ORE.get().defaultBlockState()));

        List<BlockReplacement> blackGraniteEmeraldTargets = List.of(
                BlockReplacement.replace(new BlockMatchTest(BlackGraniteBlocks.BLACK_GRANITE_BLOCK.get()),
                        BlackGraniteBlocks.BLACK_GRANITE_EMERALD_ORE.get().defaultBlockState()));

        register(context, OVERWORLD_BLACK_GRANITE_IRON_ORE_KEY, new OreFeature(blackGraniteIronTargets, 9));
        register(context, OVERWORLD_BLACK_GRANITE_IRON_ORE_SMALL_KEY, new OreFeature(blackGraniteIronTargets, 4));
        register(context, OVERWORLD_BLACK_GRANITE_GOLD_ORE_KEY, new OreFeature(blackGraniteGoldTargets, 9));
        register(context, OVERWORLD_BLACK_GRANITE_GOLD_ORE_LOWER_KEY, new OreFeature(blackGraniteGoldTargets, 4, 0.5f));
        register(context, OVERWORLD_BLACK_GRANITE_REDSTONE_ORE_LOWER_KEY, new OreFeature(blackGraniteRedstoneTargets, 8));
        register(context, OVERWORLD_BLACK_GRANITE_REDSTONE_ORE_KEY, new OreFeature(blackGraniteRedstoneTargets, 8));
        register(context, OVERWORLD_BLACK_GRANITE_LAPIS_ORE_KEY, new OreFeature(blackGraniteLapisTargets, 7));
        register(context, OVERWORLD_BLACK_GRANITE_LAPIS_ORE_BURIED_KEY, new OreFeature(blackGraniteLapisTargets, 7, 1.0F));
        register(context, OVERWORLD_BLACK_GRANITE_DIAMOND_ORE_SMALL_KEY, new OreFeature(blackGraniteDiamondTargets, 4, 0.5F));
        register(context, OVERWORLD_BLACK_GRANITE_DIAMOND_ORE_LARGE_KEY, new OreFeature(blackGraniteDiamondTargets, 12, 0.7F));
        register(context, OVERWORLD_BLACK_GRANITE_DIAMOND_ORE_BURIED_KEY, new OreFeature(blackGraniteDiamondTargets, 8, 1.0F));
        register(context, OVERWORLD_BLACK_GRANITE_DIAMOND_ORE_MEDIUM_KEY, new OreFeature(blackGraniteDiamondTargets, 8, 0.5F));
        register(context, OVERWORLD_BLACK_GRANITE_EMERALD_ORE_KEY, new OreFeature(blackGraniteEmeraldTargets, 3));

        register(context, OVERWORLD_GABBRO_BLOCK_KEY, regionalStoneConfig(deepslateReplaceables, GabbroBlocks.GABBRO_BLOCK.get().defaultBlockState(),
                        VerticalAnchor.absolute(-64), VerticalAnchor.absolute(-16),
                        config.getIntOrElse("shouldGenerateGabbro", 2), "gabbro"));

        List<BlockReplacement> gabbroIronTargets = List.of(
                BlockReplacement.replace(new BlockMatchTest(GabbroBlocks.GABBRO_BLOCK.get()),
                        GabbroBlocks.GABBRO_IRON_ORE.get().defaultBlockState()));

        List<BlockReplacement> gabbroGoldTargets = List.of(
                BlockReplacement.replace(new BlockMatchTest(GabbroBlocks.GABBRO_BLOCK.get()),
                        GabbroBlocks.GABBRO_GOLD_ORE.get().defaultBlockState()));

        List<BlockReplacement> gabbroRedstoneTargets = List.of(
                BlockReplacement.replace(new BlockMatchTest(GabbroBlocks.GABBRO_BLOCK.get()),
                        GabbroBlocks.GABBRO_REDSTONE_ORE.get().defaultBlockState()));

        List<BlockReplacement> gabbroLapisTargets = List.of(
                BlockReplacement.replace(new BlockMatchTest(SoapstoneBlocks.SOAPSTONE_BLOCK.get()),
                        SoapstoneBlocks.SOAPSTONE_LAPIS_ORE.get().defaultBlockState()));

        List<BlockReplacement> gabbroDiamondTargets = List.of(
                BlockReplacement.replace(new BlockMatchTest(GabbroBlocks.GABBRO_BLOCK.get()),
                        GabbroBlocks.GABBRO_DIAMOND_ORE.get().defaultBlockState()));

        List<BlockReplacement> gabbroEmeraldTargets = List.of(
                BlockReplacement.replace(new BlockMatchTest(GabbroBlocks.GABBRO_BLOCK.get()),
                        GabbroBlocks.GABBRO_EMERALD_ORE.get().defaultBlockState()));

        register(context, OVERWORLD_GABBRO_IRON_ORE_KEY, new OreFeature(gabbroIronTargets, 9));
        register(context, OVERWORLD_GABBRO_IRON_ORE_SMALL_KEY, new OreFeature(gabbroIronTargets, 4));
        register(context, OVERWORLD_GABBRO_GOLD_ORE_KEY, new OreFeature(gabbroGoldTargets, 9));
        register(context, OVERWORLD_GABBRO_GOLD_ORE_LOWER_KEY, new OreFeature(gabbroGoldTargets, 4, 0.5f));
        register(context, OVERWORLD_GABBRO_REDSTONE_ORE_LOWER_KEY, new OreFeature(gabbroRedstoneTargets, 8));
        register(context, OVERWORLD_GABBRO_REDSTONE_ORE_KEY, new OreFeature(gabbroRedstoneTargets, 8));
        register(context, OVERWORLD_GABBRO_LAPIS_ORE_KEY, new OreFeature(gabbroLapisTargets, 7));
        register(context, OVERWORLD_GABBRO_LAPIS_ORE_BURIED_KEY, new OreFeature(gabbroLapisTargets, 7, 1.0F));
        register(context, OVERWORLD_GABBRO_DIAMOND_ORE_SMALL_KEY, new OreFeature(gabbroDiamondTargets, 4, 0.5F));
        register(context, OVERWORLD_GABBRO_DIAMOND_ORE_LARGE_KEY, new OreFeature(gabbroDiamondTargets, 12, 0.7F));
        register(context, OVERWORLD_GABBRO_DIAMOND_ORE_BURIED_KEY, new OreFeature(gabbroDiamondTargets, 8, 1.0F));
        register(context, OVERWORLD_GABBRO_DIAMOND_ORE_MEDIUM_KEY, new OreFeature(gabbroDiamondTargets, 8, 0.5F));
        register(context, OVERWORLD_GABBRO_EMERALD_ORE_KEY, new OreFeature(gabbroEmeraldTargets, 3));

        register(context, OVERWORLD_GNEISS_BLOCK_KEY, regionalStoneConfig(deepslateReplaceables, GneissBlocks.GNEISS_BLOCK.get().defaultBlockState(),
                        VerticalAnchor.absolute(-64), VerticalAnchor.absolute(-24),
                        config.getIntOrElse("shouldGenerateGneiss", 2), "gneiss"));

        List<BlockReplacement> gneissIronTargets = List.of(
                BlockReplacement.replace(new BlockMatchTest(GneissBlocks.GNEISS_BLOCK.get()),
                        GneissBlocks.GNEISS_IRON_ORE.get().defaultBlockState()));

        List<BlockReplacement> gneissGoldTargets = List.of(
                BlockReplacement.replace(new BlockMatchTest(GneissBlocks.GNEISS_BLOCK.get()),
                        GneissBlocks.GNEISS_GOLD_ORE.get().defaultBlockState()));

        List<BlockReplacement> gneissRedstoneTargets = List.of(
                BlockReplacement.replace(new BlockMatchTest(GneissBlocks.GNEISS_BLOCK.get()),
                        GneissBlocks.GNEISS_REDSTONE_ORE.get().defaultBlockState()));

        List<BlockReplacement> gneissLapisTargets = List.of(
                BlockReplacement.replace(new BlockMatchTest(SoapstoneBlocks.SOAPSTONE_BLOCK.get()),
                        SoapstoneBlocks.SOAPSTONE_LAPIS_ORE.get().defaultBlockState()));

        List<BlockReplacement> gneissDiamondTargets = List.of(
                BlockReplacement.replace(new BlockMatchTest(GneissBlocks.GNEISS_BLOCK.get()),
                        GneissBlocks.GNEISS_DIAMOND_ORE.get().defaultBlockState()));

        List<BlockReplacement> gneissEmeraldTargets = List.of(
                BlockReplacement.replace(new BlockMatchTest(GneissBlocks.GNEISS_BLOCK.get()),
                        GneissBlocks.GNEISS_EMERALD_ORE.get().defaultBlockState()));

        register(context, OVERWORLD_GNEISS_IRON_ORE_KEY, new OreFeature(gneissIronTargets, 9));
        register(context, OVERWORLD_GNEISS_IRON_ORE_SMALL_KEY, new OreFeature(gneissIronTargets, 4));
        register(context, OVERWORLD_GNEISS_GOLD_ORE_KEY, new OreFeature(gneissGoldTargets, 9));
        register(context, OVERWORLD_GNEISS_GOLD_ORE_LOWER_KEY, new OreFeature(gneissGoldTargets, 4, 0.5f));
        register(context, OVERWORLD_GNEISS_REDSTONE_ORE_LOWER_KEY, new OreFeature(gneissRedstoneTargets, 8));
        register(context, OVERWORLD_GNEISS_REDSTONE_ORE_KEY, new OreFeature(gneissRedstoneTargets, 8));
        register(context, OVERWORLD_GNEISS_LAPIS_ORE_KEY, new OreFeature(gneissLapisTargets, 7));
        register(context, OVERWORLD_GNEISS_LAPIS_ORE_BURIED_KEY, new OreFeature(gneissLapisTargets, 7, 1.0F));
        register(context, OVERWORLD_GNEISS_DIAMOND_ORE_SMALL_KEY, new OreFeature(gneissDiamondTargets, 4, 0.5F));
        register(context, OVERWORLD_GNEISS_DIAMOND_ORE_LARGE_KEY, new OreFeature(gneissDiamondTargets, 12, 0.7F));
        register(context, OVERWORLD_GNEISS_DIAMOND_ORE_BURIED_KEY, new OreFeature(gneissDiamondTargets, 8, 1.0F));
        register(context, OVERWORLD_GNEISS_DIAMOND_ORE_MEDIUM_KEY, new OreFeature(gneissDiamondTargets, 8, 0.5F));
        register(context, OVERWORLD_GNEISS_EMERALD_ORE_KEY, new OreFeature(gneissEmeraldTargets, 3));

    }

    public static ResourceKey<Feature> registerKey(String name) {
        return ResourceKey.create(Registries.FEATURE, Identifier.fromNamespaceAndPath(UndergroundBiomesConstructsReworked.MODID, name));
    }

    private static void register(BootstrapContext<Feature> context, ResourceKey<Feature> key, Feature feature) {
        context.register(key, feature);
    }

    /**
     * Builds a {@link RegionalStoneConfiguration} for a base stone variant. {@code richness}
     * is the existing "shouldGenerateX" config value, reinterpreted as a noise threshold:
     * higher richness -> lower threshold -> larger/more frequent regions. {@code salt} must
     * be unique per stone variant so each variant gets its own, uncorrelated noise field.
     */
    private static RegionalStoneFeature regionalStoneConfig(RuleTest target, BlockState state,
                                                                    VerticalAnchor minY, VerticalAnchor maxY,
                                                                    int richness, String salt) {
        // Calibrated against the actual value distribution of the noise used in RegionalStoneFeature
        // (firstOctave 0, amplitudes 1.0/0.5/0.25 -> roughly p10=-0.35 .. p90=0.35). Higher richness
        // lowers the threshold so more of the noise field counts as "inside" the region.
        double threshold = Mth.clamp(0.4 - richness * 0.07, -0.4, 0.4);
        long noiseSeed = (UndergroundBiomesConstructsReworked.MODID + ":" + salt).hashCode();
        return new RegionalStoneFeature(target, state, minY, maxY, 0.02, threshold, 0.03, 15.0, noiseSeed);
    }
}
