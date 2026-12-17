/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraftforge.event.entity.living.LivingEvent$LivingTickEvent
 *  net.minecraftforge.eventbus.api.SubscribeEvent
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  software.bernie.geckolib.animatable.GeoEntity
 */
package net.mcreator.primepunch.init;

import net.mcreator.primepunch.entity.ArmoredGorillaEntity;
import net.mcreator.primepunch.entity.BaldieEntity;
import net.mcreator.primepunch.entity.BarragevfxEntity;
import net.mcreator.primepunch.entity.ConscpunchesEntity;
import net.mcreator.primepunch.entity.CyborgEntity;
import net.mcreator.primepunch.entity.CyborgkickvfxEntity;
import net.mcreator.primepunch.entity.CyborgmachinegunblowsEntity;
import net.mcreator.primepunch.entity.CyborgthunderkickEntity;
import net.mcreator.primepunch.entity.DeepSeaKingEntity;
import net.mcreator.primepunch.entity.DoctorKusenoEntity;
import net.mcreator.primepunch.entity.DropkickvfxEntity;
import net.mcreator.primepunch.entity.EsperHeroEntity;
import net.mcreator.primepunch.entity.EspermeteorEntity;
import net.mcreator.primepunch.entity.Espermov4Entity;
import net.mcreator.primepunch.entity.Espermove3Entity;
import net.mcreator.primepunch.entity.EspervfxEntity;
import net.mcreator.primepunch.entity.FourfoldstrikeEntity;
import net.mcreator.primepunch.entity.GenosEntity;
import net.mcreator.primepunch.entity.HeavypunchvfxEntity;
import net.mcreator.primepunch.entity.IncinerateEntity;
import net.mcreator.primepunch.entity.MartialArtistHeroEntity;
import net.mcreator.primepunch.entity.NormalpunchvfxEntity;
import net.mcreator.primepunch.entity.OmnidirectpunchEntity;
import net.mcreator.primepunch.entity.SeriouspunchvfxEntity;
import net.mcreator.primepunch.entity.SlamVfxEntity;
import net.mcreator.primepunch.entity.SonicFlashVfxEntity;
import net.mcreator.primepunch.entity.SpeedOSoundSonicEntity;
import net.mcreator.primepunch.entity.SpeedofsoundvfxEntity;
import net.mcreator.primepunch.entity.SubterraneanEntity;
import net.mcreator.primepunch.entity.TatsumakiEntity;
import net.mcreator.primepunch.entity.UppercutvfxEntity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraftforge.event.entity.living.LivingEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import software.bernie.geckolib.animatable.GeoEntity;

