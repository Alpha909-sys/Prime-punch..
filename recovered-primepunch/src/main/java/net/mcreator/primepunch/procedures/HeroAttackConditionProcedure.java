/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.effect.MobEffect
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.LivingEntity
 */
package net.mcreator.primepunch.procedures;

import net.mcreator.primepunch.init.PrimepunchModMobEffects;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;

public class HeroAttackConditionProcedure {
    public static boolean execute(Entity entity) {
        LivingEntity _livEnt0;
        if (entity == null) {
            return false;
        }
        return entity instanceof LivingEntity && (_livEnt0 = (LivingEntity)entity).m_21023_((MobEffect)PrimepunchModMobEffects.VILLAIN.get());
    }
}

