package net.mcreator.infiniteabyss.init;

import net.neoforged.fml.common.EventBusSubscriber;
import net.mcreator.infiniteabyss.client.model.ModelActuallyWorkNow;
import net.mcreator.infiniteabyss.client.model.ModelAwakened_Construct;
import net.mcreator.infiniteabyss.client.model.ModelCharya;
import net.mcreator.infiniteabyss.client.model.ModelIceWither;
import net.mcreator.infiniteabyss.client.model.ModelIcy_Wind;
import net.mcreator.infiniteabyss.client.model.ModelShadowEyes;
import net.mcreator.infiniteabyss.client.model.ModelWorkAlready;
import net.mcreator.infiniteabyss.client.model.Modeleyeball_frog;
import net.mcreator.infiniteabyss.client.model.Modelfish;
import net.mcreator.infiniteabyss.client.model.Modelfrozen_wither_skull;
import net.mcreator.infiniteabyss.client.model.Modelgiant_eyeball_frog;
import net.mcreator.infiniteabyss.client.model.Modelhuge_ghost;
import net.mcreator.infiniteabyss.client.model.Modelhuge_ghost2;
import net.mcreator.infiniteabyss.client.model.Modellightning_ghost;
import net.mcreator.infiniteabyss.client.model.Modellightning_ghost2;
import net.mcreator.infiniteabyss.client.model.Modelmassive_vortex2;
import net.mcreator.infiniteabyss.client.model.Modelpuffball;
import net.mcreator.infiniteabyss.client.model.Modelpuffball_huge;
import net.mcreator.infiniteabyss.client.model.Modelspiked_horror;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.Mod;
@EventBusSubscriber(bus=EventBusSubscriber.Bus.MOD, value={Dist.CLIENT})
public class InfiniteAbyssModModels {
    @SubscribeEvent
    public static void registerLayerDefinitions(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(Modellightning_ghost.LAYER_LOCATION, Modellightning_ghost::createBodyLayer);
        event.registerLayerDefinition(ModelIcy_Wind.LAYER_LOCATION, ModelIcy_Wind::createBodyLayer);
        event.registerLayerDefinition(Modelpuffball.LAYER_LOCATION, Modelpuffball::createBodyLayer);
        event.registerLayerDefinition(Modelspiked_horror.LAYER_LOCATION, Modelspiked_horror::createBodyLayer);
        event.registerLayerDefinition(ModelShadowEyes.LAYER_LOCATION, ModelShadowEyes::createBodyLayer);
        event.registerLayerDefinition(ModelCharya.LAYER_LOCATION, ModelCharya::createBodyLayer);
        event.registerLayerDefinition(Modelhuge_ghost2.LAYER_LOCATION, Modelhuge_ghost2::createBodyLayer);
        event.registerLayerDefinition(ModelWorkAlready.LAYER_LOCATION, ModelWorkAlready::createBodyLayer);
        event.registerLayerDefinition(Modelfish.LAYER_LOCATION, Modelfish::createBodyLayer);
        event.registerLayerDefinition(Modelhuge_ghost.LAYER_LOCATION, Modelhuge_ghost::createBodyLayer);
        event.registerLayerDefinition(ModelAwakened_Construct.LAYER_LOCATION, ModelAwakened_Construct::createBodyLayer);
        event.registerLayerDefinition(Modelgiant_eyeball_frog.LAYER_LOCATION, Modelgiant_eyeball_frog::createBodyLayer);
        event.registerLayerDefinition(Modelpuffball_huge.LAYER_LOCATION, Modelpuffball_huge::createBodyLayer);
        event.registerLayerDefinition(Modelmassive_vortex2.LAYER_LOCATION, Modelmassive_vortex2::createBodyLayer);
        event.registerLayerDefinition(Modellightning_ghost2.LAYER_LOCATION, Modellightning_ghost2::createBodyLayer);
        event.registerLayerDefinition(Modelfrozen_wither_skull.LAYER_LOCATION, Modelfrozen_wither_skull::createBodyLayer);
        event.registerLayerDefinition(ModelActuallyWorkNow.LAYER_LOCATION, ModelActuallyWorkNow::createBodyLayer);
        event.registerLayerDefinition(Modeleyeball_frog.LAYER_LOCATION, Modeleyeball_frog::createBodyLayer);
        event.registerLayerDefinition(ModelIceWither.LAYER_LOCATION, ModelIceWither::createBodyLayer);
    }
}
