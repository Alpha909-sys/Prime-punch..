/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.commands.arguments.EntityAnchorArgument$Anchor
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Holder
 *  net.minecraft.core.particles.ParticleOptions
 *  net.minecraft.core.particles.SimpleParticleType
 *  net.minecraft.core.registries.Registries
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.server.level.ServerLevel
 *  net.minecraft.sounds.SoundEvent
 *  net.minecraft.sounds.SoundSource
 *  net.minecraft.world.damagesource.DamageSource
 *  net.minecraft.world.damagesource.DamageTypes
 *  net.minecraft.world.effect.MobEffect
 *  net.minecraft.world.effect.MobEffectInstance
 *  net.minecraft.world.effect.MobEffects
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.EntityType
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.Mob
 *  net.minecraft.world.entity.MobSpawnType
 *  net.minecraft.world.entity.item.ItemEntity
 *  net.minecraft.world.entity.projectile.Projectile
 *  net.minecraft.world.level.ClipContext
 *  net.minecraft.world.level.ClipContext$Block
 *  net.minecraft.world.level.ClipContext$Fluid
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
import net.mcreator.primepunch.entity.CyborgshotEntity;
import net.mcreator.primepunch.entity.GenosEntity;
import net.mcreator.primepunch.init.PrimepunchModEntities;
import net.mcreator.primepunch.init.PrimepunchModMobEffects;
import net.mcreator.primepunch.init.PrimepunchModParticleTypes;
import net.mcreator.primepunch.procedures.GenosincineratehitboxProcedure;
import net.mcreator.primepunch.procedures.GenoslaserProcedure;
import net.mcreator.primepunch.procedures.GenosmachinegunbnlowProcedure;
import net.minecraft.commands.arguments.EntityAnchorArgument;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.registries.ForgeRegistries;

