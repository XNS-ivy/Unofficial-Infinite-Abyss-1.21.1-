package net.mcreator.infiniteabyss.world.features.treedecorators;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.feature.treedecorators.LeaveVineDecorator;
import net.minecraft.world.level.levelgen.feature.treedecorators.TreeDecorator;
import net.minecraft.world.level.levelgen.feature.treedecorators.TreeDecoratorType;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.registries.RegisterEvent;

@EventBusSubscriber(bus = EventBusSubscriber.Bus.MOD)
public class ThirdLayerCavernLeaveDecorator extends LeaveVineDecorator {
    public static MapCodec<ThirdLayerCavernLeaveDecorator> CODEC = MapCodec.unit(ThirdLayerCavernLeaveDecorator::new);
    public static TreeDecoratorType<ThirdLayerCavernLeaveDecorator> DECORATOR_TYPE = new TreeDecoratorType<>(CODEC);

    @SubscribeEvent
    public static void registerPointOfInterest(RegisterEvent event) {
        event.register(Registries.TREE_DECORATOR_TYPE, helper -> helper.register(ResourceLocation.fromNamespaceAndPath("infinite_abyss", "fourth_layer_cavern_tree_leave_decorator"), DECORATOR_TYPE));
    }

    public ThirdLayerCavernLeaveDecorator() {
        super(0.25f);
    }

    @Override
    protected TreeDecoratorType<?> type() {
        return DECORATOR_TYPE;
    }

    @Override
    public void place(TreeDecorator.Context context) {
        context.leaves().forEach(blockpos -> {
            BlockPos pos;
            if (context.random().nextFloat() < 0.25f && context.isAir(pos = blockpos.west())) {
                context.setBlock(pos, Blocks.VINE.defaultBlockState());
            }
            if (context.random().nextFloat() < 0.25f && context.isAir(pos = blockpos.east())) {
                context.setBlock(pos, Blocks.VINE.defaultBlockState());
            }
            if (context.random().nextFloat() < 0.25f && context.isAir(pos = blockpos.north())) {
                context.setBlock(pos, Blocks.VINE.defaultBlockState());
            }
            if (context.random().nextFloat() < 0.25f && context.isAir(pos = blockpos.south())) {
                context.setBlock(pos, Blocks.VINE.defaultBlockState());
            }
        });
    }
}
