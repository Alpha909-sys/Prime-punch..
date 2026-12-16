/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.particles.ParticleType
 *  net.minecraftforge.api.distmarker.Dist
 *  net.minecraftforge.client.event.RegisterParticleProvidersEvent
 *  net.minecraftforge.eventbus.api.SubscribeEvent
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber$Bus
 */
package net.mcreator.primepunch.init;

import net.mcreator.primepunch.client.particle.BigrockparticlesParticle;
import net.mcreator.primepunch.client.particle.CyborgembersParticle;
import net.mcreator.primepunch.client.particle.CyborgflameParticle;
import net.mcreator.primepunch.client.particle.CyborgflameboomParticle;
import net.mcreator.primepunch.client.particle.CyborgsmokeParticle;
import net.mcreator.primepunch.client.particle.EsperparticletestParticle;
import net.mcreator.primepunch.client.particle.EspershockParticle;
import net.mcreator.primepunch.client.particle.IncinerateglowParticle;
import net.mcreator.primepunch.client.particle.MeteorkaboomsParticle;
import net.mcreator.primepunch.client.particle.RockparticlesParticle;
import net.mcreator.primepunch.init.PrimepunchModParticleTypes;
import net.minecraft.core.particles.ParticleType;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RegisterParticleProvidersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(bus=Mod.EventBusSubscriber.Bus.MOD, value={Dist.CLIENT})
public class PrimepunchModParticles {
    @SubscribeEvent
    public static void registerParticles(RegisterParticleProvidersEvent event) {
        event.registerSpriteSet((ParticleType)PrimepunchModParticleTypes.ESPERSHOCK.get(), EspershockParticle::provider);
        event.registerSpriteSet((ParticleType)PrimepunchModParticleTypes.ROCKPARTICLES.get(), RockparticlesParticle::provider);
        event.registerSpriteSet((ParticleType)PrimepunchModParticleTypes.BIGROCKPARTICLES.get(), BigrockparticlesParticle::provider);
        event.registerSpriteSet((ParticleType)PrimepunchModParticleTypes.ESPERPARTICLETEST.get(), EsperparticletestParticle::provider);
        event.registerSpriteSet((ParticleType)PrimepunchModParticleTypes.METEORKABOOMS.get(), MeteorkaboomsParticle::provider);
        event.registerSpriteSet((ParticleType)PrimepunchModParticleTypes.CYBORGFLAME.get(), CyborgflameParticle::provider);
        event.registerSpriteSet((ParticleType)PrimepunchModParticleTypes.CYBORGFLAMEBOOM.get(), CyborgflameboomParticle::provider);
        event.registerSpriteSet((ParticleType)PrimepunchModParticleTypes.CYBORGEMBERS.get(), CyborgembersParticle::provider);
        event.registerSpriteSet((ParticleType)PrimepunchModParticleTypes.CYBORGSMOKE.get(), CyborgsmokeParticle::provider);
        event.registerSpriteSet((ParticleType)PrimepunchModParticleTypes.INCINERATEGLOW.get(), IncinerateglowParticle::provider);
    }
}

