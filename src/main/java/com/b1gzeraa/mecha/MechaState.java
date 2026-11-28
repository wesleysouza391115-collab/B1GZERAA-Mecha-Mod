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

    public static boolean isActive(ServerPlayer player) {
        return player.getVehicle() instanceof MechaEntity;
    }

    public static void toggle(ServerPlayer player) {
        if (player.getVehicle() instanceof MechaEntity current) {
            player.stopRiding();
            current.discard();
            player.getPersistentData().putBoolean(TAG, false);
            player.removeEffect(MobEffects.DAMAGE_RESISTANCE);
            player.removeEffect(MobEffects.MOVEMENT_SPEED);
            player.removeEffect(MobEffects.JUMP);
            player.displayClientMessage(Component.literal("§7B1GZERAA Mecha desativado"), true);
            return;
        }

        MechaEntity mecha = MechaEntities.MECHA.get().create(player.level());
        if (mecha == null) {
            player.displayClientMessage(Component.literal("§cNão foi possível criar o mecha."), true);
            return;
        }
        mecha.moveTo(player.getX(), player.getY(), player.getZ(), player.getYRot(), 0.0F);
        mecha.setHealth(mecha.getMaxHealth());
        player.level().addFreshEntity(mecha);
        if (player.startRiding(mecha, true)) {
            player.getPersistentData().putBoolean(TAG, true);
            player.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 20 * 60 * 30, 1, false, false));
            player.displayClientMessage(Component.literal("§c§lB1GZERAA MECHA §7— §aROBÔ ATIVADO"), true);
        } else {
            mecha.discard();
            player.displayClientMessage(Component.literal("§cNão foi possível entrar no mecha."), true);
        }
    }

    public static void fireCannon(ServerPlayer player) {
        if (!isActive(player)) { player.displayClientMessage(Component.literal("§cEntre no mecha primeiro (R)."), true); return; }
        long now = player.level().getGameTime();
        long nextAllowed = player.getPersistentData().getLong(CANNON_COOLDOWN);
        if (now < nextAllowed) {
            player.displayClientMessage(Component.literal("§eCanhão recarregando..."), true);
            return;
        }
        player.getPersistentData().putLong(CANNON_COOLDOWN, now + CANNON_COOLDOWN_TICKS);
        MechaEntity mecha = (MechaEntity) player.getVehicle();
        Vec3 look = mecha.getLookAngle();
        Arrow arrow = new Arrow(player.level(), player);
        arrow.setPos(mecha.position().add(look.scale(1.5D)).add(0, 2.0D, 0));
        arrow.setDeltaMovement(look.scale(3.4D));
        arrow.setBaseDamage(10.0D);
        arrow.setPierceLevel((byte) 1);
        player.level().addFreshEntity(arrow);
    }

    public static void fireMissile(ServerPlayer player) {
        if (!isActive(player)) { player.displayClientMessage(Component.literal("§cEntre no mecha primeiro (R)."), true); return; }
        long now = player.level().getGameTime();
        long nextAllowed = player.getPersistentData().getLong(MISSILE_COOLDOWN);
        if (now < nextAllowed) {
            player.displayClientMessage(Component.literal("§eMíssil recarregando..."), true);
            return;
        }
        player.getPersistentData().putLong(MISSILE_COOLDOWN, now + MISSILE_COOLDOWN_TICKS);
        MechaEntity mecha = (MechaEntity) player.getVehicle();
        Vec3 look = mecha.getLookAngle();
        SmallFireball missile = new SmallFireball(player.level(), player,
                look.x * 0.9D, look.y * 0.9D, look.z * 0.9D);
        missile.setPos(mecha.position().add(look.scale(1.8D)).add(0, 2.3D, 0));
        player.level().addFreshEntity(missile);
    }
}
