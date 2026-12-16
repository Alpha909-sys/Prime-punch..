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
 *  net.minecraft.server.level.ServerPlayer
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
import java.util.Iterator;
import java.util.List;
import net.mcreator.primepunch.PrimepunchMod;
import net.mcreator.primepunch.entity.EsperHeroEntity;
import net.mcreator.primepunch.init.PrimepunchModEntities;
import net.mcreator.primepunch.init.PrimepunchModMobEffects;
import net.mcreator.primepunch.init.PrimepunchModParticleTypes;
import net.minecraft.commands.arguments.EntityAnchorArgument;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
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
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.registries.ForgeRegistries;

public class EsperherotickupdProcedure {
    public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
        LivingEntity _livEnt123;
        LivingEntity _livEnt122;
        LivingEntity _livEnt121;
        LivingEntity _livEnt62;
        LivingEntity _livEnt61;
        LivingEntity _livEnt60;
        LivingEntity _entity;
        LivingEntity _livEnt46;
        LivingEntity _livEnt45;
        LivingEntity _livEnt44;
        Entity entityToSpawn;
        LivingEntity _entity2;
        Entity _ent;
        List<Entity> _entfound;
        Vec3 _center;
        Level _level;
        LivingEntity _entity3;
        LivingEntity _livEnt8;
        LivingEntity _livEnt7;
        LivingEntity _livEnt6;
        LivingEntity _entity4;
        if (entity == null) {
            return;
        }
        double Scaling = 0.0;
        if (entity instanceof LivingEntity && !(_entity4 = (LivingEntity)entity).m_9236_().m_5776_()) {
            _entity4.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.ISANESPER.get(), 10, 1, false, false));
        }
        if (entity instanceof LivingEntity && !(_entity4 = (LivingEntity)entity).m_9236_().m_5776_()) {
            _entity4.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.HERO.get(), 10, 1, false, false));
        }
        Vec3 _center2 = new Vec3(x, y, z);
        List<Entity> _entfound2 = world.m_6443_(Entity.class, new AABB(_center2, _center2).m_82400_(10.0), e -> true).stream().sorted(Comparator.comparingDouble(_entcnd -> _entcnd.m_20238_(_center2))).toList();
        for (Entity entityiterator : _entfound2) {
            LivingEntity _entity5;
            LivingEntity livingEntity;
            if (entity instanceof Mob) {
                Mob _mobEnt = (Mob)entity;
                livingEntity = _mobEnt.m_5448_();
            } else {
                livingEntity = null;
            }
            if (entityiterator != livingEntity || !(entity instanceof LivingEntity) || (_entity5 = (LivingEntity)entity).m_9236_().m_5776_()) continue;
            _entity5.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.CAN_ATTACK.get(), 1, 1, false, false));
        }
        if (!(!(Math.random() < 0.5) || !(entity instanceof LivingEntity) || !(_livEnt6 = (LivingEntity)entity).m_21023_((MobEffect)PrimepunchModMobEffects.CAN_ATTACK.get()) || entity instanceof LivingEntity && (_livEnt7 = (LivingEntity)entity).m_21023_((MobEffect)PrimepunchModMobEffects.STUNNED.get()) || entity instanceof LivingEntity && (_livEnt8 = (LivingEntity)entity).m_21023_((MobEffect)PrimepunchModMobEffects.COOLDOWN_1.get()))) {
            if (entity instanceof LivingEntity && !(_entity3 = (LivingEntity)entity).m_9236_().m_5776_()) {
                _entity3.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.STUNNED.get(), 20, 1, false, false));
            }
            if (entity instanceof LivingEntity && !(_entity3 = (LivingEntity)entity).m_9236_().m_5776_()) {
                _entity3.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.ESPER.get(), 20, 1, false, false));
            }
            if (entity instanceof LivingEntity && !(_entity3 = (LivingEntity)entity).m_9236_().m_5776_()) {
                _entity3.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.CLASH.get(), 4, 1, false, false));
            }
            if (entity instanceof LivingEntity && !(_entity3 = (LivingEntity)entity).m_9236_().m_5776_()) {
                _entity3.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.COOLDOWN_1.get(), 60, 1, false, false));
            }
            if (world instanceof Level) {
                _level = (Level)world;
                if (!_level.m_5776_()) {
                    _level.m_5594_(null, BlockPos.m_274561_((double)x, (double)y, (double)z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("primepunch:esperpush")), SoundSource.HOSTILE, 1.0f, 1.0f);
                } else {
                    _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("primepunch:esperpush")), SoundSource.HOSTILE, 1.0f, 1.0f, false);
                }
            }
            if (entity instanceof EsperHeroEntity) {
                ((EsperHeroEntity)entity).setAnimation("esperpush");
            }
            if (world instanceof ServerLevel) {
                _level = (ServerLevel)world;
                _level.m_8767_((ParticleOptions)((SimpleParticleType)PrimepunchModParticleTypes.ROCKPARTICLES.get()), x, y, z, 20, 0.0, 0.0, 0.0, 0.5);
            }
            _center = new Vec3((double)entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0f), entity.m_20299_(1.0f).m_82549_(entity.m_20252_(1.0f).m_82490_(5.0)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123341_(), (double)entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0f), entity.m_20299_(1.0f).m_82549_(entity.m_20252_(1.0f).m_82490_(5.0)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123342_(), (double)entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0f), entity.m_20299_(1.0f).m_82549_(entity.m_20252_(1.0f).m_82490_(5.0)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123343_());
            _entfound = world.m_6443_(Entity.class, new AABB(_center, _center).m_82400_(5.0), e -> true).stream().sorted(Comparator.comparingDouble(_entcnd -> _entcnd.m_20238_(_center))).toList();
            for (Entity entityiterator : _entfound) {
                LivingEntity _livEnt20;
                if (entityiterator == entity || entityiterator instanceof LivingEntity && (_livEnt20 = (LivingEntity)entityiterator).m_21023_((MobEffect)PrimepunchModMobEffects.VFXEFFECT.get()) && entityiterator.m_6084_()) continue;
                entityiterator.m_6469_(new DamageSource((Holder)world.m_9598_().m_175515_(Registries.f_268580_).m_246971_(DamageTypes.f_268585_), entity), 4.0f);
                entityiterator.m_7618_(EntityAnchorArgument.Anchor.EYES, new Vec3(entity.m_20185_(), entity.m_20186_(), entity.m_20189_()));
                _ent = entityiterator;
                _ent.m_146922_(entityiterator.m_146908_() + 180.0f);
                _ent.m_146926_(entityiterator.m_146909_());
                _ent.m_5618_(_ent.m_146908_());
                _ent.m_5616_(_ent.m_146908_());
                _ent.f_19859_ = _ent.m_146908_();
                _ent.f_19860_ = _ent.m_146909_();
                if (_ent instanceof LivingEntity) {
                    _entity2 = (LivingEntity)_ent;
                    _entity2.f_20884_ = _entity2.m_146908_();
                    _entity2.f_20886_ = _entity2.m_146908_();
                }
                PrimepunchMod.queueServerWork(1, () -> {
                    if (entityiterator.m_6084_()) {
                        LivingEntity _entity;
                        if (entityiterator instanceof LivingEntity && !(_entity = (LivingEntity)entityiterator).m_9236_().m_5776_()) {
                            _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.KNOCKBACK.get(), 15, 1, false, false));
                        }
                        if (entityiterator instanceof LivingEntity && !(_entity = (LivingEntity)entityiterator).m_9236_().m_5776_()) {
                            _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.KNOCKBACKEFFECT_2.get(), 1, 1, false, false));
                        }
                        Entity _ent = entityiterator;
                        _ent.m_146922_(entityiterator.m_146908_() + 180.0f);
                        _ent.m_146926_(entityiterator.m_146909_());
                        _ent.m_5618_(_ent.m_146908_());
                        _ent.m_5616_(_ent.m_146908_());
                        _ent.f_19859_ = _ent.m_146908_();
                        _ent.f_19860_ = _ent.m_146909_();
                        if (_ent instanceof LivingEntity) {
                            LivingEntity _entity2 = (LivingEntity)_ent;
                            _entity2.f_20884_ = _entity2.m_146908_();
                            _entity2.f_20886_ = _entity2.m_146908_();
                        }
                        if (entityiterator instanceof LivingEntity && !(_entity = (LivingEntity)entityiterator).m_9236_().m_5776_()) {
                            _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.IFRAME.get(), 20, 1, false, false));
                        }
                        if (entityiterator instanceof LivingEntity && !(_entity = (LivingEntity)entityiterator).m_9236_().m_5776_()) {
                            _entity.m_7292_(new MobEffectInstance(MobEffects.f_19620_, 20, 1, false, false));
                        }
                    }
                });
            }
            if (entity instanceof LivingEntity && !(_entity3 = (LivingEntity)entity).m_9236_().m_5776_()) {
                _entity3.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.USINGMOVE.get(), 2, 1, false, false));
            }
            if (world instanceof ServerLevel) {
                _level = (ServerLevel)world;
                entityToSpawn = ((EntityType)PrimepunchModEntities.ESPERVFX.get()).m_262496_((ServerLevel)_level, BlockPos.m_274561_((double)x, (double)y, (double)z), MobSpawnType.MOB_SUMMONED);
                if (entityToSpawn != null) {
                    entityToSpawn.m_146922_(entity.m_146908_());
                    entityToSpawn.m_5618_(entity.m_146908_());
                    entityToSpawn.m_5616_(entity.m_146908_());
                }
            }
        }
        if (!(!(Math.random() < 0.5) || !(entity instanceof LivingEntity) || !(_livEnt44 = (LivingEntity)entity).m_21023_((MobEffect)PrimepunchModMobEffects.CAN_ATTACK.get()) || entity instanceof LivingEntity && (_livEnt45 = (LivingEntity)entity).m_21023_((MobEffect)PrimepunchModMobEffects.STUNNED.get()) || entity instanceof LivingEntity && (_livEnt46 = (LivingEntity)entity).m_21023_((MobEffect)PrimepunchModMobEffects.COOLDOWN_2.get()))) {
            if (entity instanceof LivingEntity && !(_entity3 = (LivingEntity)entity).m_9236_().m_5776_()) {
                _entity3.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.COOLDOWN_2.get(), 200, 1, false, false));
            }
            if (entity instanceof EsperHeroEntity) {
                ((EsperHeroEntity)entity).setAnimation("esperlift");
            }
            if (world instanceof Level) {
                _level = (Level)world;
                if (!_level.m_5776_()) {
                    _level.m_5594_(null, BlockPos.m_274561_((double)x, (double)y, (double)z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("primepunch:espertarget")), SoundSource.HOSTILE, 1.0f, 1.0f);
                } else {
                    _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("primepunch:espertarget")), SoundSource.HOSTILE, 1.0f, 1.0f, false);
                }
            }
            if (entity instanceof LivingEntity && !(_entity3 = (LivingEntity)entity).m_9236_().m_5776_()) {
                _entity3.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.ESPER.get(), 60, 1, false, false));
            }
            _center = new Vec3(x, y, z);
            _entfound = world.m_6443_(Entity.class, new AABB(_center, _center).m_82400_(7.5), e -> true).stream().sorted(Comparator.comparingDouble(_entcnd -> _entcnd.m_20238_(_center))).toList();
            for (Entity entityiterator : _entfound) {
                LivingEntity _livEnt52;
                if (entityiterator == entity || entityiterator instanceof LivingEntity && (_livEnt52 = (LivingEntity)entityiterator).m_21023_((MobEffect)PrimepunchModMobEffects.VFXEFFECT.get()) || !entityiterator.m_6084_()) continue;
                if (entityiterator instanceof LivingEntity && !(_entity = (LivingEntity)entityiterator).m_9236_().m_5776_()) {
                    _entity.m_7292_(new MobEffectInstance(MobEffects.f_19620_, 80, 1, false, false));
                }
                if (!(world instanceof ServerLevel)) continue;
                ServerLevel _level2 = (ServerLevel)world;
                _level2.m_8767_((ParticleOptions)((SimpleParticleType)PrimepunchModParticleTypes.ESPERSHOCK.get()), entityiterator.m_20185_(), entityiterator.m_20186_(), entityiterator.m_20189_(), 1, 0.0, 0.0, 0.0, 0.0);
            }
        }
        if (!(!(Math.random() < 0.5) || !(entity instanceof LivingEntity) || !(_livEnt60 = (LivingEntity)entity).m_21023_((MobEffect)PrimepunchModMobEffects.CAN_ATTACK.get()) || entity instanceof LivingEntity && (_livEnt61 = (LivingEntity)entity).m_21023_((MobEffect)PrimepunchModMobEffects.STUNNED.get()) || entity instanceof LivingEntity && (_livEnt62 = (LivingEntity)entity).m_21023_((MobEffect)PrimepunchModMobEffects.COOLDOWN_3.get()))) {
            if (entity instanceof EsperHeroEntity) {
                ((EsperHeroEntity)entity).setAnimation("espercombo");
            }
            if (entity instanceof LivingEntity && !(_entity3 = (LivingEntity)entity).m_9236_().m_5776_()) {
                _entity3.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.STUNNED.get(), 60, 1, false, false));
            }
            if (entity instanceof LivingEntity && !(_entity3 = (LivingEntity)entity).m_9236_().m_5776_()) {
                _entity3.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.COOLDOWN_3.get(), 160, 1, false, false));
            }
            if (entity instanceof LivingEntity && !(_entity3 = (LivingEntity)entity).m_9236_().m_5776_()) {
                _entity3.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.ESPER.get(), 60, 1, false, false));
            }
            if (world instanceof Level) {
                _level = (Level)world;
                if (!_level.m_5776_()) {
                    _level.m_5594_(null, BlockPos.m_274561_((double)x, (double)y, (double)z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("primepunch:esperpush")), SoundSource.HOSTILE, 1.0f, 1.0f);
                } else {
                    _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("primepunch:esperpush")), SoundSource.HOSTILE, 1.0f, 1.0f, false);
                }
            }
            _center = new Vec3(x, y, z);
            _entfound = world.m_6443_(Entity.class, new AABB(_center, _center).m_82400_(7.5), e -> true).stream().sorted(Comparator.comparingDouble(_entcnd -> _entcnd.m_20238_(_center))).toList();
            for (Entity entityiterator : _entfound) {
                LivingEntity _livEnt69;
                if (entityiterator == entity || entityiterator instanceof LivingEntity && (_livEnt69 = (LivingEntity)entityiterator).m_21023_((MobEffect)PrimepunchModMobEffects.VFXEFFECT.get()) || !entityiterator.m_6084_() || entityiterator instanceof ItemEntity) continue;
                if (entityiterator instanceof LivingEntity && !(_entity = (LivingEntity)entityiterator).m_9236_().m_5776_()) {
                    _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.STUNNED.get(), 60, 1, false, false));
                }
                if (entityiterator instanceof LivingEntity && !(_entity = (LivingEntity)entityiterator).m_9236_().m_5776_()) {
                    _entity.m_7292_(new MobEffectInstance(MobEffects.f_19620_, 40, 1, false, false));
                }
                if (entityiterator instanceof LivingEntity && !(_entity = (LivingEntity)entityiterator).m_9236_().m_5776_()) {
                    _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.KNOCKBACKEFFECT_2.get(), 1, 1, false, false));
                }
                if (entityiterator instanceof LivingEntity && !(_entity = (LivingEntity)entityiterator).m_9236_().m_5776_()) {
                    _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.GOTOME.get(), 25, 1, false, false));
                }
                entityiterator.m_7618_(EntityAnchorArgument.Anchor.EYES, new Vec3(entity.m_20185_(), entity.m_20186_(), entity.m_20189_()));
                _ent = entityiterator;
                _ent.m_146922_(entity.m_146908_() + 180.0f);
                _ent.m_146926_(entity.m_146909_());
                _ent.m_5618_(_ent.m_146908_());
                _ent.m_5616_(_ent.m_146908_());
                _ent.f_19859_ = _ent.m_146908_();
                _ent.f_19860_ = _ent.m_146909_();
                if (_ent instanceof LivingEntity) {
                    _entity2 = (LivingEntity)_ent;
                    _entity2.f_20884_ = _entity2.m_146908_();
                    _entity2.f_20886_ = _entity2.m_146908_();
                }
                PrimepunchMod.queueServerWork(1, () -> {
                    if (entityiterator.m_6084_()) {
                        Entity _ent = entityiterator;
                        _ent.m_146922_(entity.m_146908_() - 180.0f);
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
                    }
                });
                PrimepunchMod.queueServerWork(20, () -> {
                    ServerLevel _level;
                    LivingEntity _entity;
                    if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).m_9236_().m_5776_()) {
                        _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.USINGMOVE.get(), 2, 1, false, false));
                    }
                    if (world instanceof ServerLevel) {
                        _level = (ServerLevel)world;
                        Entity entityToSpawn = ((EntityType)PrimepunchModEntities.ESPERMOVE_3.get()).m_262496_(_level, BlockPos.m_274561_((double)entityiterator.m_20185_(), (double)entityiterator.m_20186_(), (double)entityiterator.m_20189_()), MobSpawnType.MOB_SUMMONED);
                        if (entityToSpawn != null) {
                            entityToSpawn.m_146922_(world.m_213780_().m_188501_() * 360.0f);
                        }
                    }
                    if (world instanceof Level) {
                        _level = (Level)world;
                        if (!_level.m_5776_()) {
                            _level.m_5594_(null, BlockPos.m_274561_((double)entityiterator.m_20185_(), (double)entityiterator.m_20186_(), (double)entityiterator.m_20189_()), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("primepunch:esperthud")), SoundSource.HOSTILE, 0.8f, 1.0f);
                        } else {
                            _level.m_7785_(entityiterator.m_20185_(), entityiterator.m_20186_(), entityiterator.m_20189_(), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("primepunch:esperthud")), SoundSource.HOSTILE, 0.8f, 1.0f, false);
                        }
                    }
                    PrimepunchMod.queueServerWork(20, () -> {
                        if (entityiterator.m_6084_()) {
                            Level _level;
                            entityiterator.m_6469_(new DamageSource((Holder)world.m_9598_().m_175515_(Registries.f_268580_).m_246971_(DamageTypes.f_268585_), entity), 6.0f);
                            entityiterator.getPersistentData().m_128379_("nofalldamage", true);
                            if (world instanceof Level) {
                                _level = (Level)world;
                                if (!_level.m_5776_()) {
                                    _level.m_5594_(null, BlockPos.m_274561_((double)entityiterator.m_20185_(), (double)entityiterator.m_20186_(), (double)entityiterator.m_20189_()), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("primepunch:crumble")), SoundSource.HOSTILE, 1.0f, 1.0f);
                                } else {
                                    _level.m_7785_(entityiterator.m_20185_(), entityiterator.m_20186_(), entityiterator.m_20189_(), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("primepunch:crumble")), SoundSource.HOSTILE, 1.0f, 1.0f, false);
                                }
                            }
                            if (world instanceof ServerLevel) {
                                _level = (ServerLevel)world;
                                _level.m_8767_((ParticleOptions)((SimpleParticleType)PrimepunchModParticleTypes.ROCKPARTICLES.get()), entityiterator.m_20185_(), entityiterator.m_20186_(), entityiterator.m_20189_(), 30, 0.0, 0.0, 0.0, 1.0);
                            }
                            PrimepunchMod.queueServerWork(1, () -> {
                                if (entityiterator.m_6084_()) {
                                    Level _level;
                                    LivingEntity _entity;
                                    if (entityiterator instanceof LivingEntity && !(_entity = (LivingEntity)entityiterator).m_9236_().m_5776_()) {
                                        _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.IFRAME.get(), 4, 1, false, false));
                                    }
                                    if (world instanceof Level && !(_level = (Level)world).m_5776_()) {
                                        _level.m_254849_(null, entityiterator.m_20185_(), entityiterator.m_20186_(), entityiterator.m_20189_(), 3.0f, Level.ExplosionInteraction.BLOCK);
                                    }
                                    if (entityiterator instanceof LivingEntity && !(_entity = (LivingEntity)entityiterator).m_9236_().m_5776_()) {
                                        _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.KNOCKBACK.get(), 10, 1, false, false));
                                    }
                                }
                            });
                        }
                    });
                });
            }
            if (world instanceof ServerLevel) {
                _level = (ServerLevel)world;
                entityToSpawn = ((EntityType)PrimepunchModEntities.ESPERVFX.get()).m_262496_((ServerLevel)_level, BlockPos.m_274561_((double)x, (double)y, (double)z), MobSpawnType.MOB_SUMMONED);
                if (entityToSpawn != null) {
                    entityToSpawn.m_146922_(world.m_213780_().m_188501_() * 360.0f);
                }
            }
        }
        if (!(!(Math.random() < 0.5) || !(entity instanceof LivingEntity) || !(_livEnt121 = (LivingEntity)entity).m_21023_((MobEffect)PrimepunchModMobEffects.CAN_ATTACK.get()) || entity instanceof LivingEntity && (_livEnt122 = (LivingEntity)entity).m_21023_((MobEffect)PrimepunchModMobEffects.STUNNED.get()) || entity instanceof LivingEntity && (_livEnt123 = (LivingEntity)entity).m_21023_((MobEffect)PrimepunchModMobEffects.COOLDOWN_4.get()))) {
            if (entity instanceof LivingEntity && !(_entity3 = (LivingEntity)entity).m_9236_().m_5776_()) {
                _entity3.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.COOLDOWN_4.get(), 230, 1, false, false));
            }
            world.m_7106_((ParticleOptions)((SimpleParticleType)PrimepunchModParticleTypes.ESPERSHOCK.get()), x, y, z, 0.0, 0.0, 0.0);
            if (entity instanceof LivingEntity && !(_entity3 = (LivingEntity)entity).m_9236_().m_5776_()) {
                _entity3.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.STUNNED.get(), 40, 1, false, false));
            }
            if (entity instanceof EsperHeroEntity) {
                ((EsperHeroEntity)entity).setAnimation("esperfly");
            }
            if (world instanceof Level) {
                _level = (Level)world;
                if (!_level.m_5776_()) {
                    _level.m_5594_(null, BlockPos.m_274561_((double)x, (double)y, (double)z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("primepunch:espertarget")), SoundSource.HOSTILE, 1.0f, 1.0f);
                } else {
                    _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("primepunch:espertarget")), SoundSource.HOSTILE, 1.0f, 1.0f, false);
                }
            }
            if (entity instanceof LivingEntity && !(_entity3 = (LivingEntity)entity).m_9236_().m_5776_()) {
                _entity3.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.FLYFOWR.get(), 30, 1, false, false));
            }
            if (entity instanceof LivingEntity && !(_entity3 = (LivingEntity)entity).m_9236_().m_5776_()) {
                _entity3.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.ESPER.get(), 30, 1, false, false));
            }
            if (entity instanceof LivingEntity && !(_entity3 = (LivingEntity)entity).m_9236_().m_5776_()) {
                _entity3.m_7292_(new MobEffectInstance(MobEffects.f_19620_, 30, 1, false, false));
            }
            PrimepunchMod.queueServerWork(2, () -> {
                Vec3 _center = new Vec3(entity.m_20185_(), entity.m_20186_(), entity.m_20189_());
                List<Entity> _entfound = world.m_6443_(Entity.class, new AABB(_center, _center).m_82400_(10.0), e -> true).stream().sorted(Comparator.comparingDouble(_entcnd -> _entcnd.m_20238_(_center))).toList();
                Iterator<Entity> iterator = _entfound.iterator();
                while (iterator.hasNext()) {
                    LivingEntity _entity;
                    Entity entityiterator;
                    Entity _ent = entityiterator = iterator.next();
                    _ent.m_6021_(entity.m_20185_(), entity.m_20186_(), entity.m_20189_());
                    if (_ent instanceof ServerPlayer) {
                        ServerPlayer _serverPlayer = (ServerPlayer)_ent;
                        _serverPlayer.f_8906_.m_9774_(entity.m_20185_(), entity.m_20186_(), entity.m_20189_(), _ent.m_146908_(), _ent.m_146909_());
                    }
                    if (!(entityiterator instanceof LivingEntity) || (_entity = (LivingEntity)entityiterator).m_9236_().m_5776_()) continue;
                    _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.STUNNED.get(), 20, 1, false, false));
                }
                PrimepunchMod.queueServerWork(2, () -> {
                    Vec3 _center = new Vec3(entity.m_20185_(), entity.m_20186_(), entity.m_20189_());
                    List<Entity> _entfound = world.m_6443_(Entity.class, new AABB(_center, _center).m_82400_(10.0), e -> true).stream().sorted(Comparator.comparingDouble(_entcnd -> _entcnd.m_20238_(_center))).toList();
                    Iterator<Entity> iterator = _entfound.iterator();
                    while (iterator.hasNext()) {
                        LivingEntity _entity;
                        Entity entityiterator;
                        Entity _ent = entityiterator = iterator.next();
                        _ent.m_6021_(entity.m_20185_(), entity.m_20186_(), entity.m_20189_());
                        if (_ent instanceof ServerPlayer) {
                            ServerPlayer _serverPlayer = (ServerPlayer)_ent;
                            _serverPlayer.f_8906_.m_9774_(entity.m_20185_(), entity.m_20186_(), entity.m_20189_(), _ent.m_146908_(), _ent.m_146909_());
                        }
                        if (!(entityiterator instanceof LivingEntity) || (_entity = (LivingEntity)entityiterator).m_9236_().m_5776_()) continue;
                        _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.STUNNED.get(), 20, 1, false, false));
                    }
                    PrimepunchMod.queueServerWork(2, () -> {
                        Vec3 _center = new Vec3(entity.m_20185_(), entity.m_20186_(), entity.m_20189_());
                        List<Entity> _entfound = world.m_6443_(Entity.class, new AABB(_center, _center).m_82400_(10.0), e -> true).stream().sorted(Comparator.comparingDouble(_entcnd -> _entcnd.m_20238_(_center))).toList();
                        Iterator<Entity> iterator = _entfound.iterator();
                        while (iterator.hasNext()) {
                            LivingEntity _entity;
                            Entity entityiterator;
                            Entity _ent = entityiterator = iterator.next();
                            _ent.m_6021_(entity.m_20185_(), entity.m_20186_(), entity.m_20189_());
                            if (_ent instanceof ServerPlayer) {
                                ServerPlayer _serverPlayer = (ServerPlayer)_ent;
                                _serverPlayer.f_8906_.m_9774_(entity.m_20185_(), entity.m_20186_(), entity.m_20189_(), _ent.m_146908_(), _ent.m_146909_());
                            }
                            if (!(entityiterator instanceof LivingEntity) || (_entity = (LivingEntity)entityiterator).m_9236_().m_5776_()) continue;
                            _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.STUNNED.get(), 20, 1, false, false));
                        }
                        PrimepunchMod.queueServerWork(2, () -> {
                            Vec3 _center = new Vec3(entity.m_20185_(), entity.m_20186_(), entity.m_20189_());
                            List<Entity> _entfound = world.m_6443_(Entity.class, new AABB(_center, _center).m_82400_(10.0), e -> true).stream().sorted(Comparator.comparingDouble(_entcnd -> _entcnd.m_20238_(_center))).toList();
                            Iterator<Entity> iterator = _entfound.iterator();
                            while (iterator.hasNext()) {
                                LivingEntity _entity;
                                Entity entityiterator;
                                Entity _ent = entityiterator = iterator.next();
                                _ent.m_6021_(entity.m_20185_(), entity.m_20186_(), entity.m_20189_());
                                if (_ent instanceof ServerPlayer) {
                                    ServerPlayer _serverPlayer = (ServerPlayer)_ent;
                                    _serverPlayer.f_8906_.m_9774_(entity.m_20185_(), entity.m_20186_(), entity.m_20189_(), _ent.m_146908_(), _ent.m_146909_());
                                }
                                if (!(entityiterator instanceof LivingEntity) || (_entity = (LivingEntity)entityiterator).m_9236_().m_5776_()) continue;
                                _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.STUNNED.get(), 20, 1, false, false));
                            }
                            PrimepunchMod.queueServerWork(2, () -> {
                                Vec3 _center = new Vec3(entity.m_20185_(), entity.m_20186_(), entity.m_20189_());
                                List<Entity> _entfound = world.m_6443_(Entity.class, new AABB(_center, _center).m_82400_(10.0), e -> true).stream().sorted(Comparator.comparingDouble(_entcnd -> _entcnd.m_20238_(_center))).toList();
                                Iterator<Entity> iterator = _entfound.iterator();
                                while (iterator.hasNext()) {
                                    LivingEntity _entity;
                                    Entity entityiterator;
                                    Entity _ent = entityiterator = iterator.next();
                                    _ent.m_6021_(entity.m_20185_(), entity.m_20186_(), entity.m_20189_());
                                    if (_ent instanceof ServerPlayer) {
                                        ServerPlayer _serverPlayer = (ServerPlayer)_ent;
                                        _serverPlayer.f_8906_.m_9774_(entity.m_20185_(), entity.m_20186_(), entity.m_20189_(), _ent.m_146908_(), _ent.m_146909_());
                                    }
                                    if (!(entityiterator instanceof LivingEntity) || (_entity = (LivingEntity)entityiterator).m_9236_().m_5776_()) continue;
                                    _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.STUNNED.get(), 20, 1, false, false));
                                }
                                PrimepunchMod.queueServerWork(2, () -> {
                                    Vec3 _center = new Vec3(entity.m_20185_(), entity.m_20186_(), entity.m_20189_());
                                    List<Entity> _entfound = world.m_6443_(Entity.class, new AABB(_center, _center).m_82400_(10.0), e -> true).stream().sorted(Comparator.comparingDouble(_entcnd -> _entcnd.m_20238_(_center))).toList();
                                    Iterator<Entity> iterator = _entfound.iterator();
                                    while (iterator.hasNext()) {
                                        LivingEntity _entity;
                                        Entity entityiterator;
                                        Entity _ent = entityiterator = iterator.next();
                                        _ent.m_6021_(entity.m_20185_(), entity.m_20186_(), entity.m_20189_());
                                        if (_ent instanceof ServerPlayer) {
                                            ServerPlayer _serverPlayer = (ServerPlayer)_ent;
                                            _serverPlayer.f_8906_.m_9774_(entity.m_20185_(), entity.m_20186_(), entity.m_20189_(), _ent.m_146908_(), _ent.m_146909_());
                                        }
                                        if (!(entityiterator instanceof LivingEntity) || (_entity = (LivingEntity)entityiterator).m_9236_().m_5776_()) continue;
                                        _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.STUNNED.get(), 20, 1, false, false));
                                    }
                                    PrimepunchMod.queueServerWork(2, () -> {
                                        Vec3 _center = new Vec3(entity.m_20185_(), entity.m_20186_(), entity.m_20189_());
                                        List<Entity> _entfound = world.m_6443_(Entity.class, new AABB(_center, _center).m_82400_(10.0), e -> true).stream().sorted(Comparator.comparingDouble(_entcnd -> _entcnd.m_20238_(_center))).toList();
                                        Iterator<Entity> iterator = _entfound.iterator();
                                        while (iterator.hasNext()) {
                                            LivingEntity _entity;
                                            Entity entityiterator;
                                            Entity _ent = entityiterator = iterator.next();
                                            _ent.m_6021_(entity.m_20185_(), entity.m_20186_(), entity.m_20189_());
                                            if (_ent instanceof ServerPlayer) {
                                                ServerPlayer _serverPlayer = (ServerPlayer)_ent;
                                                _serverPlayer.f_8906_.m_9774_(entity.m_20185_(), entity.m_20186_(), entity.m_20189_(), _ent.m_146908_(), _ent.m_146909_());
                                            }
                                            if (!(entityiterator instanceof LivingEntity) || (_entity = (LivingEntity)entityiterator).m_9236_().m_5776_()) continue;
                                            _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.STUNNED.get(), 20, 1, false, false));
                                        }
                                        PrimepunchMod.queueServerWork(2, () -> {
                                            Vec3 _center = new Vec3(entity.m_20185_(), entity.m_20186_(), entity.m_20189_());
                                            List<Entity> _entfound = world.m_6443_(Entity.class, new AABB(_center, _center).m_82400_(10.0), e -> true).stream().sorted(Comparator.comparingDouble(_entcnd -> _entcnd.m_20238_(_center))).toList();
                                            Iterator<Entity> iterator = _entfound.iterator();
                                            while (iterator.hasNext()) {
                                                LivingEntity _entity;
                                                Entity entityiterator;
                                                Entity _ent = entityiterator = iterator.next();
                                                _ent.m_6021_(entity.m_20185_(), entity.m_20186_(), entity.m_20189_());
                                                if (_ent instanceof ServerPlayer) {
                                                    ServerPlayer _serverPlayer = (ServerPlayer)_ent;
                                                    _serverPlayer.f_8906_.m_9774_(entity.m_20185_(), entity.m_20186_(), entity.m_20189_(), _ent.m_146908_(), _ent.m_146909_());
                                                }
                                                if (!(entityiterator instanceof LivingEntity) || (_entity = (LivingEntity)entityiterator).m_9236_().m_5776_()) continue;
                                                _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.STUNNED.get(), 20, 1, false, false));
                                            }
                                            PrimepunchMod.queueServerWork(2, () -> {
                                                Vec3 _center = new Vec3(entity.m_20185_(), entity.m_20186_(), entity.m_20189_());
                                                List<Entity> _entfound = world.m_6443_(Entity.class, new AABB(_center, _center).m_82400_(10.0), e -> true).stream().sorted(Comparator.comparingDouble(_entcnd -> _entcnd.m_20238_(_center))).toList();
                                                Iterator<Entity> iterator = _entfound.iterator();
                                                while (iterator.hasNext()) {
                                                    LivingEntity _entity;
                                                    Entity entityiterator;
                                                    Entity _ent = entityiterator = iterator.next();
                                                    _ent.m_6021_(entity.m_20185_(), entity.m_20186_(), entity.m_20189_());
                                                    if (_ent instanceof ServerPlayer) {
                                                        ServerPlayer _serverPlayer = (ServerPlayer)_ent;
                                                        _serverPlayer.f_8906_.m_9774_(entity.m_20185_(), entity.m_20186_(), entity.m_20189_(), _ent.m_146908_(), _ent.m_146909_());
                                                    }
                                                    if (!(entityiterator instanceof LivingEntity) || (_entity = (LivingEntity)entityiterator).m_9236_().m_5776_()) continue;
                                                    _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.STUNNED.get(), 20, 1, false, false));
                                                }
                                                PrimepunchMod.queueServerWork(2, () -> {
                                                    Vec3 _center = new Vec3(entity.m_20185_(), entity.m_20186_(), entity.m_20189_());
                                                    List<Entity> _entfound = world.m_6443_(Entity.class, new AABB(_center, _center).m_82400_(10.0), e -> true).stream().sorted(Comparator.comparingDouble(_entcnd -> _entcnd.m_20238_(_center))).toList();
                                                    Iterator<Entity> iterator = _entfound.iterator();
                                                    while (iterator.hasNext()) {
                                                        LivingEntity _entity;
                                                        Entity entityiterator;
                                                        Entity _ent = entityiterator = iterator.next();
                                                        _ent.m_6021_(entity.m_20185_(), entity.m_20186_(), entity.m_20189_());
                                                        if (_ent instanceof ServerPlayer) {
                                                            ServerPlayer _serverPlayer = (ServerPlayer)_ent;
                                                            _serverPlayer.f_8906_.m_9774_(entity.m_20185_(), entity.m_20186_(), entity.m_20189_(), _ent.m_146908_(), _ent.m_146909_());
                                                        }
                                                        if (!(entityiterator instanceof LivingEntity) || (_entity = (LivingEntity)entityiterator).m_9236_().m_5776_()) continue;
                                                        _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.STUNNED.get(), 20, 1, false, false));
                                                    }
                                                    PrimepunchMod.queueServerWork(2, () -> {
                                                        Vec3 _center = new Vec3(entity.m_20185_(), entity.m_20186_(), entity.m_20189_());
                                                        List<Entity> _entfound = world.m_6443_(Entity.class, new AABB(_center, _center).m_82400_(10.0), e -> true).stream().sorted(Comparator.comparingDouble(_entcnd -> _entcnd.m_20238_(_center))).toList();
                                                        Iterator<Entity> iterator = _entfound.iterator();
                                                        while (iterator.hasNext()) {
                                                            LivingEntity _entity;
                                                            Entity entityiterator;
                                                            Entity _ent = entityiterator = iterator.next();
                                                            _ent.m_6021_(entity.m_20185_(), entity.m_20186_(), entity.m_20189_());
                                                            if (_ent instanceof ServerPlayer) {
                                                                ServerPlayer _serverPlayer = (ServerPlayer)_ent;
                                                                _serverPlayer.f_8906_.m_9774_(entity.m_20185_(), entity.m_20186_(), entity.m_20189_(), _ent.m_146908_(), _ent.m_146909_());
                                                            }
                                                            if (!(entityiterator instanceof LivingEntity) || (_entity = (LivingEntity)entityiterator).m_9236_().m_5776_()) continue;
                                                            _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.STUNNED.get(), 20, 1, false, false));
                                                        }
                                                        PrimepunchMod.queueServerWork(2, () -> {
                                                            Vec3 _center = new Vec3(entity.m_20185_(), entity.m_20186_(), entity.m_20189_());
                                                            List<Entity> _entfound = world.m_6443_(Entity.class, new AABB(_center, _center).m_82400_(10.0), e -> true).stream().sorted(Comparator.comparingDouble(_entcnd -> _entcnd.m_20238_(_center))).toList();
                                                            Iterator<Entity> iterator = _entfound.iterator();
                                                            while (iterator.hasNext()) {
                                                                LivingEntity _entity;
                                                                Entity entityiterator;
                                                                Entity _ent = entityiterator = iterator.next();
                                                                _ent.m_6021_(entity.m_20185_(), entity.m_20186_(), entity.m_20189_());
                                                                if (_ent instanceof ServerPlayer) {
                                                                    ServerPlayer _serverPlayer = (ServerPlayer)_ent;
                                                                    _serverPlayer.f_8906_.m_9774_(entity.m_20185_(), entity.m_20186_(), entity.m_20189_(), _ent.m_146908_(), _ent.m_146909_());
                                                                }
                                                                if (!(entityiterator instanceof LivingEntity) || (_entity = (LivingEntity)entityiterator).m_9236_().m_5776_()) continue;
                                                                _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.STUNNED.get(), 20, 1, false, false));
                                                            }
                                                            PrimepunchMod.queueServerWork(2, () -> {
                                                                Vec3 _center = new Vec3(entity.m_20185_(), entity.m_20186_(), entity.m_20189_());
                                                                List<Entity> _entfound = world.m_6443_(Entity.class, new AABB(_center, _center).m_82400_(10.0), e -> true).stream().sorted(Comparator.comparingDouble(_entcnd -> _entcnd.m_20238_(_center))).toList();
                                                                Iterator<Entity> iterator = _entfound.iterator();
                                                                while (iterator.hasNext()) {
                                                                    LivingEntity _entity;
                                                                    Entity entityiterator;
                                                                    Entity _ent = entityiterator = iterator.next();
                                                                    _ent.m_6021_(entity.m_20185_(), entity.m_20186_(), entity.m_20189_());
                                                                    if (_ent instanceof ServerPlayer) {
                                                                        ServerPlayer _serverPlayer = (ServerPlayer)_ent;
                                                                        _serverPlayer.f_8906_.m_9774_(entity.m_20185_(), entity.m_20186_(), entity.m_20189_(), _ent.m_146908_(), _ent.m_146909_());
                                                                    }
                                                                    if (!(entityiterator instanceof LivingEntity) || (_entity = (LivingEntity)entityiterator).m_9236_().m_5776_()) continue;
                                                                    _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.STUNNED.get(), 20, 1, false, false));
                                                                }
                                                                PrimepunchMod.queueServerWork(2, () -> {
                                                                    Vec3 _center = new Vec3(entity.m_20185_(), entity.m_20186_(), entity.m_20189_());
                                                                    List<Entity> _entfound = world.m_6443_(Entity.class, new AABB(_center, _center).m_82400_(10.0), e -> true).stream().sorted(Comparator.comparingDouble(_entcnd -> _entcnd.m_20238_(_center))).toList();
                                                                    Iterator<Entity> iterator = _entfound.iterator();
                                                                    while (iterator.hasNext()) {
                                                                        LivingEntity _entity;
                                                                        Entity entityiterator;
                                                                        Entity _ent = entityiterator = iterator.next();
                                                                        _ent.m_6021_(entity.m_20185_(), entity.m_20186_(), entity.m_20189_());
                                                                        if (_ent instanceof ServerPlayer) {
                                                                            ServerPlayer _serverPlayer = (ServerPlayer)_ent;
                                                                            _serverPlayer.f_8906_.m_9774_(entity.m_20185_(), entity.m_20186_(), entity.m_20189_(), _ent.m_146908_(), _ent.m_146909_());
                                                                        }
                                                                        if (entityiterator instanceof LivingEntity && !(_entity = (LivingEntity)entityiterator).m_9236_().m_5776_()) {
                                                                            _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.STUNNED.get(), 20, 1, false, false));
                                                                        }
                                                                        if (entityiterator == entity) continue;
                                                                        entityiterator.m_6469_(new DamageSource((Holder)world.m_9598_().m_175515_(Registries.f_268580_).m_246971_(DamageTypes.f_268585_), entity), 7.0f);
                                                                        if (entityiterator instanceof LivingEntity && !(_entity = (LivingEntity)entityiterator).m_9236_().m_5776_()) {
                                                                            _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.KNOCKBACKEFFECT_2.get(), 1, 1, false, false));
                                                                        }
                                                                        if (entityiterator instanceof LivingEntity && !(_entity = (LivingEntity)entityiterator).m_9236_().m_5776_()) {
                                                                            _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.KNOCKBACK.get(), 20, 1, false, false));
                                                                        }
                                                                        entityiterator.getPersistentData().m_128379_("nofalldamage", true);
                                                                        entityiterator.f_19789_ = 0.0f;
                                                                    }
                                                                    PrimepunchMod.queueServerWork(2, () -> {
                                                                        ServerLevel _level;
                                                                        Vec3 _center = new Vec3(entity.m_20185_(), entity.m_20186_(), entity.m_20189_());
                                                                        List<Entity> _entfound = world.m_6443_(Entity.class, new AABB(_center, _center).m_82400_(10.0), e -> true).stream().sorted(Comparator.comparingDouble(_entcnd -> _entcnd.m_20238_(_center))).toList();
                                                                        Iterator<Entity> iterator = _entfound.iterator();
                                                                        while (iterator.hasNext()) {
                                                                            LivingEntity _entity;
                                                                            Entity entityiterator;
                                                                            Entity _ent = entityiterator = iterator.next();
                                                                            _ent.m_6021_(entity.m_20185_(), entity.m_20186_(), entity.m_20189_());
                                                                            if (_ent instanceof ServerPlayer) {
                                                                                ServerPlayer _serverPlayer = (ServerPlayer)_ent;
                                                                                _serverPlayer.f_8906_.m_9774_(entity.m_20185_(), entity.m_20186_(), entity.m_20189_(), _ent.m_146908_(), _ent.m_146909_());
                                                                            }
                                                                            if (entityiterator instanceof LivingEntity && !(_entity = (LivingEntity)entityiterator).m_9236_().m_5776_()) {
                                                                                _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.STUNNED.get(), 20, 1, false, false));
                                                                            }
                                                                            if (entityiterator == entity) continue;
                                                                            entityiterator.m_6469_(new DamageSource((Holder)world.m_9598_().m_175515_(Registries.f_268580_).m_246971_(DamageTypes.f_268585_), entity), 7.0f);
                                                                            if (entityiterator instanceof LivingEntity && !(_entity = (LivingEntity)entityiterator).m_9236_().m_5776_()) {
                                                                                _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.KNOCKBACKEFFECT_2.get(), 1, 1, false, false));
                                                                            }
                                                                            if (entityiterator instanceof LivingEntity && !(_entity = (LivingEntity)entityiterator).m_9236_().m_5776_()) {
                                                                                _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.KNOCKBACK.get(), 20, 1, false, false));
                                                                            }
                                                                            entityiterator.getPersistentData().m_128379_("nofalldamage", true);
                                                                            entityiterator.f_19789_ = 0.0f;
                                                                        }
                                                                        if (world instanceof ServerLevel) {
                                                                            _level = (ServerLevel)world;
                                                                            Entity entityToSpawn = ((EntityType)PrimepunchModEntities.ESPERMOV_4.get()).m_262496_(_level, BlockPos.m_274561_((double)entity.m_20185_(), (double)entity.m_20186_(), (double)entity.m_20189_()), MobSpawnType.MOB_SUMMONED);
                                                                            if (entityToSpawn != null) {
                                                                                entityToSpawn.m_146922_(world.m_213780_().m_188501_() * 360.0f);
                                                                            }
                                                                        }
                                                                        if (world instanceof Level) {
                                                                            _level = (Level)world;
                                                                            if (!_level.m_5776_()) {
                                                                                _level.m_5594_(null, BlockPos.m_274561_((double)entity.m_20185_(), (double)entity.m_20186_(), (double)entity.m_20189_()), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("primepunch:esperboom")), SoundSource.HOSTILE, 1.0f, 1.0f);
                                                                            } else {
                                                                                _level.m_7785_(entity.m_20185_(), entity.m_20186_(), entity.m_20189_(), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("primepunch:esperboom")), SoundSource.HOSTILE, 1.0f, 1.0f, false);
                                                                            }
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
                                });
                            });
                        });
                    });
                });
            });
        }
    }
}

