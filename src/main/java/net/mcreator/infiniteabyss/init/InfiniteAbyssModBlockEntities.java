package net.mcreator.infiniteabyss.init;

import net.mcreator.infiniteabyss.block.entity.EnhancingTableBlockEntity;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class InfiniteAbyssModBlockEntities {
    public static final DeferredRegister<BlockEntityType<?>> REGISTRY = DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, "infinite_abyss");
    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<?>> ENHANCING_TABLE = InfiniteAbyssModBlockEntities.register("enhancing_table", InfiniteAbyssModBlocks.ENHANCING_TABLE, EnhancingTableBlockEntity::new);

    private static DeferredHolder<BlockEntityType<?>, BlockEntityType<?>> register(String registryname, DeferredHolder<Block, Block> block, BlockEntityType.BlockEntitySupplier<?> supplier) {
        return REGISTRY.register(registryname, () -> BlockEntityType.Builder.of(supplier, block.get()).build(null));
    }
}
