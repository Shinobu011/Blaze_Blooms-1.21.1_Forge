package net.yousef.blazebloom.block.custom;

import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.TorchBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.joml.Vector3f;

public class BlazebloomTorchBlock extends TorchBlock {

    public BlazebloomTorchBlock(Properties properties) {
        super(ParticleTypes.FLAME, properties);
    }

    @Override
    public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource random) {
        super.animateTick(state, level, pos, random);

        double x = pos.getX() + 0.5D;
        double y = pos.getY() + 0.7D;
        double z = pos.getZ() + 0.5D;

        for (int i = 0; i < 3; i++) {
            double offsetX = (random.nextDouble() - 0.5) * 0.2;
            double offsetY = random.nextDouble() * 0.1;
            double offsetZ = (random.nextDouble() - 0.5) * 0.2;

            level.addParticle(ParticleTypes.END_ROD, x + offsetX, y + offsetY, z + offsetZ, 0, 0.01, 0);
        }

        level.addParticle(
                new DustParticleOptions(new Vector3f(1.0F, 0.3F, 0.0F), 1.5F),
                x, y + 0.1, z,
                0.0D, 0.0D, 0.0D
        );
    }
}
