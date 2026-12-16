/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.effect.MobEffectInstance
 *  net.minecraft.world.effect.MobEffects
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.LivingEntity
 */
package net.mcreator.primepunch.procedures;

import net.mcreator.primepunch.network.PrimepunchModVariables;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;

public class HealthstatbuttonpressProcedure {
    public static void execute(Entity entity) {
        if (entity == null) {
            return;
        }
        PrimepunchModVariables.PlayerVariables playerVariables = new PrimepunchModVariables.PlayerVariables();
        if (((PrimepunchModVariables.PlayerVariables)entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)playerVariables)).statpoints > 0.0) {
            LivingEntity _entity;
            LivingEntity _entity2;
            double _setval = ((PrimepunchModVariables.PlayerVariables)entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)new PrimepunchModVariables.PlayerVariables())).statpoints - 1.0;
            entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
                capability.statpoints = _setval;
                capability.syncPlayerVariables(entity);
            });
            _setval = ((PrimepunchModVariables.PlayerVariables)entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)new PrimepunchModVariables.PlayerVariables())).healthstat + 1.0;
            entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
                capability.healthstat = _setval;
                capability.syncPlayerVariables(entity);
            });
            if (entity instanceof LivingEntity && !(_entity2 = (LivingEntity)entity).m_9236_().m_5776_()) {
                _entity2.m_7292_(new MobEffectInstance(MobEffects.f_19616_, 100000, (int)((PrimepunchModVariables.PlayerVariables)entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)new PrimepunchModVariables.PlayerVariables())).healthstat, false, false));
            }
            if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).m_9236_().m_5776_()) {
                _entity.m_7292_(new MobEffectInstance(MobEffects.f_19605_, (int)(((PrimepunchModVariables.PlayerVariables)entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)new PrimepunchModVariables.PlayerVariables())).healthstat * 4.0), 255, false, false));
            }
        }
    }
}

