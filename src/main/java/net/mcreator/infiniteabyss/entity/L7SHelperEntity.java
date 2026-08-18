package net.mcreator.infiniteabyss.entity;

import net.mcreator.infiniteabyss.procedures.L7SHelperOnEntityTickUpdateProcedure;
import net.minecraft.core.BlockPos;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.FlyingMoveControl;
import net.minecraft.world.entity.ai.navigation.FlyingPathNavigation;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.state.BlockState;

public class L7SHelperEntity extends PathfinderMob {
    public L7SHelperEntity(EntityType<L7SHelperEntity> type, Level world) {
        super(type, world);
        if (this.getAttribute(Attributes.STEP_HEIGHT) != null) this.getAttribute(Attributes.STEP_HEIGHT).setBaseValue(0.6f);
        this.xpReward = 0;
        this.setCanPickUpLoot(true);
        this.setPersistenceRequired();
        this.moveControl = new FlyingMoveControl((Mob)this, 10, true);
    }
    @Override
    protected PathNavigation createNavigation(Level world) {
        return new FlyingPathNavigation((Mob)this, world);
    }
    @Override
    public void baseTick() {
        super.baseTick();
        L7SHelperOnEntityTickUpdateProcedure.execute((LevelAccessor)this.level(), this.getX(), this.getY(), this.getZ(), (Entity)this);
    }
    @Override
    public boolean causeFallDamage(float l, float d, DamageSource source) {
        return false;
    }
    @Override
    protected void checkFallDamage(double y, boolean onGroundIn, BlockState state, BlockPos pos) {
    }
    @Override
    public void aiStep() {
        super.aiStep();
        this.setNoGravity(true);
    }
    public static void init() {
    }
    public static AttributeSupplier.Builder createAttributes() {
        AttributeSupplier.Builder builder = Mob.createMobAttributes();
        builder = builder.add(Attributes.MOVEMENT_SPEED, 0.0);
        builder = builder.add(Attributes.MAX_HEALTH, 10.0);
        builder = builder.add(Attributes.ARMOR, 0.0);
        builder = builder.add(Attributes.ATTACK_DAMAGE, 0.0);
        builder = builder.add(Attributes.FOLLOW_RANGE, 0.0);
        builder = builder.add(Attributes.KNOCKBACK_RESISTANCE, 0.0);
        return builder;
    }
}
