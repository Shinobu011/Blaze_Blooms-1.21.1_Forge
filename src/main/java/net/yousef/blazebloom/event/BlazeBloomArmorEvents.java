package net.yousef.blazebloom.event;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.yousef.blazebloom.item.ModItems;

@Mod.EventBusSubscriber
public class BlazeBloomArmorEvents {

    @SubscribeEvent
    public static void onPlayerTick(TickEvent.PlayerTickEvent event) {
        Player player = event.player;

        Item head = player.getItemBySlot(EquipmentSlot.HEAD).getItem();
        Item chest = player.getItemBySlot(EquipmentSlot.CHEST).getItem();
        Item legs = player.getItemBySlot(EquipmentSlot.LEGS).getItem();
        Item feet = player.getItemBySlot(EquipmentSlot.FEET).getItem();

        if (head == ModItems.BLAZEBLOOM_HELMET.get() &&
                chest == ModItems.BLAZEBLOOM_CHESTPLATE.get() &&
                legs == ModItems.BLAZEBLOOM_LEGGINGS.get() &&
                feet == ModItems.BLAZEBLOOM_BOOTS.get()) {

            player.addEffect(new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 40, 0, false, false, true));
        }
    }
}
