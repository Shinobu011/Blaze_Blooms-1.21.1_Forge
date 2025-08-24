package net.yousef.blazebloom.item;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.registries.DeferredRegister;

public class ModCreativeModeTabs {

    public static final DeferredRegister<CreativeModeTab> CREATIVE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, "blazebloom");

    public static ResourceKey<CreativeModeTab> BLAZEBLOOM_TAB_KEY;

    public static void registerTabs() { BLAZEBLOOM_TAB_KEY = ResourceKey.create(Registries.CREATIVE_MODE_TAB, ResourceLocation.tryParse("blazebloom:blazebloom_tab"));

        CREATIVE_TABS.register("blazebloom_tab", () ->
                CreativeModeTab.builder()
                        .title(Component.literal("Blazebloom"))
                        .icon(() -> new ItemStack(ModItems.BLAZEBLOOM_STEW.get()))
                        .displayItems((displayParams, output) -> {
                            output.accept(ModItems.BLAZEBLOOM_STEW.get());
                            output.accept(ModItems.BLAZEBLOOM_PETALS.get());
                            output.accept(ModItems.BLAZEBLOOM_SEEDS.get());
                            output.accept(ModItems.BLAZEBLOOM_INGOT.get());
                            output.accept(ModItems.BLAZEBLOOM_COAL.get());
                            output.accept(ModItems.BLAZEBLOOM_TORCH.get());
                            output.accept(ModItems.BLAZEBLOOM_WAND.get());
                            output.accept(ModItems.BLAZEBLOOM_HELMET.get());
                            output.accept(ModItems.BLAZEBLOOM_CHESTPLATE.get());
                            output.accept(ModItems.BLAZEBLOOM_LEGGINGS.get());
                            output.accept(ModItems.BLAZEBLOOM_BOOTS.get());
                        })
                        .build()
        );
    }
}
