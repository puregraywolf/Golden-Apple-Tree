package com.puregraywolf.goldenappletree.worldgen;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.sounds.AmbientLeavesBlockSoundPlayer;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import com.puregraywolf.goldenappletree.block.ModBlocks;

import java.util.HashSet;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Set;

public class GoldenLeavesBlock extends LeavesBlock {

  public GoldenLeavesBlock(BlockBehaviour.Properties properties) {
    super(AmbientLeavesBlockSoundPlayer.of(
        BuiltInRegistries.SOUND_EVENT.get(SoundEvents.LEAF_LITTER_STEP.location()).orElseThrow(),
        BlockTags.LEAVES), properties);
  }

  @Override
  public void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
    // Check if leaf is too far from any log
    if (!isNearLog(level, pos)) {
      dropResources(state, level, pos);
      level.removeBlock(pos, false);
    }
  }

  @Override
  public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource random) {
    // Spawn falling leaf animation using PALE_OAK_LEAVES particle
    if (random.nextInt(100) == 0) {
      double x = (double) pos.getX() + random.nextDouble();
      double y = (double) pos.getY() - 0.0625;
      double z = (double) pos.getZ() + random.nextDouble();

      level.addParticle(ParticleTypes.PALE_OAK_LEAVES, x, y, z, 0.0, 0.0, 0.0);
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
