package com.lays24mc.undergroundbiomesconstructsreworked.worldgen;

import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.synth.ImprovedNoise;

import java.util.List;

public class StrataFeature extends Feature<StrataConfiguration> {
    private static final int PROVINCES = 4;

    /** Noise instances are immutable after construction and therefore safe for parallel world generation. */
    private record Noises(long seed, ImprovedNoise warp, ImprovedNoise warpDetail,
                          ImprovedNoise province, ImprovedNoise coverage) {
        static Noises create(long seed) {
            return new Noises(seed,
                    new ImprovedNoise(RandomSource.create(seed ^ 0x5DEECE66DL)),
                    new ImprovedNoise(RandomSource.create(seed ^ 0x1B873593L)),
                    new ImprovedNoise(RandomSource.create(seed ^ 0x85EBCA6BL)),
                    new ImprovedNoise(RandomSource.create(seed ^ 0xC2B2AE35L)));
        }
    }

    private static volatile Noises cached;

    private static Noises noises(long seed) {
        Noises n = cached;
        if (n == null || n.seed() != seed) {
            n = Noises.create(seed);
            cached = n;
        }
        return n;
    }

    public StrataFeature() {
        super(StrataConfiguration.CODEC);
    }

    @Override
    public boolean place(FeaturePlaceContext<StrataConfiguration> context) {
        StrataConfiguration cfg = context.config();
        List<StrataConfiguration.Entry> palette = cfg.palette().stream().filter(e -> e.weight() > 0).toList();
        if (palette.isEmpty()) return false;

        WorldGenLevel level = context.level();
        RandomSource random = context.random();
        long seed = level.getSeed();
        Noises n = noises(seed);

        int x0 = context.origin().getX() & ~15;
        int z0 = context.origin().getZ() & ~15;
        int minY = Math.max(cfg.minY(), level.getMinBuildHeight());
        int maxY = Math.min(cfg.maxY(), level.getMaxBuildHeight() - 1);

        int[][] cumulative = new int[PROVINCES][palette.size()];
        for (int p = 0; p < PROVINCES; p++) {
            int sum = 0;
            for (int e = 0; e < palette.size(); e++) {
                boolean allowed = hash01(seed, p, e + 7919L) >= 0.35;
                if (e == 0) allowed = true;
                if (allowed) sum += palette.get(e).weight();
                cumulative[p][e] = sum;
            }
        }

        boolean changed = false;
        BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos();
        double ws = cfg.warpScale();
        double ps = cfg.provinceScale();
        double cs = cfg.coverageScale();

        for (int dx = 0; dx < 16; dx++) {
            for (int dz = 0; dz < 16; dz++) {
                int x = x0 + dx;
                int z = z0 + dz;

                double cov = n.coverage().noise(x / cs, 7.3, z / cs) * 0.5 + 0.5;
                if (cov > cfg.coverage()) continue;

                double provinceNoise = n.province().noise(x / ps, 0.0, z / ps) * 0.5 + 0.5;
                int province = Mth.clamp((int) (provinceNoise * PROVINCES), 0, PROVINCES - 1);

                double shift = n.warp().noise(x / ws, 0.0, z / ws) * cfg.warpAmplitude()
                        + n.warpDetail().noise(x / (ws / 3.0), 11.1, z / (ws / 3.0)) * cfg.warpAmplitude() * 0.3
                        + x * cfg.dipX() + z * cfg.dipZ();

                int top = Math.min(maxY, level.getHeight(Heightmap.Types.OCEAN_FLOOR_WG, x, z));
                long lastLayer = Long.MIN_VALUE;
                BlockState layerState = null;

                for (int y = minY; y <= top; y++) {
                    pos.set(x, y, z);
                    if (!cfg.target().test(level.getBlockState(pos), random)) continue;

                    long layer = (long) Math.floor((y + shift) / cfg.thickness());
                    if (layer != lastLayer) {
                        lastLayer = layer;
                        layerState = pick(palette, cumulative[province], hash01(seed, layer, province * 31L + 1));
                    }
                    if (layerState != null && !layerState.isAir()) {
                        level.setBlock(pos, layerState, 2);
                        changed = true;
                    }
                }
            }
        }
        return changed;
    }

    private static BlockState pick(List<StrataConfiguration.Entry> palette, int[] cumulative, double r) {
        int total = cumulative[cumulative.length - 1];
        if (total <= 0) return null;
        int v = (int) (r * total);
        for (int e = 0; e < cumulative.length; e++) {
            if (v < cumulative[e]) return palette.get(e).state();
        }
        return palette.get(palette.size() - 1).state();
    }

    private static double hash01(long seed, long a, long b) {
        long h = seed ^ (a * 0x9E3779B97F4A7C15L) ^ (b * 0xC2B2AE3D27D4EB4FL);
        h ^= h >>> 33; h *= 0xFF51AFD7ED558CCDL;
        h ^= h >>> 33; h *= 0xC4CEB9FE1A85EC53L;
        h ^= h >>> 33;
        return (h >>> 11) * (1.0 / (1L << 53));
    }
}
