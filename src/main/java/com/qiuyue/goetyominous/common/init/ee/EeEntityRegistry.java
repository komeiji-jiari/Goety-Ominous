package com.qiuyue.goetyominous.common.init.ee;

import com.qiuyue.goetyominous.GoetyOminous;
import com.qiuyue.goetyominous.common.entities.ally.ee.BoofloAdolescentServant;
import com.qiuyue.goetyominous.common.entities.ally.ee.BoofloBabyServant;
import com.qiuyue.goetyominous.common.entities.ally.ee.BoofloServant;
import com.qiuyue.goetyominous.common.entities.ally.ee.PuffBugServant;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class EeEntityRegistry {

    private static final DeferredRegister<EntityType<?>> EE_ENTITIES =
            DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, GoetyOminous.MOD_ID);

    public static final RegistryObject<EntityType<PuffBugServant>> PUFF_BUG_SERVANT =
            EE_ENTITIES.register("puff_bug_servant",
                    () -> EntityType.Builder.<PuffBugServant>of((type, worldIn) -> new PuffBugServant(type, worldIn), MobCategory.MISC)
                            .sized(0.3F, 1.15F)
                            .setTrackingRange(8)
                            .build(GoetyOminous.MOD_ID + ":puff_bug_servant"));

    public static final RegistryObject<EntityType<BoofloServant>> BOOFLO_SERVANT =
            EE_ENTITIES.register("booflo_servant",
                    () -> EntityType.Builder.<BoofloServant>of((type, worldIn) -> new BoofloServant(type, worldIn), MobCategory.MISC)
                            .sized(1.3F, 1.3F)
                            .setTrackingRange(10)
                            .build(GoetyOminous.MOD_ID + ":booflo_servant"));

    public static final RegistryObject<EntityType<BoofloAdolescentServant>> BOOFLO_ADOLESCENT_SERVANT =
            EE_ENTITIES.register("booflo_adolescent_servant",
                    () -> EntityType.Builder.<BoofloAdolescentServant>of((type, worldIn) -> new BoofloAdolescentServant(type, worldIn), MobCategory.MISC)
                            .sized(0.8F, 0.7F)
                            .setTrackingRange(8)
                            .build(GoetyOminous.MOD_ID + ":booflo_adolescent_servant"));

    public static final RegistryObject<EntityType<BoofloBabyServant>> BOOFLO_BABY_SERVANT =
            EE_ENTITIES.register("booflo_baby_servant",
                    () -> EntityType.Builder.<BoofloBabyServant>of((type, worldIn) -> new BoofloBabyServant(type, worldIn), MobCategory.MISC)
                            .sized(0.375F, 0.325F)
                            .setTrackingRange(8)
                            .build(GoetyOminous.MOD_ID + ":booflo_baby_servant"));

    public static void register(IEventBus eventBus) {
        EE_ENTITIES.register(eventBus);
    }
}
