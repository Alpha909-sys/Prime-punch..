/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Holder
 *  net.minecraft.core.registries.Registries
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.server.level.ServerLevel
 *  net.minecraft.sounds.SoundEvent
 *  net.minecraft.sounds.SoundSource
 *  net.minecraft.world.damagesource.DamageSource
 *  net.minecraft.world.damagesource.DamageTypes
 *  net.minecraft.world.effect.MobEffect
 *  net.minecraft.world.effect.MobEffectInstance
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.EntityType
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.Mob
 *  net.minecraft.world.entity.MobSpawnType
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.level.Level$ExplosionInteraction
 *  net.minecraft.world.level.LevelAccessor
 *  net.minecraft.world.phys.AABB
 *  net.minecraft.world.phys.Vec3
 *  net.minecraftforge.registries.ForgeRegistries
 */
package net.mcreator.primepunch.procedures;

import java.util.Comparator;
import java.util.List;
import net.mcreator.primepunch.PrimepunchMod;
import net.mcreator.primepunch.entity.ArmoredGorillaEntity;
import net.mcreator.primepunch.init.PrimepunchModEntities;
import net.mcreator.primepunch.init.PrimepunchModMobEffects;
import net.mcreator.primepunch.procedures.SequenceSmashProcedure;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.registries.ForgeRegistries;

