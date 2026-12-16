/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.server.level.ServerPlayer
 *  net.minecraft.sounds.SoundEvent
 *  net.minecraft.sounds.SoundSource
 *  net.minecraft.world.effect.MobEffect
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.level.GameRules
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.level.Level$ExplosionInteraction
 *  net.minecraft.world.level.LevelAccessor
 *  net.minecraftforge.registries.ForgeRegistries
 */
package net.mcreator.primepunch.procedures;

import net.mcreator.primepunch.init.PrimepunchModMobEffects;
import net.mcreator.primepunch.procedures.SequenceSmashProcedure;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.GameRules;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraftforge.registries.ForgeRegistries;

public class FallOnEffectActiveTickProcedure {
    public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
        if (entity == null) {
            return;
        }
        if (world.m_8055_(BlockPos.m_274561_((double)x, (double)(y - 1.0), (double)z)).m_60815_()) {
            Level _level;
            if (world.m_6106_().m_5470_().m_46207_(GameRules.f_46132_)) {
                if (world instanceof Level && !(_level = (Level)world).m_5776_()) {
                    _level.m_254849_(null, x, y, z, 2.0f, Level.ExplosionInteraction.BLOCK);
                }
                if (world instanceof Level && !(_level = (Level)world).m_5776_()) {
                    _level.m_254849_(null, x, y, z, 3.0f, Level.ExplosionInteraction.BLOCK);
                }
            }
            if (world instanceof Level) {
                _level = (Level)world;
                if (!_level.m_5776_()) {
                    _level.m_5594_(null, BlockPos.m_274561_((double)x, (double)y, (double)z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("primepunch:crumble")), SoundSource.HOSTILE, 1.0f, 1.0f);
                } else {
                    _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("primepunch:crumble")), SoundSource.HOSTILE, 1.0f, 1.0f, false);
                }
            }
            SequenceSmashProcedure.execute(world, x, y, z, entity);
            if (entity instanceof LivingEntity) {
                LivingEntity _entity = (LivingEntity)entity;
                _entity.m_21195_((MobEffect)PrimepunchModMobEffects.FALL.get());
            }
            Entity _ent = entity;
            _ent.m_6021_(x, y, z);
            if (_ent instanceof ServerPlayer) {
                ServerPlayer _serverPlayer = (ServerPlayer)_ent;
                _serverPlayer.f_8906_.m_9774_(x, y, z, _ent.m_146908_(), _ent.m_146909_());
            }
        }
    }
}