public class GenosTickProcedure {
    public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
        LivingEntity _livEnt179;
        LivingEntity _livEnt178;
        LivingEntity _livEnt177;
        LivingEntity _livEnt151;
        LivingEntity _livEnt150;
        LivingEntity _livEnt149;
        LivingEntity _livEnt50;
        LivingEntity _livEnt49;
        LivingEntity _livEnt48;
        Entity entityToSpawn;
        LivingEntity _livEnt28;
        LivingEntity _livEnt27;
        LivingEntity _livEnt26;
        Level _level;
        LivingEntity _entity;
        Mob _mobEnt;
        LivingEntity _livEnt9;
        LivingEntity _livEnt8;
        LivingEntity _livEnt7;
        LivingEntity _entity2;
        if (entity == null) {
            return;
        }
        double Scaling = 0.0;
        double metz = 0.0;
        double mety = 0.0;
        double metx = 0.0;
        if (entity instanceof LivingEntity && !(_entity2 = (LivingEntity)entity).m_9236_().m_5776_()) {
            _entity2.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.ISACYBORG.get(), 10, 1, false, false));
        }
        if (entity instanceof LivingEntity && !(_entity2 = (LivingEntity)entity).m_9236_().m_5776_()) {
            _entity2.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.HERO.get(), 10, 1, false, false));
        }
        Vec3 _center = new Vec3(x, y, z);
        List<Entity> _entfound = world.m_6443_(Entity.class, new AABB(_center, _center).m_82400_(15.0), e -> true).stream().sorted(Comparator.comparingDouble(_entcnd -> _entcnd.m_20238_(_center))).toList();
        for (Entity entityiterator : _entfound) {
            LivingEntity _entity3;
            LivingEntity livingEntity;
            if (entity instanceof Mob) {
                Mob _mobEnt2 = (Mob)entity;
                livingEntity = _mobEnt2.m_5448_();
            } else {
                livingEntity = null;
            }
            if (entityiterator != livingEntity) continue;
            if (entity instanceof LivingEntity && !(_entity3 = (LivingEntity)entity).m_9236_().m_5776_()) {
                _entity3.m_7292_(new MobEffectInstance(MobEffects.f_19596_, 1, 1, false, false));
            }
            if (!(entity instanceof LivingEntity) || (_entity3 = (LivingEntity)entity).m_9236_().m_5776_()) continue;
            _entity3.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.CAN_ATTACK.get(), 1, 1, false, false));
        }
        if (!(!(Math.random() < 0.5) || !(entity instanceof LivingEntity) || !(_livEnt7 = (LivingEntity)entity).m_21023_((MobEffect)PrimepunchModMobEffects.CAN_ATTACK.get()) || entity instanceof LivingEntity && (_livEnt8 = (LivingEntity)entity).m_21023_((MobEffect)PrimepunchModMobEffects.STUNNED.get()) || entity instanceof LivingEntity && (_livEnt9 = (LivingEntity)entity).m_21023_((MobEffect)PrimepunchModMobEffects.COOLDOWN_1.get()))) {
            LivingEntity livingEntity;
            LivingEntity livingEntity2;
            LivingEntity livingEntity3;
            if (entity instanceof Mob) {
                _mobEnt = (Mob)entity;
                livingEntity3 = _mobEnt.m_5448_();
            } else {
                livingEntity3 = null;
            }
            double d = livingEntity3.m_20185_();
            if (entity instanceof Mob) {
                _mobEnt = (Mob)entity;
                livingEntity2 = _mobEnt.m_5448_();
            } else {
                livingEntity2 = null;
            }
            double d2 = livingEntity2.m_20186_();
            if (entity instanceof Mob) {
                _mobEnt = (Mob)entity;
                livingEntity = _mobEnt.m_5448_();
            } else {
                livingEntity = null;
            }
            entity.m_7618_(EntityAnchorArgument.Anchor.EYES, new Vec3(d, d2, livingEntity.m_20189_()));
            if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).m_9236_().m_5776_()) {
                _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.COOLDOWN_1.get(), 80, 1, false, false));
            }
            if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).m_9236_().m_5776_()) {
                _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.CLASH.get(), 4, 1, false, false));
            }
            if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).m_9236_().m_5776_()) {
                _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.STUNNED.get(), 20, 1, false, false));
            }
            if (entity instanceof GenosEntity) {
                ((GenosEntity)entity).setAnimation("cyborgshot");
            }
            if (world instanceof Level) {
                _level = (Level)world;
                if (!_level.m_5776_()) {
                    _level.m_5594_(null, BlockPos.m_274561_((double)x, (double)y, (double)z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("primepunch:cyborgshifting")), SoundSource.HOSTILE, 1.0f, 1.0f);
                } else {
                    _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("primepunch:cyborgshifting")), SoundSource.HOSTILE, 1.0f, 1.0f, false);
                }
            }
            PrimepunchMod.queueServerWork(10, () -> {
                Entity _shootFrom = entity;
                Level projectileLevel = _shootFrom.m_9236_();
                if (!projectileLevel.m_5776_()) {
                    Projectile _entityToSpawn = new Object(){

                        public Projectile getArrow(Level level, Entity shooter, float damage, int knockback, byte piercing) {
                            CyborgshotEntity entityToSpawn = new CyborgshotEntity((EntityType<? extends CyborgshotEntity>)((EntityType)PrimepunchModEntities.CYBORGSHOT.get()), level);
                            entityToSpawn.m_5602_(shooter);
                            entityToSpawn.m_36781_(damage);
                            entityToSpawn.m_36735_(knockback);
                            entityToSpawn.m_20225_(true);
                            entityToSpawn.m_36767_(piercing);
                            return entityToSpawn;
                        }
                    }.getArrow(projectileLevel, entity, 15.0f, 1, (byte)1);
                    _entityToSpawn.m_6034_(_shootFrom.m_20185_(), _shootFrom.m_20188_() - 0.1, _shootFrom.m_20189_());
                    _entityToSpawn.m_6686_(_shootFrom.m_20154_().f_82479_, _shootFrom.m_20154_().f_82480_, _shootFrom.m_20154_().f_82481_, 3.0f, 0.0f);
                    projectileLevel.m_7967_((Entity)_entityToSpawn);
                }
                if (world instanceof Level) {
                    Level _level = (Level)world;
                    if (!_level.m_5776_()) {
                        _level.m_5594_(null, BlockPos.m_274561_((double)x, (double)y, (double)z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("primepunch:blitzshot")), SoundSource.HOSTILE, 1.0f, 1.0f);
                    } else {
                        _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("primepunch:blitzshot")), SoundSource.HOSTILE, 1.0f, 1.0f, false);
                    }
                }
            });
        }
        if (!(!(Math.random() < 0.5) || !(entity instanceof LivingEntity) || !(_livEnt26 = (LivingEntity)entity).m_21023_((MobEffect)PrimepunchModMobEffects.CAN_ATTACK.get()) || entity instanceof LivingEntity && (_livEnt27 = (LivingEntity)entity).m_21023_((MobEffect)PrimepunchModMobEffects.STUNNED.get()) || entity instanceof LivingEntity && (_livEnt28 = (LivingEntity)entity).m_21023_((MobEffect)PrimepunchModMobEffects.COOLDOWN_2.get()))) {
            LivingEntity livingEntity;
            LivingEntity livingEntity4;
            LivingEntity livingEntity5;
            if (entity instanceof Mob) {
                _mobEnt = (Mob)entity;
                livingEntity5 = _mobEnt.m_5448_();
            } else {
                livingEntity5 = null;
            }
            double d = livingEntity5.m_20185_();
            if (entity instanceof Mob) {
                _mobEnt = (Mob)entity;
                livingEntity4 = _mobEnt.m_5448_();
            } else {
                livingEntity4 = null;
            }
            double d3 = livingEntity4.m_20186_();
            if (entity instanceof Mob) {
                _mobEnt = (Mob)entity;
                livingEntity = _mobEnt.m_5448_();
            } else {
                livingEntity = null;
            }
            entity.m_7618_(EntityAnchorArgument.Anchor.EYES, new Vec3(d, d3, livingEntity.m_20189_()));
            if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).m_9236_().m_5776_()) {
                _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.COOLDOWN_2.get(), 280, 1, false, false));
            }
            if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).m_9236_().m_5776_()) {
                _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.STUNNED.get(), 80, 1, false, false));
            }
            if (entity instanceof GenosEntity) {
                ((GenosEntity)entity).setAnimation("cyborgkick");
            }
            if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).m_9236_().m_5776_()) {
                _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.USINGMOVE.get(), 2, 1, false, false));
            }
            if (world instanceof ServerLevel) {
                _level = (ServerLevel)world;
                entityToSpawn = ((EntityType)PrimepunchModEntities.CYBORGKICKVFX.get()).m_262496_((ServerLevel)_level, BlockPos.m_274561_((double)x, (double)y, (double)z), MobSpawnType.MOB_SUMMONED);
                if (entityToSpawn != null) {
                    entityToSpawn.m_146922_(world.m_213780_().m_188501_() * 360.0f);
                }
            }
            if (world instanceof Level) {
                _level = (Level)world;
                if (!_level.m_5776_()) {
                    _level.m_5594_(null, BlockPos.m_274561_((double)x, (double)y, (double)z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("primepunch:cyborgdropkick")), SoundSource.HOSTILE, 1.0f, 1.0f);
                } else {
                    _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("primepunch:cyborgdropkick")), SoundSource.HOSTILE, 1.0f, 1.0f, false);
                }
            }
            if (world instanceof Level) {
                _level = (Level)world;
                if (!_level.m_5776_()) {
                    _level.m_5594_(null, BlockPos.m_274561_((double)x, (double)y, (double)z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("primepunch:cyborglaunch")), SoundSource.HOSTILE, 1.0f, 1.0f);
                } else {
                    _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("primepunch:cyborglaunch")), SoundSource.HOSTILE, 1.0f, 1.0f, false);
                }
            }
            if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).m_9236_().m_5776_()) {
                _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.CLASH.get(), 4, 1, false, false));
            }
            PrimepunchMod.queueServerWork(10, () -> {
                LivingEntity _entity;
                if (world instanceof ServerLevel) {
                    ServerLevel _level = (ServerLevel)world;
                    _level.m_8767_((ParticleOptions)((SimpleParticleType)PrimepunchModParticleTypes.CYBORGFLAMEBOOM.get()), x, y, z, 15, 0.0, 0.0, 0.0, 0.5);
                }
                if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).m_9236_().m_5776_()) {
                    _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.LAUNCHPLAYERALOT.get(), 10, 2, false, false));
                }
                if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).m_9236_().m_5776_()) {
                    _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.GENOSDROPKICKEFFECT.get(), 20, 2, false, false));
                }
            });
        }
        if (!(!(Math.random() < 0.5) || !(entity instanceof LivingEntity) || !(_livEnt48 = (LivingEntity)entity).m_21023_((MobEffect)PrimepunchModMobEffects.CAN_ATTACK.get()) || entity instanceof LivingEntity && (_livEnt49 = (LivingEntity)entity).m_21023_((MobEffect)PrimepunchModMobEffects.STUNNED.get()) || entity instanceof LivingEntity && (_livEnt50 = (LivingEntity)entity).m_21023_((MobEffect)PrimepunchModMobEffects.COOLDOWN_3.get()))) {
            LivingEntity livingEntity;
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
            double d4 = livingEntity6.m_20186_();
            if (entity instanceof Mob) {
                _mobEnt = (Mob)entity;
                livingEntity = _mobEnt.m_5448_();
            } else {
                livingEntity = null;
            }
            entity.m_7618_(EntityAnchorArgument.Anchor.EYES, new Vec3(d, d4, livingEntity.m_20189_()));
            if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).m_9236_().m_5776_()) {
                _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.COOLDOWN_3.get(), 300, 1, false, false));
            }
            if (entity instanceof GenosEntity) {
                ((GenosEntity)entity).setAnimation("cyborgthunderkick");
            }
            entity.m_20256_(new Vec3(0.0, 0.0, 0.0));
            if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).m_9236_().m_5776_()) {
                _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.STUNNED.get(), 70, 1, false, false));
            }
            if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).m_9236_().m_5776_()) {
                _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.USINGMOVE.get(), 2, 1, false, false));
            }
            if (world instanceof ServerLevel) {
                _level = (ServerLevel)world;
                entityToSpawn = ((EntityType)PrimepunchModEntities.CYBORGTHUNDERKICK.get()).m_262496_((ServerLevel)_level, BlockPos.m_274561_((double)entity.m_20185_(), (double)entity.m_20186_(), (double)entity.m_20189_()), MobSpawnType.MOB_SUMMONED);
                if (entityToSpawn != null) {
                    entityToSpawn.m_146922_(world.m_213780_().m_188501_() * 360.0f);
                }
            }
            if (world instanceof Level) {
                _level = (Level)world;
                if (!_level.m_5776_()) {
                    _level.m_5594_(null, BlockPos.m_274561_((double)x, (double)y, (double)z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("primepunch:cyborgthunderkick")), SoundSource.HOSTILE, 1.0f, 1.0f);
                } else {
                    _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("primepunch:cyborgthunderkick")), SoundSource.HOSTILE, 1.0f, 1.0f, false);
                }
            }
            if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).m_9236_().m_5776_()) {
                _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.CLASH.get(), 40, 1, false, false));
            }
            PrimepunchMod.queueServerWork(10, () -> {
                ServerLevel _level;
                LivingEntity _entity;
                if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).m_9236_().m_5776_()) {
                    _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.FLYFOWR.get(), 1, 1, false, false));
                }
                if (world instanceof ServerLevel) {
                    _level = (ServerLevel)world;
                    _level.m_8767_((ParticleOptions)((SimpleParticleType)PrimepunchModParticleTypes.CYBORGFLAME.get()), entity.m_20185_(), entity.m_20186_() + 1.0, entity.m_20189_(), 5, 0.0, 0.0, 0.0, 0.1);
                }
                if (world instanceof ServerLevel) {
                    _level = (ServerLevel)world;
                    _level.m_8767_((ParticleOptions)((SimpleParticleType)PrimepunchModParticleTypes.CYBORGEMBERS.get()), entity.m_20185_(), entity.m_20186_() + 1.0, entity.m_20189_(), 5, 0.0, 0.0, 0.0, 0.1);
                }
                PrimepunchMod.queueServerWork(15, () -> {
                    Vec3 _center = new Vec3((double)entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0f), entity.m_20299_(1.0f).m_82549_(entity.m_20252_(1.0f).m_82490_(3.0)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123341_(), (double)entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0f), entity.m_20299_(1.0f).m_82549_(entity.m_20252_(1.0f).m_82490_(3.0)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123342_(), (double)entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0f), entity.m_20299_(1.0f).m_82549_(entity.m_20252_(1.0f).m_82490_(3.0)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123343_());
                    List<Entity> _entfound = world.m_6443_(Entity.class, new AABB(_center, _center).m_82400_(3.5), e -> true).stream().sorted(Comparator.comparingDouble(_entcnd -> _entcnd.m_20238_(_center))).toList();
                    for (Entity entityiterator : _entfound) {
                        LivingEntity _entity;
                        LivingEntity _livEnt82;
                        if (entityiterator == entity || entityiterator instanceof LivingEntity && (_livEnt82 = (LivingEntity)entityiterator).m_21023_((MobEffect)PrimepunchModMobEffects.VFXEFFECT.get()) || !entityiterator.m_6084_() || entity instanceof ItemEntity) continue;
                        entityiterator.m_6469_(new DamageSource((Holder)world.m_9598_().m_175515_(Registries.f_268580_).m_246971_(DamageTypes.f_268585_), entity), 20.0f);
                        if (entityiterator instanceof LivingEntity && !(_entity = (LivingEntity)entityiterator).m_9236_().m_5776_()) {
                            _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.STUNNED.get(), 20, 1, false, false));
                        }
                        if (entityiterator instanceof LivingEntity && !(_entity = (LivingEntity)entityiterator).m_9236_().m_5776_()) {
                            _entity.m_7292_(new MobEffectInstance(MobEffects.f_19597_, 20, 1, false, false));
                        }
                        if (!(entityiterator instanceof LivingEntity) || (_entity = (LivingEntity)entityiterator).m_9236_().m_5776_()) continue;
                        _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.KNOCKBACKEFFECT_2.get(), 1, 1, false, false));
                    }
                });
                PrimepunchMod.queueServerWork(30, () -> {
                    ServerLevel _level;
                    LivingEntity _entity;
                    if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).m_9236_().m_5776_()) {
                        _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.FLYFOWR.get(), 1, 1, false, false));
                    }
                    if (world instanceof ServerLevel) {
                        _level = (ServerLevel)world;
                        _level.m_8767_((ParticleOptions)((SimpleParticleType)PrimepunchModParticleTypes.CYBORGFLAME.get()), entity.m_20185_(), entity.m_20186_() + 1.0, entity.m_20189_(), 5, 0.0, 0.0, 0.0, 0.1);
                    }
                    if (world instanceof ServerLevel) {
                        _level = (ServerLevel)world;
                        _level.m_8767_((ParticleOptions)((SimpleParticleType)PrimepunchModParticleTypes.CYBORGEMBERS.get()), entity.m_20185_(), entity.m_20186_() + 1.0, entity.m_20189_(), 5, 0.0, 0.0, 0.0, 0.1);
                    }
                    PrimepunchMod.queueServerWork(5, () -> {
                        LivingEntity _entity;
                        ServerLevel _level;
                        if (world instanceof ServerLevel) {
                            _level = (ServerLevel)world;
                            _level.m_8767_((ParticleOptions)((SimpleParticleType)PrimepunchModParticleTypes.CYBORGFLAME.get()), entity.m_20185_(), entity.m_20186_() + 1.0, entity.m_20189_(), 5, 0.0, 0.0, 0.0, 0.1);
                        }
                        if (world instanceof ServerLevel) {
                            _level = (ServerLevel)world;
                            _level.m_8767_((ParticleOptions)((SimpleParticleType)PrimepunchModParticleTypes.CYBORGEMBERS.get()), entity.m_20185_(), entity.m_20186_() + 1.0, entity.m_20189_(), 5, 0.0, 0.0, 0.0, 0.1);
                        }
                        if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).m_9236_().m_5776_()) {
                            _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.FLYFOWR.get(), 1, 1, false, false));
                        }
                        PrimepunchMod.queueServerWork(5, () -> {
                            LivingEntity _entity;
                            if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).m_9236_().m_5776_()) {
                                _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.FLYFOWR.get(), 1, 1, false, false));
                            }
                            PrimepunchMod.queueServerWork(5, () -> {
                                LivingEntity _entity;
                                if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).m_9236_().m_5776_()) {
                                    _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.UPEFFECT_2.get(), 1, 1, false, false));
                                }
                                PrimepunchMod.queueServerWork(15, () -> {
                                    LivingEntity _entity;
                                    if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).m_9236_().m_5776_()) {
                                        _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.DOWNEFFECT_2.get(), 1, 1, false, false));
                                    }
                                    entity.getPersistentData().m_128379_("nofalldamage", true);
                                    PrimepunchMod.queueServerWork(10, () -> {
                                        LivingEntity _entity;
                                        if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).m_9236_().m_5776_()) {
                                            _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.IFRAME.get(), 5, 1, false, false));
                                        }
                                        Vec3 _center = new Vec3(entity.m_20185_(), entity.m_20186_(), entity.m_20189_());
                                        List<Entity> _entfound = world.m_6443_(Entity.class, new AABB(_center, _center).m_82400_(10.0), e -> true).stream().sorted(Comparator.comparingDouble(_entcnd -> _entcnd.m_20238_(_center))).toList();
                                        for (Entity entityiterator : _entfound) {
                                            LivingEntity _livEnt119;
                                            if (entityiterator == entity || entityiterator instanceof LivingEntity && (_livEnt119 = (LivingEntity)entityiterator).m_21023_((MobEffect)PrimepunchModMobEffects.VFXEFFECT.get()) || !entityiterator.m_6084_() || entity instanceof ItemEntity) continue;
                                            entityiterator.m_6469_(new DamageSource((Holder)world.m_9598_().m_175515_(Registries.f_268580_).m_246971_(DamageTypes.f_268585_), entity), 35.0f);
                                            PrimepunchMod.queueServerWork(1, () -> {
                                                LivingEntity _entity;
                                                if (entityiterator instanceof LivingEntity && !(_entity = (LivingEntity)entityiterator).m_9236_().m_5776_()) {
                                                    _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.IFRAME.get(), 5, 1, false, false));
                                                }
                                            });
                                        }
                                        PrimepunchMod.queueServerWork(2, () -> {
                                            Level _level;
                                            LivingEntity _entity;
                                            if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).m_9236_().m_5776_()) {
                                                _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.STAYSTILL.get(), 4, 1, false, false));
                                            }
                                            if (world instanceof Level && !(_level = (Level)world).m_5776_()) {
                                                _level.m_254849_(null, entity.m_20185_(), entity.m_20186_(), entity.m_20189_(), 4.0f, Level.ExplosionInteraction.BLOCK);
                                            }
                                            PrimepunchMod.queueServerWork(2, () -> {
                                                Level _level;
                                                if (world instanceof Level && !(_level = (Level)world).m_5776_()) {
                                                    _level.m_254849_(null, entity.m_20185_(), entity.m_20186_(), entity.m_20189_(), 6.0f, Level.ExplosionInteraction.BLOCK);
                                                }
                                                if (world instanceof ServerLevel) {
                                                    _level = (ServerLevel)world;
                                                    _level.m_8767_((ParticleOptions)((SimpleParticleType)PrimepunchModParticleTypes.BIGROCKPARTICLES.get()), entity.m_20185_(), entity.m_20186_() + 1.0, entity.m_20189_(), 30, 0.0, 0.0, 0.0, 1.0);
                                                }
                                            });
                                        });
                                    });
                                });
                            });
                        });
                    });
                });
            });
        }
        if (!(!(Math.random() < 0.5) || !(entity instanceof LivingEntity) || !(_livEnt149 = (LivingEntity)entity).m_21023_((MobEffect)PrimepunchModMobEffects.CAN_ATTACK.get()) || entity instanceof LivingEntity && (_livEnt150 = (LivingEntity)entity).m_21023_((MobEffect)PrimepunchModMobEffects.STUNNED.get()) || entity instanceof LivingEntity && (_livEnt151 = (LivingEntity)entity).m_21023_((MobEffect)PrimepunchModMobEffects.COOLDOWN_4.get()))) {
            LivingEntity livingEntity;
            LivingEntity livingEntity8;
            LivingEntity livingEntity9;
            if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).m_9236_().m_5776_()) {
                _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.USINGMOVE.get(), 2, 1, false, false));
            }
            if (entity instanceof Mob) {
                _mobEnt = (Mob)entity;
                livingEntity9 = _mobEnt.m_5448_();
            } else {
                livingEntity9 = null;
            }
            double d = livingEntity9.m_20185_();
            if (entity instanceof Mob) {
                _mobEnt = (Mob)entity;
                livingEntity8 = _mobEnt.m_5448_();
            } else {
                livingEntity8 = null;
            }
            double d5 = livingEntity8.m_20186_();
            if (entity instanceof Mob) {
                _mobEnt = (Mob)entity;
                livingEntity = _mobEnt.m_5448_();
            } else {
                livingEntity = null;
            }
            entity.m_7618_(EntityAnchorArgument.Anchor.EYES, new Vec3(d, d5, livingEntity.m_20189_()));
            if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).m_9236_().m_5776_()) {
                _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.COOLDOWN_4.get(), 330, 1, false, false));
            }
            entity.m_20256_(new Vec3(0.0, 0.0, 0.0));
            if (entity instanceof GenosEntity) {
                ((GenosEntity)entity).setAnimation("cyborglaser");
            }
            if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).m_9236_().m_5776_()) {
                _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.STUNNED.get(), 95, 1, false, false));
            }
            if (world instanceof ServerLevel) {
                _level = (ServerLevel)world;
                entityToSpawn = ((EntityType)PrimepunchModEntities.CYBORGMACHINEGUNBLOWS.get()).m_262496_((ServerLevel)_level, BlockPos.m_274561_((double)x, (double)y, (double)z), MobSpawnType.MOB_SUMMONED);
                if (entityToSpawn != null) {
                    entityToSpawn.m_146922_(world.m_213780_().m_188501_() * 360.0f);
                }
            }
            if (world instanceof Level) {
                _level = (Level)world;
                if (!_level.m_5776_()) {
                    _level.m_5594_(null, BlockPos.m_274561_((double)x, (double)y, (double)z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("primepunch:machinblows")), SoundSource.HOSTILE, 1.0f, 1.0f);
                } else {
                    _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("primepunch:machinblows")), SoundSource.HOSTILE, 1.0f, 1.0f, false);
                }
            }
            PrimepunchMod.queueServerWork(60, () -> {
                if (world instanceof Level) {
                    Level _level = (Level)world;
                    if (!_level.m_5776_()) {
                        _level.m_5594_(null, BlockPos.m_274561_((double)x, (double)y, (double)z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("primepunch:cyborglasersfx")), SoundSource.HOSTILE, 1.0f, 1.0f);
                    } else {
                        _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("primepunch:cyborglasersfx")), SoundSource.HOSTILE, 1.0f, 1.0f, false);
                    }
                }
            });
            if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).m_9236_().m_5776_()) {
                _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.CLASH.get(), 40, 1, false, false));
            }
            GenosmachinegunbnlowProcedure.execute(world, entity);
            PrimepunchMod.queueServerWork(20, () -> {
                GenosmachinegunbnlowProcedure.execute(world, entity);
                PrimepunchMod.queueServerWork(20, () -> {
                    GenosmachinegunbnlowProcedure.execute(world, entity);
                    PrimepunchMod.queueServerWork(20, () -> {
                        GenoslaserProcedure.execute(world, entity);
                        PrimepunchMod.queueServerWork(5, () -> {
                            GenoslaserProcedure.execute(world, entity);
                            PrimepunchMod.queueServerWork(5, () -> {
                                GenoslaserProcedure.execute(world, entity);
                                PrimepunchMod.queueServerWork(5, () -> {
                                    GenoslaserProcedure.execute(world, entity);
                                    PrimepunchMod.queueServerWork(5, () -> {
                                        GenoslaserProcedure.execute(world, entity);
                                        PrimepunchMod.queueServerWork(5, () -> GenoslaserProcedure.execute(world, entity));
                                    });
                                });
                            });
                        });
                    });
                });
            });
        }
        if (!(!(Math.random() < 0.5) || !(entity instanceof LivingEntity) || !(_livEnt177 = (LivingEntity)entity).m_21023_((MobEffect)PrimepunchModMobEffects.CAN_ATTACK.get()) || entity instanceof LivingEntity && (_livEnt178 = (LivingEntity)entity).m_21023_((MobEffect)PrimepunchModMobEffects.STUNNED.get()) || entity instanceof LivingEntity && (_livEnt179 = (LivingEntity)entity).m_21023_((MobEffect)PrimepunchModMobEffects.COOLDOWN_5.get()))) {
            LivingEntity livingEntity;
            LivingEntity livingEntity10;
            LivingEntity livingEntity11;
            entity.m_20256_(new Vec3(0.0, 0.0, 0.0));
            if (entity instanceof Mob) {
                _mobEnt = (Mob)entity;
                livingEntity11 = _mobEnt.m_5448_();
            } else {
                livingEntity11 = null;
            }
            double d = livingEntity11.m_20185_();
            if (entity instanceof Mob) {
                _mobEnt = (Mob)entity;
                livingEntity10 = _mobEnt.m_5448_();
            } else {
                livingEntity10 = null;
            }
            double d6 = livingEntity10.m_20186_();
            if (entity instanceof Mob) {
                _mobEnt = (Mob)entity;
                livingEntity = _mobEnt.m_5448_();
            } else {
                livingEntity = null;
            }
            entity.m_7618_(EntityAnchorArgument.Anchor.EYES, new Vec3(d, d6, livingEntity.m_20189_()));
            if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).m_9236_().m_5776_()) {
                _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.COOLDOWN_5.get(), 800, 1, false, false));
            }
            if (entity instanceof GenosEntity) {
                ((GenosEntity)entity).setAnimation("cyborgincinerate");
            }
            if (world instanceof Level) {
                _level = (Level)world;
                if (!_level.m_5776_()) {
                    _level.m_5594_(null, BlockPos.m_274561_((double)x, (double)y, (double)z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("primepunch:incinerate1")), SoundSource.HOSTILE, 1.0f, 1.0f);
                } else {
                    _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("primepunch:incinerate1")), SoundSource.HOSTILE, 1.0f, 1.0f, false);
                }
            }
            if (world instanceof Level) {
                _level = (Level)world;
                if (!_level.m_5776_()) {
                    _level.m_5594_(null, BlockPos.m_274561_((double)x, (double)y, (double)z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("primepunch:incinerate2")), SoundSource.HOSTILE, 1.0f, 1.0f);
                } else {
                    _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("primepunch:incinerate2")), SoundSource.HOSTILE, 1.0f, 1.0f, false);
                }
            }
            if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).m_9236_().m_5776_()) {
                _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.STUNNED.get(), 80, 1, false, false));
            }
            if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).m_9236_().m_5776_()) {
                _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.STAYSTILL.get(), 80, 1, false, false));
            }
            if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).m_9236_().m_5776_()) {
                _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.IFRAME.get(), 80, 1, false, false));
            }
            PrimepunchMod.queueServerWork(10, () -> {
                LivingEntity _entity;
                if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).m_9236_().m_5776_()) {
                    _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.USINGMOVE.get(), 2, 1, false, false));
                }
                if (world instanceof ServerLevel) {
                    ServerLevel _level = (ServerLevel)world;
                    Entity entityToSpawn = ((EntityType)PrimepunchModEntities.INCINERATE.get()).m_262496_(_level, BlockPos.m_274561_((double)x, (double)y, (double)z), MobSpawnType.MOB_SUMMONED);
                    if (entityToSpawn != null) {
                        entityToSpawn.m_146922_(world.m_213780_().m_188501_() * 360.0f);
                    }
                }
                GenosincineratehitboxProcedure.execute(world, entity);
                PrimepunchMod.queueServerWork(5, () -> {
                    GenosincineratehitboxProcedure.execute(world, entity);
                    PrimepunchMod.queueServerWork(5, () -> {
                        GenosincineratehitboxProcedure.execute(world, entity);
                        PrimepunchMod.queueServerWork(5, () -> {
                            GenosincineratehitboxProcedure.execute(world, entity);
                            PrimepunchMod.queueServerWork(5, () -> {
                                GenosincineratehitboxProcedure.execute(world, entity);
                                PrimepunchMod.queueServerWork(5, () -> {
                                    GenosincineratehitboxProcedure.execute(world, entity);
                                    PrimepunchMod.queueServerWork(5, () -> {
                                        GenosincineratehitboxProcedure.execute(world, entity);
                                        PrimepunchMod.queueServerWork(5, () -> {
                                            GenosincineratehitboxProcedure.execute(world, entity);
                                            PrimepunchMod.queueServerWork(5, () -> {
                                                GenosincineratehitboxProcedure.execute(world, entity);
                                                PrimepunchMod.queueServerWork(5, () -> {
                                                    GenosincineratehitboxProcedure.execute(world, entity);
                                                    PrimepunchMod.queueServerWork(5, () -> {
                                                        GenosincineratehitboxProcedure.execute(world, entity);
                                                        PrimepunchMod.queueServerWork(5, () -> {
                                                            GenosincineratehitboxProcedure.execute(world, entity);
                                                            PrimepunchMod.queueServerWork(5, () -> GenosincineratehitboxProcedure.execute(world, entity));
                                                        });
                                                    });
                                                });
                                            });
                                        });
                                    });
                                });
                            });
                        });
                    });
                });
            });
        }
    }
}

