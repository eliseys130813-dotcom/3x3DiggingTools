package com.example.mchwe.item;

import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.entity.vault.VaultBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.registries.datamaps.builtin.NeoForgeDataMaps;
import net.neoforged.neoforge.registries.datamaps.builtin.Strippable;
import net.minecraft.client.multiplayer.ClientLevel;

import javax.swing.text.StyledEditorKit;
import java.util.*;

public class Tree {
    List<BlockPos> logs;
    List<BlockPos> leaves;

    BlockPos posOfStart;
    ServerPlayer player;
    Level level;

    public Tree(List<BlockPos> logs, List<BlockPos> leaves, ServerPlayer player, BlockPos posOfStart, Level level) {
        this.logs = logs;
        this.leaves = leaves;

        this.player = player;
        this.posOfStart = posOfStart;
        this.level = level;
    }

    public static List<BlockPos> findLogs(Level level, BlockPos start, int maxBlocks) {
        Set<BlockPos> visited = new HashSet<>();
        List<BlockPos> result = new ArrayList<>();
        Queue<BlockPos> queue = new ArrayDeque<>();

        final int[][] OFFSETS = {
                {0, 1, 0},
                {0, 0, -1}, {0, 0, 1}, {-1, 0, 0}, {1, 0, 0},
                {-1, 0, -1}, {1, 0, -1}, {-1, 0, 1}, {1, 0, 1}
        };

        if (!level.getBlockState(start).is(BlockTags.LOGS)) {
            return result;
        }

        visited.add(start);
        result.add(start);
        queue.add(start);

        while (!queue.isEmpty()) {
            if (result.size() >= maxBlocks) break;

            BlockPos current = queue.poll();

            for (int[] off : OFFSETS) {
                BlockPos next = current.offset(off[0], off[1], off[2]);

                if (visited.contains(next)) continue;

                BlockState state = level.getBlockState(next);
                if (!state.is(BlockTags.LOGS)) continue;

                visited.add(next);
                result.add(next);
                queue.add(next);
            }
        }

        return result;
    }

    public static List<BlockPos> findLeaves(Level level, List<BlockPos> logs, int maxBlocks) {
        Set<BlockPos> visited = new HashSet<>();
        List<BlockPos> result = new ArrayList<>();
        Queue<BlockPos> queue = new ArrayDeque<>();

        final int[][] OFFSETS = {

                {0, 1, 0}, {0, -1, 0},

                {0, 0, -1}, {0, 0, 1}, {-1, 0, 0}, {1, 0, 0},

                {-1, 0, -1}, {1, 0, -1}, {-1, 0, 1}, {1, 0, 1},

                {-1, 1, 0}, {1, 1, 0}, {0, 1, -1}, {0, 1, 1},
                {-1, -1, 0}, {1, -1, 0}, {0, -1, -1}, {0, -1, 1},

                {-1, 1, -1}, {1, 1, -1}, {-1, 1, 1}, {1, 1, 1},
                {-1, -1, -1}, {1, -1, -1}, {-1, -1, 1}, {1, -1, 1}
        };

        // Сидим очередь: все листья, соседние с любым логом
        for (BlockPos log : logs) {
            for (int[] off : OFFSETS) {
                BlockPos next = log.offset(off[0], off[1], off[2]);
                if (visited.contains(next)) continue;
                if (!level.getBlockState(next).is(BlockTags.LEAVES)) continue;

                visited.add(next);
                result.add(next);
                queue.add(next);
            }
        }


        while (!queue.isEmpty() && result.size() < maxBlocks) {
            BlockPos current = queue.poll();

            for (int[] off : OFFSETS) {
                BlockPos next = current.offset(off[0], off[1], off[2]);

                if (visited.contains(next)) continue;

                BlockState state = level.getBlockState(next);
                if (!state.is(BlockTags.LEAVES)) continue;

                visited.add(next);
                result.add(next);
                queue.add(next);
            }
        }

        return result;
    }

    public void findTree() {
        BlockPos pos = posOfStart;
        logs = findLogs(level, pos, 256);
        leaves = findLeaves(level, logs, 256);
    }
    private static <T extends Comparable<T>> BlockState copyProperty(
            BlockState source,
            BlockState target,
            net.minecraft.world.level.block.state.properties.Property<T> property
    ) {
        return target.setValue(property, source.getValue(property));
    }
    public void stripLogs() {
        if (!(level instanceof ServerLevel serverLevel)) {
            return;
        }

        for (BlockPos pos : logs) {
            BlockState state = serverLevel.getBlockState(pos);

            // Получаем соответствие обычного блока обтёсанному
            Strippable strippable = state.getBlock()
                    .builtInRegistryHolder()
                    .getData(NeoForgeDataMaps.STRIPPABLES);

            if (strippable == null) {
                continue;
            }

            // Получаем обтёсанный блок
            Block strippedBlock = strippable.strippedBlock();

            // Сохраняем свойства исходного блока, если они есть у нового
            BlockState strippedState = strippedBlock.defaultBlockState();

            for (var property : state.getProperties()) {
                if (strippedState.hasProperty(property)) {
                    strippedState = copyProperty(state, strippedState, property);
                }
            }

            serverLevel.setBlock(
                    pos,
                    strippedState,
                    Block.UPDATE_ALL
            );
        }
    }

    public void Break() {
        for (BlockPos log : logs) {
            player.gameMode.destroyBlock(log);
        }
        for (BlockPos leaf : leaves) {
            player.gameMode.destroyBlock(leaf);
        }

    }

}
