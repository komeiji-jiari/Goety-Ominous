package com.qiuyue.goetyominous.compat.curios;

import com.qiuyue.goetyominous.common.items.ModItems;
import net.minecraft.world.item.Item;
import net.minecraftforge.fml.InterModComms;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.event.lifecycle.InterModEnqueueEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import top.theillusivec4.curios.api.CuriosApi;
import top.theillusivec4.curios.api.SlotTypeMessage;
import top.theillusivec4.curios.api.type.capability.ICurioItem;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

@SuppressWarnings("all")
public class CuriosIntegration {

    private static final List<Supplier<? extends Item>> COMPAT_CURIOS = new ArrayList<>();

    public static void registerCompatCurio(Supplier<? extends Item> item) {
        COMPAT_CURIOS.add(item);
    }

    public void setup(FMLCommonSetupEvent event) {
        FMLJavaModLoadingContext.get().getModEventBus().addListener(this::enqueueIMC);
        event.enqueueWork(CuriosIntegration::registerCurios);
    }

    private void enqueueIMC(InterModEnqueueEvent event) {
        Supplier<top.theillusivec4.curios.api.SlotTypeMessage> messageSupplier =
                () -> new top.theillusivec4.curios.api.SlotTypeMessage.Builder("charm").build();
        InterModComms.sendTo("curios", top.theillusivec4.curios.api.SlotTypeMessage.REGISTER_TYPE, messageSupplier);
        InterModComms.sendTo("curios", SlotTypeMessage.REGISTER_TYPE,
                () -> new SlotTypeMessage.Builder("back").build());
    }

    public static void registerCurios() {
        CuriosApi.registerCurio(ModItems.DARK_ANKH.get(), (ICurioItem) ModItems.DARK_ANKH.get());
        CuriosApi.registerCurio(ModItems.NETHER_ETERNAL_CAULDRON.get(),
                (ICurioItem) ModItems.NETHER_ETERNAL_CAULDRON.get());
        CuriosApi.registerCurio(ModItems.FUNGUS_PACK.get(), (ICurioItem) ModItems.FUNGUS_PACK.get());
        COMPAT_CURIOS.forEach(item ->
                CuriosApi.registerCurio(item.get(), (ICurioItem) item.get()));
    }
}
