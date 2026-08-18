package net.mcreator.infiniteabyss.world.features.treedecorators;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.feature.treedecorators.TrunkVineDecorator;
import net.minecraft.world.level.levelgen.feature.treedecorators.TreeDecorator;
import net.minecraft.world.level.levelgen.feature.treedecorators.TreeDecoratorType;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.registries.RegisterEvent;

@EventBusSubscriber(bus = EventBusSubscriber.Bus.MOD)
public class ThirdLayerCavernTrunkDecorator extends TrunkVineDecorator {
    public static MapCodec<ThirdLayerCavernTrunkDecorator> CODEC = MapCodec.unit(ThirdLayerCavernTrunkDecorator::new);
    public static TreeDecoratorType<ThirdLayerCavernTrunkDecorator> DECORATOR_TYPE = new TreeDecoratorType<>(CODEC);

    @SubscribeEvent
    public static void registerPointOfInterest(RegisterEvent event) {
        event.register(Registries.TREE_DECORATOR_TYPE, helper -> helper.register(ResourceLocation.fromNamespaceAndPath("infinite_abyss", "fourth_layer_cavern_tree_trunk_decorator"), DECORATOR_TYPE));
    }

    public ThirdLayerCavernTrunkDecorator() {
        super();
    }

    @Override
    protected TreeDecoratorType<?> type() {
        return DECORATOR_TYPE;
    }

    @Override
    public void place(TreeDecorator.Context context) {
        context.logs().forEach(blockpos -> {
            BlockPos pos;
            if (context.random().nextInt(3) > 0 && context.isAir(pos = blockpos.west())) {
                context.setBlock(pos, Blocks.AIR.defaultBlockState());
            }
            if (context.random().nextInt(3) > 0 && context.isAir(pos = blockpos.east())) {
                context.setBlock(pos, Blocks.AIR.defaultBlockState());
            }
            if (context.random().nextInt(3) > 0 && context.isAir(pos = blockpos.north())) {
                context.setBlock(pos, Blocks.AIR.defaultBlockState());
            }
            if (context.random().nextInt(3) > 0 && context.isAir(pos = blockpos.south())) {
                context.setBlock(pos, Blocks.AIR.defaultBlockState());
            }
        });
    }
}
