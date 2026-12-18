package com.hce.registry;

import com.hce.HardcoreEvolution;
import net.minecraft.world.item.Item;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItems {

    public static final DeferredRegister<Item> ITEMS =
        DeferredRegister.create(
            ForgeRegistries.ITEMS,
            HardcoreEvolution.MOD_ID
        );

    public static final RegistryObject<Item> STEEL_INGOT =
        ITEMS.register("steel_ingot",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> METAL_PARTS =
        ITEMS.register("metal_parts",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> REINFORCED_HANDLE =
        ITEMS.register("reinforced_handle",
            () -> new Item(new Item.Properties()));
}
