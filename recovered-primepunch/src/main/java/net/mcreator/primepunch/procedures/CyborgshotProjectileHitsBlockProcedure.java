/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.particles.ParticleOptions
 *  net.minecraft.core.particles.SimpleParticleType
 *  net.minecraft.server.level.ServerLevel
 *  net.minecraft.world.effect.MobEffect
 *  net.minecraft.world.effect.MobEffectInstance
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.level.Level$ExplosionInteraction
 *  net.minecraft.world.level.LevelAccessor
 */
package net.mcreator.primepunch.procedures;

import net.mcreator.primepunch.PrimepunchMod;
import net.mcreator.primepunch.init.PrimepunchModMobEffects;
import net.mcreator.primepunch.init.PrimepunchModParticleTypes;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;

public class CyborgshotProjectileHitsBlockProcedure {
    public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
        LivingEntity _entity;
        ServerLevel _level;
        if (entity == null) {
            return;
        }
        if (world instanceof ServerLevel) {
            _level = (ServerLevel)world;
            _level.m_8767_((ParticleOptions)((SimpleParticleType)PrimepunchModParticleTypes.CYBORGFLAMEBOOM.get()), x, y, z, 10, 0.0, 0.0, 0.0, 0.2);
        }
        if (world instanceof ServerLevel) {
            _level = (ServerLevel)world;
            _level.m_8767_((ParticleOptions)((SimpleParticleType)PrimepunchModParticleTypes.ROCKPARTICLES.get()), x, y, z, 10, 0.0, 0.0, 0.0, 1.0);
        }
        if (world instanceof ServerLevel) {
            _level = (ServerLevel)world;
            _level.m_8767_((ParticleOptions)((SimpleParticleType)PrimepunchModParticleTypes.CYBORGEMBERS.get()), x, y, z, 10, 0.0, 0.0, 0.0, 0.3);
        }
        if (world instanceof ServerLevel) {
            _level = (ServerLevel)world;
            _level.m_8767_((ParticleOptions)((SimpleParticleType)PrimepunchModParticleTypes.CYBORGSMOKE.get()), x, y, z, 10, 0.0, 0.0, 0.0, 0.3);
        }
        if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).m_9236_().m_5776_()) {
            _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.IFRAME.get(), 2, 1, false, false));
        }
        PrimepunchMod.queueServerWork(1, () -> {
            Level _level;
            if (world instanceof Level && !(_level = (Level)world).m_5776_()) {
                _level.m_254849_(null, x, y, z, 2.5f, Level.ExplosionInteraction.BLOCK);
            }
        });
    }
}

