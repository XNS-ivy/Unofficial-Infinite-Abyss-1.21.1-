package net.mcreator.infiniteabyss.init;

import net.neoforged.fml.common.EventBusSubscriber;
import net.mcreator.infiniteabyss.entity.CharyaEntity;
import net.mcreator.infiniteabyss.entity.CharyaShootProjectileEntity;
import net.mcreator.infiniteabyss.entity.ChomperEntity;
import net.mcreator.infiniteabyss.entity.CrystalConstructEntity;
import net.mcreator.infiniteabyss.entity.DeeprockGolemEntity;
import net.mcreator.infiniteabyss.entity.DisgruntledGlowBulbEntity;
import net.mcreator.infiniteabyss.entity.EyeballFrogEntity;
import net.mcreator.infiniteabyss.entity.FireVortexEntity;
import net.mcreator.infiniteabyss.entity.FrozenWitherEntity;
import net.mcreator.infiniteabyss.entity.FrozenWitherShootProjectileEntity;
import net.mcreator.infiniteabyss.entity.GiantEyeballFrogEntity;
import net.mcreator.infiniteabyss.entity.GuardianKnightEntity;
import net.mcreator.infiniteabyss.entity.HugeMineshaftSpawnEntity;
import net.mcreator.infiniteabyss.entity.HugePuffballEntity;
import net.mcreator.infiniteabyss.entity.IceCreeperEntity;
import net.mcreator.infiniteabyss.entity.IceCubeEntity;
import net.mcreator.infiniteabyss.entity.L1SHelperEntity;
import net.mcreator.infiniteabyss.entity.L2SHelperEntity;
import net.mcreator.infiniteabyss.entity.L6SHelperEntity;
import net.mcreator.infiniteabyss.entity.L7SHelperEntity;
import net.mcreator.infiniteabyss.entity.LightningGhostEntity;
import net.mcreator.infiniteabyss.entity.MushroomSpiderEntity;
import net.mcreator.infiniteabyss.entity.PuffballEntity;
import net.mcreator.infiniteabyss.entity.ShadowEyesEntity;
import net.mcreator.infiniteabyss.entity.SpikedHorrorEntity;
import net.mcreator.infiniteabyss.entity.SpikedHorrorEntityProjectile;
import net.mcreator.infiniteabyss.entity.TempestOfFlameEntity;
import net.mcreator.infiniteabyss.entity.VortexEntity;
import net.mcreator.infiniteabyss.entity.WindSpiritEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.SpawnPlacementTypes;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.level.levelgen.Heightmap;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
import net.neoforged.neoforge.event.entity.RegisterSpawnPlacementsEvent;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.minecraft.core.registries.Registries;
import net.neoforged.neoforge.registries.DeferredHolder;

@EventBusSubscriber(bus = EventBusSubscriber.Bus.MOD)
public class InfiniteAbyssModEntities {
    public static final DeferredRegister<EntityType<?>> REGISTRY = DeferredRegister.create(Registries.ENTITY_TYPE, "infinite_abyss");

