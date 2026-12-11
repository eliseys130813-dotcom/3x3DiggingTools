package com.example.mchwe.item;

import com.example.mchwe.Tires.myTiers;
import com.example.mchwe.threexthreemod;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.item.DiggerItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.Tiers;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class items {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(threexthreemod.MODID);
    public static final DeferredItem<Item> HAMMER = ITEMS.register("hammer",
            () -> new hammer(myTiers.HAMMER_IRON, new Item.Properties()
                    .attributes(DiggerItem.createAttributes(Tiers.DIAMOND, 9.0F, -3.2F))
                    .durability(500)));
    public static final DeferredItem<Item> DIAMOND_HAMMER = ITEMS.register("diamond_hammer",
            () -> new hammer(myTiers.HAMMER_DIAMOND, new Item.Properties()
                    .attributes(DiggerItem.createAttributes(Tiers.DIAMOND, 9.0F, -3.2F))
                    .durability(3122)));
    public static final DeferredItem<Item> NETHERITE_HAMMER = ITEMS.register("netherite_hammer",
            () -> new hammer(myTiers.HAMMER_NETHERITE, new Item.Properties()
                    .attributes(DiggerItem.createAttributes(Tiers.NETHERITE, 9.0F, -3.2F))
                    .durability(4061)));
    public static final DeferredItem<Item> NETHERITE_SLEDGEHAMMER = ITEMS.register("netherite_sledgehammer",
            () -> new sledgehammer(myTiers.SLEDGEHAMMER_NETHERITE, new Item.Properties()
                    .attributes(DiggerItem.createAttributes(Tiers.NETHERITE, 9.0F, -3.2F))
                    .durability(4061)));
    public static final DeferredItem<Item> BIG_SHOVEL = ITEMS.register("big_shovel",
            () -> new big_shovel(myTiers.SHOVEL_IRON, new Item.Properties()));

    public static final DeferredItem<Item> BIG_DIAMOND_SHOVEL = ITEMS.register("big_diamond_shovel",
            () -> new big_shovel(myTiers.SHOVEL_DIAMOND, new Item.Properties()));

    public static final DeferredItem<Item> BIG_NETHERITE_SHOVEL = ITEMS.register("big_netherite_shovel",
            () -> new big_shovel(myTiers.SHOVEL_NETHERITE, new Item.Properties()));
    public static final DeferredItem<Item> LARGE_NETHERITE_SHOVEL = ITEMS.register("large_netherite_shovel",
            () -> new large_shovel(myTiers.LARGE_SHOVEL_NETHERITE, new Item.Properties()));
    public static final DeferredItem<Item> PLACER3X3 = null;//ITEMS.register("3x3placer",
            //() -> new PlaceRangeXRange(new Item.Properties().durability(3000)));
    public static final DeferredItem<Item> PLACER5X5 = null;//ITEMS.register("5x5placer",
            //() -> new PlaceRangeXRange(new Item.Properties().durability(25000)));
    public static final  DeferredItem<Item> AXE = ITEMS.register("big_axe",
                    () -> new big_Axe(myTiers.AXE, BlockTags.MINEABLE_WITH_AXE, new Item.Properties()));
    public static final  DeferredItem<Item> DIAMOND_AXE = ITEMS.register("big_diamond_axe",
            () -> new big_Axe(myTiers.DIAMOND_AXE, BlockTags.MINEABLE_WITH_AXE, new Item.Properties()));
    public static final  DeferredItem<Item> NETHERITE_AXE = ITEMS.register("big_netherite_axe",
            () -> new big_Axe(myTiers.NETHERITE_AXE, BlockTags.MINEABLE_WITH_AXE, new Item.Properties()));
    public static final DeferredItem<Item> HOE = ITEMS.register("big_hoe",
            () -> new big_hoe(myTiers.HOE, new Item.Properties()));
    public static final DeferredItem<Item> DIAMOND_HOE = ITEMS.register("big_diamond_hoe",
            () -> new big_hoe(myTiers.HOE_DIAMOND, new Item.Properties()));
    public static final DeferredItem<Item> NETHERITE_HOE = ITEMS.register("big_netherite_hoe",
            () -> new big_hoe(myTiers.HOE_NETHERITE, new Item.Properties()));

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
