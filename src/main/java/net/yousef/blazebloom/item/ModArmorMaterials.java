package net.yousef.blazebloom.item;

import net.minecraft.core.Holder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.crafting.Ingredient;

import java.util.List;
import java.util.Map;

public class ModArmorMaterials {

    public static final ArmorMaterial BLAZEBLOOM = new ArmorMaterial(
            Map.of(
                    ArmorItem.Type.HELMET, 2,
                    ArmorItem.Type.CHESTPLATE, 6,
                    ArmorItem.Type.LEGGINGS, 5,
                    ArmorItem.Type.BOOTS, 2
            ),
            9,
            SoundEvents.ARMOR_EQUIP_IRON,
            () -> Ingredient.of(ModItems.BLAZEBLOOM_INGOT.get()),
            List.of(
                    new ArmorMaterial.Layer(ResourceLocation.tryParse("blazebloom:layer1"))
            ),
            0.0f,
            0.0f
    );

    public static final Holder<ArmorMaterial> BLAZEBLOOM_HOLDER = Holder.direct(BLAZEBLOOM);
}