public class ArmorgorilatickProcedure {
    public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
        LivingEntity _livEnt8;
        LivingEntity _livEnt7;
        LivingEntity _livEnt6;
        LivingEntity _entity;
        if (entity == null) {
            return;
        }
        double Scaling = 0.0;
        if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).m_9236_().m_5776_()) {
            _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.MARTIALARTIST.get(), 10, 1, false, false));
        }
        if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).m_9236_().m_5776_()) {
            _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.VILLAIN.get(), 10, 1, false, false));
        }
        Vec3 _center = new Vec3(x, y, z);
        List<Entity> _entfound = world.m_6443_(Entity.class, new AABB(_center, _center).m_82400_(5.0), e -> true).stream().sorted(Comparator.comparingDouble(_entcnd -> _entcnd.m_20238_(_center))).toList();
        for (Entity entityiterator : _entfound) {
            LivingEntity _entity2;
            LivingEntity livingEntity;
            if (entity instanceof Mob) {
                Mob _mobEnt = (Mob)entity;
                livingEntity = _mobEnt.m_5448_();
            } else {
                livingEntity = null;
            }
            if (entityiterator != livingEntity || !(entity instanceof LivingEntity) || (_entity2 = (LivingEntity)entity).m_9236_().m_5776_()) continue;
            _entity2.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.CAN_ATTACK.get(), 1, 1, false, false));
        }
        if (!(!(Math.random() < 0.5) || !(entity instanceof LivingEntity) || !(_livEnt6 = (LivingEntity)entity).m_21023_((MobEffect)PrimepunchModMobEffects.CAN_ATTACK.get()) || entity instanceof LivingEntity && (_livEnt7 = (LivingEntity)entity).m_21023_((MobEffect)PrimepunchModMobEffects.STUNNED.get()) || entity instanceof LivingEntity && (_livEnt8 = (LivingEntity)entity).m_21023_((MobEffect)PrimepunchModMobEffects.COOLDOWN_3.get()))) {
            ServerLevel _level;
            LivingEntity _entity3;
            if (entity instanceof LivingEntity && !(_entity3 = (LivingEntity)entity).m_9236_().m_5776_()) {
                _entity3.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.COOLDOWN_3.get(), 100, 1, false, false));
            }
            if (entity instanceof LivingEntity && !(_entity3 = (LivingEntity)entity).m_9236_().m_5776_()) {
                _entity3.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.STUNNED.get(), 20, 1, false, false));
            }
            if (entity instanceof ArmoredGorillaEntity) {
                ((ArmoredGorillaEntity)entity).setAnimation("slam");
            }
            if (entity instanceof LivingEntity && !(_entity3 = (LivingEntity)entity).m_9236_().m_5776_()) {
                _entity3.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.STAYSTILL.get(), 20, 1, false, false));
            }
            if (entity instanceof LivingEntity && !(_entity3 = (LivingEntity)entity).m_9236_().m_5776_()) {
                _entity3.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.CLASH.get(), 4, 1, false, false));
            }
            if (entity instanceof LivingEntity && !(_entity3 = (LivingEntity)entity).m_9236_().m_5776_()) {
                _entity3.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.USINGMOVE.get(), 2, 1, false, false));
            }
            if (world instanceof ServerLevel) {
                _level = (ServerLevel)world;
                Entity entityToSpawn = ((EntityType)PrimepunchModEntities.SLAM_VFX.get()).m_262496_(_level, BlockPos.m_274561_((double)x, (double)y, (double)z), MobSpawnType.MOB_SUMMONED);
                if (entityToSpawn != null) {
                    entityToSpawn.m_146922_(world.m_213780_().m_188501_() * 360.0f);
                }
            }
            if (world instanceof Level) {
                _level = (Level)world;
                if (!_level.m_5776_()) {
                    _level.m_5594_(null, BlockPos.m_274561_((double)x, (double)y, (double)z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("primepunch:hardpunch")), SoundSource.HOSTILE, 1.0f, 1.0f);
                } else {
                    _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("primepunch:hardpunch")), SoundSource.HOSTILE, 1.0f, 1.0f, false);
                }
            }
            Vec3 _center2 = new Vec3(x, y, z);
            List<Entity> _entfound2 = world.m_6443_(Entity.class, new AABB(_center2, _center2).m_82400_(4.5), e -> true).stream().sorted(Comparator.comparingDouble(_entcnd -> _entcnd.m_20238_(_center2))).toList();
            for (Entity entityiterator : _entfound2) {
                LivingEntity _entity4;
                if (entityiterator == entity) continue;
                entityiterator.getPersistentData().m_128379_("nofalldamage", true);
                entityiterator.m_6469_(new DamageSource((Holder)world.m_9598_().m_175515_(Registries.f_268580_).m_246971_(DamageTypes.f_268585_), entity), 14.0f);
                if (entityiterator instanceof LivingEntity && !(_entity4 = (LivingEntity)entityiterator).m_9236_().m_5776_()) {
                    _entity4.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.DOWNEFFECT_2.get(), 1, 1, false, false));
                }
                PrimepunchMod.queueServerWork(1, () -> {
                    LivingEntity _entity;
                    if (entityiterator instanceof LivingEntity && !(_entity = (LivingEntity)entityiterator).m_9236_().m_5776_()) {
                        _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.IFRAME.get(), 20, 1, false, false));
                    }
                    if (entityiterator instanceof LivingEntity && !(_entity = (LivingEntity)entityiterator).m_9236_().m_5776_()) {
                        _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.FALL.get(), 200, 1, false, false));
                    }
                });
            }
            if (world.m_8055_(BlockPos.m_274561_((double)x, (double)(y - 1.0), (double)z)).m_60815_()) {
                if (entity instanceof LivingEntity && !(_entity3 = (LivingEntity)entity).m_9236_().m_5776_()) {
                    _entity3.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.IFRAME.get(), 4, 1, false, false));
                }
                if (entity instanceof LivingEntity && !(_entity3 = (LivingEntity)entity).m_9236_().m_5776_()) {
                    _entity3.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.CLASH.get(), 4, 1, false, false));
                }
                SequenceSmashProcedure.execute(world, x, y, z, entity);
                if (world instanceof Level && !(_level = (Level)world).m_5776_()) {
                    _level.m_254849_(null, x, y, z, 3.0f, Level.ExplosionInteraction.BLOCK);
                }
                PrimepunchMod.queueServerWork(2, () -> {
                    Level _level;
                    if (world instanceof Level && !(_level = (Level)world).m_5776_()) {
                        _level.m_254849_(null, x, y, z, 4.0f, Level.ExplosionInteraction.BLOCK);
                    }
                });
                entity.m_20256_(new Vec3(0.0, -1.0, 0.0));
            }
        }
    }
}

