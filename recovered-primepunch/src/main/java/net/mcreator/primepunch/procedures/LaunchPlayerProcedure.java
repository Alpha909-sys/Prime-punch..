/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.world.effect.MobEffect
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.level.ClipContext
 *  net.minecraft.world.level.ClipContext$Block
 *  net.minecraft.world.level.ClipContext$Fluid
 *  net.minecraft.world.level.LevelAccessor
 *  net.minecraft.world.phys.Vec3
 *  net.minecraftforge.event.entity.living.LivingEvent$LivingTickEvent
 *  net.minecraftforge.eventbus.api.Event
 *  net.minecraftforge.eventbus.api.SubscribeEvent
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 */
package net.mcreator.primepunch.procedures;

import javax.annotation.Nullable;
import net.mcreator.primepunch.PrimepunchMod;
import net.mcreator.primepunch.init.PrimepunchModMobEffects;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.event.entity.living.LivingEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber
public class LaunchPlayerProcedure {
    @SubscribeEvent
    public static void onEntityTick(LivingEvent.LivingTickEvent event) {
        LaunchPlayerProcedure.execute((Event)event, (LevelAccessor)event.getEntity().m_9236_(), (Entity)event.getEntity());
    }

    public static void execute(LevelAccessor world, Entity entity) {
        LaunchPlayerProcedure.execute(null, world, entity);
    }

    private static void execute(@Nullable Event event, LevelAccessor world, Entity entity) {
        LivingEntity _livEnt34;
        LivingEntity _livEnt30;
        LivingEntity _livEnt17;
        LivingEntity _livEnt15;
        LivingEntity _livEnt13;
        LivingEntity _entity;
        Entity _ent;
        LivingEntity _livEnt0;
        if (entity == null) {
            return;
        }
        if (entity instanceof LivingEntity && (_livEnt0 = (LivingEntity)entity).m_21023_((MobEffect)PrimepunchModMobEffects.KNOCKBACKEFFECT_2.get())) {
            _ent = entity;
            _ent.m_146922_(entity.m_146908_() + 180.0f);
            _ent.m_146926_(entity.m_146909_());
            _ent.m_5618_(_ent.m_146908_());
            _ent.m_5616_(_ent.m_146908_());
            _ent.f_19859_ = _ent.m_146908_();
            _ent.f_19860_ = _ent.m_146909_();
            if (_ent instanceof LivingEntity) {
                _entity = (LivingEntity)_ent;
                _entity.f_20884_ = _entity.m_146908_();
                _entity.f_20886_ = _entity.m_146908_();
            }
            entity.m_20256_(new Vec3((double)(entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0f), entity.m_20299_(1.0f).m_82549_(entity.m_20252_(1.0f).m_82490_(3.0)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123341_() - entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0f), entity.m_20299_(1.0f).m_82549_(entity.m_20252_(1.0f).m_82490_(0.0)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123341_()), 0.7, (double)(entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0f), entity.m_20299_(1.0f).m_82549_(entity.m_20252_(1.0f).m_82490_(3.0)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123343_() - entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0f), entity.m_20299_(1.0f).m_82549_(entity.m_20252_(1.0f).m_82490_(0.0)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123343_())));
            PrimepunchMod.queueServerWork(1, () -> {
                Entity _ent = entity;
                _ent.m_146922_(entity.m_146908_() + 180.0f);
                _ent.m_146926_(entity.m_146909_());
                _ent.m_5618_(_ent.m_146908_());
                _ent.m_5616_(_ent.m_146908_());
                _ent.f_19859_ = _ent.m_146908_();
                _ent.f_19860_ = _ent.m_146909_();
                if (_ent instanceof LivingEntity) {
                    LivingEntity _entity = (LivingEntity)_ent;
                    _entity.f_20884_ = _entity.m_146908_();
                    _entity.f_20886_ = _entity.m_146908_();
                }
            });
        }
        if (entity instanceof LivingEntity && (_livEnt13 = (LivingEntity)entity).m_21023_((MobEffect)PrimepunchModMobEffects.UPEFFECT_2.get())) {
            entity.m_20256_(new Vec3(0.0, 2.0, 0.0));
        }
        if (entity instanceof LivingEntity && (_livEnt15 = (LivingEntity)entity).m_21023_((MobEffect)PrimepunchModMobEffects.DOWNEFFECT_2.get())) {
            entity.m_20256_(new Vec3(0.0, -3.0, 0.0));
        }
        if (entity instanceof LivingEntity && (_livEnt17 = (LivingEntity)entity).m_21023_((MobEffect)PrimepunchModMobEffects.KNOCKBACKEFFECT_4.get())) {
            _ent = entity;
            _ent.m_146922_(entity.m_146908_() + 180.0f);
            _ent.m_146926_(entity.m_146909_());
            _ent.m_5618_(_ent.m_146908_());
            _ent.m_5616_(_ent.m_146908_());
            _ent.f_19859_ = _ent.m_146908_();
            _ent.f_19860_ = _ent.m_146909_();
            if (_ent instanceof LivingEntity) {
                _entity = (LivingEntity)_ent;
                _entity.f_20884_ = _entity.m_146908_();
                _entity.f_20886_ = _entity.m_146908_();
            }
            entity.m_20256_(new Vec3((double)(entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0f), entity.m_20299_(1.0f).m_82549_(entity.m_20252_(1.0f).m_82490_(8.0)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123341_() - entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0f), entity.m_20299_(1.0f).m_82549_(entity.m_20252_(1.0f).m_82490_(0.0)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123341_()), 0.7, (double)(entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0f), entity.m_20299_(1.0f).m_82549_(entity.m_20252_(1.0f).m_82490_(8.0)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123343_() - entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0f), entity.m_20299_(1.0f).m_82549_(entity.m_20252_(1.0f).m_82490_(0.0)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123343_())));
            PrimepunchMod.queueServerWork(1, () -> {
                Entity _ent = entity;
                _ent.m_146922_(entity.m_146908_() + 180.0f);
                _ent.m_146926_(entity.m_146909_());
                _ent.m_5618_(_ent.m_146908_());
                _ent.m_5616_(_ent.m_146908_());
                _ent.f_19859_ = _ent.m_146908_();
                _ent.f_19860_ = _ent.m_146909_();
                if (_ent instanceof LivingEntity) {
                    LivingEntity _entity = (LivingEntity)_ent;
                    _entity.f_20884_ = _entity.m_146908_();
                    _entity.f_20886_ = _entity.m_146908_();
                }
            });
        }
        if (entity instanceof LivingEntity && (_livEnt30 = (LivingEntity)entity).m_21023_((MobEffect)PrimepunchModMobEffects.FLYFOWR.get())) {
            entity.m_20256_(new Vec3(Math.sin(Math.toRadians(entity.m_146908_() + 180.0f)) * 2.0 * 0.5, 0.0, Math.cos(Math.toRadians(entity.m_146908_())) * 2.0 * 0.5));
        }
        if (entity instanceof LivingEntity && (_livEnt34 = (LivingEntity)entity).m_21023_((MobEffect)PrimepunchModMobEffects.LAUNCHPLAYERALOT.get())) {
            entity.m_20256_(new Vec3(Math.sin(Math.toRadians(entity.m_146908_() + 180.0f)) * 2.0 * 2.0, 0.0, Math.cos(Math.toRadians(entity.m_146908_())) * 2.0 * 2.0));
        }
    }
}

