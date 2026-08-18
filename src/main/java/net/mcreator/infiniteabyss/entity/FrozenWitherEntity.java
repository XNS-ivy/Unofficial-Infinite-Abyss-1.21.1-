package net.mcreator.infiniteabyss.entity;

import java.util.EnumSet;
import net.mcreator.infiniteabyss.entity.FrozenWitherShootProjectileEntity;
import net.mcreator.infiniteabyss.init.InfiniteAbyssModEntities;
import net.mcreator.infiniteabyss.procedures.CanAttackProcedure;
import net.mcreator.infiniteabyss.procedures.FrozenWitherEntityDiesProcedure;
import net.mcreator.infiniteabyss.procedures.FrozenWitherSpecialAttacksProcedure;
import net.minecraft.core.BlockPos;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerBossEvent;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.util.RandomSource;
import net.minecraft.world.BossEvent;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.AreaEffectCloud;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.FlyingMoveControl;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.entity.ai.goal.RangedAttackGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.ai.navigation.FlyingPathNavigation;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.monster.RangedAttackMob;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.ThrownPotion;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import net.minecraft.core.registries.BuiltInRegistries;
public class FrozenWitherEntity
extends Monster
implements RangedAttackMob {
    private final ServerBossEvent bossInfo = new ServerBossEvent(this.getDisplayName(), BossEvent.BossBarColor.BLUE, BossEvent.BossBarOverlay.NOTCHED_20);
    public FrozenWitherEntity(EntityType<FrozenWitherEntity> type, Level world) {
        super(type, world);
        if (this.getAttribute(net.minecraft.world.entity.ai.attributes.Attributes.STEP_HEIGHT) != null) this.getAttribute(net.minecraft.world.entity.ai.attributes.Attributes.STEP_HEIGHT).setBaseValue(0.6f);
        this.xpReward = 500;
        this.setCanPickUpLoot(false);
        this.setPersistenceRequired();
        this.moveControl = new FlyingMoveControl((Mob)this, 10, true);
    }
    protected PathNavigation createNavigation(Level world) {
        return new FlyingPathNavigation((Mob)this, world);
    }
    protected void registerGoals() {
        super.registerGoals();
        this.targetSelector.addGoal(1, (Goal)new NearestAttackableTargetGoal((Mob)this, Player.class, false, false));
        this.goalSelector.addGoal(2, (Goal)new MeleeAttackGoal((PathfinderMob)this, 1.2, true){
            protected double getAttackReachSqr(LivingEntity entity) {
                return this.mob.getBbWidth() * this.mob.getBbWidth() + entity.getBbWidth();
            }
        });
        this.goalSelector.addGoal(3, new Goal(){
            {
                this.setFlags(EnumSet.of(Goal.Flag.MOVE));
            }
            public boolean canUse() {
                return FrozenWitherEntity.this.getTarget() != null && !FrozenWitherEntity.this.getMoveControl().hasWanted();
            }
            public boolean checkDespawn() {
                return FrozenWitherEntity.this.getMoveControl().hasWanted() && FrozenWitherEntity.this.getTarget() != null && FrozenWitherEntity.this.getTarget().isAlive();
            }
            public void serverAiStep() {
                LivingEntity livingentity = FrozenWitherEntity.this.getTarget();
                Vec3 vec3d = livingentity.getEyePosition(1.0f);
                FrozenWitherEntity.this.getMoveControl().setWantedPosition(vec3d.x, vec3d.y, vec3d.z, 1.0);
            }
            public void customServerAiStep() {
                LivingEntity livingentity = FrozenWitherEntity.this.getTarget();
                if (FrozenWitherEntity.this.getBoundingBox().intersects(livingentity.getBoundingBox())) {
                    FrozenWitherEntity.this.doHurtTarget((Entity)livingentity);
                } else {
                    double d0 = FrozenWitherEntity.this.distanceToSqr((Entity)livingentity);
                    if (d0 < 32.0) {
                        Vec3 vec3d = livingentity.getEyePosition(1.0f);
                        FrozenWitherEntity.this.getMoveControl().setWantedPosition(vec3d.x, vec3d.y, vec3d.z, 1.0);
                    }
                }
            }
        });
        this.goalSelector.addGoal(4, (Goal)new RandomStrollGoal((PathfinderMob)this, 0.8, 20){
            protected Vec3 canRiderInteract() {
                RandomSource random = FrozenWitherEntity.this.getRandom();
                double dir_x = FrozenWitherEntity.this.getX() + (double)((random.nextFloat() * 2.0f - 1.0f) * 16.0f);
                double dir_y = FrozenWitherEntity.this.getY() + (double)((random.nextFloat() * 2.0f - 1.0f) * 16.0f);
                double dir_z = FrozenWitherEntity.this.getZ() + (double)((random.nextFloat() * 2.0f - 1.0f) * 16.0f);
                return new Vec3(dir_x, dir_y, dir_z);
            }
        });
        this.goalSelector.addGoal(5, (Goal)new RandomLookAroundGoal((Mob)this));
        this.targetSelector.addGoal(6, (Goal)new HurtByTargetGoal((PathfinderMob)this, new Class[0]).setAlertOthers(new Class[0]));
        this.targetSelector.addGoal(7, (Goal)new NearestAttackableTargetGoal((Mob)this, Mob.class, true, false){
            public boolean canUse() {
                double x = FrozenWitherEntity.this.getX();
                double y = FrozenWitherEntity.this.getY();
                double z = FrozenWitherEntity.this.getZ();
                FrozenWitherEntity entity = FrozenWitherEntity.this;
                Level world = FrozenWitherEntity.this.level();
                return super.canUse() && CanAttackProcedure.execute((Entity)entity);
            }
        });
        this.goalSelector.addGoal(1, (Goal)new RangedAttackGoal(this, 1.25, 20, 10.0f){
            public boolean checkDespawn() {
                return this.canUse();
            }
        });
    }
    public boolean travel(double distanceToClosestPlayer) {
        return false;
    }
    protected void checkSpawnRules(DamageSource source, int looting, boolean recentlyHitIn) {
        if (this.level() instanceof net.minecraft.server.level.ServerLevel serverLevel) super.dropCustomDeathLoot(serverLevel, source, recentlyHitIn);
        this.spawnAtLocation(new ItemStack((ItemLike)Items.NETHER_STAR));
    }
    public SoundEvent getAmbientSound() {
        return (SoundEvent)BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("entity.wither.ambient"));
    }
    public SoundEvent getHurtSound(DamageSource ds) {
        return (SoundEvent)BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("entity.wither.hurt"));
    }
    public SoundEvent getDeathSound() {
        return (SoundEvent)BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("entity.wither.death"));
    }
    public boolean causeFallDamage(float l, float d, DamageSource source) {
        return false;
    }
    public boolean hurt(DamageSource damagesource, float amount) {
        if (damagesource.getDirectEntity() instanceof ThrownPotion || damagesource.getDirectEntity() instanceof AreaEffectCloud) {
            return false;
        }
        if (damagesource.is(DamageTypes.FREEZE)) {
            return false;
        }
        if (damagesource.is(DamageTypes.MAGIC)) {
            return false;
        }
        if (damagesource.is(DamageTypes.EXPLOSION)) {
            return false;
        }
        return super.hurt(damagesource, amount);
    }
    public void die(DamageSource source) {
        super.die(source);
        FrozenWitherEntityDiesProcedure.execute((LevelAccessor)this.level(), this.getX(), this.getY(), this.getZ(), source.getEntity());
    }
    public boolean isPushedByFluid() { return false; }
    @Override
    public void baseTick() {
        super.baseTick();
        FrozenWitherSpecialAttacksProcedure.execute((LevelAccessor)this.level(), this.getX(), this.getY(), this.getZ(), (Entity)this);
    }
    public void performRangedAttack(LivingEntity target, float flval) {
        FrozenWitherShootProjectileEntity.shoot((LivingEntity)this, target);
    }
    public boolean isAlwaysTicking() {
        return false;
    }
    public void getMountedYOffset(ServerPlayer player) {
        super.startSeenByPlayer(player);
        this.bossInfo.addPlayer(player);
    }
    public void getPassengersRidingOffset(ServerPlayer player) {
        super.stopSeenByPlayer(player);
        this.bossInfo.removePlayer(player);
    }
    public void canAttack() {
        super.customServerAiStep();
        this.bossInfo.setProgress(this.getHealth() / this.getMaxHealth());
    }
    protected void checkFallDamage(double y, boolean onGroundIn, BlockState state, BlockPos pos) {
    }
    public void setNoGravity(boolean ignored) {
        this.setNoGravity(true);
    }
    public void aiStep() {
        super.aiStep();
        this.setNoGravity(true);
    }
    public static void init() {
    }
    public static AttributeSupplier.Builder createAttributes() {
        AttributeSupplier.Builder builder = Mob.createMobAttributes();
        builder = builder.add(Attributes.MOVEMENT_SPEED, 0.3);
        builder = builder.add(Attributes.MAX_HEALTH, 800.0);
        builder = builder.add(Attributes.ARMOR, 0.0);
        builder = builder.add(Attributes.ATTACK_DAMAGE, 8.0);
        builder = builder.add(Attributes.FOLLOW_RANGE, 32.0);
        builder = builder.add(Attributes.KNOCKBACK_RESISTANCE, 0.3);
        return builder;
    }
}
