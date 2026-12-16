/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.particles.ParticleOptions
 *  net.minecraft.core.particles.ParticleTypes
 *  net.minecraft.core.particles.SimpleParticleType
 *  net.minecraft.server.level.ServerLevel
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.level.LevelAccessor
 */
package net.mcreator.primepunch.procedures;

import net.mcreator.primepunch.PrimepunchMod;
import net.mcreator.primepunch.init.PrimepunchModParticleTypes;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class CyborgshotWhileProjectileFlyingTickProcedure {
    public static void execute(LevelAccessor world, double x, double y, double z, Entity immediatesourceentity) {
        ServerLevel _level;
        if (immediatesourceentity == null) {
            return;
        }
        if (world instanceof ServerLevel) {
            _level = (ServerLevel)world;
            _level.m_8767_((ParticleOptions)((SimpleParticleType)PrimepunchModParticleTypes.CYBORGFLAME.get()), x, y, z, 2, 0.0, 0.0, 0.0, 0.1);
        }
        if (world instanceof ServerLevel) {
            _level = (ServerLevel)world;
            _level.m_8767_((ParticleOptions)ParticleTypes.f_123777_, x, y, z, 2, 0.0, 0.0, 0.0, 0.0);
        }
        if (world instanceof ServerLevel) {
            _level = (ServerLevel)world;
            _level.m_8767_((ParticleOptions)((SimpleParticleType)PrimepunchModParticleTypes.CYBORGEMBERS.get()), x, y, z, 1, 0.0, 0.0, 0.0, 0.1);
        }
        if (world instanceof ServerLevel) {
            _level = (ServerLevel)world;
            _level.m_8767_((ParticleOptions)((SimpleParticleType)PrimepunchModParticleTypes.CYBORGSMOKE.get()), x, y, z, 3, 0.0, 0.0, 0.0, 0.1);
        }
        immediatesourceentity.m_20242_(true);
        PrimepunchMod.queueServerWork(60, () -> {
            if (!immediatesourceentity.m_9236_().m_5776_()) {
                immediatesourceentity.m_146870_();
            }
        });
    }
}

