/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.commands.arguments.EntityAnchorArgument$Anchor
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Holder
 *  net.minecraft.core.particles.ParticleOptions
 *  net.minecraft.core.particles.ParticleTypes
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
 *  net.minecraft.world.entity.projectile.Projectile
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
import net.mcreator.primepunch.entity.SonicshurikenEntity;
import net.mcreator.primepunch.entity.SpeedOSoundSonicEntity;
import net.mcreator.primepunch.init.PrimepunchModEntities;
import net.mcreator.primepunch.init.PrimepunchModGameRules;
import net.mcreator.primepunch.init.PrimepunchModMobEffects;
import net.mcreator.primepunch.init.PrimepunchModParticleTypes;
import net.mcreator.primepunch.network.PrimepunchModVariables;
import net.mcreator.primepunch.procedures.BlockSmash3Procedure;
import net.mcreator.primepunch.procedures.SonicflashdamageProcedure;
import net.mcreator.primepunch.procedures.SonicfourfoldProcedure;
import net.minecraft.commands.arguments.EntityAnchorArgument;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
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
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.registries.ForgeRegistries;

public class SpeedOSoundSonicOnEntityTickUpdateProcedure {
    public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
        LivingEntity _livEnt6;
        LivingEntity _entity;
        Mob _mobEnt;
        LivingEntity _entity2;
        if (entity == null) {
            return;
        }
        double Scaling = 0.0;
        double metz = 0.0;
        double mety = 0.0;
        double metx = 0.0;
        if (entity instanceof LivingEntity && !(_entity2 = (LivingEntity)entity).m_9236_().m_5776_()) {
            _entity2.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.NINJASONIC.get(), 10, 1, false, false));
        }
        if (entity instanceof LivingEntity && !(_entity2 = (LivingEntity)entity).m_9236_().m_5776_()) {
            _entity2.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.HERO.get(), 10, 1, false, false));
        }
        Vec3 _center = new Vec3(x, y, z);
        List<Entity> _entfound = world.m_6443_(Entity.class, new AABB(_center, _center).m_82400_(10.0), e -> true).stream().sorted(Comparator.comparingDouble(_entcnd -> _entcnd.m_20238_(_center))).toList();
        for (Entity entityiterator : _entfound) {
            LivingEntity livingEntity;
            if (entity instanceof Mob) {
                _mobEnt = (Mob)entity;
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
                Mob _mobEnt2 = (Mob)entity;
                livingEntity = _mobEnt2.m_5448_();
            } else {
                livingEntity = null;
            }
            if (livingEntity.m_6084_()) {
                LivingEntity _livEnt138;
                LivingEntity _livEnt137;
                LivingEntity _livEnt136;
                Entity entityToSpawn;
                ServerLevel _level;
                LivingEntity _livEnt113;
                LivingEntity _livEnt112;
                LivingEntity _livEnt111;
                LivingEntity _livEnt84;
                LivingEntity _livEnt83;
                LivingEntity _livEnt82;
                Mob _mobEnt3;
                LivingEntity _livEnt46;
                LivingEntity _livEnt45;
                LivingEntity _livEnt44;
                LivingEntity _livEnt10;
                LivingEntity _livEnt9;
                if (!(!(Math.random() < 0.5) || entity instanceof LivingEntity && (_livEnt9 = (LivingEntity)entity).m_21023_((MobEffect)PrimepunchModMobEffects.STUNNED.get()) || entity instanceof LivingEntity && (_livEnt10 = (LivingEntity)entity).m_21023_((MobEffect)PrimepunchModMobEffects.COOLDOWN_1.get()))) {
                    LivingEntity _entity3;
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
                    if (entity instanceof SpeedOSoundSonicEntity) {
                        ((SpeedOSoundSonicEntity)entity).setAnimation("sonicflash");
                    }
                    if (entity instanceof LivingEntity && !(_entity3 = (LivingEntity)entity).m_9236_().m_5776_()) {
                        _entity3.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.COOLDOWN_1.get(), 80, 1, false, false));
                    }
                    if (entity instanceof LivingEntity && !(_entity3 = (LivingEntity)entity).m_9236_().m_5776_()) {
                        _entity3.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.STUNNED.get(), 20, 1, false, false));
                    }
                    if (entity instanceof LivingEntity && !(_entity3 = (LivingEntity)entity).m_9236_().m_5776_()) {
                        _entity3.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.USINGMOVE.get(), 2, 1, false, false));
                    }
                    if (entity instanceof LivingEntity && !(_entity3 = (LivingEntity)entity).m_9236_().m_5776_()) {
                        _entity3.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.CLASH.get(), 4, 1, false, false));
                    }
                    if (world instanceof ServerLevel) {
                        ServerLevel _level2 = (ServerLevel)world;
                        Entity entityToSpawn2 = ((EntityType)PrimepunchModEntities.SONIC_FLASH_VFX.get()).m_262496_(_level2, BlockPos.m_274561_((double)x, (double)y, (double)z), MobSpawnType.MOB_SUMMONED);
                        if (entityToSpawn2 != null) {
                            entityToSpawn2.m_146922_(entity.m_146908_());
                            entityToSpawn2.m_5618_(entity.m_146908_());
                            entityToSpawn2.m_5616_(entity.m_146908_());
                        }
                    }
                    if (entity instanceof LivingEntity && !(_entity3 = (LivingEntity)entity).m_9236_().m_5776_()) {
                        _entity3.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.IFRAME.get(), 30, 1, false, false));
                    }
                    PrimepunchMod.queueServerWork(5, () -> {
                        LivingEntity _entity;
                        if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).m_9236_().m_5776_()) {
                            _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.CLASH.get(), 4, 1, false, false));
                        }
                        if (entity.m_6084_()) {
                            ServerLevel _level;
                            if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).m_9236_().m_5776_()) {
                                _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.SONICLIGHTNING.get(), 10, 1, false, false));
                            }
                            if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).m_9236_().m_5776_()) {
                                _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.LAUNCHPLAYERALOT.get(), 1, 1, false, false));
                            }
                            SonicflashdamageProcedure.execute(world, entity);
                            if (world instanceof ServerLevel) {
                                _level = (ServerLevel)world;
                                _level.m_8767_((ParticleOptions)ParticleTypes.f_123777_, entity.m_20185_(), entity.m_20186_(), entity.m_20189_(), 15, 3.0, 0.0, 3.0, 0.03);
                            }
                            if (world instanceof Level) {
                                _level = (Level)world;
                                if (!_level.m_5776_()) {
                                    _level.m_5594_(null, BlockPos.m_274561_((double)x, (double)y, (double)z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("primepunch:sonicslice")), SoundSource.HOSTILE, 1.0f, 1.0f);
                                } else {
                                    _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("primepunch:sonicslice")), SoundSource.HOSTILE, 1.0f, 1.0f, false);
                                }
                            }
                            PrimepunchMod.queueServerWork(2, () -> {
                                if (entity.m_6084_()) {
                                    ServerLevel _level;
                                    LivingEntity _entity;
                                    if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).m_9236_().m_5776_()) {
                                        _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.LAUNCHPLAYERALOT.get(), 1, 1, false, false));
                                    }
                                    SonicflashdamageProcedure.execute(world, entity);
                                    if (world instanceof ServerLevel) {
                                        _level = (ServerLevel)world;
                                        _level.m_8767_((ParticleOptions)ParticleTypes.f_123777_, entity.m_20185_(), entity.m_20186_(), entity.m_20189_(), 15, 3.0, 0.0, 3.0, 0.03);
                                    }
                                    if (world instanceof Level) {
                                        _level = (Level)world;
                                        if (!_level.m_5776_()) {
                                            _level.m_5594_(null, BlockPos.m_274561_((double)x, (double)y, (double)z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("primepunch:sonicslice2")), SoundSource.HOSTILE, 1.0f, 1.0f);
                                        } else {
                                            _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("primepunch:sonicslice2")), SoundSource.HOSTILE, 1.0f, 1.0f, false);
                                        }
                                    }
                                }
                            });
                        }
                    });
                }
                if (!(!(Math.random() < 0.5) || !(entity instanceof LivingEntity) || !(_livEnt44 = (LivingEntity)entity).m_21023_((MobEffect)PrimepunchModMobEffects.CAN_ATTACK.get()) || entity instanceof LivingEntity && (_livEnt45 = (LivingEntity)entity).m_21023_((MobEffect)PrimepunchModMobEffects.STUNNED.get()) || entity instanceof LivingEntity && (_livEnt46 = (LivingEntity)entity).m_21023_((MobEffect)PrimepunchModMobEffects.COOLDOWN_2.get()))) {
                    LivingEntity livingEntity5;
                    LivingEntity livingEntity6;
                    LivingEntity livingEntity7;
                    if (entity instanceof Mob) {
                        _mobEnt3 = (Mob)entity;
                        livingEntity7 = _mobEnt3.m_5448_();
                    } else {
                        livingEntity7 = null;
                    }
                    double d = livingEntity7.m_20185_();
                    if (entity instanceof Mob) {
                        _mobEnt3 = (Mob)entity;
                        livingEntity6 = _mobEnt3.m_5448_();
                    } else {
                        livingEntity6 = null;
                    }
                    double d3 = livingEntity6.m_20186_();
                    if (entity instanceof Mob) {
                        _mobEnt3 = (Mob)entity;
                        livingEntity5 = _mobEnt3.m_5448_();
                    } else {
                        livingEntity5 = null;
                    }
                    entity.m_7618_(EntityAnchorArgument.Anchor.EYES, new Vec3(d, d3, livingEntity5.m_20189_()));
                    if (entity instanceof SpeedOSoundSonicEntity) {
                        ((SpeedOSoundSonicEntity)entity).setAnimation("windblade");
                    }
                    if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).m_9236_().m_5776_()) {
                        _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.COOLDOWN_2.get(), 160, 1, false, false));
                    }
                    if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).m_9236_().m_5776_()) {
                        _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.STUNNED.get(), 20, 1, false, false));
                    }
                    PrimepunchMod.queueServerWork(5, () -> {
                        if (entity.m_6084_()) {
                            LivingEntity _entity;
                            ServerLevel _level;
                            if (world instanceof ServerLevel) {
                                _level = (ServerLevel)world;
                                _level.m_8767_((ParticleOptions)ParticleTypes.f_123796_, x, y, z, 15, 1.0, 0.0, 1.0, 0.1);
                            }
                            if (world instanceof ServerLevel) {
                                _level = (ServerLevel)world;
                                _level.m_8767_((ParticleOptions)((SimpleParticleType)PrimepunchModParticleTypes.ROCKPARTICLES.get()), x, y, z, 15, 2.0, 0.0, 2.0, 0.5);
                            }
                            if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).m_9236_().m_5776_()) {
                                _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.UPEFFECT_2.get(), 1, 2, false, false));
                            }
                            PrimepunchMod.queueServerWork(5, () -> {
                                if (entity.m_6084_()) {
                                    LivingEntity _entity;
                                    if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).m_9236_().m_5776_()) {
                                        _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.DOWNEFFECT_2.get(), 10, 5, false, false));
                                    }
                                    entity.getPersistentData().m_128379_("nofalldamage", true);
                                    PrimepunchMod.queueServerWork(3, () -> {
                                        LivingEntity _entity;
                                        if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).m_9236_().m_5776_()) {
                                            _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.CLASH.get(), 4, 1, false, false));
                                        }
                                        if (entity.m_6084_()) {
                                            ServerLevel _level;
                                            Vec3 _center = new Vec3(entity.m_20185_(), entity.m_20186_(), entity.m_20189_());
                                            List<Entity> _entfound = world.m_6443_(Entity.class, new AABB(_center, _center).m_82400_(7.5), e -> true).stream().sorted(Comparator.comparingDouble(_entcnd -> _entcnd.m_20238_(_center))).toList();
                                            for (Entity entityiterator : _entfound) {
                                                if (entityiterator == entity) continue;
                                                entityiterator.m_6469_(new DamageSource((Holder)world.m_9598_().m_175515_(Registries.f_268580_).m_246971_(DamageTypes.f_268585_), entity), (float)(6.0 + ((PrimepunchModVariables.PlayerVariables)entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)new PrimepunchModVariables.PlayerVariables())).strengthstat));
                                            }
                                            if (world instanceof ServerLevel) {
                                                _level = (ServerLevel)world;
                                                _level.m_8767_((ParticleOptions)((SimpleParticleType)PrimepunchModParticleTypes.ROCKPARTICLES.get()), entity.m_20185_(), entity.m_20186_(), entity.m_20189_(), 15, 6.0, 0.0, 6.0, 0.2);
                                            }
                                            BlockSmash3Procedure.execute(world, x, y, z, entity);
                                            if (world instanceof Level) {
                                                _level = (Level)world;
                                                if (!_level.m_5776_()) {
                                                    _level.m_5594_(null, BlockPos.m_274561_((double)x, (double)y, (double)z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("primepunch:crumble")), SoundSource.HOSTILE, 1.0f, 1.0f);
                                                } else {
                                                    _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("primepunch:crumble")), SoundSource.HOSTILE, 1.0f, 1.0f, false);
                                                }
                                            }
                                            if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).m_9236_().m_5776_()) {
                                                _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.SMOKEKABOOMEY.get(), 5, 1, false, false));
                                            }
                                        }
                                    });
                                }
                            });
                        }
                    });
                }
                if (!(!(Math.random() < 0.5) || !(entity instanceof LivingEntity) || !(_livEnt82 = (LivingEntity)entity).m_21023_((MobEffect)PrimepunchModMobEffects.CAN_ATTACK.get()) || entity instanceof LivingEntity && (_livEnt83 = (LivingEntity)entity).m_21023_((MobEffect)PrimepunchModMobEffects.STUNNED.get()) || entity instanceof LivingEntity && (_livEnt84 = (LivingEntity)entity).m_21023_((MobEffect)PrimepunchModMobEffects.COOLDOWN_3.get()))) {
                    LivingEntity livingEntity8;
                    LivingEntity livingEntity9;
                    LivingEntity livingEntity10;
                    if (entity instanceof Mob) {
                        _mobEnt3 = (Mob)entity;
                        livingEntity10 = _mobEnt3.m_5448_();
                    } else {
                        livingEntity10 = null;
                    }
                    double d = livingEntity10.m_20185_();
                    if (entity instanceof Mob) {
                        _mobEnt3 = (Mob)entity;
                        livingEntity9 = _mobEnt3.m_5448_();
                    } else {
                        livingEntity9 = null;
                    }
                    double d4 = livingEntity9.m_20186_();
                    if (entity instanceof Mob) {
                        _mobEnt3 = (Mob)entity;
                        livingEntity8 = _mobEnt3.m_5448_();
                    } else {
                        livingEntity8 = null;
                    }
                    entity.m_7618_(EntityAnchorArgument.Anchor.EYES, new Vec3(d, d4, livingEntity8.m_20189_()));
                    if (entity instanceof SpeedOSoundSonicEntity) {
                        ((SpeedOSoundSonicEntity)entity).setAnimation("shurikens");
                    }
                    if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).m_9236_().m_5776_()) {
                        _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.COOLDOWN_3.get(), 200, 1, false, false));
                    }
                    if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).m_9236_().m_5776_()) {
                        _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.STUNNED.get(), 10, 1, false, false));
                    }
                    if (entity.m_6084_()) {
                        PrimepunchMod.queueServerWork(1, () -> {
                            if (entity.m_6084_()) {
                                Entity _shootFrom = entity;
                                Level projectileLevel = _shootFrom.m_9236_();
                                if (!projectileLevel.m_5776_()) {
                                    Projectile _entityToSpawn = new Object(){

                                        public Projectile getArrow(Level level, Entity shooter, float damage, int knockback) {
                                            SonicshurikenEntity entityToSpawn = new SonicshurikenEntity((EntityType<? extends SonicshurikenEntity>)((EntityType)PrimepunchModEntities.SONICSHURIKEN.get()), level);
                                            entityToSpawn.m_5602_(shooter);
                                            entityToSpawn.m_36781_(damage);
                                            entityToSpawn.m_36735_(knockback);
                                            entityToSpawn.m_20225_(true);
                                            return entityToSpawn;
                                        }
                                    }.getArrow(projectileLevel, entity, 18.0f, 0);
                                    _entityToSpawn.m_6034_(_shootFrom.m_20185_(), _shootFrom.m_20188_() - 0.1, _shootFrom.m_20189_());
                                    _entityToSpawn.m_6686_(_shootFrom.m_20154_().f_82479_, _shootFrom.m_20154_().f_82480_, _shootFrom.m_20154_().f_82481_, 2.0f, 2.0f);
                                    projectileLevel.m_7967_((Entity)_entityToSpawn);
                                }
                                if (world instanceof Level) {
                                    Level _level = (Level)world;
                                    if (!_level.m_5776_()) {
                                        _level.m_5594_(null, BlockPos.m_274561_((double)x, (double)y, (double)z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("item.trident.throw")), SoundSource.HOSTILE, 1.0f, 1.0f);
                                    } else {
                                        _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("item.trident.throw")), SoundSource.HOSTILE, 1.0f, 1.0f, false);
                                    }
                                }
                                PrimepunchMod.queueServerWork(2, () -> {
                                    if (entity.m_6084_()) {
                                        Entity _shootFrom = entity;
                                        Level projectileLevel = _shootFrom.m_9236_();
                                        if (!projectileLevel.m_5776_()) {
                                            Projectile _entityToSpawn = new Object(){

                                                public Projectile getArrow(Level level, Entity shooter, float damage, int knockback) {
                                                    SonicshurikenEntity entityToSpawn = new SonicshurikenEntity((EntityType<? extends SonicshurikenEntity>)((EntityType)PrimepunchModEntities.SONICSHURIKEN.get()), level);
                                                    entityToSpawn.m_5602_(shooter);
                                                    entityToSpawn.m_36781_(damage);
                                                    entityToSpawn.m_36735_(knockback);
                                                    entityToSpawn.m_20225_(true);
                                                    return entityToSpawn;
                                                }
                                            }.getArrow(projectileLevel, entity, 18.0f, 0);
                                            _entityToSpawn.m_6034_(_shootFrom.m_20185_(), _shootFrom.m_20188_() - 0.1, _shootFrom.m_20189_());
                                            _entityToSpawn.m_6686_(_shootFrom.m_20154_().f_82479_, _shootFrom.m_20154_().f_82480_, _shootFrom.m_20154_().f_82481_, 2.0f, 2.0f);
                                            projectileLevel.m_7967_((Entity)_entityToSpawn);
                                        }
                                        if (world instanceof Level) {
                                            Level _level = (Level)world;
                                            if (!_level.m_5776_()) {
                                                _level.m_5594_(null, BlockPos.m_274561_((double)x, (double)y, (double)z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("item.trident.throw")), SoundSource.HOSTILE, 1.0f, 1.0f);
                                            } else {
                                                _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("item.trident.throw")), SoundSource.HOSTILE, 1.0f, 1.0f, false);
                                            }
                                        }
                                        PrimepunchMod.queueServerWork(2, () -> {
                                            if (entity.m_6084_()) {
                                                Entity _shootFrom = entity;
                                                Level projectileLevel = _shootFrom.m_9236_();
                                                if (!projectileLevel.m_5776_()) {
                                                    Projectile _entityToSpawn = new Object(){

                                                        public Projectile getArrow(Level level, Entity shooter, float damage, int knockback) {
                                                            SonicshurikenEntity entityToSpawn = new SonicshurikenEntity((EntityType<? extends SonicshurikenEntity>)((EntityType)PrimepunchModEntities.SONICSHURIKEN.get()), level);
                                                            entityToSpawn.m_5602_(shooter);
                                                            entityToSpawn.m_36781_(damage);
                                                            entityToSpawn.m_36735_(knockback);
                                                            entityToSpawn.m_20225_(true);
                                                            return entityToSpawn;
                                                        }
                                                    }.getArrow(projectileLevel, entity, 18.0f, 0);
                                                    _entityToSpawn.m_6034_(_shootFrom.m_20185_(), _shootFrom.m_20188_() - 0.1, _shootFrom.m_20189_());
                                                    _entityToSpawn.m_6686_(_shootFrom.m_20154_().f_82479_, _shootFrom.m_20154_().f_82480_, _shootFrom.m_20154_().f_82481_, 2.0f, 2.0f);
                                                    projectileLevel.m_7967_((Entity)_entityToSpawn);
                                                }
                                                if (world instanceof Level) {
                                                    Level _level = (Level)world;
                                                    if (!_level.m_5776_()) {
                                                        _level.m_5594_(null, BlockPos.m_274561_((double)x, (double)y, (double)z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("item.trident.throw")), SoundSource.HOSTILE, 1.0f, 1.0f);
                                                    } else {
                                                        _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("item.trident.throw")), SoundSource.HOSTILE, 1.0f, 1.0f, false);
                                                    }
                                                }
                                            }
                                        });
                                    }
                                });
                            }
                        });
                    }
                }
                if (!(!(Math.random() < 0.5) || !(entity instanceof LivingEntity) || !(_livEnt111 = (LivingEntity)entity).m_21023_((MobEffect)PrimepunchModMobEffects.CAN_ATTACK.get()) || entity instanceof LivingEntity && (_livEnt112 = (LivingEntity)entity).m_21023_((MobEffect)PrimepunchModMobEffects.STUNNED.get()) || entity instanceof LivingEntity && (_livEnt113 = (LivingEntity)entity).m_21023_((MobEffect)PrimepunchModMobEffects.COOLDOWN_4.get()))) {
                    LivingEntity livingEntity11;
                    LivingEntity livingEntity12;
                    LivingEntity livingEntity13;
                    if (entity instanceof Mob) {
                        _mobEnt3 = (Mob)entity;
                        livingEntity13 = _mobEnt3.m_5448_();
                    } else {
                        livingEntity13 = null;
                    }
                    double d = livingEntity13.m_20185_();
                    if (entity instanceof Mob) {
                        _mobEnt3 = (Mob)entity;
                        livingEntity12 = _mobEnt3.m_5448_();
                    } else {
                        livingEntity12 = null;
                    }
                    double d5 = livingEntity12.m_20186_();
                    if (entity instanceof Mob) {
                        _mobEnt3 = (Mob)entity;
                        livingEntity11 = _mobEnt3.m_5448_();
                    } else {
                        livingEntity11 = null;
                    }
                    entity.m_7618_(EntityAnchorArgument.Anchor.EYES, new Vec3(d, d5, livingEntity11.m_20189_()));
                    if (entity instanceof SpeedOSoundSonicEntity) {
                        ((SpeedOSoundSonicEntity)entity).setAnimation("fourfold");
                    }
                    if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).m_9236_().m_5776_()) {
                        _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.COOLDOWN_4.get(), 300, 1, false, false));
                    }
                    if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).m_9236_().m_5776_()) {
                        _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.STUNNED.get(), 30, 1, false, false));
                    }
                    if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).m_9236_().m_5776_()) {
                        _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.USINGMOVE.get(), 2, 1, false, false));
                    }
                    if (world instanceof ServerLevel) {
                        _level = (ServerLevel)world;
                        entityToSpawn = ((EntityType)PrimepunchModEntities.FOURFOLDSTRIKE.get()).m_262496_(_level, BlockPos.m_274561_((double)x, (double)y, (double)z), MobSpawnType.MOB_SUMMONED);
                        if (entityToSpawn != null) {
                            entityToSpawn.m_146922_(entity.m_146908_());
                            entityToSpawn.m_5618_(entity.m_146908_());
                            entityToSpawn.m_5616_(entity.m_146908_());
                            entityToSpawn.m_20334_(0.0, 0.0, 0.0);
                        }
                    }
                    if (world instanceof Level) {
                        _level = (Level)world;
                        if (!_level.m_5776_()) {
                            _level.m_5594_(null, BlockPos.m_274561_((double)x, (double)y, (double)z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("primepunch:sonicfourfold")), SoundSource.HOSTILE, 1.0f, 1.0f);
                        } else {
                            _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("primepunch:sonicfourfold")), SoundSource.HOSTILE, 1.0f, 1.0f, false);
                        }
                    }
                    PrimepunchMod.queueServerWork(10, () -> {
                        if (entity.m_6084_() && world instanceof Level) {
                            Level _level = (Level)world;
                            if (!_level.m_5776_()) {
                                _level.m_5594_(null, BlockPos.m_274561_((double)x, (double)y, (double)z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("primepunch:sonicfinalslice")), SoundSource.HOSTILE, 1.0f, 1.0f);
                            } else {
                                _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("primepunch:sonicfinalslice")), SoundSource.HOSTILE, 1.0f, 1.0f, false);
                            }
                        }
                    });
                    PrimepunchMod.queueServerWork(25, () -> {
                        LivingEntity _entity;
                        if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).m_9236_().m_5776_()) {
                            _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.CLASH.get(), 4, 1, false, false));
                        }
                        if (entity.m_6084_()) {
                            if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).m_9236_().m_5776_()) {
                                _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.LAUNCHPLAYERALOT.get(), 4, 1, false, false));
                            }
                            SonicfourfoldProcedure.execute(world, entity);
                            if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).m_9236_().m_5776_()) {
                                _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.IFRAME.get(), 25, 1, false, false));
                            }
                        }
                    });
                }
                if (!(!(Math.random() < 0.5) || !(entity instanceof LivingEntity) || !(_livEnt136 = (LivingEntity)entity).m_21023_((MobEffect)PrimepunchModMobEffects.CAN_ATTACK.get()) || entity instanceof LivingEntity && (_livEnt137 = (LivingEntity)entity).m_21023_((MobEffect)PrimepunchModMobEffects.STUNNED.get()) || entity instanceof LivingEntity && (_livEnt138 = (LivingEntity)entity).m_21023_((MobEffect)PrimepunchModMobEffects.COOLDOWN_5.get()))) {
                    LivingEntity livingEntity14;
                    LivingEntity livingEntity15;
                    LivingEntity livingEntity16;
                    if (entity instanceof Mob) {
                        _mobEnt3 = (Mob)entity;
                        livingEntity16 = _mobEnt3.m_5448_();
                    } else {
                        livingEntity16 = null;
                    }
                    double d = livingEntity16.m_20185_();
                    if (entity instanceof Mob) {
                        _mobEnt3 = (Mob)entity;
                        livingEntity15 = _mobEnt3.m_5448_();
                    } else {
                        livingEntity15 = null;
                    }
                    double d6 = livingEntity15.m_20186_();
                    if (entity instanceof Mob) {
                        _mobEnt3 = (Mob)entity;
                        livingEntity14 = _mobEnt3.m_5448_();
                    } else {
                        livingEntity14 = null;
                    }
                    entity.m_7618_(EntityAnchorArgument.Anchor.EYES, new Vec3(d, d6, livingEntity14.m_20189_()));
                    if (entity instanceof SpeedOSoundSonicEntity) {
                        ((SpeedOSoundSonicEntity)entity).setAnimation("rushsonic");
                    }
                    if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).m_9236_().m_5776_()) {
                        _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.COOLDOWN_5.get(), 600, 1, false, false));
                    }
                    if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).m_9236_().m_5776_()) {
                        _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.STUNNED.get(), 100, 1, false, false));
                    }
                    if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).m_9236_().m_5776_()) {
                        _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.SONICLIGHTNING.get(), 100, 1, false, false));
                    }
                    if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).m_9236_().m_5776_()) {
                        _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.USINGMOVE.get(), 2, 1, false, false));
                    }
                    if (world instanceof ServerLevel) {
                        _level = (ServerLevel)world;
                        entityToSpawn = ((EntityType)PrimepunchModEntities.SPEEDOFSOUNDVFX.get()).m_262496_(_level, BlockPos.m_274561_((double)x, (double)y, (double)z), MobSpawnType.MOB_SUMMONED);
                        if (entityToSpawn != null) {
                            entityToSpawn.m_146922_(world.m_213780_().m_188501_() * 360.0f);
                        }
                    }
                    if (world instanceof Level) {
                        _level = (Level)world;
                        if (!_level.m_5776_()) {
                            _level.m_5594_(null, BlockPos.m_274561_((double)x, (double)y, (double)z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("primepunch:sonicbass")), SoundSource.HOSTILE, 1.0f, 1.0f);
                        } else {
                            _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("primepunch:sonicbass")), SoundSource.HOSTILE, 1.0f, 1.0f, false);
                        }
                    }
                    if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).m_9236_().m_5776_()) {
                        _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.CLASH.get(), 40, 1, false, false));
                    }
                    if (world.m_6106_().m_5470_().m_46207_(PrimepunchModGameRules.ULTIMATEMUSIC) && world instanceof Level) {
                        _level = (Level)world;
                        if (!_level.m_5776_()) {
                            _level.m_5594_(null, BlockPos.m_274561_((double)x, (double)y, (double)z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("primepunch:soniculttheme")), SoundSource.HOSTILE, 1.0f, 1.0f);
                        } else {
                            _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("primepunch:soniculttheme")), SoundSource.HOSTILE, 1.0f, 1.0f, false);
                        }
                    }
                    PrimepunchMod.queueServerWork(10, () -> {
                        LivingEntity _entity;
                        if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).m_9236_().m_5776_()) {
                            _entity.m_7292_(new MobEffectInstance(MobEffects.f_19596_, 80, 10, false, false));
                        }
                        if (world instanceof Level) {
                            Level _level = (Level)world;
                            if (!_level.m_5776_()) {
                                _level.m_5594_(null, BlockPos.m_274561_((double)x, (double)y, (double)z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("primepunch:soniclaunch")), SoundSource.HOSTILE, 1.0f, 1.0f);
                            } else {
                                _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("primepunch:soniclaunch")), SoundSource.HOSTILE, 1.0f, 1.0f, false);
                            }
                        }
                        PrimepunchMod.queueServerWork(5, () -> {
                            if (entity.m_6084_()) {
                                if (world instanceof Level) {
                                    Level _level = (Level)world;
                                    if (!_level.m_5776_()) {
                                        _level.m_5594_(null, BlockPos.m_274561_((double)x, (double)y, (double)z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("primepunch:sonicrapidslice")), SoundSource.HOSTILE, 1.0f, 1.0f);
                                    } else {
                                        _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("primepunch:sonicrapidslice")), SoundSource.HOSTILE, 1.0f, 1.0f, false);
                                    }
                                }
                                SonicflashdamageProcedure.execute(world, entity);
                                PrimepunchMod.queueServerWork(5, () -> {
                                    if (entity.m_6084_()) {
                                        SonicflashdamageProcedure.execute(world, entity);
                                        PrimepunchMod.queueServerWork(5, () -> {
                                            if (entity.m_6084_()) {
                                                SonicflashdamageProcedure.execute(world, entity);
                                                PrimepunchMod.queueServerWork(5, () -> {
                                                    if (entity.m_6084_()) {
                                                        if (world instanceof Level) {
                                                            Level _level = (Level)world;
                                                            if (!_level.m_5776_()) {
                                                                _level.m_5594_(null, BlockPos.m_274561_((double)x, (double)y, (double)z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("primepunch:sonicslice2")), SoundSource.HOSTILE, 1.0f, 1.0f);
                                                            } else {
                                                                _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("primepunch:sonicslice2")), SoundSource.HOSTILE, 1.0f, 1.0f, false);
                                                            }
                                                        }
                                                        SonicflashdamageProcedure.execute(world, entity);
                                                        PrimepunchMod.queueServerWork(5, () -> {
                                                            if (entity.m_6084_()) {
                                                                if (world instanceof Level) {
                                                                    Level _level = (Level)world;
                                                                    if (!_level.m_5776_()) {
                                                                        _level.m_5594_(null, BlockPos.m_274561_((double)x, (double)y, (double)z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("primepunch:sonicslice3")), SoundSource.HOSTILE, 1.0f, 1.0f);
                                                                    } else {
                                                                        _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("primepunch:sonicslice3")), SoundSource.HOSTILE, 1.0f, 1.0f, false);
                                                                    }
                                                                }
                                                                SonicflashdamageProcedure.execute(world, entity);
                                                                PrimepunchMod.queueServerWork(10, () -> {
                                                                    if (entity.m_6084_()) {
                                                                        if (world instanceof Level) {
                                                                            Level _level = (Level)world;
                                                                            if (!_level.m_5776_()) {
                                                                                _level.m_5594_(null, BlockPos.m_274561_((double)x, (double)y, (double)z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("primepunch:sonicrapidslice")), SoundSource.HOSTILE, 1.0f, 1.0f);
                                                                            } else {
                                                                                _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("primepunch:sonicrapidslice")), SoundSource.HOSTILE, 1.0f, 1.0f, false);
                                                                            }
                                                                        }
                                                                        SonicflashdamageProcedure.execute(world, entity);
                                                                        PrimepunchMod.queueServerWork(5, () -> {
                                                                            if (entity.m_6084_()) {
                                                                                SonicflashdamageProcedure.execute(world, entity);
                                                                                PrimepunchMod.queueServerWork(5, () -> {
                                                                                    if (entity.m_6084_()) {
                                                                                        SonicflashdamageProcedure.execute(world, entity);
                                                                                        PrimepunchMod.queueServerWork(15, () -> {
                                                                                            if (entity.m_6084_()) {
                                                                                                Level _level;
                                                                                                if (world instanceof Level) {
                                                                                                    _level = (Level)world;
                                                                                                    if (!_level.m_5776_()) {
                                                                                                        _level.m_5594_(null, BlockPos.m_274561_((double)x, (double)y, (double)z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("primepunch:sonicfourfold")), SoundSource.HOSTILE, 1.0f, 1.0f);
                                                                                                    } else {
                                                                                                        _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("primepunch:sonicfourfold")), SoundSource.HOSTILE, 1.0f, 1.0f, false);
                                                                                                    }
                                                                                                }
                                                                                                if (world instanceof Level) {
                                                                                                    _level = (Level)world;
                                                                                                    if (!_level.m_5776_()) {
                                                                                                        _level.m_5594_(null, BlockPos.m_274561_((double)x, (double)y, (double)z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("primepunch:sonicfinalslice")), SoundSource.HOSTILE, 1.0f, 1.0f);
                                                                                                    } else {
                                                                                                        _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("primepunch:sonicfinalslice")), SoundSource.HOSTILE, 1.0f, 1.0f, false);
                                                                                                    }
                                                                                                }
                                                                                                PrimepunchMod.queueServerWork(10, () -> {
                                                                                                    if (entity.m_6084_()) {
                                                                                                        if (world instanceof Level) {
                                                                                                            Level _level = (Level)world;
                                                                                                            if (!_level.m_5776_()) {
                                                                                                                _level.m_5594_(null, BlockPos.m_274561_((double)x, (double)y, (double)z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("primepunch:sonicfinalslice")), SoundSource.HOSTILE, 1.0f, 1.0f);
                                                                                                            } else {
                                                                                                                _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("primepunch:sonicfinalslice")), SoundSource.HOSTILE, 1.0f, 1.0f, false);
                                                                                                            }
                                                                                                        }
                                                                                                        SonicflashdamageProcedure.execute(world, entity);
                                                                                                    }
                                                                                                });
                                                                                            }
                                                                                        });
                                                                                    }
                                                                                });
                                                                            }
                                                                        });
                                                                    }
                                                                });
                                                            }
                                                        });
                                                    }
                                                });
                                            }
                                        });
                                    }
                                });
                            }
                        });
                    });
                }
            }
        }
    }
}

