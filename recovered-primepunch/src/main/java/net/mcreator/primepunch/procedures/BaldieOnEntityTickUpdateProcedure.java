/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.commands.arguments.EntityAnchorArgument$Anchor
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.particles.ParticleOptions
 *  net.minecraft.core.particles.ParticleTypes
 *  net.minecraft.core.particles.SimpleParticleType
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.server.level.ServerLevel
 *  net.minecraft.sounds.SoundEvent
 *  net.minecraft.sounds.SoundSource
 *  net.minecraft.world.effect.MobEffect
 *  net.minecraft.world.effect.MobEffectInstance
 *  net.minecraft.world.effect.MobEffects
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.EntityType
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.Mob
 *  net.minecraft.world.entity.MobSpawnType
 *  net.minecraft.world.level.ClipContext
 *  net.minecraft.world.level.ClipContext$Block
 *  net.minecraft.world.level.ClipContext$Fluid
 *  net.minecraft.world.level.GameRules
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.level.LevelAccessor
 *  net.minecraft.world.phys.AABB
 *  net.minecraft.world.phys.Vec3
 *  net.minecraftforge.registries.ForgeRegistries
 */
package net.mcreator.primepunch.procedures;

import java.util.Comparator;
import java.util.List;
import net.mcreator.primepunch.PrimepunchMod;
import net.mcreator.primepunch.entity.BaldieEntity;
import net.mcreator.primepunch.init.PrimepunchModEntities;
import net.mcreator.primepunch.init.PrimepunchModGameRules;
import net.mcreator.primepunch.init.PrimepunchModMobEffects;
import net.mcreator.primepunch.init.PrimepunchModParticleTypes;
import net.mcreator.primepunch.procedures.SaitamanrmlProcedure;
import net.mcreator.primepunch.procedures.SonicandsaitamadmgflashProcedure;
import net.mcreator.primepunch.procedures.SrspunchdestructionProcedure;
import net.mcreator.primepunch.procedures.StmaomniprocedProcedure;
import net.mcreator.primepunch.procedures.StmaseriouspunchdProcedure;
import net.minecraft.commands.arguments.EntityAnchorArgument;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.GameRules;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.registries.ForgeRegistries;

