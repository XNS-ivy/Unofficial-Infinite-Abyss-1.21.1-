package net.mcreator.infiniteabyss.entity;

import net.mcreator.infiniteabyss.init.InfiniteAbyssModEntities;
import net.mcreator.infiniteabyss.procedures.FrozenWitherShootProjectileHitsBlockProcedure;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.entity.projectile.ItemSupplier;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;

@OnlyIn(value = Dist.CLIENT, _interface = ItemSupplier.class)
public class FrozenWitherShootProjectileEntity extends AbstractArrow implements ItemSupplier {
    public static final ItemStack PROJECTILE_ITEM = new ItemStack(Items.SNOWBALL);

    public FrozenWitherShootProjectileEntity(EntityType<? extends FrozenWitherShootProjectileEntity> type, Level world) {
        super(type, world);
    }

    public FrozenWitherShootProjectileEntity(EntityType<? extends FrozenWitherShootProjectileEntity> type, double x, double y, double z, Level world) {
        super(type, world);
        this.setPos(x, y, z);
    }

    public FrozenWitherShootProjectileEntity(EntityType<? extends FrozenWitherShootProjectileEntity> type, LivingEntity entity, Level world) {
        super(type, world);
        this.setOwner(entity);
        this.setPos(entity.getX(), entity.getEyeY() - 0.1, entity.getZ());
    }

    @Override
    @OnlyIn(Dist.CLIENT)
    public ItemStack getItem() {
        return PROJECTILE_ITEM;
    }

    @Override
    protected ItemStack getDefaultPickupItem() {
        return PROJECTILE_ITEM;
    }

    @Override
    protected void doPostHurtEffects(LivingEntity entity) {
        super.doPostHurtEffects(entity);
        entity.setArrowCount(entity.getArrowCount() - 1);
    }

    @Override
    public void onHitEntity(EntityHitResult entityHitResult) {
        super.onHitEntity(entityHitResult);
        FrozenWitherShootProjectileHitsBlockProcedure.execute(this.level(), this.getX(), this.getY(), this.getZ());
    }

    @Override
    public void onHitBlock(BlockHitResult blockHitResult) {
        super.onHitBlock(blockHitResult);
        FrozenWitherShootProjectileHitsBlockProcedure.execute(this.level(), blockHitResult.getBlockPos().getX(), blockHitResult.getBlockPos().getY(), blockHitResult.getBlockPos().getZ());
    }

    @Override
    public void tick() {
        super.tick();
        if (this.inGround) {
            this.discard();
        }
    }

    public static FrozenWitherShootProjectileEntity shoot(Level world, LivingEntity entity, float speed, float damage) {
        FrozenWitherShootProjectileEntity entityarrow = new FrozenWitherShootProjectileEntity(InfiniteAbyssModEntities.FROZEN_WITHER_SHOOT_PROJECTILE.get(), entity, world);
        entityarrow.shoot(entity.getViewVector(1.0F).x, entity.getViewVector(1.0F).y, entity.getViewVector(1.0F).z, speed * 2, 0);
        entityarrow.setBaseDamage(damage);
        entityarrow.setSilent(true);
        world.addFreshEntity(entityarrow);
        return entityarrow;
    }

    public static FrozenWitherShootProjectileEntity shoot(LivingEntity entity, LivingEntity target) {
        FrozenWitherShootProjectileEntity entityarrow = new FrozenWitherShootProjectileEntity(InfiniteAbyssModEntities.FROZEN_WITHER_SHOOT_PROJECTILE.get(), entity, entity.level());
        double d0 = target.getX() - entity.getX();
        double d1 = target.getY() + target.getEyeHeight() - 1.1 - entityarrow.getY();
        double d2 = target.getZ() - entity.getZ();
        entityarrow.shoot(d0, d1, d2, 1.0F, 12.0F);
        entityarrow.setBaseDamage(5.0);
        entityarrow.setSilent(true);
        entity.level().addFreshEntity(entityarrow);
        return entityarrow;
    }
}
