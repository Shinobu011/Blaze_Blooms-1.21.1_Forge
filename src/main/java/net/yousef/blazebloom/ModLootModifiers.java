package net.yousef.blazebloom;

import com.mojang.serialization.MapCodec;
import net.minecraftforge.common.loot.IGlobalLootModifier;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.yousef.blazebloom.loot.BlazebloomSeedsLootModifier;

public class ModLootModifiers {
    public static final DeferredRegister<MapCodec<? extends IGlobalLootModifier>> LOOT_MODIFIER_SERIALIZERS =
            DeferredRegister.create(ForgeRegistries.Keys.GLOBAL_LOOT_MODIFIER_SERIALIZERS, BlazeBloom.MOD_ID);

    public static final RegistryObject<MapCodec<? extends IGlobalLootModifier>> BLAZEBLOOM_SEEDS =
            LOOT_MODIFIER_SERIALIZERS.register("blazebloom_seeds", () -> BlazebloomSeedsLootModifier.CODEC);
}
