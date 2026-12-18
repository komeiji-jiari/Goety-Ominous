package com.qiuyue.goetyominous.compat.ee;

import com.qiuyue.goetyominous.common.init.CompatItemSource;
import com.qiuyue.goetyominous.common.items.ee.EeItems;
import net.minecraft.world.item.Item;
import net.minecraftforge.registries.DeferredRegister;

public class EeCompatItems implements CompatItemSource {

    @Override
    public DeferredRegister<Item> registry() {
        return EeItems.EE_ITEMS;
    }
}
