package net.yousef.blazebloom.item.custom;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.SmallFireball;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.minecraft.sounds.SoundEvents;

public class BlazebloomWandItem extends Item {

    public BlazebloomWandItem(Properties properties) {
        super(properties.durability(15));
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);

        if (!level.isClientSide) {
            Vec3 look = player.getLookAngle();
            double x = player.getX() + look.x;
            double y = player.getEyeY() + look.y;
            double z = player.getZ() + look.z;

            SmallFireball fireball = new SmallFireball(level, x, y, z, look);
            level.addFreshEntity(fireball);
            stack.hurtAndBreak(1, player, null);
        }

        player.playSound(SoundEvents.BLAZE_SHOOT, 1.0F, 1.0F);
        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide());
    }
}
