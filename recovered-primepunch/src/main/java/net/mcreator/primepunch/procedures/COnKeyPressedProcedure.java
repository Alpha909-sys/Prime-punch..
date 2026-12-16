/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dev.kosmx.playerAnim.api.layered.IAnimation
 *  dev.kosmx.playerAnim.api.layered.KeyframeAnimationPlayer
 *  dev.kosmx.playerAnim.api.layered.ModifierLayer
 *  dev.kosmx.playerAnim.minecraftApi.PlayerAnimationAccess
 *  dev.kosmx.playerAnim.minecraftApi.PlayerAnimationRegistry
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.player.AbstractClientPlayer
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
 *  net.minecraft.world.entity.MobSpawnType
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.level.ClipContext
 *  net.minecraft.world.level.ClipContext$Block
 *  net.minecraft.world.level.ClipContext$Fluid
 *  net.minecraft.world.level.GameType
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.level.LevelAccessor
 *  net.minecraft.world.phys.AABB
 *  net.minecraft.world.phys.Vec3
 *  net.minecraftforge.registries.ForgeRegistries
 */
package net.mcreator.primepunch.procedures;

import dev.kosmx.playerAnim.api.layered.IAnimation;
import dev.kosmx.playerAnim.api.layered.KeyframeAnimationPlayer;
import dev.kosmx.playerAnim.api.layered.ModifierLayer;
import dev.kosmx.playerAnim.minecraftApi.PlayerAnimationAccess;
import dev.kosmx.playerAnim.minecraftApi.PlayerAnimationRegistry;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import net.mcreator.primepunch.PrimepunchMod;
import net.mcreator.primepunch.init.PrimepunchModEntities;
import net.mcreator.primepunch.init.PrimepunchModGameRules;
import net.mcreator.primepunch.init.PrimepunchModMobEffects;
import net.mcreator.primepunch.init.PrimepunchModParticleTypes;
import net.mcreator.primepunch.network.PrimepunchModVariables;
import net.mcreator.primepunch.procedures.CyborglaserProcedure;
import net.mcreator.primepunch.procedures.FourfoldflashProcedure;
import net.mcreator.primepunch.procedures.MachinegunblowProcedure;
import net.mcreator.primepunch.procedures.OmnicameraProcedure;
import net.mcreator.primepunch.procedures.OmniprocedureProcedure;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.AbstractClientPlayer;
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
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.registries.ForgeRegistries;

