package com.puregraywolf.goldenappletree.worldgen;

import com.puregraywolf.goldenappletree.block.ModBlocks;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;

import java.util.HashSet;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Set;

public class GoldenLeavesBlock extends Block {

  public GoldenLeavesBlock(BlockBehaviour.Properties properties) {
    super(properties);
  }

  @Override
  public boolean isRandomlyTicking(BlockState state) {
    return true;
  }

  @Override
  public void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
    // Check if leaf is too far from any log
    if (!isNearLog(level, pos)) {
      dropResources(state, level, pos);
      level.removeBlock(pos, false);
    }
  }

  private boolean isNearLog(ServerLevel level, BlockPos pos) {
    // BFS to find nearest golden oak log within 48 blocks
    Queue<BlockPos> queue = new LinkedList<>();
    queue.add(pos);
    Set<BlockPos> visited = new HashSet<>();
    visited.add(pos);

    int distance = 0;
    while (!queue.isEmpty() && distance < 48) {
      distance++;
      int size = queue.size();
      for (int i = 0; i < size; i++) {
        BlockPos current = queue.poll();
        for (Direction direction : Direction.values()) {
          BlockPos neighbor = current.relative(direction);
          if (!visited.contains(neighbor)) {
            visited.add(neighbor);
            BlockState neighborState = level.getBlockState(neighbor);
            if (neighborState.getBlock() == ModBlocks.GOLDEN_OAK_LOG) {
              return true;
            }
            if (neighborState.getBlock() == this) {
              queue.add(neighbor);
            }
          }
        }
      }
    }
    return false;
  }
}
