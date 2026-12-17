/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.commands.CommandSource
 *  net.minecraft.commands.CommandSourceStack
 *  net.minecraft.core.BlockPos
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.server.level.ServerLevel
 *  net.minecraft.sounds.SoundEvent
 *  net.minecraft.sounds.SoundSource
 *  net.minecraft.world.effect.MobEffect
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.level.LevelAccessor
 *  net.minecraftforge.event.entity.living.LivingAttackEvent
 *  net.minecraftforge.eventbus.api.Event
 *  net.minecraftforge.eventbus.api.SubscribeEvent
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.registries.ForgeRegistries
 */
package net.mcreator.primepunch.procedures;

import javax.annotation.Nullable;
import net.mcreator.primepunch.init.PrimepunchModMobEffects;
import net.minecraft.commands.CommandSource;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraftforge.event.entity.living.LivingAttackEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.ForgeRegistries;

@Mod.EventBusSubscriber
public class IframehandlerProcedure {
    @SubscribeEvent
    public static void onEntityAttacked(LivingAttackEvent event) {
        if (event != null && event.getEntity() != null) {
            IframehandlerProcedure.execute((Event)event, (LevelAccessor)event.getEntity().m_9236_(), event.getEntity().m_20185_(), event.getEntity().m_20186_(), event.getEntity().m_20189_(), (Entity)event.getEntity(), event.getSource().m_7639_());
        }
    }

    public static void execute(LevelAccessor world, double x, double y, double z, Entity entity, Entity sourceentity) {
        IframehandlerProcedure.execute(null, world, x, y, z, entity, sourceentity);
    }

    private static void execute(@Nullable Event event, LevelAccessor world, double x, double y, double z, Entity entity, Entity sourceentity) {
        LivingEntity _livEnt3;
        LivingEntity _livEnt2;
        LivingEntity _livEnt1;
        LivingEntity _livEnt0;
        if (entity == null || sourceentity == null) {
            return;
        }
        if ((entity instanceof LivingEntity && (_livEnt0 = (LivingEntity)entity).m_21023_((MobEffect)PrimepunchModMobEffects.IFRAME.get()) || entity instanceof LivingEntity && (_livEnt1 = (LivingEntity)entity).m_21023_((MobEffect)PrimepunchModMobEffects.FALL.get())) && event != null && event.isCancelable()) {
            event.setCanceled(true);
        }
        if (entity instanceof LivingEntity && (_livEnt2 = (LivingEntity)entity).m_21023_((MobEffect)PrimepunchModMobEffects.CLASH.get()) && sourceentity instanceof LivingEntity && (_livEnt3 = (LivingEntity)sourceentity).m_21023_((MobEffect)PrimepunchModMobEffects.CLASH.get())) {
            Entity _ent = entity;
            if (!_ent.m_9236_().m_5776_() && _ent.m_20194_() != null) {
                _ent.m_20194_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, _ent.m_20182_(), _ent.m_20155_(), _ent.m_9236_() instanceof ServerLevel ? (ServerLevel)_ent.m_9236_() : null, 4, _ent.m_7755_().getString(), _ent.m_5446_(), _ent.m_9236_().m_7654_(), _ent), "/photon fx photon:clash entity @s 0 0.5 0 0 0 0 0 false true");
            }
            if (world instanceof Level) {
                Level _level = (Level)world;
                if (!_level.m_5776_()) {
                    _level.m_5594_(null, BlockPos.m_274561_((double)x, (double)y, (double)z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("primepunch:sonicbass")), SoundSource.HOSTILE, 1.0f, 1.0f);
                } else {
                    _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("primepunch:sonicbass")), SoundSource.HOSTILE, 1.0f, 1.0f, false);
                }
            }
            if (event != null && event.isCancelable()) {
                event.setCanceled(true);
            }
        }
    }
}

