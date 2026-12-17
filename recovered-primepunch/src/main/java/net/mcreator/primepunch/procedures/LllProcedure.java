/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.particles.ParticleOptions
 *  net.minecraft.core.particles.SimpleParticleType
 *  net.minecraft.server.level.ServerLevel
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.level.LevelAccessor
 */
package net.mcreator.primepunch.procedures;

import net.mcreator.primepunch.init.PrimepunchModParticleTypes;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class LllProcedure {
    public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
        if (entity == null) {
            return;
        }
        double xRadius = 0.0;
        double zRadius = 0.0;
        double degree = 0.0;
        double x_pos = 0.0;
        double y_pos = 0.0;
        double z_pos = 0.0;
        double Scaling = 0.0;
        degree = Math.toRadians(entity.m_146908_());
        xRadius = 1.0;
        zRadius = 1.0;
        for (int index0 = 0; index0 < 36; ++index0) {
            x_pos = x + Math.cos(degree) * xRadius;
            y_pos = y + 1.4;
            z_pos = z + Math.sin(degree) * zRadius;
            if (world instanceof ServerLevel) {
                ServerLevel _level = (ServerLevel)world;
                _level.m_8767_((ParticleOptions)((SimpleParticleType)PrimepunchModParticleTypes.BIGROCKPARTICLES.get()), x_pos, y_pos, z_pos, 3, 0.0, 0.0, 0.0, 1.0);
            }
            degree += Math.toRadians(10.0);
        }
    }
}

