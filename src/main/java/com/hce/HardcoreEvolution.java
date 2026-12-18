package com.hce;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

import com.hce.registry.ModItems;
import com.hce.registry.ModEntities;

@Mod(HardcoreEvolution.MOD_ID)
public class HardcoreEvolution {

    public static final String MOD_ID = "hce";

    public HardcoreEvolution() {
        IEventBus bus =
            FMLJavaModLoadingContext.get().getModEventBus();

        ModItems.ITEMS.register(bus);
        ModEntities.ENTITIES.register(bus);
    }
}