    public static final DeferredHolder<EntityType<?>, EntityType<MushroomSpiderEntity>> MUSHROOM_SPIDER = InfiniteAbyssModEntities.register("mushroom_spider", EntityType.Builder.of(MushroomSpiderEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).sized(1.4f, 0.9f));
    public static final DeferredHolder<EntityType<?>, EntityType<DisgruntledGlowBulbEntity>> DISGRUNTLED_GLOW_BULB = InfiniteAbyssModEntities.register("disgruntled_glow_bulb", EntityType.Builder.of(DisgruntledGlowBulbEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).sized(0.6f, 1.7f));
    public static final DeferredHolder<EntityType<?>, EntityType<DeeprockGolemEntity>> DEEPROCK_GOLEM = InfiniteAbyssModEntities.register("deeprock_golem", EntityType.Builder.of(DeeprockGolemEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).sized(0.6f, 1.8f));
    public static final DeferredHolder<EntityType<?>, EntityType<IceCreeperEntity>> ICE_CREEPER = InfiniteAbyssModEntities.register("ice_creeper", EntityType.Builder.of(IceCreeperEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).sized(0.6f, 1.7f));
    public static final DeferredHolder<EntityType<?>, EntityType<IceCubeEntity>> ICE_CUBE = InfiniteAbyssModEntities.register("ice_cube", EntityType.Builder.of(IceCubeEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).sized(1.0f, 1.0f));
    public static final DeferredHolder<EntityType<?>, EntityType<PuffballEntity>> PUFFBALL = InfiniteAbyssModEntities.register("puffball", EntityType.Builder.of(PuffballEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).sized(4.0f, 4.0f));
    public static final DeferredHolder<EntityType<?>, EntityType<HugePuffballEntity>> HUGE_PUFFBALL = InfiniteAbyssModEntities.register("huge_puffball", EntityType.Builder.of(HugePuffballEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).sized(7.5f, 7.5f));
    public static final DeferredHolder<EntityType<?>, EntityType<GuardianKnightEntity>> GUARDIAN_KNIGHT = InfiniteAbyssModEntities.register("guardian_knight", EntityType.Builder.of(GuardianKnightEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).sized(0.6f, 1.8f));
    public static final DeferredHolder<EntityType<?>, EntityType<CharyaEntity>> CHARYA = InfiniteAbyssModEntities.register("charya", EntityType.Builder.of(CharyaEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).fireImmune().sized(1.2f, 4.0f));
    public static final DeferredHolder<EntityType<?>, EntityType<ShadowEyesEntity>> SHADOW_EYES = InfiniteAbyssModEntities.register("shadow_eyes", EntityType.Builder.of(ShadowEyesEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).sized(4.0f, 4.0f));
    public static final DeferredHolder<EntityType<?>, EntityType<CrystalConstructEntity>> CRYSTAL_CONSTRUCT = InfiniteAbyssModEntities.register("crystal_construct", EntityType.Builder.of(CrystalConstructEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).fireImmune().sized(0.6f, 1.8f));
    public static final DeferredHolder<EntityType<?>, EntityType<WindSpiritEntity>> WIND_SPIRIT = InfiniteAbyssModEntities.register("wind_spirit", EntityType.Builder.of(WindSpiritEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).sized(3.0f, 3.0f));
    public static final DeferredHolder<EntityType<?>, EntityType<FrozenWitherEntity>> FROZEN_WITHER = InfiniteAbyssModEntities.register("frozen_wither", EntityType.Builder.of(FrozenWitherEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).sized(2.0f, 4.0f));
    public static final DeferredHolder<EntityType<?>, EntityType<L7SHelperEntity>> L_7_S_HELPER = InfiniteAbyssModEntities.register("l_7_s_helper", EntityType.Builder.of(L7SHelperEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).sized(1.0f, 1.0f));
    public static final DeferredHolder<EntityType<?>, EntityType<L1SHelperEntity>> L_1_S_HELPER = InfiniteAbyssModEntities.register("l_1_s_helper", EntityType.Builder.of(L1SHelperEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).sized(1.0f, 1.0f));
    public static final DeferredHolder<EntityType<?>, EntityType<L2SHelperEntity>> L_2_S_HELPER = InfiniteAbyssModEntities.register("l_2_s_helper", EntityType.Builder.of(L2SHelperEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).sized(1.0f, 1.0f));
    public static final DeferredHolder<EntityType<?>, EntityType<L6SHelperEntity>> L_6_S_HELPER = InfiniteAbyssModEntities.register("l_6_s_helper", EntityType.Builder.of(L6SHelperEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).sized(1.0f, 1.0f));
    public static final DeferredHolder<EntityType<?>, EntityType<EyeballFrogEntity>> EYEBALL_FROG = InfiniteAbyssModEntities.register("eyeball_frog", EntityType.Builder.of(EyeballFrogEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).sized(1.0f, 0.8f));
    public static final DeferredHolder<EntityType<?>, EntityType<GiantEyeballFrogEntity>> GIANT_EYEBALL_FROG = InfiniteAbyssModEntities.register("giant_eyeball_frog", EntityType.Builder.of(GiantEyeballFrogEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).sized(2.2f, 1.7f));
    public static final DeferredHolder<EntityType<?>, EntityType<HugeMineshaftSpawnEntity>> HUGE_MINESHAFT_SPAWN = InfiniteAbyssModEntities.register("huge_mineshaft_spawn", EntityType.Builder.of(HugeMineshaftSpawnEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).sized(0.6f, 1.8f));
    public static final DeferredHolder<EntityType<?>, EntityType<LightningGhostEntity>> LIGHTNING_GHOST = InfiniteAbyssModEntities.register("lightning_ghost", EntityType.Builder.of(LightningGhostEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).sized(0.8f, 1.7f));
    public static final DeferredHolder<EntityType<?>, EntityType<VortexEntity>> VORTEX = InfiniteAbyssModEntities.register("vortex", EntityType.Builder.of(VortexEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).sized(4.2f, 3.0f));
    public static final DeferredHolder<EntityType<?>, EntityType<TempestOfFlameEntity>> TEMPEST_OF_FLAME = InfiniteAbyssModEntities.register("tempest_of_flame", EntityType.Builder.of(TempestOfFlameEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).fireImmune().sized(14.0f, 4.5f));
    public static final DeferredHolder<EntityType<?>, EntityType<FireVortexEntity>> FIRE_VORTEX = InfiniteAbyssModEntities.register("fire_vortex", EntityType.Builder.of(FireVortexEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).fireImmune().sized(4.2f, 3.0f));
    public static final DeferredHolder<EntityType<?>, EntityType<ChomperEntity>> CHOMPER = InfiniteAbyssModEntities.register("chomper", EntityType.Builder.of(ChomperEntity::new, MobCategory.WATER_CREATURE).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).sized(1.2f, 1.1f));
    public static final DeferredHolder<EntityType<?>, EntityType<SpikedHorrorEntity>> SPIKED_HORROR = InfiniteAbyssModEntities.register("spiked_horror", EntityType.Builder.of(SpikedHorrorEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).sized(2.0f, 1.8f));
    public static final DeferredHolder<EntityType<?>, EntityType<SpikedHorrorEntityProjectile>> SPIKED_HORROR_PROJECTILE = InfiniteAbyssModEntities.register("projectile_spiked_horror", EntityType.Builder.<SpikedHorrorEntityProjectile>of(SpikedHorrorEntityProjectile::new, MobCategory.MISC).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));
    public static final DeferredHolder<EntityType<?>, EntityType<FrozenWitherShootProjectileEntity>> FROZEN_WITHER_SHOOT_PROJECTILE = InfiniteAbyssModEntities.register("projectile_frozen_wither_shoot_projectile", EntityType.Builder.<FrozenWitherShootProjectileEntity>of(FrozenWitherShootProjectileEntity::new, MobCategory.MISC).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));
    public static final DeferredHolder<EntityType<?>, EntityType<CharyaShootProjectileEntity>> CHARYA_SHOOT_PROJECTILE = InfiniteAbyssModEntities.register("projectile_charya_shoot_projectile", EntityType.Builder.<CharyaShootProjectileEntity>of(CharyaShootProjectileEntity::new, MobCategory.MISC).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));

    private static <T extends Entity> DeferredHolder<EntityType<?>, EntityType<T>> register(String registryname, EntityType.Builder<T> entityTypeBuilder) {
        return REGISTRY.register(registryname, () -> entityTypeBuilder.build(registryname));
    }

    @SubscribeEvent
    public static void registerSpawnPlacements(RegisterSpawnPlacementsEvent event) {
        event.register(MUSHROOM_SPIDER.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Monster::checkMonsterSpawnRules, RegisterSpawnPlacementsEvent.Operation.REPLACE);
        event.register(DISGRUNTLED_GLOW_BULB.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Monster::checkMonsterSpawnRules, RegisterSpawnPlacementsEvent.Operation.REPLACE);
        event.register(DEEPROCK_GOLEM.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Monster::checkMonsterSpawnRules, RegisterSpawnPlacementsEvent.Operation.REPLACE);
        event.register(ICE_CREEPER.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Monster::checkMonsterSpawnRules, RegisterSpawnPlacementsEvent.Operation.REPLACE);
        event.register(ICE_CUBE.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Monster::checkMonsterSpawnRules, RegisterSpawnPlacementsEvent.Operation.REPLACE);
        event.register(PUFFBALL.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Monster::checkMonsterSpawnRules, RegisterSpawnPlacementsEvent.Operation.REPLACE);
        event.register(HUGE_PUFFBALL.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Monster::checkMonsterSpawnRules, RegisterSpawnPlacementsEvent.Operation.REPLACE);
        event.register(GUARDIAN_KNIGHT.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Monster::checkMonsterSpawnRules, RegisterSpawnPlacementsEvent.Operation.REPLACE);
        event.register(CHARYA.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Monster::checkMonsterSpawnRules, RegisterSpawnPlacementsEvent.Operation.REPLACE);
        event.register(SHADOW_EYES.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Monster::checkMonsterSpawnRules, RegisterSpawnPlacementsEvent.Operation.REPLACE);
        event.register(CRYSTAL_CONSTRUCT.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Monster::checkMonsterSpawnRules, RegisterSpawnPlacementsEvent.Operation.REPLACE);
        event.register(WIND_SPIRIT.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Monster::checkMonsterSpawnRules, RegisterSpawnPlacementsEvent.Operation.REPLACE);
        event.register(FROZEN_WITHER.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Monster::checkMonsterSpawnRules, RegisterSpawnPlacementsEvent.Operation.REPLACE);
        event.register(EYEBALL_FROG.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Monster::checkMonsterSpawnRules, RegisterSpawnPlacementsEvent.Operation.REPLACE);
        event.register(GIANT_EYEBALL_FROG.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Monster::checkMonsterSpawnRules, RegisterSpawnPlacementsEvent.Operation.REPLACE);
        event.register(LIGHTNING_GHOST.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Monster::checkMonsterSpawnRules, RegisterSpawnPlacementsEvent.Operation.REPLACE);
        event.register(VORTEX.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Monster::checkMonsterSpawnRules, RegisterSpawnPlacementsEvent.Operation.REPLACE);
        event.register(TEMPEST_OF_FLAME.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Monster::checkMonsterSpawnRules, RegisterSpawnPlacementsEvent.Operation.REPLACE);
        event.register(FIRE_VORTEX.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Monster::checkMonsterSpawnRules, RegisterSpawnPlacementsEvent.Operation.REPLACE);
        event.register(CHOMPER.get(), SpawnPlacementTypes.IN_WATER, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Monster::checkMonsterSpawnRules, RegisterSpawnPlacementsEvent.Operation.REPLACE);
        event.register(SPIKED_HORROR.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Monster::checkMonsterSpawnRules, RegisterSpawnPlacementsEvent.Operation.REPLACE);
    }

    @SubscribeEvent
    public static void init(FMLCommonSetupEvent event) {
        event.enqueueWork(() -> {
            MushroomSpiderEntity.init();
            DisgruntledGlowBulbEntity.init();
            DeeprockGolemEntity.init();
            IceCreeperEntity.init();
            IceCubeEntity.init();
            PuffballEntity.init();
            HugePuffballEntity.init();
            GuardianKnightEntity.init();
            CharyaEntity.init();
            ShadowEyesEntity.init();
            CrystalConstructEntity.init();
            WindSpiritEntity.init();
            FrozenWitherEntity.init();
            L7SHelperEntity.init();
            L1SHelperEntity.init();
            L2SHelperEntity.init();
            L6SHelperEntity.init();
            EyeballFrogEntity.init();
            GiantEyeballFrogEntity.init();
            HugeMineshaftSpawnEntity.init();
            LightningGhostEntity.init();
            VortexEntity.init();
            TempestOfFlameEntity.init();
            FireVortexEntity.init();
            ChomperEntity.init();
            SpikedHorrorEntity.init();
        });
    }

    @SubscribeEvent
    public static void registerAttributes(EntityAttributeCreationEvent event) {
        event.put((EntityType)MUSHROOM_SPIDER.get(), MushroomSpiderEntity.createAttributes().build());
        event.put((EntityType)DISGRUNTLED_GLOW_BULB.get(), DisgruntledGlowBulbEntity.createAttributes().build());
        event.put((EntityType)DEEPROCK_GOLEM.get(), DeeprockGolemEntity.createAttributes().build());
        event.put((EntityType)ICE_CREEPER.get(), IceCreeperEntity.createAttributes().build());
        event.put((EntityType)ICE_CUBE.get(), IceCubeEntity.createAttributes().build());
        event.put((EntityType)PUFFBALL.get(), PuffballEntity.createAttributes().build());
        event.put((EntityType)HUGE_PUFFBALL.get(), HugePuffballEntity.createAttributes().build());
        event.put((EntityType)GUARDIAN_KNIGHT.get(), GuardianKnightEntity.createAttributes().build());
        event.put((EntityType)CHARYA.get(), CharyaEntity.createAttributes().build());
        event.put((EntityType)SHADOW_EYES.get(), ShadowEyesEntity.createAttributes().build());
        event.put((EntityType)CRYSTAL_CONSTRUCT.get(), CrystalConstructEntity.createAttributes().build());
        event.put((EntityType)WIND_SPIRIT.get(), WindSpiritEntity.createAttributes().build());
        event.put((EntityType)FROZEN_WITHER.get(), FrozenWitherEntity.createAttributes().build());
        event.put((EntityType)L_7_S_HELPER.get(), L7SHelperEntity.createAttributes().build());
        event.put((EntityType)L_1_S_HELPER.get(), L1SHelperEntity.createAttributes().build());
        event.put((EntityType)L_2_S_HELPER.get(), L2SHelperEntity.createAttributes().build());
        event.put((EntityType)L_6_S_HELPER.get(), L6SHelperEntity.createAttributes().build());
        event.put((EntityType)EYEBALL_FROG.get(), EyeballFrogEntity.createAttributes().build());
        event.put((EntityType)GIANT_EYEBALL_FROG.get(), GiantEyeballFrogEntity.createAttributes().build());
        event.put((EntityType)HUGE_MINESHAFT_SPAWN.get(), HugeMineshaftSpawnEntity.createAttributes().build());
        event.put((EntityType)LIGHTNING_GHOST.get(), LightningGhostEntity.createAttributes().build());
        event.put((EntityType)VORTEX.get(), VortexEntity.createAttributes().build());
        event.put((EntityType)TEMPEST_OF_FLAME.get(), TempestOfFlameEntity.createAttributes().build());
        event.put((EntityType)FIRE_VORTEX.get(), FireVortexEntity.createAttributes().build());
        event.put((EntityType)CHOMPER.get(), ChomperEntity.createAttributes().build());
        event.put((EntityType)SPIKED_HORROR.get(), SpikedHorrorEntity.createAttributes().build());
    }
}
