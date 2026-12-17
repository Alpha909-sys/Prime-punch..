/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.particles.ParticleOptions
 *  net.minecraft.core.particles.ParticleTypes
 *  net.minecraft.core.particles.SimpleParticleType
 *  net.minecraft.server.level.ServerLevel
 *  net.minecraft.world.effect.MobEffect
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.level.LevelAccessor
 *  net.minecraft.world.level.block.Block
 *  net.minecraft.world.level.block.state.BlockState
 */
package net.mcreator.primepunch.procedures;

import net.mcreator.primepunch.init.PrimepunchModMobEffects;
import net.mcreator.primepunch.init.PrimepunchModParticleTypes;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;

public class KnockbackOnEffectActiveTickProcedure {
    public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
        ServerLevel _level;
        if (entity == null) {
            return;
        }
        world.m_46796_(2001, BlockPos.m_274561_((double)x, (double)y, (double)z), Block.m_49956_((BlockState)world.m_8055_(BlockPos.m_274561_((double)x, (double)(entity.m_20186_() - 1.0), (double)z))));
        if (world instanceof ServerLevel) {
            _level = (ServerLevel)world;
            _level.m_8767_((ParticleOptions)ParticleTypes.f_123777_, x, y, z, 2, 0.0, 0.0, 0.0, 0.02);
        }
        entity.getPersistentData().m_128379_("nofalldamage", true);
        if (world.m_8055_(BlockPos.m_274561_((double)(entity.m_20185_() + 1.0), (double)(entity.m_20186_() + 1.0), (double)(entity.m_20189_() + 0.0))).m_60815_() || world.m_8055_(BlockPos.m_274561_((double)(entity.m_20185_() - 1.0), (double)(entity.m_20186_() + 1.0), (double)(entity.m_20189_() + 0.0))).m_60815_() || world.m_8055_(BlockPos.m_274561_((double)(entity.m_20185_() - 0.0), (double)(entity.m_20186_() + 1.0), (double)(entity.m_20189_() + 1.0))).m_60815_() || world.m_8055_(BlockPos.m_274561_((double)(entity.m_20185_() - 0.0), (double)(entity.m_20186_() + 1.0), (double)(entity.m_20189_() - 1.0))).m_60815_()) {
            if (entity instanceof LivingEntity) {
                LivingEntity _entity = (LivingEntity)entity;
                _entity.m_21195_((MobEffect)PrimepunchModMobEffects.KNOCKBACK.get());
            }
            if (world instanceof ServerLevel) {
                _level = (ServerLevel)world;
                _level.m_8767_((ParticleOptions)((SimpleParticleType)PrimepunchModParticleTypes.ROCKPARTICLES.get()), x, y, z, 15, 0.0, 0.0, 0.0, 1.0);
            }
        }
    }
}

