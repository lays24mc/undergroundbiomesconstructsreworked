package com.lays24mc.undergroundbiomesconstructsreworked.worldgen.feature;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.VerticalAnchor;
import net.minecraft.world.level.levelgen.WorldGenerationContext;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.structure.templatesystem.RuleTest;
import net.minecraft.world.level.levelgen.synth.NormalNoise;
import net.minecraft.world.level.levelgen.synth.Noise;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Replaces a target block across a whole chunk column-by-column, driven by 2D noise
 * (with a cheap domain warp for organic, non-circular shapes) instead of the vanilla
 * ore-vein walk. This produces large, irregular stone regions/veins rather than the
 * spherical "blob" look of {@link net.minecraft.world.level.levelgen.feature.OreFeature}.
 *
 * The vertical edges of the region are feathered based on how strongly a column passed
 * the noise threshold, so the top/bottom isn't a razor-flat cut.
 */
public record RegionalStoneFeature(
        RuleTest target,
        BlockState state,
        VerticalAnchor minY,
        VerticalAnchor maxY,
        double frequency,
        double threshold,
        double warpFrequency,
        double warpStrength,
        long noiseSeed
) implements Feature {

    public static final MapCodec<RegionalStoneFeature> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
            RuleTest.CODEC.fieldOf("target").forGetter(RegionalStoneFeature::target),
            BlockState.CODEC.fieldOf("state").forGetter(RegionalStoneFeature::state),
            VerticalAnchor.CODEC.fieldOf("min_y").forGetter(RegionalStoneFeature::minY),
            VerticalAnchor.CODEC.fieldOf("max_y").forGetter(RegionalStoneFeature::maxY),
            com.mojang.serialization.Codec.DOUBLE.fieldOf("frequency").forGetter(RegionalStoneFeature::frequency),
            com.mojang.serialization.Codec.DOUBLE.fieldOf("threshold").forGetter(RegionalStoneFeature::threshold),
            com.mojang.serialization.Codec.DOUBLE.fieldOf("warp_frequency").forGetter(RegionalStoneFeature::warpFrequency),
            com.mojang.serialization.Codec.DOUBLE.fieldOf("warp_strength").forGetter(RegionalStoneFeature::warpStrength),
            com.mojang.serialization.Codec.LONG.fieldOf("noise_seed").forGetter(RegionalStoneFeature::noiseSeed)
    ).apply(instance, RegionalStoneFeature::new));

    private static final NormalNoise NOISE_PARAMETERS = NormalNoise.builder()
            .setBaseOctave(0)
            .setOctaveCount(3)
            .setAmplitudeModifier(0, 1.0)
            .setAmplitudeModifier(1, 0.5)
            .setAmplitudeModifier(2, 0.25)
            .build();

    private static final Map<Long, Noise> NOISE_CACHE = new ConcurrentHashMap<>();

    private static Noise noiseFor(long levelSeed, long salt) {
        long key = levelSeed ^ (salt * 0x9E3779B97F4A7C15L);
        return NOISE_CACHE.computeIfAbsent(key, k -> NOISE_PARAMETERS.create(RandomSource.create(k)));
    }

    @Override
    public MapCodec<RegionalStoneFeature> codec() {
        return CODEC;
    }

    @Override
    public boolean place(WorldGenLevel level, ChunkGenerator chunkGenerator, RandomSource random, BlockPos origin) {
        WorldGenerationContext heightContext = new WorldGenerationContext(chunkGenerator, level);
        int resolvedMinY = minY.resolveY(heightContext);
        int resolvedMaxY = maxY.resolveY(heightContext);
        if (resolvedMaxY <= resolvedMinY) {
            return false;
        }

        int chunkMinX = origin.getX() & ~15;
        int chunkMinZ = origin.getZ() & ~15;

        Noise regionNoise = noiseFor(level.getSeed(), noiseSeed);
        Noise warpNoise = noiseFor(level.getSeed(), noiseSeed + 1L);

        boolean placedAny = false;
        BlockPos.MutableBlockPos mutable = new BlockPos.MutableBlockPos();

        for (int dx = 0; dx < 16; dx++) {
            for (int dz = 0; dz < 16; dz++) {
                int x = chunkMinX + dx;
                int z = chunkMinZ + dz;

                double warpX = warpNoise.get(x * warpFrequency, 0, z * warpFrequency) * warpStrength;
                double warpZ = warpNoise.get(x * warpFrequency + 1000.0, 0, z * warpFrequency + 1000.0) * warpStrength;

                double noiseValue = regionNoise.get((x + warpX) * frequency, 0, (z + warpZ) * frequency);
                if (noiseValue <= threshold) {
                    continue;
                }

                double strength = Mth.clamp((noiseValue - threshold) / (1.0 - threshold), 0.0, 1.0);
                int feather = (int) Mth.lerp(strength, (resolvedMaxY - resolvedMinY) * 0.35, 0);
                int columnMinY = resolvedMinY + feather;
                int columnMaxY = resolvedMaxY - feather;

                for (int y = columnMinY; y < columnMaxY; y++) {
                    mutable.set(x, y, z);
                    BlockState current = level.getBlockState(mutable);
                    if (target.test(current, mutable, random)) {
                        level.setBlock(mutable, state, 3);
                        placedAny = true;
                    }
                }
            }
        }

        return placedAny;
    }
}
