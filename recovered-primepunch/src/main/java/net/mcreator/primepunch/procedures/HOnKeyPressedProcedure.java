/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.effect.MobEffect
 *  net.minecraft.world.effect.MobEffectInstance
 *  net.minecraft.world.effect.MobEffects
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.LivingEntity
 */
package net.mcreator.primepunch.procedures;

import net.mcreator.primepunch.init.PrimepunchModMobEffects;
import net.mcreator.primepunch.network.PrimepunchModVariables;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;

public class HOnKeyPressedProcedure {
    public static void execute(Entity entity) {
        LivingEntity _livEnt0;
        if (entity == null) {
            return;
        }
        if (!(entity instanceof LivingEntity) || !(_livEnt0 = (LivingEntity)entity).m_21023_((MobEffect)PrimepunchModMobEffects.COOLDOWN_1.get())) {
            LivingEntity _entity;
            if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).m_9236_().m_5776_()) {
                _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.COOLDOWN_1.get(), 150, 1, false, false));
            }
            if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).m_9236_().m_5776_()) {
                _entity.m_7292_(new MobEffectInstance(MobEffects.f_19596_, 40, (int)(2.0 + ((PrimepunchModVariables.PlayerVariables)entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)new PrimepunchModVariables.PlayerVariables())).level / 15.0), false, false));
            }
        }
    }
}

