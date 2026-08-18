package net.mcreator.infiniteabyss.world.features.treedecorators;

import com.mojang.serialization.MapCodec;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.feature.treedecorators.CocoaDecorator;
import net.minecraft.world.level.levelgen.feature.treedecorators.TreeDecorator;
import net.minecraft.world.level.levelgen.feature.treedecorators.TreeDecoratorType;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.registries.RegisterEvent;

@EventBusSubscriber(bus = EventBusSubscriber.Bus.MOD)
public class ThirdLayerCavernFruitDecorator extends CocoaDecorator {
    public static MapCodec<ThirdLayerCavernFruitDecorator> CODEC = MapCodec.unit(ThirdLayerCavernFruitDecorator::new);
    public static TreeDecoratorType<ThirdLayerCavernFruitDecorator> DECORATOR_TYPE = new TreeDecoratorType<>(CODEC);

    @SubscribeEvent
    public static void registerPointOfInterest(RegisterEvent event) {
        event.register(Registries.TREE_DECORATOR_TYPE, helper -> helper.register(ResourceLocation.fromNamespaceAndPath("infinite_abyss", "fourth_layer_cavern_tree_fruit_decorator"), DECORATOR_TYPE));
    }

    public ThirdLayerCavernFruitDecorator() {
        super(0.2f);
    }

    @Override
    protected TreeDecoratorType<?> type() {
        return DECORATOR_TYPE;
    }

    @Override
    public void place(TreeDecorator.Context context) {
        RandomSource randomsource = context.random();
        if (!(randomsource.nextFloat() >= 0.2f)) {
            ObjectArrayList<BlockPos> list = new ObjectArrayList<>(context.logs());
            if (!list.isEmpty()) {
                int i = list.get(0).getY();
                list.stream().filter(p_69980_ -> p_69980_.getY() - i <= 2).forEach(p_226026_ -> {
                    for (Direction direction : Direction.Plane.HORIZONTAL) {
                        Direction direction1 = direction.getOpposite();
                        BlockPos blockpos = p_226026_.offset(direction1.getStepX(), 0, direction1.getStepZ());
                        if (randomsource.nextFloat() <= 0.25f && context.isAir(blockpos)) {
                            context.setBlock(blockpos, Blocks.AIR.defaultBlockState());
                        }
                    }
                });
            }
        }
    }
}
