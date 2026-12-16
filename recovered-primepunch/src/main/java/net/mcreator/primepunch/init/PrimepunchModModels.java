/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraftforge.api.distmarker.Dist
 *  net.minecraftforge.client.event.EntityRenderersEvent$RegisterLayerDefinitions
 *  net.minecraftforge.eventbus.api.SubscribeEvent
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber$Bus
 */
package net.mcreator.primepunch.init;

import net.mcreator.primepunch.client.model.Modelbigrock;
import net.mcreator.primepunch.client.model.Modelcyborgshot;
import net.mcreator.primepunch.client.model.Modelgenosarmor;
import net.mcreator.primepunch.client.model.Modelrockparticledeb;
import net.mcreator.primepunch.client.model.Modelsonicshuriken;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(bus=Mod.EventBusSubscriber.Bus.MOD, value={Dist.CLIENT})
public class PrimepunchModModels {
    @SubscribeEvent
    public static void registerLayerDefinitions(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(Modelsonicshuriken.LAYER_LOCATION, Modelsonicshuriken::createBodyLayer);
        event.registerLayerDefinition(Modelbigrock.LAYER_LOCATION, Modelbigrock::createBodyLayer);
        event.registerLayerDefinition(Modelgenosarmor.LAYER_LOCATION, Modelgenosarmor::createBodyLayer);
        event.registerLayerDefinition(Modelrockparticledeb.LAYER_LOCATION, Modelrockparticledeb::createBodyLayer);
        event.registerLayerDefinition(Modelcyborgshot.LAYER_LOCATION, Modelcyborgshot::createBodyLayer);
    }
}

