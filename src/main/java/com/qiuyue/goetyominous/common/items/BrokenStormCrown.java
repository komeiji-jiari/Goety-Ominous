package com.qiuyue.goetyominous.common.items;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;

public class BrokenStormCrown extends Item {
    public BrokenStormCrown() {
        super(new Properties()
                .rarity(Rarity.UNCOMMON)
                .stacksTo(1));
    }
}

