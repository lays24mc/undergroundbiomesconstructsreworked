package com.lays24mc.undergroundbiomesconstructsreworked.item.custom;

import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.component.CookingFuel;
import net.minecraft.world.level.storage.loot.providers.number.floats.ResolvableFloat;
import net.minecraft.world.level.storage.loot.providers.number.ints.ResolvableInt;

public class FuelItem extends Item {
    public FuelItem(Properties properties, int burntime) {
        super(properties.component(DataComponents.COOKING_FUEL,
                new CookingFuel(new ResolvableInt.Constant(burntime), new ResolvableFloat.Constant(1.0f))));
    }
}
