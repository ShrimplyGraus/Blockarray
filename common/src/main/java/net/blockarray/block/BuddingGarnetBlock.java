package net.blockarray.block;

import net.blockarray.init.BlockInit;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.AmethystBlock;
import net.minecraft.world.level.block.AmethystClusterBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.BuddingAmethystBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.Fluids;

public class BuddingGarnetBlock extends AmethystBlock {

    private static final Direction[] DIRECTIONS = Direction.values();

    public BuddingGarnetBlock(BlockBehaviour.Properties properties) {
        super(properties);
    }

    @Override
    protected void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        if (random.nextInt(BuddingAmethystBlock.GROWTH_CHANCE) != 0) {
            return;
        }
        Direction direction = DIRECTIONS[random.nextInt(DIRECTIONS.length)];
        BlockPos growPos = pos.relative(direction);
        BlockState growState = level.getBlockState(growPos);
        Block nextStage = getNextStage(growState, direction);
        if (nextStage != null) {
            level.setBlockAndUpdate(growPos, nextStage.defaultBlockState().setValue(AmethystClusterBlock.FACING, direction).setValue(AmethystClusterBlock.WATERLOGGED, growState.getFluidState().is(Fluids.WATER)));
        }
    }

    private static Block getNextStage(BlockState state, Direction direction) {
        if (BuddingAmethystBlock.canClusterGrowAtState(state)) {
            return BlockInit.SMALL_GARNET_BUD;
        }
        if (isFacing(state, BlockInit.SMALL_GARNET_BUD, direction)) {
            return BlockInit.MEDIUM_GARNET_BUD;
        }
        if (isFacing(state, BlockInit.MEDIUM_GARNET_BUD, direction)) {
            return BlockInit.LARGE_GARNET_BUD;
        }
        if (isFacing(state, BlockInit.LARGE_GARNET_BUD, direction)) {
            return BlockInit.GARNET_CLUSTER;
        }
        return null;
    }

    private static boolean isFacing(BlockState state, Block block, Direction direction) {
        return state.is(block) && state.getValue(AmethystClusterBlock.FACING) == direction;
    }
}
