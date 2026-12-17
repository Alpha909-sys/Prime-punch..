/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.effect.MobEffect
 *  net.minecraft.world.effect.MobEffectInstance
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.level.GameRules
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.level.Level$ExplosionInteraction
 *  net.minecraft.world.level.LevelAccessor
 */
package net.mcreator.primepunch.procedures;

import net.mcreator.primepunch.PrimepunchMod;
import net.mcreator.primepunch.init.PrimepunchModMobEffects;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.GameRules;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;

public class ExtremeknockbackEffectExpiresProcedure {
    public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
        LivingEntity _entity;
        if (entity == null) {
            return;
        }
        if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).m_9236_().m_5776_()) {
            _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.SMOKEPOOFS.get(), 1, 1, false, false));
        }
        if (world.m_6106_().m_5470_().m_46207_(GameRules.f_46132_)) {
            Level _level;
            if (world instanceof Level && !(_level = (Level)world).m_5776_()) {
                _level.m_254849_(null, x, y + 1.0, z, 3.0f, Level.ExplosionInteraction.BLOCK);
            }
            PrimepunchMod.queueServerWork(2, () -> {
                Level _level;
                if (world instanceof Level && !(_level = (Level)world).m_5776_()) {
                    _level.m_254849_(null, x, y + 1.0, z, 3.0f, Level.ExplosionInteraction.BLOCK);
                }
            });
        }
    }
}

