package com.hce.weapon;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.level.Level;

public class FirearmItem extends Item {

    private final int damage;
    private final int cooldown;

    public FirearmItem(
        Properties properties,
        int damage,
        int cooldown
    ) {
        super(properties);
        this.damage = damage;
        this.cooldown = cooldown;
    }

    @id86240433 (@Override)
    public InteractionResultHolder<ItemStack> use(
        Level level,
        Player player,
        InteractionHand hand
    ) {
        ItemStack stack = player.getItemInHand(hand);

        if (!player.getCooldowns().isOnCooldown(this)) {
            if (!level.isClientSide) {
                player.getCooldowns().addCooldown(
                    this, cooldown
                );
            }
        }

        return InteractionResultHolder.sidedSuccess(
            stack, level.isClientSide
        );
    }
}
