package net.yousef.blazebloom.loot;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.minecraft.core.registries.Registries;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraftforge.common.loot.IGlobalLootModifier;
import net.minecraftforge.common.loot.LootModifier;
import net.yousef.blazebloom.item.ModItems;
import org.jetbrains.annotations.NotNull;

public class BlazebloomSeedsLootModifier extends LootModifier {
    public static final MapCodec<BlazebloomSeedsLootModifier> CODEC =
            RecordCodecBuilder.mapCodec(inst ->
                    LootModifier.codecStart(inst).apply(inst, BlazebloomSeedsLootModifier::new));

    public BlazebloomSeedsLootModifier(LootItemCondition[] conditions) {
        super(conditions);
    }

    @Override
    public MapCodec<? extends IGlobalLootModifier> codec() {
        return CODEC;
    }

    @Override
    protected @NotNull ObjectArrayList<ItemStack> doApply(ObjectArrayList<ItemStack> generatedLoot, LootContext context) {
        Entity victim = context.getParamOrNull(LootContextParams.THIS_ENTITY);
        Player killer = context.getParamOrNull(LootContextParams.LAST_DAMAGE_PLAYER);

        if (victim != null && victim.getType() == EntityType.BLAZE && killer != null) {
            RandomSource random = context.getRandom();

            float baseChance = 0.40f;

            int lootingLevel = EnchantmentHelper.getItemEnchantmentLevel(
                    killer.level().registryAccess()
                            .registryOrThrow(Registries.ENCHANTMENT)
                            .getHolderOrThrow(Enchantments.LOOTING),
                    killer.getMainHandItem()
            );

            float dropChance = baseChance + (0.10f * lootingLevel);

            if (random.nextFloat() < dropChance) {
                int count = 1 + random.nextInt(lootingLevel + 1);
                generatedLoot.add(new ItemStack(ModItems.BLAZEBLOOM_SEEDS.get(), count));
            }
        }

        return generatedLoot;
    }
}