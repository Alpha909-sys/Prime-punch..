/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.particles.ParticleOptions
 *  net.minecraft.core.particles.SimpleParticleType
 *  net.minecraft.server.level.ServerLevel
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.level.Level$ExplosionInteraction
 *  net.minecraft.world.level.LevelAccessor
 */
package net.mcreator.primepunch.procedures;

import net.mcreator.primepunch.init.PrimepunchModParticleTypes;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;

public class SonicshurikenProjectileHitsBlockProcedure {
    public static void execute(LevelAccessor world, double x, double y, double z) {
        Level _level;
        if (world instanceof Level && !(_level = (Level)world).m_5776_()) {
            _level.m_254849_(null, x, y, z, 4.0f, Level.ExplosionInteraction.NONE);
        }
        if (world instanceof ServerLevel) {
            _level = (ServerLevel)world;
            _level.m_8767_((ParticleOptions)((SimpleParticleType)PrimepunchModParticleTypes.ROCKPARTICLES.get()), x, y, z, 10, 0.0, 0.0, 0.0, 0.5);
        }
        if (world instanceof ServerLevel) {
            _level = (ServerLevel)world;
            _level.m_8767_((ParticleOptions)((SimpleParticleType)PrimepunchModParticleTypes.CYBORGFLAMEBOOM.get()), x, y, z, 10, 1.0, 1.0, 1.0, 0.1);
        }
    }
}

