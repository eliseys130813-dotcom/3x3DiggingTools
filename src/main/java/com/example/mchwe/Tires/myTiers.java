package com.example.mchwe.Tires;

import net.minecraft.world.item.Tier;
import net.minecraft.world.item.Tiers;
import net.neoforged.neoforge.common.SimpleTier;

public class myTiers {

    public static final Tier HAMMER_IRON = new SimpleTier(
            Tiers.IRON.getIncorrectBlocksForDrops(),
            Tiers.IRON.getUses()*2,
            6.0F,
            10F,
            14,
            Tiers.IRON::getRepairIngredient
    );
    public static final Tier HAMMER_DIAMOND = new SimpleTier(
            Tiers.DIAMOND.getIncorrectBlocksForDrops(),
            Tiers.DIAMOND.getUses()*2,
            6.0F,
            10F,
            14,
            Tiers.DIAMOND::getRepairIngredient // Чем чинится
    );
    public static final Tier HAMMER_NETHERITE = new SimpleTier(
            Tiers.NETHERITE.getIncorrectBlocksForDrops(),
            Tiers.NETHERITE.getUses()*2,
            6.0F,
            11F,
            14,
            Tiers.NETHERITE::getRepairIngredient
    );
    public static final Tier SHOVEL_IRON = new SimpleTier(
            Tiers.IRON.getIncorrectBlocksForDrops(),
            Tiers.IRON.getUses()*3,
            Tiers.IRON.getSpeed(),
            10F,
            14,
            Tiers.IRON::getRepairIngredient
    );
    public static final Tier SLEDGEHAMMER_NETHERITE = new SimpleTier(
            Tiers.NETHERITE.getIncorrectBlocksForDrops(),
            Tiers.NETHERITE.getUses()*4,
            7.0F,
            13F,
            14,
            Tiers.NETHERITE::getRepairIngredient
    );
    public static final Tier SHOVEL_DIAMOND = new SimpleTier(
            Tiers.DIAMOND.getIncorrectBlocksForDrops(),
            Tiers.DIAMOND.getUses()*3,
            Tiers.DIAMOND.getSpeed(),
            13F,
            14,
            Tiers.DIAMOND::getRepairIngredient
    );
    public static final Tier SHOVEL_NETHERITE = new SimpleTier(
            Tiers.NETHERITE.getIncorrectBlocksForDrops(),
            Tiers.NETHERITE.getUses()*3,
            Tiers.NETHERITE.getSpeed(),
            15F,
            14,
            Tiers.NETHERITE::getRepairIngredient
    );
    public static final Tier LARGE_SHOVEL_NETHERITE = new SimpleTier(
            Tiers.NETHERITE.getIncorrectBlocksForDrops(),
            Tiers.NETHERITE.getUses()*4,
            Tiers.NETHERITE.getSpeed(),
            20F,
            14,
            Tiers.NETHERITE::getRepairIngredient
    );
    public static final Tier AXE = new SimpleTier(
            Tiers.IRON.getIncorrectBlocksForDrops(),
            Tiers.IRON.getUses()*9,
            Tiers.IRON.getSpeed(),
            10F,
            14,
            Tiers.IRON::getRepairIngredient
    );
    public static final Tier DIAMOND_AXE = new SimpleTier(
            Tiers.IRON.getIncorrectBlocksForDrops(),
            Tiers.DIAMOND.getUses()*50,
            Tiers.DIAMOND.getSpeed(),
            21F,
            14,
            Tiers.DIAMOND::getRepairIngredient
    );
    public static final Tier NETHERITE_AXE = new SimpleTier(
            Tiers.NETHERITE.getIncorrectBlocksForDrops(),
            Tiers.NETHERITE.getUses()*100,
            Tiers.NETHERITE.getSpeed(),
            10F,
            14,
            Tiers.NETHERITE::getRepairIngredient
    );
    public static final Tier HOE = new SimpleTier(
            Tiers.IRON.getIncorrectBlocksForDrops(),
            Tiers.IRON.getUses()*9,
            Tiers.IRON.getSpeed(),
            10F,
            14,
            Tiers.IRON::getRepairIngredient
    );
    public static final Tier HOE_DIAMOND = new SimpleTier(
            Tiers.DIAMOND.getIncorrectBlocksForDrops(),
            Tiers.DIAMOND.getUses()*9,
            Tiers.DIAMOND.getSpeed(),
            10F,
            14,
            Tiers.DIAMOND::getRepairIngredient
    );
    public static final Tier HOE_NETHERITE = new SimpleTier(
            Tiers.NETHERITE.getIncorrectBlocksForDrops(),
            Tiers.NETHERITE.getUses()*9,
            Tiers.NETHERITE.getSpeed(),
            10F,
            14,
            Tiers.NETHERITE::getRepairIngredient
    );
}
