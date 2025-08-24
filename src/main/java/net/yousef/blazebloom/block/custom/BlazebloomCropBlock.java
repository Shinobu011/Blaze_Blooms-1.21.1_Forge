package net.yousef.blazebloom.block.custom;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.CropBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.loot.LootParams;
import net.yousef.blazebloom.item.ModItems;

import java.util.List;

public class BlazebloomCropBlock extends CropBlock {
    public BlazebloomCropBlock(BlockBehaviour.Properties properties) {
        super(properties);
    }

    @Override
    protected Item getBaseSeedId() {
        return ModItems.BLAZEBLOOM_SEEDS.get();
    }

    @Override
    public int getMaxAge() {
        return 3;
    }

    @Override
    public List<ItemStack> getDrops(BlockState state, LootParams.Builder builder) {
        if (this.isMaxAge(state)) {
            return List.of(
                    new ItemStack(ModItems.BLAZEBLOOM_PETALS.get(), 1 + builder.getLevel().random.nextInt(2)),
                    new ItemStack(ModItems.BLAZEBLOOM_SEEDS.get(), 1)
            );
        } else {
            return List.of(new ItemStack(ModItems.BLAZEBLOOM_SEEDS.get(), 1));
        }
    }
}
