package com.qiuyue.goetyominous.common.items.ee;

import com.Polarice3.Goety.common.items.ServantSpawnEggItem;
import com.qiuyue.goetyominous.GoetyOminous;
import com.qiuyue.goetyominous.common.init.ee.EeEntityRegistry;
import com.qiuyue.goetyominous.common.magic.spells.ee.PuffSpell;
import net.minecraft.world.item.Item;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class EeItems {

    public static final DeferredRegister<Item> EE_ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, GoetyOminous.MOD_ID);

    public static final RegistryObject<Item> PUFF_FOCUS = EE_ITEMS.register("puff_focus",
            () -> new com.Polarice3.Goety.common.items.magic.MagicFocus(new PuffSpell()));

    public static final RegistryObject<ServantSpawnEggItem> PUFF_BUG_SERVANT_SPAWN_EGG =
            EE_ITEMS.register("puff_bug_servant_spawn_egg",
                    () -> new ServantSpawnEggItem(EeEntityRegistry.PUFF_BUG_SERVANT, 15660724, 16610303, egg()));

    public static final RegistryObject<ServantSpawnEggItem> BOOFLO_SERVANT_SPAWN_EGG =
            EE_ITEMS.register("booflo_servant_spawn_egg",
                    () -> new ServantSpawnEggItem(EeEntityRegistry.BOOFLO_SERVANT, 8143741, 16641190, egg()));

    public static Item.Properties egg() {
        return new Item.Properties();
    }

    public static void register(IEventBus eventBus) {
        EE_ITEMS.register(eventBus);
    }
}
