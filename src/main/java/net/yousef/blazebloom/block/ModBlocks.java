package net.yousef.blazebloom.block;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.material.MapColor;
import net.yousef.blazebloom.BlazeBloom;
import net.yousef.blazebloom.block.custom.BlazebloomCropBlock;
import net.yousef.blazebloom.block.custom.BlazebloomTorchBlock;
import net.yousef.blazebloom.block.custom.BlazebloomWallTorchBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModBlocks {
    public static final DeferredRegister<Block> BLOCKS =
            DeferredRegister.create(ForgeRegistries.BLOCKS, BlazeBloom.MOD_ID);
    public static final RegistryObject<Block> BLAZEBLOOM_TORCH = BLOCKS.register("blazebloom_torch",
            () -> new BlazebloomTorchBlock(
                    BlockBehaviour.Properties.of()
                            .mapColor(MapColor.WOOD)
                            .noCollission()
                            .instabreak()
                            .lightLevel(state -> 15)
                            .sound(SoundType.WOOD)
            )
    );

    public static final RegistryObject<Block> BLAZEBLOOM_WALL_TORCH = BLOCKS.register("wall_blazebloom_torch",
            () -> new BlazebloomWallTorchBlock(
                    BlockBehaviour.Properties.of()
                            .mapColor(MapColor.WOOD)
                            .noCollission()
                            .instabreak()
                            .lightLevel(state -> 15)
                            .sound(SoundType.WOOD)
                            .lootFrom(BLAZEBLOOM_TORCH)
            )
    );

    public static final RegistryObject<Block> BLAZEBLOOM_CROP = BLOCKS.register("blazebloom_crop",
            () -> new BlazebloomCropBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.PLANT)
                    .noCollission()
                    .randomTicks()
                    .instabreak())
    );

    public static void register() {}
}
