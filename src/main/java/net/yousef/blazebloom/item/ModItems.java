package net.yousef.blazebloom.item;

import net.minecraft.core.Direction;
import net.minecraft.world.item.*;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.yousef.blazebloom.BlazeBloom;
import net.yousef.blazebloom.block.ModBlocks;
import net.yousef.blazebloom.item.custom.BlazebloomStewItem;
import net.yousef.blazebloom.item.custom.BlazebloomWandItem;

public class ModItems {

    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, BlazeBloom.MOD_ID);

    public static final RegistryObject<Item> BLAZEBLOOM_STEW = ITEMS.register("blazebloom_stew",
            () -> new BlazebloomStewItem(
                    new Item.Properties().food(ModFoodProperties.BLAZEBLOOM_STEW).stacksTo(16)
            ));

    public static final RegistryObject<Item> BLAZEBLOOM_PETALS = ITEMS.register("blazebloom_petals",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> BLAZEBLOOM_SEEDS = ITEMS.register("blazebloom_seeds",
            () -> new ItemNameBlockItem(ModBlocks.BLAZEBLOOM_CROP.get(), new Item.Properties()));

    public static final RegistryObject<Item> BLAZEBLOOM_INGOT = ITEMS.register("blazebloom_ingot",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> BLAZEBLOOM_COAL = ITEMS.register("blazebloom_coal",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> BLAZEBLOOM_TORCH = ITEMS.register("blazebloom_torch",
            () -> new StandingAndWallBlockItem(
                    ModBlocks.BLAZEBLOOM_TORCH.get(),
                    ModBlocks.BLAZEBLOOM_WALL_TORCH.get(),
                    new Item.Properties(),
                    Direction.UP
            ));

    public static final RegistryObject<Item> BLAZEBLOOM_WAND = ITEMS.register("blazebloom_wand",
            () -> new BlazebloomWandItem(new Item.Properties().stacksTo(1)));

    public static final RegistryObject<Item> BLAZEBLOOM_HELMET = ITEMS.register("blazebloom_helmet",
            () -> new ArmorItem(ModArmorMaterials.BLAZEBLOOM_HOLDER, ArmorItem.Type.HELMET, new Item.Properties().stacksTo(1)));

    public static final RegistryObject<Item> BLAZEBLOOM_CHESTPLATE = ITEMS.register("blazebloom_chestplate",
            () -> new ArmorItem(ModArmorMaterials.BLAZEBLOOM_HOLDER, ArmorItem.Type.CHESTPLATE, new Item.Properties().stacksTo(1)));

    public static final RegistryObject<Item> BLAZEBLOOM_LEGGINGS = ITEMS.register("blazebloom_leggings",
            () -> new ArmorItem(ModArmorMaterials.BLAZEBLOOM_HOLDER, ArmorItem.Type.LEGGINGS, new Item.Properties().stacksTo(1)));

    public static final RegistryObject<Item> BLAZEBLOOM_BOOTS = ITEMS.register("blazebloom_boots",
            () -> new ArmorItem(ModArmorMaterials.BLAZEBLOOM_HOLDER, ArmorItem.Type.BOOTS, new Item.Properties().stacksTo(1)));

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
