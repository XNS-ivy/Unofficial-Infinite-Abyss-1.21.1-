package net.mcreator.infiniteabyss.entity;

import net.mcreator.infiniteabyss.init.InfiniteAbyssModEntities;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.entity.projectile.ItemSupplier;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;

@OnlyIn(value = Dist.CLIENT, _interface = ItemSupplier.class)
public class SpikedHorrorEntityProjectile extends AbstractArrow implements ItemSupplier {
    public static final ItemStack PROJECTILE_ITEM = new ItemStack(Items.ARROW);

    public SpikedHorrorEntityProjectile(EntityType<? extends SpikedHorrorEntityProjectile> type, Level world) {
        super(type, world);
    }

    public SpikedHorrorEntityProjectile(EntityType<? extends SpikedHorrorEntityProjectile> type, double x, double y, double z, Level world) {
        super(type, world);
        this.setPos(x, y, z);
    }

    public SpikedHorrorEntityProjectile(EntityType<? extends SpikedHorrorEntityProjectile> type, LivingEntity entity, Level world) {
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
    public void tick() {
        super.tick();
        if (this.inGround) {
            this.discard();
        }
    }

    public static SpikedHorrorEntityProjectile shoot(Level world, LivingEntity entity, float speed, float damage) {
        SpikedHorrorEntityProjectile entityarrow = new SpikedHorrorEntityProjectile(InfiniteAbyssModEntities.SPIKED_HORROR_PROJECTILE.get(), entity, world);
        entityarrow.shoot(entity.getViewVector(1.0F).x, entity.getViewVector(1.0F).y, entity.getViewVector(1.0F).z, speed * 2, 0);
        entityarrow.setBaseDamage(damage);
        entityarrow.setSilent(true);
        world.addFreshEntity(entityarrow);
        return entityarrow;
    }
}
