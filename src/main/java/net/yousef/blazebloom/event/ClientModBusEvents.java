package net.yousef.blazebloom.event;

import net.minecraft.client.renderer.ItemBlockRenderTypes;
import net.minecraft.client.renderer.RenderType;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.yousef.blazebloom.BlazeBloom;
import net.yousef.blazebloom.block.ModBlocks;

@Mod.EventBusSubscriber(modid = BlazeBloom.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ClientModBusEvents {
    @SubscribeEvent
    public static void registerRenderTypes(final FMLClientSetupEvent event) {
        event.enqueueWork(() -> {
            ItemBlockRenderTypes.setRenderLayer(ModBlocks.BLAZEBLOOM_CROP.get(), RenderType.cutout());
        });
    }
}