public class BaldieOnEntityTickUpdateProcedure {
    public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
        LivingEntity _livEnt6;
        LivingEntity _entity;
        LivingEntity _entity2;
        if (entity == null) {
            return;
        }
        double Scaling = 0.0;
        double metz = 0.0;
        double mety = 0.0;
        double metx = 0.0;
        if (entity instanceof LivingEntity && !(_entity2 = (LivingEntity)entity).m_9236_().m_5776_()) {
            _entity2.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.SAITAMA.get(), 10, 1, false, false));
        }
        if (entity instanceof LivingEntity && !(_entity2 = (LivingEntity)entity).m_9236_().m_5776_()) {
            _entity2.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.HERO.get(), 10, 1, false, false));
        }
        Vec3 _center = new Vec3(x, y, z);
        List<Entity> _entfound = world.m_6443_(Entity.class, new AABB(_center, _center).m_82400_(20.0), e -> true).stream().sorted(Comparator.comparingDouble(_entcnd -> _entcnd.m_20238_(_center))).toList();
        for (Entity entityiterator : _entfound) {
            LivingEntity livingEntity;
            if (entity instanceof Mob) {
                Mob _mobEnt = (Mob)entity;
                livingEntity = _mobEnt.m_5448_();
            } else {
                livingEntity = null;
            }
            if (entityiterator != livingEntity || !(entity instanceof LivingEntity) || (_entity = (LivingEntity)entity).m_9236_().m_5776_()) continue;
            _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.CAN_ATTACK.get(), 1, 1, false, false));
        }
        if (entity instanceof LivingEntity && (_livEnt6 = (LivingEntity)entity).m_21023_((MobEffect)PrimepunchModMobEffects.CAN_ATTACK.get())) {
            LivingEntity livingEntity;
            if (entity instanceof Mob) {
                Mob _mobEnt = (Mob)entity;
                livingEntity = _mobEnt.m_5448_();
            } else {
                livingEntity = null;
            }
            if (livingEntity.m_6084_()) {
                LivingEntity _livEnt140;
                LivingEntity _livEnt139;
                LivingEntity _livEnt138;
                LivingEntity _livEnt101;
                LivingEntity _livEnt100;
                LivingEntity _livEnt99;
                LivingEntity _livEnt74;
                LivingEntity _livEnt73;
                LivingEntity _livEnt72;
                ServerLevel _level;
                LivingEntity _livEnt55;
                LivingEntity _livEnt54;
                LivingEntity _livEnt53;
                Mob _mobEnt;
                LivingEntity _livEnt11;
                LivingEntity _livEnt10;
                LivingEntity _livEnt9;
                if (!(!(Math.random() < 0.5) || !(entity instanceof LivingEntity) || !(_livEnt9 = (LivingEntity)entity).m_21023_((MobEffect)PrimepunchModMobEffects.CAN_ATTACK.get()) || entity instanceof LivingEntity && (_livEnt10 = (LivingEntity)entity).m_21023_((MobEffect)PrimepunchModMobEffects.STUNNED.get()) || entity instanceof LivingEntity && (_livEnt11 = (LivingEntity)entity).m_21023_((MobEffect)PrimepunchModMobEffects.COOLDOWN_1.get()))) {
                    LivingEntity livingEntity2;
                    LivingEntity livingEntity3;
                    LivingEntity livingEntity4;
                    if (entity instanceof Mob) {
                        _mobEnt = (Mob)entity;
                        livingEntity4 = _mobEnt.m_5448_();
                    } else {
                        livingEntity4 = null;
                    }
                    double d = livingEntity4.m_20185_();
                    if (entity instanceof Mob) {
                        _mobEnt = (Mob)entity;
                        livingEntity3 = _mobEnt.m_5448_();
                    } else {
                        livingEntity3 = null;
                    }
                    double d2 = livingEntity3.m_20186_();
                    if (entity instanceof Mob) {
                        _mobEnt = (Mob)entity;
                        livingEntity2 = _mobEnt.m_5448_();
                    } else {
                        livingEntity2 = null;
                    }
                    entity.m_7618_(EntityAnchorArgument.Anchor.EYES, new Vec3(d, d2, livingEntity2.m_20189_()));
                    if (entity instanceof BaldieEntity) {
                        ((BaldieEntity)entity).setAnimation("normalpunchstma");
                    }
                    if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).m_9236_().m_5776_()) {
                        _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.COOLDOWN_1.get(), 80, 1, false, false));
                    }
                    if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).m_9236_().m_5776_()) {
                        _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.STUNNED.get(), 20, 1, false, false));
                    }
                    if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).m_9236_().m_5776_()) {
                        _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.IFRAME.get(), 20, 1, false, false));
                    }
                    PrimepunchMod.queueServerWork(10, () -> {
                        ServerLevel _level;
                        LivingEntity _entity;
                        if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).m_9236_().m_5776_()) {
                            _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.USINGMOVE.get(), 2, 1, false, false));
                        }
                        if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).m_9236_().m_5776_()) {
                            _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.SMOKEPOOFS.get(), 1, 1, false, false));
                        }
                        if (world instanceof ServerLevel) {
                            _level = (ServerLevel)world;
                            Entity entityToSpawn = ((EntityType)PrimepunchModEntities.NORMALPUNCHVFX.get()).m_262496_(_level, BlockPos.m_274561_((double)entity.m_20185_(), (double)entity.m_20186_(), (double)entity.m_20189_()), MobSpawnType.MOB_SUMMONED);
                            if (entityToSpawn != null) {
                                entityToSpawn.m_146922_(entity.m_146908_());
                                entityToSpawn.m_5618_(entity.m_146908_());
                                entityToSpawn.m_5616_(entity.m_146908_());
                            }
                        }
                        SaitamanrmlProcedure.execute(world, entity);
                        if (world instanceof ServerLevel) {
                            _level = (ServerLevel)world;
                            _level.m_8767_((ParticleOptions)((SimpleParticleType)PrimepunchModParticleTypes.BIGROCKPARTICLES.get()), (double)entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0f), entity.m_20299_(1.0f).m_82549_(entity.m_20252_(1.0f).m_82490_(5.0)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123341_(), (double)entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0f), entity.m_20299_(1.0f).m_82549_(entity.m_20252_(1.0f).m_82490_(5.0)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123342_(), (double)entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0f), entity.m_20299_(1.0f).m_82549_(entity.m_20252_(1.0f).m_82490_(5.0)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123343_(), 7, 5.0, 0.0, 5.0, 0.1);
                        }
                        PrimepunchMod.queueServerWork(3, () -> {
                            if (world instanceof ServerLevel) {
                                ServerLevel _level = (ServerLevel)world;
                                _level.m_8767_((ParticleOptions)((SimpleParticleType)PrimepunchModParticleTypes.BIGROCKPARTICLES.get()), (double)entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0f), entity.m_20299_(1.0f).m_82549_(entity.m_20252_(1.0f).m_82490_(10.0)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123341_(), (double)entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0f), entity.m_20299_(1.0f).m_82549_(entity.m_20252_(1.0f).m_82490_(10.0)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123342_(), (double)entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0f), entity.m_20299_(1.0f).m_82549_(entity.m_20252_(1.0f).m_82490_(10.0)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123343_(), 7, 5.0, 0.0, 5.0, 0.1);
                            }
                            PrimepunchMod.queueServerWork(3, () -> {
                                if (world instanceof ServerLevel) {
                                    ServerLevel _level = (ServerLevel)world;
                                    _level.m_8767_((ParticleOptions)((SimpleParticleType)PrimepunchModParticleTypes.BIGROCKPARTICLES.get()), (double)entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0f), entity.m_20299_(1.0f).m_82549_(entity.m_20252_(1.0f).m_82490_(15.0)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123341_(), (double)entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0f), entity.m_20299_(1.0f).m_82549_(entity.m_20252_(1.0f).m_82490_(15.0)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123342_(), (double)entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0f), entity.m_20299_(1.0f).m_82549_(entity.m_20252_(1.0f).m_82490_(15.0)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123343_(), 7, 5.0, 0.0, 5.0, 0.1);
                                }
                                PrimepunchMod.queueServerWork(3, () -> {
                                    if (world instanceof ServerLevel) {
                                        ServerLevel _level = (ServerLevel)world;
                                        _level.m_8767_((ParticleOptions)((SimpleParticleType)PrimepunchModParticleTypes.BIGROCKPARTICLES.get()), (double)entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0f), entity.m_20299_(1.0f).m_82549_(entity.m_20252_(1.0f).m_82490_(20.0)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123341_(), (double)entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0f), entity.m_20299_(1.0f).m_82549_(entity.m_20252_(1.0f).m_82490_(20.0)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123342_(), (double)entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0f), entity.m_20299_(1.0f).m_82549_(entity.m_20252_(1.0f).m_82490_(20.0)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123343_(), 7, 5.0, 0.0, 5.0, 0.1);
                                    }
                                });
                            });
                        });
                    });
                }
                if (!(!(Math.random() < 0.5) || !(entity instanceof LivingEntity) || !(_livEnt53 = (LivingEntity)entity).m_21023_((MobEffect)PrimepunchModMobEffects.CAN_ATTACK.get()) || entity instanceof LivingEntity && (_livEnt54 = (LivingEntity)entity).m_21023_((MobEffect)PrimepunchModMobEffects.STUNNED.get()) || entity instanceof LivingEntity && (_livEnt55 = (LivingEntity)entity).m_21023_((MobEffect)PrimepunchModMobEffects.COOLDOWN_2.get()))) {
                    LivingEntity livingEntity5;
                    LivingEntity livingEntity6;
                    LivingEntity livingEntity7;
                    if (entity instanceof Mob) {
                        _mobEnt = (Mob)entity;
                        livingEntity7 = _mobEnt.m_5448_();
                    } else {
                        livingEntity7 = null;
                    }
                    double d = livingEntity7.m_20185_();
                    if (entity instanceof Mob) {
                        _mobEnt = (Mob)entity;
                        livingEntity6 = _mobEnt.m_5448_();
                    } else {
                        livingEntity6 = null;
                    }
                    double d3 = livingEntity6.m_20186_();
                    if (entity instanceof Mob) {
                        _mobEnt = (Mob)entity;
                        livingEntity5 = _mobEnt.m_5448_();
                    } else {
                        livingEntity5 = null;
                    }
                    entity.m_7618_(EntityAnchorArgument.Anchor.EYES, new Vec3(d, d3, livingEntity5.m_20189_()));
                    if (entity instanceof BaldieEntity) {
                        ((BaldieEntity)entity).setAnimation("consecutivenormal");
                    }
                    if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).m_9236_().m_5776_()) {
                        _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.COOLDOWN_2.get(), 200, 1, false, false));
                    }
                    if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).m_9236_().m_5776_()) {
                        _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.STUNNED.get(), 40, 1, false, false));
                    }
                    if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).m_9236_().m_5776_()) {
                        _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.USINGMOVE.get(), 2, 1, false, false));
                    }
                    if (world instanceof ServerLevel) {
                        _level = (ServerLevel)world;
                        Entity entityToSpawn = ((EntityType)PrimepunchModEntities.CONSCPUNCHES.get()).m_262496_(_level, BlockPos.m_274561_((double)x, (double)y, (double)z), MobSpawnType.MOB_SUMMONED);
                        if (entityToSpawn != null) {
                            entityToSpawn.m_146922_(world.m_213780_().m_188501_() * 360.0f);
                        }
                    }
                    SonicandsaitamadmgflashProcedure.execute(world, entity);
                    PrimepunchMod.queueServerWork(5, () -> {
                        SonicandsaitamadmgflashProcedure.execute(world, entity);
                        PrimepunchMod.queueServerWork(5, () -> {
                            SonicandsaitamadmgflashProcedure.execute(world, entity);
                            PrimepunchMod.queueServerWork(5, () -> {
                                SonicandsaitamadmgflashProcedure.execute(world, entity);
                                PrimepunchMod.queueServerWork(5, () -> SonicandsaitamadmgflashProcedure.execute(world, entity));
                            });
                        });
                    });
                }
                if (!(!(Math.random() < 0.5) || !(entity instanceof LivingEntity) || !(_livEnt72 = (LivingEntity)entity).m_21023_((MobEffect)PrimepunchModMobEffects.CAN_ATTACK.get()) || entity instanceof LivingEntity && (_livEnt73 = (LivingEntity)entity).m_21023_((MobEffect)PrimepunchModMobEffects.STUNNED.get()) || entity instanceof LivingEntity && (_livEnt74 = (LivingEntity)entity).m_21023_((MobEffect)PrimepunchModMobEffects.COOLDOWN_3.get()))) {
                    LivingEntity livingEntity8;
                    LivingEntity livingEntity9;
                    LivingEntity livingEntity10;
                    if (entity instanceof Mob) {
                        _mobEnt = (Mob)entity;
                        livingEntity10 = _mobEnt.m_5448_();
                    } else {
                        livingEntity10 = null;
                    }
                    double d = livingEntity10.m_20185_();
                    if (entity instanceof Mob) {
                        _mobEnt = (Mob)entity;
                        livingEntity9 = _mobEnt.m_5448_();
                    } else {
                        livingEntity9 = null;
                    }
                    double d4 = livingEntity9.m_20186_();
                    if (entity instanceof Mob) {
                        _mobEnt = (Mob)entity;
                        livingEntity8 = _mobEnt.m_5448_();
                    } else {
                        livingEntity8 = null;
                    }
                    entity.m_7618_(EntityAnchorArgument.Anchor.EYES, new Vec3(d, d4, livingEntity8.m_20189_()));
                    if (entity instanceof BaldieEntity) {
                        ((BaldieEntity)entity).setAnimation("seriouscrack");
                    }
                    if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).m_9236_().m_5776_()) {
                        _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.COOLDOWN_3.get(), 200, 1, false, false));
                    }
                    if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).m_9236_().m_5776_()) {
                        _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.STUNNED.get(), 20, 1, false, false));
                    }
                    if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).m_9236_().m_5776_()) {
                        _entity.m_7292_(new MobEffectInstance(MobEffects.f_19597_, 20, 5, false, false));
                    }
                    if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).m_9236_().m_5776_()) {
                        _entity.m_7292_(new MobEffectInstance(MobEffects.f_19610_, 20, 5, false, false));
                    }
                    PrimepunchMod.queueServerWork(20, () -> {
                        ServerLevel _level;
                        LivingEntity _entity;
                        if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).m_9236_().m_5776_()) {
                            _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.SAITAMASHOCKWAVE.get(), 2, 5, false, false));
                        }
                        if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).m_9236_().m_5776_()) {
                            _entity.m_7292_(new MobEffectInstance(MobEffects.f_19605_, 100, 3, false, false));
                        }
                        if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).m_9236_().m_5776_()) {
                            _entity.m_7292_(new MobEffectInstance(MobEffects.f_19596_, 400, 3, false, false));
                        }
                        if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).m_9236_().m_5776_()) {
                            _entity.m_7292_(new MobEffectInstance(MobEffects.f_19600_, 400, 3, false, false));
                        }
                        if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).m_9236_().m_5776_()) {
                            _entity.m_7292_(new MobEffectInstance(MobEffects.f_19606_, 400, 3, false, false));
                        }
                        if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).m_9236_().m_5776_()) {
                            _entity.m_7292_(new MobEffectInstance(MobEffects.f_19603_, 400, 3, false, false));
                        }
                        if (world instanceof ServerLevel) {
                            _level = (ServerLevel)world;
                            _level.m_8767_((ParticleOptions)((SimpleParticleType)PrimepunchModParticleTypes.ROCKPARTICLES.get()), x, y, z, 30, 9.0, 0.0, 9.0, 0.2);
                        }
                        if (world instanceof ServerLevel) {
                            _level = (ServerLevel)world;
                            _level.m_8767_((ParticleOptions)ParticleTypes.f_123777_, x, y, z, 30, 9.0, 0.0, 9.0, 0.05);
                        }
                        Vec3 _center = new Vec3(x, y, z);
                        List<Entity> _entfound = world.m_6443_(Entity.class, new AABB(_center, _center).m_82400_(9.0), e -> true).stream().sorted(Comparator.comparingDouble(_entcnd -> _entcnd.m_20238_(_center))).toList();
                        for (Entity entityiterator : _entfound) {
                            LivingEntity _entity2;
                            if (entityiterator == entity || !(entityiterator instanceof LivingEntity) || (_entity2 = (LivingEntity)entityiterator).m_9236_().m_5776_()) continue;
                            _entity2.m_7292_(new MobEffectInstance(MobEffects.f_19597_, 40, 5, false, false));
                        }
                    });
                }
                if (!(!(Math.random() < 0.5) || !(entity instanceof LivingEntity) || !(_livEnt99 = (LivingEntity)entity).m_21023_((MobEffect)PrimepunchModMobEffects.CAN_ATTACK.get()) || entity instanceof LivingEntity && (_livEnt100 = (LivingEntity)entity).m_21023_((MobEffect)PrimepunchModMobEffects.STUNNED.get()) || entity instanceof LivingEntity && (_livEnt101 = (LivingEntity)entity).m_21023_((MobEffect)PrimepunchModMobEffects.COOLDOWN_4.get()))) {
                    LivingEntity livingEntity11;
                    LivingEntity livingEntity12;
                    LivingEntity livingEntity13;
                    if (entity instanceof Mob) {
                        _mobEnt = (Mob)entity;
                        livingEntity13 = _mobEnt.m_5448_();
                    } else {
                        livingEntity13 = null;
                    }
                    double d = livingEntity13.m_20185_();
                    if (entity instanceof Mob) {
                        _mobEnt = (Mob)entity;
                        livingEntity12 = _mobEnt.m_5448_();
                    } else {
                        livingEntity12 = null;
                    }
                    double d5 = livingEntity12.m_20186_();
                    if (entity instanceof Mob) {
                        _mobEnt = (Mob)entity;
                        livingEntity11 = _mobEnt.m_5448_();
                    } else {
                        livingEntity11 = null;
                    }
                    entity.m_7618_(EntityAnchorArgument.Anchor.EYES, new Vec3(d, d5, livingEntity11.m_20189_()));
                    if (entity instanceof BaldieEntity) {
                        ((BaldieEntity)entity).setAnimation("tableflip");
                    }
                    if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).m_9236_().m_5776_()) {
                        _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.COOLDOWN_4.get(), 2500, 1, false, false));
                    }
                    if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).m_9236_().m_5776_()) {
                        _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.STUNNED.get(), 190, 1, false, false));
                    }
                    if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).m_9236_().m_5776_()) {
                        _entity.m_7292_(new MobEffectInstance(MobEffects.f_19597_, 190, 10, false, false));
                    }
                    if (world.m_6106_().m_5470_().m_46207_(PrimepunchModGameRules.ULTIMATEMUSIC) && world instanceof Level) {
                        _level = (Level)world;
                        if (!_level.m_5776_()) {
                            _level.m_5594_(null, BlockPos.m_274561_((double)x, (double)y, (double)z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("primepunch:omnitheme")), SoundSource.HOSTILE, 1.0f, 1.0f);
                        } else {
                            _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("primepunch:omnitheme")), SoundSource.HOSTILE, 1.0f, 1.0f, false);
                        }
                    }
                    PrimepunchMod.queueServerWork(25, () -> {
                        LivingEntity _entity;
                        if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).m_9236_().m_5776_()) {
                            _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.SMOKEKABOOMEY.get(), 1, 1, false, false));
                        }
                        PrimepunchMod.queueServerWork(10, () -> {
                            LivingEntity _entity;
                            if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).m_9236_().m_5776_()) {
                                _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.SAITAMASHOCKWAVE.get(), 1, 1, false, false));
                            }
                            if (world instanceof Level) {
                                Level _level = (Level)world;
                                if (!_level.m_5776_()) {
                                    _level.m_5594_(null, BlockPos.m_274561_((double)x, (double)y, (double)z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("primepunch:sonicbass")), SoundSource.HOSTILE, 1.0f, 1.0f);
                                } else {
                                    _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("primepunch:sonicbass")), SoundSource.HOSTILE, 1.0f, 1.0f, false);
                                }
                            }
                            PrimepunchMod.queueServerWork(10, () -> {
                                LivingEntity _entity;
                                Level _level;
                                if (world instanceof Level) {
                                    _level = (Level)world;
                                    if (!_level.m_5776_()) {
                                        _level.m_5594_(null, BlockPos.m_274561_((double)x, (double)y, (double)z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("primepunch:crumble")), SoundSource.HOSTILE, 1.0f, 1.0f);
                                    } else {
                                        _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("primepunch:crumble")), SoundSource.HOSTILE, 1.0f, 1.0f, false);
                                    }
                                }
                                Entity _ent = entity;
                                _ent.m_146922_(entity.m_146908_());
                                _ent.m_146926_(0.0f);
                                _ent.m_5618_(_ent.m_146908_());
                                _ent.m_5616_(_ent.m_146908_());
                                _ent.f_19859_ = _ent.m_146908_();
                                _ent.f_19860_ = _ent.m_146909_();
                                if (_ent instanceof LivingEntity) {
                                    LivingEntity _entity2 = (LivingEntity)_ent;
                                    _entity2.f_20884_ = _entity2.m_146908_();
                                    _entity2.f_20886_ = _entity2.m_146908_();
                                }
                                if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).m_9236_().m_5776_()) {
                                    _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.SAITAMASHOCKWAVE.get(), 1, 1, false, false));
                                }
                                StmaomniprocedProcedure.execute(world, y, entity);
                                if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).m_9236_().m_5776_()) {
                                    _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.USINGMOVE.get(), 2, 1, false, false));
                                }
                                if (world instanceof ServerLevel) {
                                    _level = (ServerLevel)world;
                                    Entity entityToSpawn = ((EntityType)PrimepunchModEntities.OMNIDIRECTPUNCH.get()).m_262496_((ServerLevel)_level, BlockPos.m_274561_((double)entity.m_20185_(), (double)entity.m_20186_(), (double)entity.m_20189_()), MobSpawnType.MOB_SUMMONED);
                                    if (entityToSpawn != null) {
                                        entityToSpawn.m_146922_(entity.m_146908_());
                                        entityToSpawn.m_5618_(entity.m_146908_());
                                        entityToSpawn.m_5616_(entity.m_146908_());
                                        entityToSpawn.m_20334_(0.0, 0.0, 0.0);
                                    }
                                }
                                PrimepunchMod.queueServerWork(55, () -> {
                                    LivingEntity _entity;
                                    if (world instanceof Level) {
                                        Level _level = (Level)world;
                                        if (!_level.m_5776_()) {
                                            _level.m_5594_(null, BlockPos.m_274561_((double)x, (double)y, (double)z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("primepunch:omnijumping")), SoundSource.HOSTILE, 1.0f, 1.0f);
                                        } else {
                                            _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("primepunch:omnijumping")), SoundSource.HOSTILE, 1.0f, 1.0f, false);
                                        }
                                    }
                                    if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).m_9236_().m_5776_()) {
                                        _entity.m_7292_(new MobEffectInstance(MobEffects.f_19609_, 120, 1, false, false));
                                    }
                                    PrimepunchMod.queueServerWork(100, () -> {
                                        if (world instanceof Level) {
                                            Level _level = (Level)world;
                                            if (!_level.m_5776_()) {
                                                _level.m_5594_(null, BlockPos.m_274561_((double)x, (double)y, (double)z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("primepunch:omnifinish")), SoundSource.HOSTILE, 1.0f, 1.0f);
                                            } else {
                                                _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("primepunch:omnifinish")), SoundSource.HOSTILE, 1.0f, 1.0f, false);
                                            }
                                        }
                                        PrimepunchMod.queueServerWork(20, () -> {
                                            LivingEntity _entity;
                                            if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).m_9236_().m_5776_()) {
                                                _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.SAITAMASHOCKWAVE.get(), 1, 1, false, false));
                                            }
                                        });
                                    });
                                });
                            });
                        });
                    });
                }
                if (!(!(Math.random() < 0.5) || !(entity instanceof LivingEntity) || !(_livEnt138 = (LivingEntity)entity).m_21023_((MobEffect)PrimepunchModMobEffects.CAN_ATTACK.get()) || entity instanceof LivingEntity && (_livEnt139 = (LivingEntity)entity).m_21023_((MobEffect)PrimepunchModMobEffects.STUNNED.get()) || entity instanceof LivingEntity && (_livEnt140 = (LivingEntity)entity).m_21023_((MobEffect)PrimepunchModMobEffects.COOLDOWN_5.get()))) {
                    LivingEntity livingEntity14;
                    LivingEntity livingEntity15;
                    LivingEntity livingEntity16;
                    if (entity instanceof Mob) {
                        _mobEnt = (Mob)entity;
                        livingEntity16 = _mobEnt.m_5448_();
                    } else {
                        livingEntity16 = null;
                    }
                    double d = livingEntity16.m_20185_();
                    if (entity instanceof Mob) {
                        _mobEnt = (Mob)entity;
                        livingEntity15 = _mobEnt.m_5448_();
                    } else {
                        livingEntity15 = null;
                    }
                    double d6 = livingEntity15.m_20186_();
                    if (entity instanceof Mob) {
                        _mobEnt = (Mob)entity;
                        livingEntity14 = _mobEnt.m_5448_();
                    } else {
                        livingEntity14 = null;
                    }
                    entity.m_7618_(EntityAnchorArgument.Anchor.EYES, new Vec3(d, d6, livingEntity14.m_20189_()));
                    if (entity instanceof BaldieEntity) {
                        ((BaldieEntity)entity).setAnimation("srspunch");
                    }
                    if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).m_9236_().m_5776_()) {
                        _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.COOLDOWN_5.get(), 10000, 1, false, false));
                    }
                    if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).m_9236_().m_5776_()) {
                        _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.STUNNED.get(), 100, 1, false, false));
                    }
                    if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).m_9236_().m_5776_()) {
                        _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.STAYSTILL.get(), 100, 1, false, false));
                    }
                    Entity _ent = entity;
                    _ent.m_146922_(entity.m_146908_());
                    _ent.m_146926_(0.0f);
                    _ent.m_5618_(_ent.m_146908_());
                    _ent.m_5616_(_ent.m_146908_());
                    _ent.f_19859_ = _ent.m_146908_();
                    _ent.f_19860_ = _ent.m_146909_();
                    if (_ent instanceof LivingEntity) {
                        LivingEntity _entity3 = (LivingEntity)_ent;
                        _entity3.f_20884_ = _entity3.m_146908_();
                        _entity3.f_20886_ = _entity3.m_146908_();
                    }
                    if (world instanceof Level) {
                        _level = (Level)world;
                        if (!_level.m_5776_()) {
                            _level.m_5594_(null, BlockPos.m_274561_((double)x, (double)y, (double)z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("primepunch:srspunch1")), SoundSource.HOSTILE, 1.0f, 1.0f);
                        } else {
                            _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("primepunch:srspunch1")), SoundSource.HOSTILE, 1.0f, 1.0f, false);
                        }
                    }
                    PrimepunchMod.queueServerWork(40, () -> {
                        LivingEntity _entity;
                        if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).m_9236_().m_5776_()) {
                            _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.OMNIPUNCH.get(), 1, 1, false, false));
                        }
                        StmaseriouspunchdProcedure.execute(world, entity);
                        PrimepunchMod.queueServerWork(1, () -> {
                            LivingEntity _entity;
                            Level _level;
                            if (world instanceof Level) {
                                _level = (Level)world;
                                if (!_level.m_5776_()) {
                                    _level.m_5594_(null, BlockPos.m_274561_((double)x, (double)y, (double)z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("primepunch:srswind")), SoundSource.HOSTILE, 1.0f, 1.0f);
                                } else {
                                    _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("primepunch:srswind")), SoundSource.HOSTILE, 1.0f, 1.0f, false);
                                }
                            }
                            if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).m_9236_().m_5776_()) {
                                _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.USINGMOVE.get(), 2, 1, false, false));
                            }
                            if (world instanceof ServerLevel) {
                                _level = (ServerLevel)world;
                                Entity entityToSpawn = ((EntityType)PrimepunchModEntities.SERIOUSPUNCHVFX.get()).m_262496_((ServerLevel)_level, BlockPos.m_274561_((double)x, (double)y, (double)z), MobSpawnType.MOB_SUMMONED);
                                if (entityToSpawn != null) {
                                    entityToSpawn.m_146922_(world.m_213780_().m_188501_() * 360.0f);
                                }
                            }
                            PrimepunchMod.queueServerWork(20, () -> {
                                LivingEntity _entity;
                                if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).m_9236_().m_5776_()) {
                                    _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.SMOKEPOOFS.get(), 1, 1, false, false));
                                }
                                PrimepunchMod.queueServerWork(55, () -> {
                                    LivingEntity _entity;
                                    if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).m_9236_().m_5776_()) {
                                        _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.SRSPUNCHHIT.get(), 1, 1, false, false));
                                    }
                                    if (world.m_6106_().m_5470_().m_46207_(GameRules.f_46132_)) {
                                        if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).m_9236_().m_5776_()) {
                                            _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.IFRAME.get(), 1, 1, false, false));
                                        }
                                        Vec3 _center = new Vec3(x, y, z);
                                        List<Entity> _entfound = world.m_6443_(Entity.class, new AABB(_center, _center).m_82400_(100.0), e -> true).stream().sorted(Comparator.comparingDouble(_entcnd -> _entcnd.m_20238_(_center))).toList();
                                        for (Entity entityiterator : _entfound) {
                                            LivingEntity _entity2;
                                            if (!(entityiterator instanceof LivingEntity) || (_entity2 = (LivingEntity)entityiterator).m_9236_().m_5776_()) continue;
                                            _entity2.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.IFRAME.get(), 40, 1, false, false));
                                        }
                                        PrimepunchMod.queueServerWork(10, () -> SrspunchdestructionProcedure.execute(world, entity));
                                    }
                                });
                            });
                        });
                    });
                }
            }
        }
    }
}

