package com.hce.entity;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.monster.Zombie;
import net.minecraft.world.level.Level;

public class CryptKing extends Zombie {

    public CryptKing(
        EntityType<? extends Zombie> type,
        Level level
    ) {
        super(type, level);

        this.setCanBreakDoors(true);
        this.xpReward = 100;
    }
}
