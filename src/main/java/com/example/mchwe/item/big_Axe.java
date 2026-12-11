package com.example.mchwe.item;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.TagKey;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.DiggerItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import org.jetbrains.annotations.NotNull;

import java.util.*;

public class big_Axe extends DiggerItem {
    public big_Axe(Tier tier, TagKey<Block> blocks, Properties properties) {
        super(tier, blocks, properties);
    }
    private final Set<UUID> mining = new HashSet<>();

    public static Direction getTargetedFace(Player player, BlockPos pos) {
        HitResult hit = player.pick(5.0, 0.0f, false);
        Direction face = null;
        if (hit instanceof BlockHitResult blockHit) {
            face = blockHit.getDirection();
        }
        return face;
    }
    
    @Override
    public boolean mineBlock(ItemStack stack, Level level, BlockState state, BlockPos pos, LivingEntity miningEntity) {

        if (!miningEntity.isCrouching()) {
            if (miningEntity instanceof ServerPlayer player) {
                UUID uuid = player.getUUID();
                if (mining.add(uuid)) {
                    {
                        try {
                            List<BlockPos> logs = new ArrayList<>();
                            List<BlockPos> leaves = new ArrayList<>();
                            Tree tree = new Tree(logs, leaves, player, pos, level);
                            tree.findTree();
                            tree.Break();
                        } finally {
                            mining.remove(uuid);
                        }
                    }
                }
            }
        }
        return super.mineBlock(stack, level, state, pos, miningEntity);
    }


    @Override
    public InteractionResult useOn(UseOnContext context) {
        Level level = context.getLevel();
        if (level.isClientSide) {
            return InteractionResult.SUCCESS;
        }
        if (!(context.getPlayer() instanceof ServerPlayer player)) {
            return InteractionResult.PASS;
        }
        BlockPos pos = context.getClickedPos();
        if (!level.getBlockState(pos).is(net.minecraft.tags.BlockTags.LOGS)) {
            return InteractionResult.PASS;
        }
        Tree tree = new Tree(new ArrayList<>(), new ArrayList<>(), player, pos, level);
        tree.findTree();
        tree.stripLogs();
        return InteractionResult.SUCCESS;
    }


    @Override
    public boolean canDisableShield(ItemStack stack, ItemStack shield, LivingEntity entity, LivingEntity attacker) {
        return true;
    }
}
