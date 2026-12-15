
package com.billabil.veinminer;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.player.PlayerBlockBreakEvents;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

import java.util.ArrayDeque;
import java.util.HashSet;
import java.util.Set;

public class BillsVeinMiner implements ModInitializer {

    private static final String MOD_ID = "veinminer_xd";

    @Override
    public void onInitialize() {
        PlayerBlockBreakEvents.AFTER.register(
            (world, player, pos, state, blockEntity) -> {
                if (world.isClient || !(player instanceof ServerPlayerEntity serverPlayer)) {
                    return;
                }

                if (!isOre(state)) return;

                mineVein(world, serverPlayer, pos, state);
            }
        );
    }

    private static boolean isOre(BlockState state) {
        Block block = state.getBlock();

        return block == Blocks.COAL_ORE
            || block == Blocks.DEEPSLATE_COAL_ORE
            || block == Blocks.IRON_ORE
            || block == Blocks.DEEPSLATE_IRON_ORE
            || block == Blocks.GOLD_ORE
            || block == Blocks.DEEPSLATE_GOLD_ORE
            || block == Blocks.COPPER_ORE
            || block == Blocks.DEEPSLATE_COPPER_ORE
            || block == Blocks.REDSTONE_ORE
            || block == Blocks.DEEPSLATE_REDSTONE_ORE
            || block == Blocks.LAPIS_ORE
            || block == Blocks.DEEPSLATE_LAPIS_ORE
            || block == Blocks.DIAMOND_ORE
            || block == Blocks.DEEPSLATE_DIAMOND_ORE
            || block == Blocks.EMERALD_ORE
            || block == Blocks.DEEPSLATE_EMERALD_ORE
            || block == Blocks.NETHER_GOLD_ORE
            || block == Blocks.NETHER_QUARTZ_ORE
            || block == Blocks.ANCIENT_DEBRIS;
    }

    private void mineVein(World world, ServerPlayerEntity player,
                          BlockPos origin, BlockState originalState) {

        ArrayDeque<BlockPos> queue = new ArrayDeque<>();
        Set<BlockPos> visited = new HashSet<>();

        queue.add(origin.toImmutable());
        visited.add(origin.toImmutable());

        while (!queue.isEmpty()) {
            BlockPos current = queue.removeFirst();

            for (BlockPos offset : BlockPos.iterate(
                    current.add(-1, -1, -1),
                    current.add(1, 1, 1))) {

                BlockPos target = offset.toImmutable();

                if (!visited.add(target)) continue;

                BlockState targetState = world.getBlockState(target);

                if (targetState.getBlock() != originalState.getBlock()) {
                    continue;
                }

                queue.addLast(target);

                ItemStack tool = player.getMainHandStack();

                var drops = Block.getDroppedStacks(
                    targetState,
                    (net.minecraft.server.world.ServerWorld) world,
                    target,
                    world.getBlockEntity(target),
                    player,
                    tool
                );

                world.breakBlock(target, false, player);

                for (ItemStack drop : drops) {
                    if (!player.getInventory().insertStack(drop)) {
                        Block.dropStack(world, target, drop);
                    }
                }
            }
        }
    }
          }
      