@Mod.EventBusSubscriber
public class EntityAnimationFactory {
    @SubscribeEvent
    public static void onEntityTick(LivingEvent.LivingTickEvent event) {
        if (event != null && event.getEntity() != null) {
            GeoEntity syncable;
            Object animation;
            LivingEntity livingEntity = event.getEntity();
            if (livingEntity instanceof HeavypunchvfxEntity && !((String)(animation = (syncable = (HeavypunchvfxEntity)livingEntity).getSyncedAnimation())).equals("undefined")) {
                syncable.setAnimation("undefined");
                syncable.animationprocedure = animation;
            }
            if ((animation = event.getEntity()) instanceof UppercutvfxEntity && !((String)(animation = (syncable = (UppercutvfxEntity)((Object)animation)).getSyncedAnimation())).equals("undefined")) {
                syncable.setAnimation("undefined");
                syncable.animationprocedure = animation;
            }
            if ((animation = event.getEntity()) instanceof SlamVfxEntity && !((String)(animation = (syncable = (SlamVfxEntity)((Object)animation)).getSyncedAnimation())).equals("undefined")) {
                syncable.setAnimation("undefined");
                syncable.animationprocedure = animation;
            }
            if ((animation = event.getEntity()) instanceof BarragevfxEntity && !((String)(animation = (syncable = (BarragevfxEntity)((Object)animation)).getSyncedAnimation())).equals("undefined")) {
                syncable.setAnimation("undefined");
                syncable.animationprocedure = animation;
            }
            if ((animation = event.getEntity()) instanceof DropkickvfxEntity && !((String)(animation = (syncable = (DropkickvfxEntity)((Object)animation)).getSyncedAnimation())).equals("undefined")) {
                syncable.setAnimation("undefined");
                syncable.animationprocedure = animation;
            }
            if ((animation = event.getEntity()) instanceof MartialArtistHeroEntity && !((String)(animation = (syncable = (MartialArtistHeroEntity)((Object)animation)).getSyncedAnimation())).equals("undefined")) {
                syncable.setAnimation("undefined");
                syncable.animationprocedure = animation;
            }
            if ((animation = event.getEntity()) instanceof EspervfxEntity && !((String)(animation = (syncable = (EspervfxEntity)((Object)animation)).getSyncedAnimation())).equals("undefined")) {
                syncable.setAnimation("undefined");
                syncable.animationprocedure = animation;
            }
            if ((animation = event.getEntity()) instanceof Espermove3Entity && !((String)(animation = (syncable = (Espermove3Entity)((Object)animation)).getSyncedAnimation())).equals("undefined")) {
                syncable.setAnimation("undefined");
                syncable.animationprocedure = animation;
            }
            if ((animation = event.getEntity()) instanceof Espermov4Entity && !((String)(animation = (syncable = (Espermov4Entity)((Object)animation)).getSyncedAnimation())).equals("undefined")) {
                syncable.setAnimation("undefined");
                syncable.animationprocedure = animation;
            }
            if ((animation = event.getEntity()) instanceof EspermeteorEntity && !((String)(animation = (syncable = (EspermeteorEntity)((Object)animation)).getSyncedAnimation())).equals("undefined")) {
                syncable.setAnimation("undefined");
                syncable.animationprocedure = animation;
            }
            if ((animation = event.getEntity()) instanceof EsperHeroEntity && !((String)(animation = (syncable = (EsperHeroEntity)((Object)animation)).getSyncedAnimation())).equals("undefined")) {
                syncable.setAnimation("undefined");
                syncable.animationprocedure = animation;
            }
            if ((animation = event.getEntity()) instanceof CyborgkickvfxEntity && !((String)(animation = (syncable = (CyborgkickvfxEntity)((Object)animation)).getSyncedAnimation())).equals("undefined")) {
                syncable.setAnimation("undefined");
                syncable.animationprocedure = animation;
            }
            if ((animation = event.getEntity()) instanceof CyborgthunderkickEntity && !((String)(animation = (syncable = (CyborgthunderkickEntity)((Object)animation)).getSyncedAnimation())).equals("undefined")) {
                syncable.setAnimation("undefined");
                syncable.animationprocedure = animation;
            }
            if ((animation = event.getEntity()) instanceof CyborgmachinegunblowsEntity && !((String)(animation = (syncable = (CyborgmachinegunblowsEntity)((Object)animation)).getSyncedAnimation())).equals("undefined")) {
                syncable.setAnimation("undefined");
                syncable.animationprocedure = animation;
            }
            if ((animation = event.getEntity()) instanceof IncinerateEntity && !((String)(animation = (syncable = (IncinerateEntity)((Object)animation)).getSyncedAnimation())).equals("undefined")) {
                syncable.setAnimation("undefined");
                syncable.animationprocedure = animation;
            }
            if ((animation = event.getEntity()) instanceof GenosEntity && !((String)(animation = (syncable = (GenosEntity)((Object)animation)).getSyncedAnimation())).equals("undefined")) {
                syncable.setAnimation("undefined");
                syncable.animationprocedure = animation;
            }
            if ((animation = event.getEntity()) instanceof SubterraneanEntity && !((String)(animation = (syncable = (SubterraneanEntity)((Object)animation)).getSyncedAnimation())).equals("undefined")) {
                syncable.setAnimation("undefined");
                syncable.animationprocedure = animation;
            }
            if ((animation = event.getEntity()) instanceof CyborgEntity && !((String)(animation = (syncable = (CyborgEntity)((Object)animation)).getSyncedAnimation())).equals("undefined")) {
                syncable.setAnimation("undefined");
                syncable.animationprocedure = animation;
            }
            if ((animation = event.getEntity()) instanceof ArmoredGorillaEntity && !((String)(animation = (syncable = (ArmoredGorillaEntity)((Object)animation)).getSyncedAnimation())).equals("undefined")) {
                syncable.setAnimation("undefined");
                syncable.animationprocedure = animation;
            }
            if ((animation = event.getEntity()) instanceof DoctorKusenoEntity && !((String)(animation = (syncable = (DoctorKusenoEntity)((Object)animation)).getSyncedAnimation())).equals("undefined")) {
                syncable.setAnimation("undefined");
                syncable.animationprocedure = animation;
            }
            if ((animation = event.getEntity()) instanceof TatsumakiEntity && !((String)(animation = (syncable = (TatsumakiEntity)((Object)animation)).getSyncedAnimation())).equals("undefined")) {
                syncable.setAnimation("undefined");
                syncable.animationprocedure = animation;
            }
            if ((animation = event.getEntity()) instanceof DeepSeaKingEntity && !((String)(animation = (syncable = (DeepSeaKingEntity)((Object)animation)).getSyncedAnimation())).equals("undefined")) {
                syncable.setAnimation("undefined");
                syncable.animationprocedure = animation;
            }
            if ((animation = event.getEntity()) instanceof SonicFlashVfxEntity && !((String)(animation = (syncable = (SonicFlashVfxEntity)((Object)animation)).getSyncedAnimation())).equals("undefined")) {
                syncable.setAnimation("undefined");
                syncable.animationprocedure = animation;
            }
            if ((animation = event.getEntity()) instanceof FourfoldstrikeEntity && !((String)(animation = (syncable = (FourfoldstrikeEntity)((Object)animation)).getSyncedAnimation())).equals("undefined")) {
                syncable.setAnimation("undefined");
                syncable.animationprocedure = animation;
            }
            if ((animation = event.getEntity()) instanceof SpeedofsoundvfxEntity && !((String)(animation = (syncable = (SpeedofsoundvfxEntity)((Object)animation)).getSyncedAnimation())).equals("undefined")) {
                syncable.setAnimation("undefined");
                syncable.animationprocedure = animation;
            }
            if ((animation = event.getEntity()) instanceof NormalpunchvfxEntity && !((String)(animation = (syncable = (NormalpunchvfxEntity)((Object)animation)).getSyncedAnimation())).equals("undefined")) {
                syncable.setAnimation("undefined");
                syncable.animationprocedure = animation;
            }
            if ((animation = event.getEntity()) instanceof ConscpunchesEntity && !((String)(animation = (syncable = (ConscpunchesEntity)((Object)animation)).getSyncedAnimation())).equals("undefined")) {
                syncable.setAnimation("undefined");
                syncable.animationprocedure = animation;
            }
            if ((animation = event.getEntity()) instanceof OmnidirectpunchEntity && !((String)(animation = (syncable = (OmnidirectpunchEntity)((Object)animation)).getSyncedAnimation())).equals("undefined")) {
                syncable.setAnimation("undefined");
                syncable.animationprocedure = animation;
            }
            if ((animation = event.getEntity()) instanceof SeriouspunchvfxEntity && !((String)(animation = (syncable = (SeriouspunchvfxEntity)((Object)animation)).getSyncedAnimation())).equals("undefined")) {
                syncable.setAnimation("undefined");
                syncable.animationprocedure = animation;
            }
            if ((animation = event.getEntity()) instanceof BaldieEntity && !((String)(animation = (syncable = (BaldieEntity)((Object)animation)).getSyncedAnimation())).equals("undefined")) {
                syncable.setAnimation("undefined");
                syncable.animationprocedure = animation;
            }
            if ((animation = event.getEntity()) instanceof SpeedOSoundSonicEntity && !((String)(animation = (syncable = (SpeedOSoundSonicEntity)((Object)animation)).getSyncedAnimation())).equals("undefined")) {
                syncable.setAnimation("undefined");
                syncable.animationprocedure = animation;
            }
        }
    }
}

