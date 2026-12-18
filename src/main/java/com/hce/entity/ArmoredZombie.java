package com.hce.entity;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.monster.Zombie;
import net.minecraft.world.level.Level;

public class ArmoredZombie extends Zombie {

    public ArmoredZombie(
        EntityType<? extends Zombie> type,
        Level level
    ) {
        super(type, level);
        this.setCanBreakDoors(true);
        this.xpReward = 12;
    }
}
