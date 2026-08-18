package net.mcreator.infiniteabyss.entity;

import net.mcreator.infiniteabyss.init.InfiniteAbyssModEntities;
import net.mcreator.infiniteabyss.procedures.HugeMineshaftSpawnOnEntityTickUpdateProcedure;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
public class HugeMineshaftSpawnEntity
extends Monster {
    public HugeMineshaftSpawnEntity(EntityType<HugeMineshaftSpawnEntity> type, Level world) {
        super(type, world);
        if (this.getAttribute(net.minecraft.world.entity.ai.attributes.Attributes.STEP_HEIGHT) != null) this.getAttribute(net.minecraft.world.entity.ai.attributes.Attributes.STEP_HEIGHT).setBaseValue(0.6f);
        this.xpReward = 0;
        this.setCanPickUpLoot(true);
        this.setPersistenceRequired();
    }
    public boolean travel(double distanceToClosestPlayer) {
        return false;
    }
    public double m_6049_() {
        return -0.35;
    }
    public boolean isPushedByFluid() { return false; }
    @Override
    public void baseTick() {
        super.baseTick();
        HugeMineshaftSpawnOnEntityTickUpdateProcedure.execute((LevelAccessor)this.level(), this.getX(), this.getY(), this.getZ(), (Entity)this);
    }
    public static void init() {
    }
    public static AttributeSupplier.Builder createAttributes() {
        AttributeSupplier.Builder builder = Mob.createMobAttributes();
        builder = builder.add(Attributes.MOVEMENT_SPEED, 0.3);
        builder = builder.add(Attributes.MAX_HEALTH, 10.0);
        builder = builder.add(Attributes.ARMOR, 0.0);
        builder = builder.add(Attributes.ATTACK_DAMAGE, 3.0);
        builder = builder.add(Attributes.FOLLOW_RANGE, 16.0);
        return builder;
    }
}
