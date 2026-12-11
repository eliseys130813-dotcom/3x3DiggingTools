
package com.example.mchwe.item;

import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.component.DataComponents;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.stats.Stats;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.DiggerItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.component.Tool;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.neoforged.neoforge.common.ItemAbilities;
import net.neoforged.neoforge.common.ItemAbility;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;


public class hammer extends DiggerItem {
    public hammer(Tier tier, Item.Properties p_42964_) {
        super(tier, BlockTags.MINEABLE_WITH_PICKAXE, p_42964_);
    }
    private static final Set<UUID> mining = new HashSet<>();
    public boolean canPerformAction(ItemStack stack, ItemAbility itemAbility) {
        return ItemAbilities.DEFAULT_PICKAXE_ACTIONS.contains(itemAbility);
    }
    public static Direction getTargetedFace(ServerPlayer player, BlockPos pos) {
        HitResult hit = player.pick(5.0, 0.0f, false);
        Direction face = null;
        if (hit instanceof BlockHitResult blockHit) {
            face = blockHit.getDirection();
        }
        return face;
    }



    @Override
    public boolean mineBlock(ItemStack stack, Level level, BlockState state, BlockPos pos, LivingEntity miningEntity) {
        Tool tool = (Tool) stack.get(DataComponents.TOOL);
        if (tool == null) {
            return false;
        } else {
            if (!level.isClientSide && state.getDestroySpeed(level, pos) != 0.0F && tool.damagePerBlock() > 0) {
                stack.hurtAndBreak(tool.damagePerBlock(), miningEntity, EquipmentSlot.MAINHAND);
            }
            int range = (3-1)/2;
            if (!miningEntity.isCrouching()) {

                if (miningEntity instanceof ServerPlayer player && !mining.contains(player.getUUID())) {
                    Direction direction = getTargetedFace(player, pos);
                    UUID uuid = player.getUUID();
                    if (direction == Direction.DOWN || direction == Direction.UP) {
                        try {
                            mining.add(uuid);
                            for (int i = -range; i <= range; i++) {
                                for (int j = -range; j <= range; j++) {
                                    //are calculated positions
                                    BlockPos pos1 = new BlockPos(pos.getX() + i, pos.getY(), pos.getZ() + j);
                                    BlockState state1 = level.getBlockState(pos1);
                                    //DESTRUCTING BLOCK AROUND
                                    if (!state1.is(Blocks.BEDROCK) && pos1 != pos || state1.is(Blocks.AIR) && pos1 != pos) {
                                        player.gameMode.destroyBlock(pos1);
                                    }
                                    stack.hurtAndBreak(1, ((LivingEntity)player), EquipmentSlot.MAINHAND);

                                }
                            }
                        }
                        finally {
                            mining.remove(uuid);
                        }
                    } else if (direction == Direction.NORTH || direction == Direction.SOUTH) {
                            try {
                                mining.add(uuid);
                                for (int i = -range; i <= range; i++) {
                                    for (int j = -range; j <= range; j++) {
                                        //are calculated positions
                                        BlockPos pos1 = new BlockPos(pos.getX() + i, pos.getY() + j, pos.getZ());
                                        BlockState state1 = level.getBlockState(pos1);
                                        //DESTRUCTING BLOCK AROUND
                                        if (!state1.is(Blocks.BEDROCK) && pos1 != pos || state1.is(Blocks.AIR) && pos1 != pos) {
                                            player.gameMode.destroyBlock(pos1);
                                        }
                                        stack.hurtAndBreak(1, ((LivingEntity)player), EquipmentSlot.MAINHAND);


                                    }
                                }

                            } finally {
                                mining.remove(uuid);
                            }
                    } else if (direction == Direction.EAST || direction == Direction.WEST) {
                        try {
                            mining.add(uuid);
                            for (int i = -range; i <= range; i++) {
                                for (int j = -range; j <= range; j++) {
                                    //are calculated positions
                                    BlockPos pos1 = new BlockPos(pos.getX(), pos.getY() + j, pos.getZ() + i);
                                    BlockState state1 = level.getBlockState(pos1);
                                    //DESTRUCTING BLOCK AROUND
                                    if (!state1.is(Blocks.BEDROCK) && pos1 != pos || state1.is(Blocks.AIR) && pos1 != pos) {
                                        player.gameMode.destroyBlock(pos1);
                                    }
                                    stack.hurtAndBreak(1, ((LivingEntity)player), EquipmentSlot.MAINHAND);

                                }
                            }
                        } finally {
                            mining.remove(uuid);
                        }
                    }
                }
            }
            return true;
        }
    }

    @Override
    public boolean canDisableShield(ItemStack stack, ItemStack shield, LivingEntity entity, LivingEntity attacker) {
        return true;
    }
}
