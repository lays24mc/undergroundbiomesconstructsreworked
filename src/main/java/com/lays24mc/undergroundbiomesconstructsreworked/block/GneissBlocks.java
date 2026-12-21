package com.lays24mc.undergroundbiomesconstructsreworked.block;

import com.lays24mc.undergroundbiomesconstructsreworked.UndergroundBiomesConstructsReworked;
import com.lays24mc.undergroundbiomesconstructsreworked.block.custom.*;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;

public class GneissBlocks {
    private static final StoneBlockRegistrar REGISTRAR = new StoneBlockRegistrar(UndergroundBiomesConstructsReworked.MODID);

    // ================================
    // Register Gneiss
    // ================================

    // Blocks
    public static final DeferredBlock<Block> GNEISS_BLOCK = REGISTRAR.registerBlock("gneiss_block",
            () -> new UBCBlocks("gneiss_block", MapColor.COLOR_LIGHT_GRAY, 1.1F, 1.11F)
    );
    public static  DeferredBlock<Block> GNEISS_COBBLE_BLOCK = REGISTRAR.registerBlock("gneiss_cobble_block",
            () -> new UBCBlocks("gneiss_cobble_block", MapColor.COLOR_LIGHT_GRAY, 1.1F, 1.11F)
    );
    public static  DeferredBlock<Block> GNEISS_BRICK_BLOCK = REGISTRAR.registerBlock("gneiss_brick_block",
            () -> new UBCBlocks("gneiss_brick_block", MapColor.COLOR_LIGHT_GRAY, 1.1F, 1.11F)
    );
    public static DeferredBlock<Block> GNEISS_IRON_ORE = REGISTRAR.registerBlock("gneiss_iron_ore",
            () -> new UBCBlocks("gneiss_iron_ore", MapColor.COLOR_LIGHT_GRAY, 1.1F, 1.11F)
    );
    public static DeferredBlock<Block> GNEISS_GOLD_ORE = REGISTRAR.registerBlock("gneiss_gold_ore",
            () -> new UBCBlocks("gneiss_gold_ore", MapColor.COLOR_LIGHT_GRAY, 1.1F, 1.11F)
    );
    public static DeferredBlock<Block> GNEISS_REDSTONE_ORE = REGISTRAR.registerBlock("gneiss_redstone_ore",
            () -> new UBCBlocks("gneiss_redstone_ore", MapColor.COLOR_LIGHT_GRAY, 1.1F, 1.11F)
    );
    public static DeferredBlock<Block> GNEISS_LAPIS_ORE = REGISTRAR.registerBlock("gneiss_lapis_ore",
            () -> new UBCBlocks("gneiss_lapis_ore", MapColor.COLOR_LIGHT_GRAY, 1.1F, 1.11F)
    );
    public static DeferredBlock<Block> GNEISS_DIAMOND_ORE = REGISTRAR.registerBlock("gneiss_diamond_ore",
            () -> new UBCBlocks("gneiss_diamond_ore", MapColor.COLOR_LIGHT_GRAY, 1.1F, 1.11F)
    );
    public static DeferredBlock<Block> GNEISS_EMERALD_ORE = REGISTRAR.registerBlock("gneiss_emerald_ore",
            () -> new UBCBlocks("gneiss_emerald_ore", MapColor.COLOR_LIGHT_GRAY, 1.1F, 1.11F)
    );

    // Stairs
    public static final DeferredBlock<Block> GNEISS_STAIRS = REGISTRAR.registerBlock("gneiss_stairs",
            () -> new UBCStairsBlocks("gneiss_stairs", GNEISS_BLOCK)
    );
    public static final DeferredBlock<Block> GNEISS_BRICK_STAIRS = REGISTRAR.registerBlock("gneiss_brick_stairs",
            () -> new UBCStairsBlocks("gneiss_brick_stairs", GNEISS_BRICK_BLOCK)
    );
    public static final DeferredBlock<Block> GNEISS_COBBLE_STAIRS = REGISTRAR.registerBlock("gneiss_cobble_stairs",
            () -> new UBCStairsBlocks("gneiss_cobble_stairs", GNEISS_COBBLE_BLOCK)
    );

    // Slabs
    public static final DeferredBlock<Block> GNEISS_BLOCK_SLAB = REGISTRAR.registerBlock("gneiss_block_slab",
            () -> new UBCSlabBlocks("gneiss_block_slab", GNEISS_BLOCK)
    );
    public static final DeferredBlock<Block> GNEISS_COBBLE_SLAB = REGISTRAR.registerBlock("gneiss_cobble_slab",
            () -> new UBCSlabBlocks("gneiss_cobble_slab", GNEISS_COBBLE_BLOCK)
    );
    public static final DeferredBlock<Block> GNEISS_BRICK_SLAB = REGISTRAR.registerBlock("gneiss_brick_slab",
            () -> new UBCSlabBlocks("gneiss_brick_slab", GNEISS_BRICK_BLOCK)
    );

    // Walls
    public static final DeferredBlock<Block> GNEISS_BLOCK_WALL = REGISTRAR.registerBlock("gneiss_block_wall",
            () -> new UBCWallBlocks("gneiss_block_wall", GNEISS_BLOCK)
    );
    public static final DeferredBlock<Block> GNEISS_COBBLE_WALL = REGISTRAR.registerBlock("gneiss_cobble_wall",
            () -> new UBCWallBlocks("gneiss_cobble_wall", GNEISS_COBBLE_BLOCK)
    );
    public static final DeferredBlock<Block> GNEISS_BRICK_WALL = REGISTRAR.registerBlock("gneiss_brick_wall",
            () -> new UBCWallBlocks("gneiss_brick_wall", GNEISS_BRICK_BLOCK)
    );

    // Buttons

    public static final DeferredBlock<Block> GNEISS_STONE_BUTTON = REGISTRAR.registerBlock("gneiss_stone_button",
            () -> new UBCButtonsBlocks("gneiss_stone_button", BlockSetType.IRON, MapColor.STONE)
    );
    public static void register(IEventBus eventBus) {
        REGISTRAR.register(eventBus);
    }
}