public class COnKeyPressedProcedure {
    public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
        LivingEntity _livEnt0;
        if (entity == null) {
            return;
        }
        double Scaling = 0.0;
        PrimepunchModVariables.PlayerVariables playerVariables = new PrimepunchModVariables.PlayerVariables();
        if (!(!(((PrimepunchModVariables.PlayerVariables)entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)playerVariables)).level > 19.0) || entity instanceof LivingEntity && (_livEnt0 = (LivingEntity)entity).m_21023_((MobEffect)PrimepunchModMobEffects.STUNNED.get()))) {
            Entity entityToSpawn;
            ModifierLayer animation;
            if (((PrimepunchModVariables.PlayerVariables)entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)new PrimepunchModVariables.PlayerVariables())).racestyle.equals("humanv2") && ((PrimepunchModVariables.PlayerVariables)entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)new PrimepunchModVariables.PlayerVariables())).styleselected == 0.0) {
                PrimepunchModVariables.PlayerVariables playerVariables2 = new PrimepunchModVariables.PlayerVariables();
                if (((PrimepunchModVariables.PlayerVariables)entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)playerVariables2)).racecd4 < 0.0) {
                    LivingEntity _entity;
                    LivingEntity _entity2;
                    AbstractClientPlayer player;
                    LivingEntity _entity3;
                    double _setval = 10.0;
                    entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
                        capability.racecd4 = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (entity instanceof LivingEntity && !(_entity3 = (LivingEntity)entity).m_9236_().m_5776_()) {
                        _entity3.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.STAYSTILL.get(), 20, 1, false, false));
                    }
                    if (world.m_5776_() && entity instanceof AbstractClientPlayer && (animation = (ModifierLayer)PlayerAnimationAccess.getPlayerAssociatedData((AbstractClientPlayer)(player = (AbstractClientPlayer)entity)).get(new ResourceLocation("primepunch", "player_animation"))) != null && !animation.isActive()) {
                        animation.setAnimation((IAnimation)new KeyframeAnimationPlayer(PlayerAnimationRegistry.getAnimation((ResourceLocation)new ResourceLocation("primepunch", "barrage"))));
                    }
                    if (entity instanceof LivingEntity && !(_entity2 = (LivingEntity)entity).m_9236_().m_5776_()) {
                        _entity2.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.USINGMOVE.get(), 2, 1, false, false));
                    }
                    if (world instanceof ServerLevel) {
                        ServerLevel _level = (ServerLevel)world;
                        entityToSpawn = ((EntityType)PrimepunchModEntities.BARRAGEVFX.get()).m_262496_(_level, BlockPos.m_274561_((double)x, (double)y, (double)z), MobSpawnType.MOB_SUMMONED);
                        if (entityToSpawn != null) {
                            entityToSpawn.m_146922_(world.m_213780_().m_188501_() * 360.0f);
                        }
                    }
                    if (world instanceof Level) {
                        Level _level = (Level)world;
                        if (!_level.m_5776_()) {
                            _level.m_5594_(null, BlockPos.m_274561_((double)x, (double)y, (double)z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("primepunch:rapidpunch")), SoundSource.HOSTILE, 1.0f, 1.0f);
                        } else {
                            _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("primepunch:rapidpunch")), SoundSource.HOSTILE, 1.0f, 1.0f, false);
                        }
                    }
                    if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).m_9236_().m_5776_()) {
                        _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.CLASH.get(), 20, 1, false, false));
                    }
                    Vec3 _center = new Vec3((double)entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0f), entity.m_20299_(1.0f).m_82549_(entity.m_20252_(1.0f).m_82490_(5.0)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123341_(), (double)entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0f), entity.m_20299_(1.0f).m_82549_(entity.m_20252_(1.0f).m_82490_(5.0)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123342_(), (double)entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0f), entity.m_20299_(1.0f).m_82549_(entity.m_20252_(1.0f).m_82490_(5.0)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123343_());
                    List<Entity> _entfound = world.m_6443_(Entity.class, new AABB(_center, _center).m_82400_(4.0), e -> true).stream().sorted(Comparator.comparingDouble(_entcnd -> _entcnd.m_20238_(_center))).toList();
                    for (Entity entityiterator : _entfound) {
                        LivingEntity _entity4;
                        LivingEntity _livEnt12;
                        if (entityiterator == entity || !entityiterator.m_6084_() || entity instanceof LivingEntity && (_livEnt12 = (LivingEntity)entity).m_21023_((MobEffect)PrimepunchModMobEffects.VFXEFFECT.get())) continue;
                        if (entityiterator instanceof LivingEntity && !(_entity4 = (LivingEntity)entityiterator).m_9236_().m_5776_()) {
                            _entity4.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.STAYSTILL.get(), 20, 1, false, false));
                        }
                        if (entityiterator instanceof LivingEntity && !(_entity4 = (LivingEntity)entityiterator).m_9236_().m_5776_()) {
                            _entity4.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.STUNNED.get(), 30, 1, false, false));
                        }
                        entityiterator.f_19789_ = 0.0f;
                        entityiterator.m_6469_(new DamageSource((Holder)world.m_9598_().m_175515_(Registries.f_268580_).m_246971_(DamageTypes.f_268585_), entity), (float)(2.0 + ((PrimepunchModVariables.PlayerVariables)entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)new PrimepunchModVariables.PlayerVariables())).smallstrengthstat));
                        PrimepunchMod.queueServerWork(5, () -> {
                            entityiterator.m_6469_(new DamageSource((Holder)world.m_9598_().m_175515_(Registries.f_268580_).m_246971_(DamageTypes.f_268585_), entity), (float)(2.0 + ((PrimepunchModVariables.PlayerVariables)entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)new PrimepunchModVariables.PlayerVariables())).smallstrengthstat));
                            PrimepunchMod.queueServerWork(5, () -> entityiterator.m_6469_(new DamageSource((Holder)world.m_9598_().m_175515_(Registries.f_268580_).m_246971_(DamageTypes.f_268585_), entity), (float)(2.0 + ((PrimepunchModVariables.PlayerVariables)entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)new PrimepunchModVariables.PlayerVariables())).smallstrengthstat)));
                        });
                    }
                    entity.f_19789_ = 0.0f;
                }
            }
            if (((PrimepunchModVariables.PlayerVariables)entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)new PrimepunchModVariables.PlayerVariables())).racestyle.equals("esperv2") && ((PrimepunchModVariables.PlayerVariables)entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)new PrimepunchModVariables.PlayerVariables())).styleselected == 0.0) {
                PrimepunchModVariables.PlayerVariables playerVariables3 = new PrimepunchModVariables.PlayerVariables();
                if (((PrimepunchModVariables.PlayerVariables)entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)playerVariables3)).racecd4 < 0.0) {
                    LivingEntity _entity;
                    LivingEntity _entity5;
                    LivingEntity _entity6;
                    AbstractClientPlayer player;
                    LivingEntity _entity7;
                    double _setval = 30.0;
                    entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
                        capability.racecd4 = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    world.m_7106_((ParticleOptions)((SimpleParticleType)PrimepunchModParticleTypes.ESPERSHOCK.get()), x, y, z, 0.0, 0.0, 0.0);
                    if (entity instanceof LivingEntity && !(_entity7 = (LivingEntity)entity).m_9236_().m_5776_()) {
                        _entity7.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.STUNNED.get(), 40, 1, false, false));
                    }
                    if (world.m_5776_() && entity instanceof AbstractClientPlayer && (animation = (ModifierLayer)PlayerAnimationAccess.getPlayerAssociatedData((AbstractClientPlayer)(player = (AbstractClientPlayer)entity)).get(new ResourceLocation("primepunch", "player_animation"))) != null && !animation.isActive()) {
                        animation.setAnimation((IAnimation)new KeyframeAnimationPlayer(PlayerAnimationRegistry.getAnimation((ResourceLocation)new ResourceLocation("primepunch", "esperfly"))));
                    }
                    if (world instanceof Level) {
                        Level _level = (Level)world;
                        if (!_level.m_5776_()) {
                            _level.m_5594_(null, BlockPos.m_274561_((double)x, (double)y, (double)z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("primepunch:espertarget")), SoundSource.HOSTILE, 1.0f, 1.0f);
                        } else {
                            _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("primepunch:espertarget")), SoundSource.HOSTILE, 1.0f, 1.0f, false);
                        }
                    }
                    if (entity instanceof LivingEntity && !(_entity6 = (LivingEntity)entity).m_9236_().m_5776_()) {
                        _entity6.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.FLYFOWR.get(), 30, 1, false, false));
                    }
                    if (entity instanceof LivingEntity && !(_entity5 = (LivingEntity)entity).m_9236_().m_5776_()) {
                        _entity5.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.ESPER.get(), 30, 1, false, false));
                    }
                    if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).m_9236_().m_5776_()) {
                        _entity.m_7292_(new MobEffectInstance(MobEffects.f_19620_, 30, 1, false, false));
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
                                                                        LivingEntity _entity;
                                                                        Vec3 _center = new Vec3(entity.m_20185_(), entity.m_20186_(), entity.m_20189_());
                                                                        List<Entity> _entfound = world.m_6443_(Entity.class, new AABB(_center, _center).m_82400_(10.0), e -> true).stream().sorted(Comparator.comparingDouble(_entcnd -> _entcnd.m_20238_(_center))).toList();
                                                                        Iterator<Entity> iterator = _entfound.iterator();
                                                                        while (iterator.hasNext()) {
                                                                            LivingEntity _entity2;
                                                                            Entity entityiterator;
                                                                            Entity _ent = entityiterator = iterator.next();
                                                                            _ent.m_6021_(entity.m_20185_(), entity.m_20186_(), entity.m_20189_());
                                                                            if (_ent instanceof ServerPlayer) {
                                                                                ServerPlayer _serverPlayer = (ServerPlayer)_ent;
                                                                                _serverPlayer.f_8906_.m_9774_(entity.m_20185_(), entity.m_20186_(), entity.m_20189_(), _ent.m_146908_(), _ent.m_146909_());
                                                                            }
                                                                            if (!(entityiterator instanceof LivingEntity) || (_entity2 = (LivingEntity)entityiterator).m_9236_().m_5776_()) continue;
                                                                            _entity2.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.STUNNED.get(), 20, 1, false, false));
                                                                        }
                                                                        if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).m_9236_().m_5776_()) {
                                                                            _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.IFRAME.get(), 20, 1, false, false));
                                                                        }
                                                                        PrimepunchMod.queueServerWork(2, () -> {
                                                                            LivingEntity _entity;
                                                                            if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).m_9236_().m_5776_()) {
                                                                                _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.IFRAME.get(), 20, 1, false, false));
                                                                            }
                                                                            if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).m_9236_().m_5776_()) {
                                                                                _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.CLASH.get(), 4, 1, false, false));
                                                                            }
                                                                            Vec3 _center = new Vec3(entity.m_20185_(), entity.m_20186_(), entity.m_20189_());
                                                                            List<Entity> _entfound = world.m_6443_(Entity.class, new AABB(_center, _center).m_82400_(10.0), e -> true).stream().sorted(Comparator.comparingDouble(_entcnd -> _entcnd.m_20238_(_center))).toList();
                                                                            Iterator<Entity> iterator = _entfound.iterator();
                                                                            while (iterator.hasNext()) {
                                                                                LivingEntity _entity2;
                                                                                Entity entityiterator;
                                                                                Entity _ent = entityiterator = iterator.next();
                                                                                _ent.m_6021_(entity.m_20185_(), entity.m_20186_(), entity.m_20189_());
                                                                                if (_ent instanceof ServerPlayer) {
                                                                                    ServerPlayer _serverPlayer = (ServerPlayer)_ent;
                                                                                    _serverPlayer.f_8906_.m_9774_(entity.m_20185_(), entity.m_20186_(), entity.m_20189_(), _ent.m_146908_(), _ent.m_146909_());
                                                                                }
                                                                                if (entityiterator instanceof LivingEntity && !(_entity2 = (LivingEntity)entityiterator).m_9236_().m_5776_()) {
                                                                                    _entity2.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.STUNNED.get(), 20, 1, false, false));
                                                                                }
                                                                                if (entityiterator == entity) continue;
                                                                                entityiterator.m_6469_(new DamageSource((Holder)world.m_9598_().m_175515_(Registries.f_268580_).m_246971_(DamageTypes.f_268585_), entity), (float)(5.0 + ((PrimepunchModVariables.PlayerVariables)entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)new PrimepunchModVariables.PlayerVariables())).strengthstat));
                                                                                if (entityiterator instanceof LivingEntity && !(_entity2 = (LivingEntity)entityiterator).m_9236_().m_5776_()) {
                                                                                    _entity2.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.KNOCKBACKEFFECT_2.get(), 1, 1, false, false));
                                                                                }
                                                                                if (entityiterator instanceof LivingEntity && !(_entity2 = (LivingEntity)entityiterator).m_9236_().m_5776_()) {
                                                                                    _entity2.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.KNOCKBACK.get(), 20, 1, false, false));
                                                                                }
                                                                                entityiterator.getPersistentData().m_128379_("nofalldamage", true);
                                                                                entityiterator.f_19789_ = 0.0f;
                                                                            }
                                                                            PrimepunchMod.queueServerWork(2, () -> {
                                                                                ServerLevel _level;
                                                                                LivingEntity _entity;
                                                                                Vec3 _center = new Vec3(entity.m_20185_(), entity.m_20186_(), entity.m_20189_());
                                                                                List<Entity> _entfound = world.m_6443_(Entity.class, new AABB(_center, _center).m_82400_(10.0), e -> true).stream().sorted(Comparator.comparingDouble(_entcnd -> _entcnd.m_20238_(_center))).toList();
                                                                                Iterator<Entity> iterator = _entfound.iterator();
                                                                                while (iterator.hasNext()) {
                                                                                    LivingEntity _entity2;
                                                                                    Entity entityiterator;
                                                                                    Entity _ent = entityiterator = iterator.next();
                                                                                    _ent.m_6021_(entity.m_20185_(), entity.m_20186_(), entity.m_20189_());
                                                                                    if (_ent instanceof ServerPlayer) {
                                                                                        ServerPlayer _serverPlayer = (ServerPlayer)_ent;
                                                                                        _serverPlayer.f_8906_.m_9774_(entity.m_20185_(), entity.m_20186_(), entity.m_20189_(), _ent.m_146908_(), _ent.m_146909_());
                                                                                    }
                                                                                    if (entityiterator instanceof LivingEntity && !(_entity2 = (LivingEntity)entityiterator).m_9236_().m_5776_()) {
                                                                                        _entity2.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.STUNNED.get(), 20, 1, false, false));
                                                                                    }
                                                                                    if (entityiterator == entity) continue;
                                                                                    entityiterator.m_6469_(new DamageSource((Holder)world.m_9598_().m_175515_(Registries.f_268580_).m_246971_(DamageTypes.f_268585_), entity), (float)(5.0 + ((PrimepunchModVariables.PlayerVariables)entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)new PrimepunchModVariables.PlayerVariables())).strengthstat));
                                                                                    if (entityiterator instanceof LivingEntity && !(_entity2 = (LivingEntity)entityiterator).m_9236_().m_5776_()) {
                                                                                        _entity2.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.KNOCKBACKEFFECT_2.get(), 1, 1, false, false));
                                                                                    }
                                                                                    if (entityiterator instanceof LivingEntity && !(_entity2 = (LivingEntity)entityiterator).m_9236_().m_5776_()) {
                                                                                        _entity2.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.KNOCKBACK.get(), 20, 1, false, false));
                                                                                    }
                                                                                    entityiterator.getPersistentData().m_128379_("nofalldamage", true);
                                                                                    entityiterator.f_19789_ = 0.0f;
                                                                                }
                                                                                if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).m_9236_().m_5776_()) {
                                                                                    _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.USINGMOVE.get(), 2, 1, false, false));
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
            if (((PrimepunchModVariables.PlayerVariables)entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)new PrimepunchModVariables.PlayerVariables())).racestyle.equals("cyborgv2") && ((PrimepunchModVariables.PlayerVariables)entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)new PrimepunchModVariables.PlayerVariables())).styleselected == 0.0) {
                PrimepunchModVariables.PlayerVariables playerVariables4 = new PrimepunchModVariables.PlayerVariables();
                if (((PrimepunchModVariables.PlayerVariables)entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)playerVariables4)).racecd4 < 0.0) {
                    LivingEntity _entity;
                    LivingEntity _entity8;
                    LivingEntity _entity9;
                    AbstractClientPlayer player;
                    double _setval = 25.0;
                    entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
                        capability.racecd4 = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (world.m_5776_() && entity instanceof AbstractClientPlayer && (animation = (ModifierLayer)PlayerAnimationAccess.getPlayerAssociatedData((AbstractClientPlayer)(player = (AbstractClientPlayer)entity)).get(new ResourceLocation("primepunch", "player_animation"))) != null && !animation.isActive()) {
                        animation.setAnimation((IAnimation)new KeyframeAnimationPlayer(PlayerAnimationRegistry.getAnimation((ResourceLocation)new ResourceLocation("primepunch", "cyborglaser"))));
                    }
                    if (entity instanceof LivingEntity && !(_entity9 = (LivingEntity)entity).m_9236_().m_5776_()) {
                        _entity9.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.STUNNED.get(), 95, 1, false, false));
                    }
                    if (entity instanceof LivingEntity && !(_entity8 = (LivingEntity)entity).m_9236_().m_5776_()) {
                        _entity8.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.USINGMOVE.get(), 2, 1, false, false));
                    }
                    if (world instanceof ServerLevel) {
                        ServerLevel _level = (ServerLevel)world;
                        entityToSpawn = ((EntityType)PrimepunchModEntities.CYBORGMACHINEGUNBLOWS.get()).m_262496_(_level, BlockPos.m_274561_((double)x, (double)y, (double)z), MobSpawnType.MOB_SUMMONED);
                        if (entityToSpawn != null) {
                            entityToSpawn.m_146922_(world.m_213780_().m_188501_() * 360.0f);
                        }
                    }
                    if (world instanceof Level) {
                        Level _level = (Level)world;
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
                        _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.CLASH.get(), 20, 1, false, false));
                    }
                    MachinegunblowProcedure.execute(world, entity);
                    PrimepunchMod.queueServerWork(20, () -> {
                        MachinegunblowProcedure.execute(world, entity);
                        PrimepunchMod.queueServerWork(20, () -> {
                            MachinegunblowProcedure.execute(world, entity);
                            PrimepunchMod.queueServerWork(20, () -> {
                                CyborglaserProcedure.execute(world, entity);
                                PrimepunchMod.queueServerWork(5, () -> {
                                    CyborglaserProcedure.execute(world, entity);
                                    PrimepunchMod.queueServerWork(5, () -> {
                                        CyborglaserProcedure.execute(world, entity);
                                        PrimepunchMod.queueServerWork(5, () -> {
                                            CyborglaserProcedure.execute(world, entity);
                                            PrimepunchMod.queueServerWork(5, () -> {
                                                CyborglaserProcedure.execute(world, entity);
                                                PrimepunchMod.queueServerWork(5, () -> {
                                                    CyborglaserProcedure.execute(world, entity);
                                                    PrimepunchMod.queueServerWork(5, () -> CyborglaserProcedure.execute(world, entity));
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
            if (((PrimepunchModVariables.PlayerVariables)entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)new PrimepunchModVariables.PlayerVariables())).fightingstyle.equals("sonic") && ((PrimepunchModVariables.PlayerVariables)entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)new PrimepunchModVariables.PlayerVariables())).styleselected == 1.0) {
                PrimepunchModVariables.PlayerVariables playerVariables5 = new PrimepunchModVariables.PlayerVariables();
                if (((PrimepunchModVariables.PlayerVariables)entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)playerVariables5)).fightstylecd4 < 0.0) {
                    LivingEntity _entity;
                    LivingEntity _entity10;
                    AbstractClientPlayer player;
                    double _setval = 25.0;
                    entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
                        capability.fightstylecd4 = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (world.m_5776_() && entity instanceof AbstractClientPlayer && (animation = (ModifierLayer)PlayerAnimationAccess.getPlayerAssociatedData((AbstractClientPlayer)(player = (AbstractClientPlayer)entity)).get(new ResourceLocation("primepunch", "player_animation"))) != null && !animation.isActive()) {
                        animation.setAnimation((IAnimation)new KeyframeAnimationPlayer(PlayerAnimationRegistry.getAnimation((ResourceLocation)new ResourceLocation("primepunch", "fourfold"))));
                    }
                    if (entity instanceof LivingEntity && !(_entity10 = (LivingEntity)entity).m_9236_().m_5776_()) {
                        _entity10.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.STUNNED.get(), 30, 1, false, false));
                    }
                    if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).m_9236_().m_5776_()) {
                        _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.USINGMOVE.get(), 2, 1, false, false));
                    }
                    if (world instanceof ServerLevel) {
                        ServerLevel _level = (ServerLevel)world;
                        entityToSpawn = ((EntityType)PrimepunchModEntities.FOURFOLDSTRIKE.get()).m_262496_(_level, BlockPos.m_274561_((double)x, (double)y, (double)z), MobSpawnType.MOB_SUMMONED);
                        if (entityToSpawn != null) {
                            entityToSpawn.m_146922_(entity.m_146908_());
                            entityToSpawn.m_5618_(entity.m_146908_());
                            entityToSpawn.m_5616_(entity.m_146908_());
                            entityToSpawn.m_20334_(0.0, 0.0, 0.0);
                        }
                    }
                    if (world instanceof Level) {
                        Level _level = (Level)world;
                        if (!_level.m_5776_()) {
                            _level.m_5594_(null, BlockPos.m_274561_((double)x, (double)y, (double)z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("primepunch:sonicfourfold")), SoundSource.HOSTILE, 1.0f, 1.0f);
                        } else {
                            _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("primepunch:sonicfourfold")), SoundSource.HOSTILE, 1.0f, 1.0f, false);
                        }
                    }
                    PrimepunchMod.queueServerWork(10, () -> {
                        if (world instanceof Level) {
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
                            _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.LAUNCHPLAYERALOT.get(), 4, 1, false, false));
                        }
                        if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).m_9236_().m_5776_()) {
                            _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.CLASH.get(), 20, 1, false, false));
                        }
                        FourfoldflashProcedure.execute(world, entity);
                        if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).m_9236_().m_5776_()) {
                            _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.IFRAME.get(), 25, 1, false, false));
                        }
                    });
                }
            }
            if (((PrimepunchModVariables.PlayerVariables)entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)new PrimepunchModVariables.PlayerVariables())).fightingstyle.equals("limitbroken") && ((PrimepunchModVariables.PlayerVariables)entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)new PrimepunchModVariables.PlayerVariables())).styleselected == 1.0) {
                PrimepunchModVariables.PlayerVariables playerVariables6 = new PrimepunchModVariables.PlayerVariables();
                if (((PrimepunchModVariables.PlayerVariables)entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)playerVariables6)).fightstylecd4 < 0.0) {
                    LivingEntity _entity;
                    LivingEntity _entity11;
                    AbstractClientPlayer player;
                    double _setval = 65.0;
                    entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
                        capability.fightstylecd4 = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (world.m_5776_() && entity instanceof AbstractClientPlayer && (animation = (ModifierLayer)PlayerAnimationAccess.getPlayerAssociatedData((AbstractClientPlayer)(player = (AbstractClientPlayer)entity)).get(new ResourceLocation("primepunch", "player_animation"))) != null && !animation.isActive()) {
                        animation.setAnimation((IAnimation)new KeyframeAnimationPlayer(PlayerAnimationRegistry.getAnimation((ResourceLocation)new ResourceLocation("primepunch", "tableflip"))));
                    }
                    if (entity instanceof LivingEntity && !(_entity11 = (LivingEntity)entity).m_9236_().m_5776_()) {
                        _entity11.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.STUNNED.get(), 190, 1, false, false));
                    }
                    if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).m_9236_().m_5776_()) {
                        _entity.m_7292_(new MobEffectInstance(MobEffects.f_19597_, 190, 1, false, false));
                    }
                    if (world.m_6106_().m_5470_().m_46207_(PrimepunchModGameRules.ULTIMATEMUSIC) && world instanceof Level) {
                        Level _level = (Level)world;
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
                                OmniprocedureProcedure.execute(world, y, entity);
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
                                OmnicameraProcedure.execute(world, x, y, z, entity);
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
                                    if (new Object(){

                                        public boolean checkGamemode(Entity _ent) {
                                            if (_ent instanceof ServerPlayer) {
                                                ServerPlayer _serverPlayer = (ServerPlayer)_ent;
                                                return _serverPlayer.f_8941_.m_9290_() == GameType.CREATIVE;
                                            }
                                            if (_ent.m_9236_().m_5776_() && _ent instanceof Player) {
                                                Player _player = (Player)_ent;
                                                return Minecraft.m_91087_().m_91403_().m_104949_(_player.m_36316_().getId()) != null && Minecraft.m_91087_().m_91403_().m_104949_(_player.m_36316_().getId()).m_105325_() == GameType.CREATIVE;
                                            }
                                            return false;
                                        }
                                    }.checkGamemode(entity)) {
                                        if (entity instanceof ServerPlayer) {
                                            _player = (ServerPlayer)entity;
                                            _player.m_143403_(GameType.SPECTATOR);
                                        }
                                        PrimepunchMod.queueServerWork(120, () -> {
                                            if (entity instanceof ServerPlayer) {
                                                ServerPlayer _player = (ServerPlayer)entity;
                                                _player.m_143403_(GameType.CREATIVE);
                                            }
                                            Entity _ent = entity;
                                            _ent.m_6021_(x, y, z);
                                            if (_ent instanceof ServerPlayer) {
                                                ServerPlayer _serverPlayer = (ServerPlayer)_ent;
                                                _serverPlayer.f_8906_.m_9774_(x, y, z, _ent.m_146908_(), _ent.m_146909_());
                                            }
                                        });
                                    } else {
                                        if (entity instanceof ServerPlayer) {
                                            _player = (ServerPlayer)entity;
                                            _player.m_143403_(GameType.SPECTATOR);
                                        }
                                        PrimepunchMod.queueServerWork(120, () -> {
                                            if (entity instanceof ServerPlayer) {
                                                ServerPlayer _player = (ServerPlayer)entity;
                                                _player.m_143403_(GameType.SURVIVAL);
                                            }
                                            Entity _ent = entity;
                                            _ent.m_6021_(x, y, z);
                                            if (_ent instanceof ServerPlayer) {
                                                ServerPlayer _serverPlayer = (ServerPlayer)_ent;
                                                _serverPlayer.f_8906_.m_9774_(x, y, z, _ent.m_146908_(), _ent.m_146909_());
                                            }
                                        });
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
            }
        }
    }
}

