/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.world.effect.MobEffect
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraftforge.event.entity.living.LivingHurtEvent
 *  net.minecraftforge.eventbus.api.Event
 *  net.minecraftforge.eventbus.api.SubscribeEvent
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 */
package net.mcreator.primepunch.procedures;

import javax.annotation.Nullable;
import net.mcreator.primepunch.init.PrimepunchModMobEffects;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber
public class HeroProtectionProcedure {
    @SubscribeEvent
    public static void onEntityAttacked(LivingHurtEvent event) {
        if (event != null && event.getEntity() != null) {
            HeroProtectionProcedure.execute((Event)event, (Entity)event.getEntity(), event.getSource().m_7639_());
        }
    }

    public static void execute(Entity entity, Entity sourceentity) {
        HeroProtectionProcedure.execute(null, entity, sourceentity);
    }

    private static void execute(@Nullable Event event, Entity entity, Entity sourceentity) {
        LivingEntity _livEnt1;
        LivingEntity _livEnt0;
        if (entity == null || sourceentity == null) {
            return;
        }
        if (entity instanceof LivingEntity && (_livEnt0 = (LivingEntity)entity).m_21023_((MobEffect)PrimepunchModMobEffects.HERO.get()) && sourceentity instanceof LivingEntity && (_livEnt1 = (LivingEntity)sourceentity).m_21023_((MobEffect)PrimepunchModMobEffects.HERO.get()) && event != null && event.isCancelable()) {
            event.setCanceled(true);
        }
    }
}

