package net.yousef.blazebloom.item;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;

public class ModFoodProperties {

    public static final FoodProperties BLAZEBLOOM_STEW = new FoodProperties.Builder()
            .nutrition(6)
            .saturationModifier(0.8f)
            .alwaysEdible()
            .effect(new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 900, 0), 1.0f)
            .build();

}
