package com.b1gzeraa.mecha;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.projectile.Arrow;
import net.minecraft.world.entity.projectile.SmallFireball;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.network.chat.Component;

public final class MechaState {
    private static final String TAG = "B1GZERAA_MechaActive";
    private static final String CANNON_COOLDOWN = "B1GZERAA_CannonNextTick";
    private static final String MISSILE_COOLDOWN = "B1GZERAA_MissileNextTick";
    private static final int CANNON_COOLDOWN_TICKS = 8;
    private static final int MISSILE_COOLDOWN_TICKS = 40;
    private MechaState() {}

    public static boolean isActive(ServerPlayer player) { return player.getPersistentData().getBoolean(TAG); }

    public static void toggle(ServerPlayer player) {
        boolean next = !isActive(player);
        player.getPersistentData().putBoolean(TAG, next);
        if (next) {
            player.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 20 * 60 * 30, 1, false, false));
            player.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 20 * 60 * 30, 1, false, false));
            player.addEffect(new MobEffectInstance(MobEffects.JUMP, 20 * 60 * 30, 1, false, false));
            player.displayClientMessage(Component.literal("§b§lB1GZERAA MECHA §7— §aATIVADO"), true);
        } else {
            player.removeEffect(MobEffects.DAMAGE_RESISTANCE);
            player.removeEffect(MobEffects.MOVEMENT_SPEED);
            player.removeEffect(MobEffects.JUMP);
            player.displayClientMessage(Component.literal("§7Mecha desativado"), true);
        }
    }

    public static void fireCannon(ServerPlayer player) {
        if (!isActive(player)) { player.displayClientMessage(Component.literal("§cTransforme-se primeiro (R)."), true); return; }
        long now = player.level().getGameTime();
        long nextAllowed = player.getPersistentData().getLong(CANNON_COOLDOWN);
        if (now < nextAllowed) {
            player.displayClientMessage(Component.literal("§eCanhão recarregando..."), true);
            return;
        }
        player.getPersistentData().putLong(CANNON_COOLDOWN, now + CANNON_COOLDOWN_TICKS);
        Vec3 look = player.getLookAngle();
        Arrow arrow = new Arrow(player.level(), player);
        arrow.setPos(player.getEyePosition().add(look.scale(0.8)));
        arrow.setDeltaMovement(look.scale(2.8));
        arrow.setBaseDamage(8.0);
        arrow.setPierceLevel((byte) 1);
        player.level().addFreshEntity(arrow);
    }

    public static void fireMissile(ServerPlayer player) {
        if (!isActive(player)) { player.displayClientMessage(Component.literal("§cTransforme-se primeiro (R)."), true); return; }
        long now = player.level().getGameTime();
        long nextAllowed = player.getPersistentData().getLong(MISSILE_COOLDOWN);
        if (now < nextAllowed) {
            player.displayClientMessage(Component.literal("§eMíssil recarregando..."), true);
            return;
        }
        player.getPersistentData().putLong(MISSILE_COOLDOWN, now + MISSILE_COOLDOWN_TICKS);
        Vec3 look = player.getLookAngle();
        SmallFireball fireball = new SmallFireball(player.level(), player, look.x * 0.9, look.y * 0.9, look.z * 0.9);
        fireball.setPos(player.getEyePosition().add(look.scale(1.2)));
        player.level().addFreshEntity(fireball);
    }
}
