/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.commands.arguments.EntityAnchorArgument$Anchor
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Holder
 *  net.minecraft.core.particles.ParticleOptions
 *  net.minecraft.core.particles.ParticleTypes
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
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.EntityType
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.Mob
 *  net.minecraft.world.entity.MobSpawnType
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
import net.mcreator.primepunch.entity.DropkickvfxEntity;
import net.mcreator.primepunch.entity.MartialArtistHeroEntity;
import net.mcreator.primepunch.init.PrimepunchModEntities;
import net.mcreator.primepunch.init.PrimepunchModMobEffects;
import net.mcreator.primepunch.procedures.SequenceSmashProcedure;
import net.minecraft.commands.arguments.EntityAnchorArgument;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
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
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.registries.ForgeRegistries;

public class MartialArtistHeroOnEntityTickUpdateProcedure {
    public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
        LivingEntity _livEnt107;
        LivingEntity _livEnt106;
        LivingEntity _livEnt105;
        LivingEntity _livEnt85;
        LivingEntity _livEnt84;
        LivingEntity _livEnt83;
        LivingEntity _livEnt58;
        LivingEntity _livEnt57;
        LivingEntity _livEnt56;
        LivingEntity _entity;
        LivingEntity _livEnt40;
        LivingEntity _livEnt39;
        LivingEntity _livEnt38;
        Entity entityToSpawn;
        LivingEntity _entity2;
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
            _entity4.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.MARTIALARTIST.get(), 10, 1, false, false));
        }
        if (entity instanceof LivingEntity && !(_entity4 = (LivingEntity)entity).m_9236_().m_5776_()) {
            _entity4.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.HERO.get(), 10, 1, false, false));
        }
        Vec3 _center2 = new Vec3(x, y, z);
        List<Entity> _entfound2 = world.m_6443_(Entity.class, new AABB(_center2, _center2).m_82400_(5.0), e -> true).stream().sorted(Comparator.comparingDouble(_entcnd -> _entcnd.m_20238_(_center2))).toList();
        for (Entity entityiterator : _entfound2) {
            Object _entity5;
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
                _entity3.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.COOLDOWN_1.get(), 80, 1, false, false));
            }
            if (entity instanceof LivingEntity && !(_entity3 = (LivingEntity)entity).m_9236_().m_5776_()) {
                _entity3.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.STUNNED.get(), 40, 1, false, false));
            }
            if (entity instanceof LivingEntity && !(_entity3 = (LivingEntity)entity).m_9236_().m_5776_()) {
                _entity3.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.CLASH.get(), 4, 1, false, false));
            }
            if (entity instanceof LivingEntity && !(_entity3 = (LivingEntity)entity).m_9236_().m_5776_()) {
                _entity3.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.USINGMOVE.get(), 2, 1, false, false));
            }
            if (entity instanceof MartialArtistHeroEntity) {
                ((MartialArtistHeroEntity)entity).setAnimation("heavypunch");
            }
            if (world instanceof Level) {
                _level = (Level)world;
                if (!_level.m_5776_()) {
                    _level.m_5594_(null, BlockPos.m_274561_((double)x, (double)y, (double)z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("primepunch:hardpunch")), SoundSource.HOSTILE, 1.0f, 1.0f);
                } else {
                    _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("primepunch:hardpunch")), SoundSource.HOSTILE, 1.0f, 1.0f, false);
                }
            }
            _center = new Vec3((double)entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0f), entity.m_20299_(1.0f).m_82549_(entity.m_20252_(1.0f).m_82490_(3.0)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123341_(), (double)entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0f), entity.m_20299_(1.0f).m_82549_(entity.m_20252_(1.0f).m_82490_(3.0)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123342_(), (double)entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0f), entity.m_20299_(1.0f).m_82549_(entity.m_20252_(1.0f).m_82490_(3.0)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123343_());
            _entfound = world.m_6443_(Entity.class, new AABB(_center, _center).m_82400_(3.5), e -> true).stream().sorted(Comparator.comparingDouble(_entcnd -> _entcnd.m_20238_(_center))).toList();
            for (Entity entityiterator : _entfound) {
                if (entityiterator == entity) continue;
                entityiterator.m_7618_(EntityAnchorArgument.Anchor.EYES, new Vec3(entity.m_20185_(), entity.m_20186_(), entity.m_20189_()));
                Entity _ent = entityiterator;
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
                entityiterator.m_6469_(new DamageSource((Holder)world.m_9598_().m_175515_(Registries.f_268580_).m_246971_(DamageTypes.f_268585_), entity), 8.0f);
                PrimepunchMod.queueServerWork(1, () -> {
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
                });
            }
            if (world instanceof ServerLevel) {
                _level = (ServerLevel)world;
                entityToSpawn = ((EntityType)PrimepunchModEntities.HEAVYPUNCHVFX.get()).m_262496_((ServerLevel)_level, BlockPos.m_274561_((double)x, (double)y, (double)z), MobSpawnType.MOB_SUMMONED);
                if (entityToSpawn != null) {
                    entityToSpawn.m_146922_(entity.m_146908_());
                    entityToSpawn.m_5618_(entity.m_146908_());
                    entityToSpawn.m_5616_(entity.m_146908_());
                }
            }
            if (entity instanceof LivingEntity && !(_entity3 = (LivingEntity)entity).m_9236_().m_5776_()) {
                _entity3.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.COOLDOWN_1.get(), 80, 1, false, false));
            }
        }
        if (!(!(Math.random() < 0.5) || !(entity instanceof LivingEntity) || !(_livEnt38 = (LivingEntity)entity).m_21023_((MobEffect)PrimepunchModMobEffects.CAN_ATTACK.get()) || entity instanceof LivingEntity && (_livEnt39 = (LivingEntity)entity).m_21023_((MobEffect)PrimepunchModMobEffects.STUNNED.get()) || entity instanceof LivingEntity && (_livEnt40 = (LivingEntity)entity).m_21023_((MobEffect)PrimepunchModMobEffects.COOLDOWN_2.get()))) {
            if (entity instanceof LivingEntity && !(_entity3 = (LivingEntity)entity).m_9236_().m_5776_()) {
                _entity3.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.USINGMOVE.get(), 2, 1, false, false));
            }
            if (entity instanceof LivingEntity && !(_entity3 = (LivingEntity)entity).m_9236_().m_5776_()) {
                _entity3.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.COOLDOWN_2.get(), 300, 1, false, false));
            }
            if (entity instanceof LivingEntity && !(_entity3 = (LivingEntity)entity).m_9236_().m_5776_()) {
                _entity3.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.STUNNED.get(), 20, 1, false, false));
            }
            if (entity instanceof LivingEntity && !(_entity3 = (LivingEntity)entity).m_9236_().m_5776_()) {
                _entity3.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.CLASH.get(), 4, 1, false, false));
            }
            if (entity instanceof MartialArtistHeroEntity) {
                ((MartialArtistHeroEntity)entity).setAnimation("uppercut");
            }
            _center = new Vec3(x, y, z);
            _entfound = world.m_6443_(Entity.class, new AABB(_center, _center).m_82400_(5.5), e -> true).stream().sorted(Comparator.comparingDouble(_entcnd -> _entcnd.m_20238_(_center))).toList();
            for (Entity entityiterator : _entfound) {
                if (entityiterator == entity) continue;
                if (entityiterator instanceof LivingEntity && !(_entity = (LivingEntity)entityiterator).m_9236_().m_5776_()) {
                    _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.UPEFFECT_2.get(), 1, 1, false, false));
                }
                entityiterator.m_6469_(new DamageSource((Holder)world.m_9598_().m_175515_(Registries.f_268580_).m_246971_(DamageTypes.f_268585_), entity), 9.0f);
                entityiterator.getPersistentData().m_128379_("nofalldamage", true);
            }
            if (world instanceof Level) {
                _level = (Level)world;
                if (!_level.m_5776_()) {
                    _level.m_5594_(null, BlockPos.m_274561_((double)x, (double)y, (double)z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("primepunch:uppercut")), SoundSource.HOSTILE, 1.0f, 1.0f);
                } else {
                    _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("primepunch:uppercut")), SoundSource.HOSTILE, 1.0f, 1.0f, false);
                }
            }
            if (world instanceof ServerLevel) {
                _level = (ServerLevel)world;
                entityToSpawn = ((EntityType)PrimepunchModEntities.UPPERCUTVFX.get()).m_262496_((ServerLevel)_level, BlockPos.m_274561_((double)x, (double)y, (double)z), MobSpawnType.MOB_SUMMONED);
                if (entityToSpawn != null) {
                    entityToSpawn.m_146922_(world.m_213780_().m_188501_() * 360.0f);
                }
            }
            entity.m_20256_(new Vec3(0.0, 2.0, 0.0));
            entity.getPersistentData().m_128379_("nofalldamage", true);
        }
        if (!(!(Math.random() < 0.5) || !(entity instanceof LivingEntity) || !(_livEnt56 = (LivingEntity)entity).m_21023_((MobEffect)PrimepunchModMobEffects.CAN_ATTACK.get()) || entity instanceof LivingEntity && (_livEnt57 = (LivingEntity)entity).m_21023_((MobEffect)PrimepunchModMobEffects.STUNNED.get()) || entity instanceof LivingEntity && (_livEnt58 = (LivingEntity)entity).m_21023_((MobEffect)PrimepunchModMobEffects.COOLDOWN_3.get()))) {
            if (entity instanceof LivingEntity && !(_entity3 = (LivingEntity)entity).m_9236_().m_5776_()) {
                _entity3.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.USINGMOVE.get(), 2, 1, false, false));
            }
            if (entity instanceof LivingEntity && !(_entity3 = (LivingEntity)entity).m_9236_().m_5776_()) {
                _entity3.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.COOLDOWN_3.get(), 100, 1, false, false));
            }
            if (entity instanceof LivingEntity && !(_entity3 = (LivingEntity)entity).m_9236_().m_5776_()) {
                _entity3.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.STUNNED.get(), 20, 1, false, false));
            }
            if (entity instanceof MartialArtistHeroEntity) {
                ((MartialArtistHeroEntity)entity).setAnimation("slam");
            }
            if (entity instanceof LivingEntity && !(_entity3 = (LivingEntity)entity).m_9236_().m_5776_()) {
                _entity3.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.STAYSTILL.get(), 20, 1, false, false));
            }
            if (world instanceof ServerLevel) {
                _level = (ServerLevel)world;
                entityToSpawn = ((EntityType)PrimepunchModEntities.SLAM_VFX.get()).m_262496_((ServerLevel)_level, BlockPos.m_274561_((double)x, (double)y, (double)z), MobSpawnType.MOB_SUMMONED);
                if (entityToSpawn != null) {
                    entityToSpawn.m_146922_(world.m_213780_().m_188501_() * 360.0f);
                }
            }
            if (entity instanceof LivingEntity && !(_entity3 = (LivingEntity)entity).m_9236_().m_5776_()) {
                _entity3.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.CLASH.get(), 4, 1, false, false));
            }
            if (world instanceof Level) {
                _level = (Level)world;
                if (!_level.m_5776_()) {
                    _level.m_5594_(null, BlockPos.m_274561_((double)x, (double)y, (double)z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("primepunch:hardpunch")), SoundSource.HOSTILE, 1.0f, 1.0f);
                } else {
                    _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("primepunch:hardpunch")), SoundSource.HOSTILE, 1.0f, 1.0f, false);
                }
            }
            _center = new Vec3(x, y, z);
            _entfound = world.m_6443_(Entity.class, new AABB(_center, _center).m_82400_(4.5), e -> true).stream().sorted(Comparator.comparingDouble(_entcnd -> _entcnd.m_20238_(_center))).toList();
            for (Entity entityiterator : _entfound) {
                if (entityiterator == entity) continue;
                entityiterator.getPersistentData().m_128379_("nofalldamage", true);
                entityiterator.m_6469_(new DamageSource((Holder)world.m_9598_().m_175515_(Registries.f_268580_).m_246971_(DamageTypes.f_268585_), entity), 9.0f);
                if (entityiterator instanceof LivingEntity && !(_entity = (LivingEntity)entityiterator).m_9236_().m_5776_()) {
                    _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.DOWNEFFECT_2.get(), 1, 1, false, false));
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
                Entity _ent = entity;
                _ent.m_6021_(x, y, z);
                if (_ent instanceof ServerPlayer) {
                    ServerPlayer _serverPlayer = (ServerPlayer)_ent;
                    _serverPlayer.f_8906_.m_9774_(x, y, z, _ent.m_146908_(), _ent.m_146909_());
                }
                entity.m_20256_(new Vec3(0.0, -1.0, 0.0));
            }
        }
        if (!(!(Math.random() < 0.5) || !(entity instanceof LivingEntity) || !(_livEnt83 = (LivingEntity)entity).m_21023_((MobEffect)PrimepunchModMobEffects.CAN_ATTACK.get()) || entity instanceof LivingEntity && (_livEnt84 = (LivingEntity)entity).m_21023_((MobEffect)PrimepunchModMobEffects.STUNNED.get()) || entity instanceof LivingEntity && (_livEnt85 = (LivingEntity)entity).m_21023_((MobEffect)PrimepunchModMobEffects.COOLDOWN_4.get()))) {
            if (entity instanceof LivingEntity && !(_entity3 = (LivingEntity)entity).m_9236_().m_5776_()) {
                _entity3.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.USINGMOVE.get(), 2, 1, false, false));
            }
            if (entity instanceof LivingEntity && !(_entity3 = (LivingEntity)entity).m_9236_().m_5776_()) {
                _entity3.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.COOLDOWN_4.get(), 100, 1, false, false));
            }
            if (entity instanceof LivingEntity && !(_entity3 = (LivingEntity)entity).m_9236_().m_5776_()) {
                _entity3.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.STUNNED.get(), 20, 1, false, false));
            }
            if (entity instanceof MartialArtistHeroEntity) {
                ((MartialArtistHeroEntity)entity).setAnimation("barrage");
            }
            if (entity instanceof LivingEntity && !(_entity3 = (LivingEntity)entity).m_9236_().m_5776_()) {
                _entity3.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.CLASH.get(), 20, 1, false, false));
            }
            if (entity instanceof LivingEntity && !(_entity3 = (LivingEntity)entity).m_9236_().m_5776_()) {
                _entity3.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.STAYSTILL.get(), 20, 1, false, false));
            }
            if (world instanceof ServerLevel) {
                _level = (ServerLevel)world;
                entityToSpawn = ((EntityType)PrimepunchModEntities.BARRAGEVFX.get()).m_262496_((ServerLevel)_level, BlockPos.m_274561_((double)x, (double)y, (double)z), MobSpawnType.MOB_SUMMONED);
                if (entityToSpawn != null) {
                    entityToSpawn.m_146922_(world.m_213780_().m_188501_() * 360.0f);
                }
            }
            if (world instanceof Level) {
                _level = (Level)world;
                if (!_level.m_5776_()) {
                    _level.m_5594_(null, BlockPos.m_274561_((double)x, (double)y, (double)z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("primepunch:rapidpunch")), SoundSource.HOSTILE, 1.0f, 1.0f);
                } else {
                    _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("primepunch:rapidpunch")), SoundSource.HOSTILE, 1.0f, 1.0f, false);
                }
            }
            _center = new Vec3((double)entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0f), entity.m_20299_(1.0f).m_82549_(entity.m_20252_(1.0f).m_82490_(5.0)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123341_(), (double)entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0f), entity.m_20299_(1.0f).m_82549_(entity.m_20252_(1.0f).m_82490_(5.0)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123342_(), (double)entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0f), entity.m_20299_(1.0f).m_82549_(entity.m_20252_(1.0f).m_82490_(5.0)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123343_());
            _entfound = world.m_6443_(Entity.class, new AABB(_center, _center).m_82400_(4.0), e -> true).stream().sorted(Comparator.comparingDouble(_entcnd -> _entcnd.m_20238_(_center))).toList();
            for (Entity entityiterator : _entfound) {
                if (entityiterator == entity) continue;
                if (entityiterator instanceof LivingEntity && !(_entity = (LivingEntity)entityiterator).m_9236_().m_5776_()) {
                    _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.STAYSTILL.get(), 20, 1, false, false));
                }
                if (entityiterator instanceof LivingEntity && !(_entity = (LivingEntity)entityiterator).m_9236_().m_5776_()) {
                    _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.STUNNED.get(), 30, 1, false, false));
                }
                entityiterator.getPersistentData().m_128379_("nofalldamage", true);
                entityiterator.m_6469_(new DamageSource((Holder)world.m_9598_().m_175515_(Registries.f_268580_).m_246971_(DamageTypes.f_268585_), entity), 10.0f);
            }
            entity.getPersistentData().m_128379_("nofalldamage", true);
        }
        if (!(!(Math.random() < 0.5) || !(entity instanceof LivingEntity) || !(_livEnt105 = (LivingEntity)entity).m_21023_((MobEffect)PrimepunchModMobEffects.CAN_ATTACK.get()) || entity instanceof LivingEntity && (_livEnt106 = (LivingEntity)entity).m_21023_((MobEffect)PrimepunchModMobEffects.STUNNED.get()) || entity instanceof LivingEntity && (_livEnt107 = (LivingEntity)entity).m_21023_((MobEffect)PrimepunchModMobEffects.COOLDOWN_5.get()))) {
            if (entity instanceof LivingEntity && !(_entity3 = (LivingEntity)entity).m_9236_().m_5776_()) {
                _entity3.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.USINGMOVE.get(), 2, 1, false, false));
            }
            if (entity instanceof LivingEntity && !(_entity3 = (LivingEntity)entity).m_9236_().m_5776_()) {
                _entity3.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.COOLDOWN_5.get(), 100, 1, false, false));
            }
            if (entity instanceof LivingEntity && !(_entity3 = (LivingEntity)entity).m_9236_().m_5776_()) {
                _entity3.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.STUNNED.get(), 100, 1, false, false));
            }
            if (entity instanceof MartialArtistHeroEntity) {
                ((MartialArtistHeroEntity)entity).setAnimation("dropkick");
            }
            if (entity instanceof LivingEntity && !(_entity3 = (LivingEntity)entity).m_9236_().m_5776_()) {
                _entity3.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.STAYSTILL.get(), 20, 1, false, false));
            }
            if (entity instanceof LivingEntity && !(_entity3 = (LivingEntity)entity).m_9236_().m_5776_()) {
                _entity3.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.IFRAME.get(), 22, 1, false, false));
            }
            if (world instanceof ServerLevel) {
                _level = (ServerLevel)world;
                entityToSpawn = ((EntityType)PrimepunchModEntities.DROPKICKVFX.get()).m_262496_((ServerLevel)_level, BlockPos.m_274561_((double)x, (double)y, (double)z), MobSpawnType.MOB_SUMMONED);
                if (entityToSpawn != null) {
                    entityToSpawn.m_146922_(world.m_213780_().m_188501_() * 360.0f);
                }
            }
            if (world instanceof Level) {
                _level = (Level)world;
                if (!_level.m_5776_()) {
                    _level.m_5594_(null, BlockPos.m_274561_((double)x, (double)y, (double)z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("primepunch:dropkick")), SoundSource.HOSTILE, 1.0f, 1.0f);
                } else {
                    _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("primepunch:dropkick")), SoundSource.HOSTILE, 1.0f, 1.0f, false);
                }
            }
            for (int index0 = 0; index0 < 20 && !world.m_8055_(new BlockPos(entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0f), entity.m_20299_(1.0f).m_82549_(entity.m_20252_(1.0f).m_82490_(Scaling)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123341_(), entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0f), entity.m_20299_(1.0f).m_82549_(entity.m_20252_(1.0f).m_82490_(Scaling)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123342_(), entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0f), entity.m_20299_(1.0f).m_82549_(entity.m_20252_(1.0f).m_82490_(Scaling)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123343_())).m_60815_(); ++index0) {
                Scaling += 1.1;
                if (world instanceof ServerLevel) {
                    ServerLevel _level2 = (ServerLevel)world;
                    _level2.m_8767_((ParticleOptions)ParticleTypes.f_123796_, (double)entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0f), entity.m_20299_(1.0f).m_82549_(entity.m_20252_(1.0f).m_82490_(Scaling)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123341_(), (double)entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0f), entity.m_20299_(1.0f).m_82549_(entity.m_20252_(1.0f).m_82490_(Scaling)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123342_(), (double)entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0f), entity.m_20299_(1.0f).m_82549_(entity.m_20252_(1.0f).m_82490_(Scaling)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123343_(), 300, 0.08, 0.08, 0.08, 0.0);
                }
                Vec3 _center3 = new Vec3((double)entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0f), entity.m_20299_(1.0f).m_82549_(entity.m_20252_(1.0f).m_82490_(Scaling)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123341_(), (double)entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0f), entity.m_20299_(1.0f).m_82549_(entity.m_20252_(1.0f).m_82490_(Scaling)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123342_(), (double)entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0f), entity.m_20299_(1.0f).m_82549_(entity.m_20252_(1.0f).m_82490_(Scaling)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123343_());
                List<Entity> _entfound3 = world.m_6443_(Entity.class, new AABB(_center3, _center3).m_82400_(3.5), e -> true).stream().sorted(Comparator.comparingDouble(_entcnd -> _entcnd.m_20238_(_center3))).toList();
                for (Entity entityiterator : _entfound3) {
                    if (entityiterator == entity || entityiterator instanceof DropkickvfxEntity || !entity.m_6084_()) continue;
                    if (entityiterator instanceof LivingEntity && !(_entity2 = (LivingEntity)entityiterator).m_9236_().m_5776_()) {
                        _entity2.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.STAYSTILL.get(), 20, 1, false, false));
                    }
                    Entity _ent = entity;
                    _ent.m_6021_(entityiterator.m_20185_(), entityiterator.m_20186_(), entityiterator.m_20189_());
                    if (_ent instanceof ServerPlayer) {
                        ServerPlayer _serverPlayer = (ServerPlayer)_ent;
                        _serverPlayer.f_8906_.m_9774_(entityiterator.m_20185_(), entityiterator.m_20186_(), entityiterator.m_20189_(), _ent.m_146908_(), _ent.m_146909_());
                    }
                    if (entityiterator instanceof LivingEntity && !(_entity2 = (LivingEntity)entityiterator).m_9236_().m_5776_()) {
                        _entity2.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.STUNNED.get(), 30, 1, false, false));
                    }
                    if (entityiterator instanceof LivingEntity && !(_entity2 = (LivingEntity)entityiterator).m_9236_().m_5776_()) {
                        _entity2.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.IFRAME.get(), 10, 1, false, false));
                    }
                    PrimepunchMod.queueServerWork(20, () -> {
                        LivingEntity _entity;
                        entityiterator.m_7618_(EntityAnchorArgument.Anchor.EYES, new Vec3(entity.m_20185_(), entity.m_20186_(), entity.m_20189_()));
                        Entity _ent = entityiterator;
                        _ent.m_146922_(entity.m_146908_() + 180.0f);
                        _ent.m_146926_(entity.m_146909_());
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
                            _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.EXTREMEKNOCKBACK.get(), 20, 1, false, false));
                        }
                        if (entityiterator instanceof LivingEntity && !(_entity = (LivingEntity)entityiterator).m_9236_().m_5776_()) {
                            _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.KNOCKBACKEFFECT_4.get(), 1, 1, false, false));
                        }
                        if (entityiterator instanceof LivingEntity && !(_entity = (LivingEntity)entityiterator).m_9236_().m_5776_()) {
                            _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.KNOCKBACK.get(), 1, 1, false, false));
                        }
                        entityiterator.m_6469_(new DamageSource((Holder)world.m_9598_().m_175515_(Registries.f_268580_).m_246971_(DamageTypes.f_268585_), entity), 18.0f);
                        PrimepunchMod.queueServerWork(1, () -> {
                            LivingEntity _entity;
                            Entity _ent = entityiterator;
                            _ent.m_146922_(entity.m_146908_() - 180.0f);
                            _ent.m_146926_(entity.m_146909_());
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
                                _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.IFRAME.get(), 25, 1, false, false));
                            }
                        });
                    });
                }
            }
        }
    }
}

