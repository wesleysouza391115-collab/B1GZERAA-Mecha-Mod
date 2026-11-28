package com.b1gzeraa.mecha;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.PathfinderMob;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

/** Server-tracked, rideable combat mecha. The player is its controlling passenger. */
public class MechaEntity extends PathfinderMob {
    private int idleTicks;

    public MechaEntity(EntityType<? extends PathfinderMob> type, Level level) {
        super(type, level);
        setPersistenceRequired();
        xpReward = 0;
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 300.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.32D)
                .add(Attributes.ARMOR, 22.0D)
                .add(Attributes.KNOCKBACK_RESISTANCE, 1.0D);
    }

    @Override
    protected void registerGoals() {
        // The pilot controls movement.
    }

    @Override
    public boolean canBeControlledByRider() {
        return true;
    }

    @Override
    public Player getControllingPassenger() {
        return getPassengers().isEmpty() ? null
                : (getPassengers().get(0) instanceof Player player ? player : null);
    }

    @Override
    public double getPassengersRidingOffset() {
        return getBbHeight() * 0.82D;
    }

    @Override
    public void tick() {
        super.tick();
        Player pilot = getControllingPassenger();
        if (pilot == null) {
            idleTicks++;
            if (idleTicks > 100 && !level().isClientSide) discard();
            return;
        }
        idleTicks = 0;
        setYRot(pilot.getYRot());
        yRotO = getYRot();
        setYBodyRot(getYRot());
        setYHeadRot(getYRot());
        if (!level().isClientSide) pilot.fallDistance = 0;
    }

    @Override
    public void travel(Vec3 travelVector) {
        Player pilot = getControllingPassenger();
        if (pilot == null) {
            super.travel(Vec3.ZERO);
            return;
        }
        setYRot(pilot.getYRot());
        float forward = pilot.zza;
        float strafe = pilot.xxa * 0.65F;
        Vec3 input = new Vec3(strafe, 0.0D, forward);
        if (input.lengthSqr() > 1.0D) input = input.normalize();
        input = input.yRot(-getYRot() * ((float) Math.PI / 180F));
        double speed = getAttributeValue(Attributes.MOVEMENT_SPEED);
        setDeltaMovement(getDeltaMovement().multiply(0.72D, 1.0D, 0.72D)
                .add(input.x * speed, 0.0D, input.z * speed));
        if (pilot.jumping && onGround()) {
            setDeltaMovement(getDeltaMovement().x, 0.48D, getDeltaMovement().z);
        }
        super.travel(Vec3.ZERO);
    }

    @Override
    public boolean isPushable() {
        return false;
    }
}
