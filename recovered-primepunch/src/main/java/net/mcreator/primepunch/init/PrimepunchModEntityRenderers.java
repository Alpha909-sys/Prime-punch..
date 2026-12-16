/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.EntityType
 *  net.minecraftforge.api.distmarker.Dist
 *  net.minecraftforge.client.event.EntityRenderersEvent$RegisterRenderers
 *  net.minecraftforge.eventbus.api.SubscribeEvent
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber$Bus
 */
package net.mcreator.primepunch.init;

import net.mcreator.primepunch.client.renderer.ArmoredGorillaRenderer;
import net.mcreator.primepunch.client.renderer.BaldieRenderer;
import net.mcreator.primepunch.client.renderer.BarragevfxRenderer;
import net.mcreator.primepunch.client.renderer.ConscpunchesRenderer;
import net.mcreator.primepunch.client.renderer.CyborgRenderer;
import net.mcreator.primepunch.client.renderer.CyborgkickvfxRenderer;
import net.mcreator.primepunch.client.renderer.CyborgmachinegunblowsRenderer;
import net.mcreator.primepunch.client.renderer.CyborgshotRenderer;
import net.mcreator.primepunch.client.renderer.CyborgthunderkickRenderer;
import net.mcreator.primepunch.client.renderer.DeepSeaKingRenderer;
import net.mcreator.primepunch.client.renderer.DoctorKusenoRenderer;
import net.mcreator.primepunch.client.renderer.DropkickvfxRenderer;
import net.mcreator.primepunch.client.renderer.EsperHeroRenderer;
import net.mcreator.primepunch.client.renderer.EspermeteorRenderer;
import net.mcreator.primepunch.client.renderer.Espermov4Renderer;
import net.mcreator.primepunch.client.renderer.Espermove3Renderer;
import net.mcreator.primepunch.client.renderer.EspervfxRenderer;
import net.mcreator.primepunch.client.renderer.FourfoldstrikeRenderer;
import net.mcreator.primepunch.client.renderer.GenosRenderer;
import net.mcreator.primepunch.client.renderer.HeavypunchvfxRenderer;
import net.mcreator.primepunch.client.renderer.IncinerateRenderer;
import net.mcreator.primepunch.client.renderer.MartialArtistHeroRenderer;
import net.mcreator.primepunch.client.renderer.NormalpunchvfxRenderer;
import net.mcreator.primepunch.client.renderer.OmnidirectpunchRenderer;
import net.mcreator.primepunch.client.renderer.SeriouspunchvfxRenderer;
import net.mcreator.primepunch.client.renderer.SlamVfxRenderer;
import net.mcreator.primepunch.client.renderer.SonicFlashVfxRenderer;
import net.mcreator.primepunch.client.renderer.SonicshurikenRenderer;
import net.mcreator.primepunch.client.renderer.SpeedOSoundSonicRenderer;
import net.mcreator.primepunch.client.renderer.SpeedofsoundvfxRenderer;
import net.mcreator.primepunch.client.renderer.SubterraneanRenderer;
import net.mcreator.primepunch.client.renderer.TatsumakiRenderer;
import net.mcreator.primepunch.client.renderer.UppercutvfxRenderer;
import net.mcreator.primepunch.init.PrimepunchModEntities;
import net.minecraft.world.entity.EntityType;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(bus=Mod.EventBusSubscriber.Bus.MOD, value={Dist.CLIENT})
public class PrimepunchModEntityRenderers {
    @SubscribeEvent
    public static void registerEntityRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer((EntityType)PrimepunchModEntities.HEAVYPUNCHVFX.get(), HeavypunchvfxRenderer::new);
        event.registerEntityRenderer((EntityType)PrimepunchModEntities.UPPERCUTVFX.get(), UppercutvfxRenderer::new);
        event.registerEntityRenderer((EntityType)PrimepunchModEntities.SLAM_VFX.get(), SlamVfxRenderer::new);
        event.registerEntityRenderer((EntityType)PrimepunchModEntities.BARRAGEVFX.get(), BarragevfxRenderer::new);
        event.registerEntityRenderer((EntityType)PrimepunchModEntities.DROPKICKVFX.get(), DropkickvfxRenderer::new);
        event.registerEntityRenderer((EntityType)PrimepunchModEntities.MARTIAL_ARTIST_HERO.get(), MartialArtistHeroRenderer::new);
        event.registerEntityRenderer((EntityType)PrimepunchModEntities.ESPERVFX.get(), EspervfxRenderer::new);
        event.registerEntityRenderer((EntityType)PrimepunchModEntities.ESPERMOVE_3.get(), Espermove3Renderer::new);
        event.registerEntityRenderer((EntityType)PrimepunchModEntities.ESPERMOV_4.get(), Espermov4Renderer::new);
        event.registerEntityRenderer((EntityType)PrimepunchModEntities.ESPERMETEOR.get(), EspermeteorRenderer::new);
        event.registerEntityRenderer((EntityType)PrimepunchModEntities.ESPER_HERO.get(), EsperHeroRenderer::new);
        event.registerEntityRenderer((EntityType)PrimepunchModEntities.CYBORGSHOT.get(), CyborgshotRenderer::new);
        event.registerEntityRenderer((EntityType)PrimepunchModEntities.CYBORGKICKVFX.get(), CyborgkickvfxRenderer::new);
        event.registerEntityRenderer((EntityType)PrimepunchModEntities.CYBORGTHUNDERKICK.get(), CyborgthunderkickRenderer::new);
        event.registerEntityRenderer((EntityType)PrimepunchModEntities.CYBORGMACHINEGUNBLOWS.get(), CyborgmachinegunblowsRenderer::new);
        event.registerEntityRenderer((EntityType)PrimepunchModEntities.INCINERATE.get(), IncinerateRenderer::new);
        event.registerEntityRenderer((EntityType)PrimepunchModEntities.GENOS.get(), GenosRenderer::new);
        event.registerEntityRenderer((EntityType)PrimepunchModEntities.SUBTERRANEAN.get(), SubterraneanRenderer::new);
        event.registerEntityRenderer((EntityType)PrimepunchModEntities.CYBORG.get(), CyborgRenderer::new);
        event.registerEntityRenderer((EntityType)PrimepunchModEntities.ARMORED_GORILLA.get(), ArmoredGorillaRenderer::new);
        event.registerEntityRenderer((EntityType)PrimepunchModEntities.DOCTOR_KUSENO.get(), DoctorKusenoRenderer::new);
        event.registerEntityRenderer((EntityType)PrimepunchModEntities.TATSUMAKI.get(), TatsumakiRenderer::new);
        event.registerEntityRenderer((EntityType)PrimepunchModEntities.DEEP_SEA_KING.get(), DeepSeaKingRenderer::new);
        event.registerEntityRenderer((EntityType)PrimepunchModEntities.SONIC_FLASH_VFX.get(), SonicFlashVfxRenderer::new);
        event.registerEntityRenderer((EntityType)PrimepunchModEntities.SONICSHURIKEN.get(), SonicshurikenRenderer::new);
        event.registerEntityRenderer((EntityType)PrimepunchModEntities.FOURFOLDSTRIKE.get(), FourfoldstrikeRenderer::new);
        event.registerEntityRenderer((EntityType)PrimepunchModEntities.SPEEDOFSOUNDVFX.get(), SpeedofsoundvfxRenderer::new);
        event.registerEntityRenderer((EntityType)PrimepunchModEntities.NORMALPUNCHVFX.get(), NormalpunchvfxRenderer::new);
        event.registerEntityRenderer((EntityType)PrimepunchModEntities.CONSCPUNCHES.get(), ConscpunchesRenderer::new);
        event.registerEntityRenderer((EntityType)PrimepunchModEntities.OMNIDIRECTPUNCH.get(), OmnidirectpunchRenderer::new);
        event.registerEntityRenderer((EntityType)PrimepunchModEntities.SERIOUSPUNCHVFX.get(), SeriouspunchvfxRenderer::new);
        event.registerEntityRenderer((EntityType)PrimepunchModEntities.BALDIE.get(), BaldieRenderer::new);
        event.registerEntityRenderer((EntityType)PrimepunchModEntities.SPEED_O_SOUND_SONIC.get(), SpeedOSoundSonicRenderer::new);
    }
}

