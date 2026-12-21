package com.lays24mc.undergroundbiomesconstructsreworked.worldgen;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;
import net.minecraft.world.level.levelgen.structure.templatesystem.RuleTest;

import java.util.List;

public record StrataConfiguration(
        RuleTest target,
        List<Entry> palette,
        int minY,
        int maxY,
        float thickness,
        float warpAmplitude,
        float warpScale,
        float dipX,
        float dipZ,
        float provinceScale,
        float coverage,
        float coverageScale
) implements FeatureConfiguration {

    public record Entry(BlockState state, int weight) {
        public static final Codec<Entry> CODEC = RecordCodecBuilder.create(i -> i.group(
                BlockState.CODEC.fieldOf("state").forGetter(Entry::state),
                Codec.intRange(0, 1000).fieldOf("weight").forGetter(Entry::weight)
        ).apply(i, Entry::new));
    }

    public static final Codec<StrataConfiguration> CODEC = RecordCodecBuilder.create(i -> i.group(
            RuleTest.CODEC.fieldOf("target").forGetter(StrataConfiguration::target),
            Entry.CODEC.listOf().fieldOf("palette").forGetter(StrataConfiguration::palette),
            Codec.INT.fieldOf("min_y").forGetter(StrataConfiguration::minY),
            Codec.INT.fieldOf("max_y").forGetter(StrataConfiguration::maxY),
            Codec.floatRange(1f, 64f).fieldOf("thickness").forGetter(StrataConfiguration::thickness),
            Codec.floatRange(0f, 64f).fieldOf("warp_amplitude").forGetter(StrataConfiguration::warpAmplitude),
            Codec.floatRange(4f, 4096f).fieldOf("warp_scale").forGetter(StrataConfiguration::warpScale),
            Codec.floatRange(-1f, 1f).fieldOf("dip_x").forGetter(StrataConfiguration::dipX),
            Codec.floatRange(-1f, 1f).fieldOf("dip_z").forGetter(StrataConfiguration::dipZ),
            Codec.floatRange(16f, 8192f).fieldOf("province_scale").forGetter(StrataConfiguration::provinceScale),
            Codec.floatRange(0f, 1f).fieldOf("coverage").forGetter(StrataConfiguration::coverage),
            Codec.floatRange(16f, 8192f).fieldOf("coverage_scale").forGetter(StrataConfiguration::coverageScale)
    ).apply(i, StrataConfiguration::new));
}
