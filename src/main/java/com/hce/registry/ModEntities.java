package com.hce.registry;

import com.hce.HardcoreEvolution;
import com.hce.entity.ArmoredZombie;
import com.hce.entity.CryptKing;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModEntities {

    public static final DeferredRegister<EntityType<?» ENTITIES =
        DeferredRegister.create(
            ForgeRegistries.ENTITY_TYPES,
            HardcoreEvolution.MOD_ID
        );

    public static final RegistryObject<EntityType<ArmoredZombie»
        ARMORED_ZOMBIE = ENTITIES.register(
            "armored_zombie",
            () -> EntityType.Builder
                .of(ArmoredZombie::new, MobCategory.MONSTER)
                .sized(0.6F, 1.95F)
                .build("hce:armored_zombie")
        );

    public static final RegistryObject<EntityType<CryptKing»
        CRYPT_KING = ENTITIES.register(
            "crypt_king",
            () -> EntityType.Builder
                .of(CryptKing::new, MobCategory.MONSTER)
                .sized(1.2F, 3.0F)
                .build("hce:crypt_king")
        );
}
