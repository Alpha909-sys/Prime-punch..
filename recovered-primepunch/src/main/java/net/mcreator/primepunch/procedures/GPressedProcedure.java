/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dev.kosmx.playerAnim.api.layered.IAnimation
 *  dev.kosmx.playerAnim.api.layered.KeyframeAnimationPlayer
 *  dev.kosmx.playerAnim.api.layered.ModifierLayer
 *  dev.kosmx.playerAnim.minecraftApi.PlayerAnimationAccess
 *  dev.kosmx.playerAnim.minecraftApi.PlayerAnimationRegistry
 *  net.minecraft.client.player.AbstractClientPlayer
 *  net.minecraft.commands.arguments.EntityAnchorArgument$Anchor
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Holder
 *  net.minecraft.core.particles.ParticleOptions
 *  net.minecraft.core.particles.ParticleTypes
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

import dev.kosmx.playerAnim.api.layered.IAnimation;
import dev.kosmx.playerAnim.api.layered.KeyframeAnimationPlayer;
import dev.kosmx.playerAnim.api.layered.ModifierLayer;
import dev.kosmx.playerAnim.minecraftApi.PlayerAnimationAccess;
import dev.kosmx.playerAnim.minecraftApi.PlayerAnimationRegistry;
import java.util.Comparator;
import java.util.List;
import net.mcreator.primepunch.PrimepunchMod;
import net.mcreator.primepunch.init.PrimepunchModEntities;
import net.mcreator.primepunch.init.PrimepunchModGameRules;
import net.mcreator.primepunch.init.PrimepunchModMobEffects;
import net.mcreator.primepunch.init.PrimepunchModParticleTypes;
import net.mcreator.primepunch.network.PrimepunchModVariables;
import net.mcreator.primepunch.procedures.IncineratehitboxProcedure;
import net.mcreator.primepunch.procedures.MeteorBOOOOOOMProcedure;
import net.mcreator.primepunch.procedures.SewiouspunchProcedure;
import net.mcreator.primepunch.procedures.SonicultdetectionProcedure;
import net.mcreator.primepunch.procedures.SrspunchdestructionProcedure;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.commands.arguments.EntityAnchorArgument;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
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
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.GameRules;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.registries.ForgeRegistries;

public class GPressedProcedure {
    public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
        LivingEntity _livEnt0;
        if (entity == null) {
            return;
        }
        double Scaling = 0.0;
        double metx = 0.0;
        double mety = 0.0;
        double metz = 0.0;
        PrimepunchModVariables.PlayerVariables playerVariables = new PrimepunchModVariables.PlayerVariables();
        if (!(!(((PrimepunchModVariables.PlayerVariables)entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)playerVariables)).level > 29.0) || entity instanceof LivingEntity && (_livEnt0 = (LivingEntity)entity).m_21023_((MobEffect)PrimepunchModMobEffects.STUNNED.get()))) {
            Entity entityToSpawn;
            ModifierLayer animation;
            if (((PrimepunchModVariables.PlayerVariables)entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)new PrimepunchModVariables.PlayerVariables())).racestyle.equals("humanv2") && ((PrimepunchModVariables.PlayerVariables)entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)new PrimepunchModVariables.PlayerVariables())).styleselected == 0.0) {
                PrimepunchModVariables.PlayerVariables playerVariables2 = new PrimepunchModVariables.PlayerVariables();
                if (((PrimepunchModVariables.PlayerVariables)entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)playerVariables2)).racecd5 < 0.0) {
                    LivingEntity _entity;
                    LivingEntity _entity2;
                    LivingEntity _entity3;
                    AbstractClientPlayer player;
                    if (world.m_6106_().m_5470_().m_46207_(PrimepunchModGameRules.ULTIMATEMUSIC) && world instanceof Level) {
                        Level _level = (Level)world;
                        if (!_level.m_5776_()) {
                            _level.m_5594_(null, BlockPos.m_274561_((double)x, (double)y, (double)z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("primepunch:humanult")), SoundSource.HOSTILE, 1.0f, 1.0f);
                        } else {
                            _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("primepunch:humanult")), SoundSource.HOSTILE, 1.0f, 1.0f, false);
                        }
                    }
                    double _setval = 20.0;
                    entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
                        capability.racecd5 = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (world.m_5776_() && entity instanceof AbstractClientPlayer && (animation = (ModifierLayer)PlayerAnimationAccess.getPlayerAssociatedData((AbstractClientPlayer)(player = (AbstractClientPlayer)entity)).get(new ResourceLocation("primepunch", "player_animation"))) != null) {
                        animation.setAnimation((IAnimation)new KeyframeAnimationPlayer(PlayerAnimationRegistry.getAnimation((ResourceLocation)new ResourceLocation("primepunch", "dropkick"))));
                    }
                    if (entity instanceof LivingEntity && !(_entity3 = (LivingEntity)entity).m_9236_().m_5776_()) {
                        _entity3.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.STAYSTILL.get(), 20, 1, false, false));
                    }
                    if (entity instanceof LivingEntity && !(_entity2 = (LivingEntity)entity).m_9236_().m_5776_()) {
                        _entity2.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.IFRAME.get(), 50, 1, false, false));
                    }
                    if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).m_9236_().m_5776_()) {
                        _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.USINGMOVE.get(), 2, 1, false, false));
                    }
                    if (world instanceof ServerLevel) {
                        ServerLevel _level = (ServerLevel)world;
                        entityToSpawn = ((EntityType)PrimepunchModEntities.DROPKICKVFX.get()).m_262496_(_level, BlockPos.m_274561_((double)x, (double)y, (double)z), MobSpawnType.MOB_SUMMONED);
                        if (entityToSpawn != null) {
                            entityToSpawn.m_146922_(world.m_213780_().m_188501_() * 360.0f);
                        }
                    }
                    if (world instanceof Level) {
                        Level _level = (Level)world;
                        if (!_level.m_5776_()) {
                            _level.m_5594_(null, BlockPos.m_274561_((double)x, (double)y, (double)z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("primepunch:dropkick")), SoundSource.HOSTILE, 1.0f, 1.0f);
                        } else {
                            _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("primepunch:dropkick")), SoundSource.HOSTILE, 1.0f, 1.0f, false);
                        }
                    }
                    for (int index0 = 0; index0 < 20 && !world.m_8055_(new BlockPos(entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0f), entity.m_20299_(1.0f).m_82549_(entity.m_20252_(1.0f).m_82490_(Scaling)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123341_(), entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0f), entity.m_20299_(1.0f).m_82549_(entity.m_20252_(1.0f).m_82490_(Scaling)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123342_(), entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0f), entity.m_20299_(1.0f).m_82549_(entity.m_20252_(1.0f).m_82490_(Scaling)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123343_())).m_60815_(); ++index0) {
                        Scaling += 1.1;
                        if (world instanceof ServerLevel) {
                            ServerLevel _level = (ServerLevel)world;
                            _level.m_8767_((ParticleOptions)ParticleTypes.f_123796_, (double)entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0f), entity.m_20299_(1.0f).m_82549_(entity.m_20252_(1.0f).m_82490_(Scaling)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123341_(), (double)entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0f), entity.m_20299_(1.0f).m_82549_(entity.m_20252_(1.0f).m_82490_(Scaling)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123342_(), (double)entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0f), entity.m_20299_(1.0f).m_82549_(entity.m_20252_(1.0f).m_82490_(Scaling)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123343_(), 300, 0.08, 0.08, 0.08, 0.0);
                        }
                        Vec3 _center = new Vec3((double)entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0f), entity.m_20299_(1.0f).m_82549_(entity.m_20252_(1.0f).m_82490_(Scaling)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123341_(), (double)entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0f), entity.m_20299_(1.0f).m_82549_(entity.m_20252_(1.0f).m_82490_(Scaling)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123342_(), (double)entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0f), entity.m_20299_(1.0f).m_82549_(entity.m_20252_(1.0f).m_82490_(Scaling)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123343_());
                        List<Entity> _entfound = world.m_6443_(Entity.class, new AABB(_center, _center).m_82400_(3.5), e -> true).stream().sorted(Comparator.comparingDouble(_entcnd -> _entcnd.m_20238_(_center))).toList();
                        for (Entity entityiterator : _entfound) {
                            LivingEntity _entity4;
                            LivingEntity _livEnt21;
                            if (entityiterator == entity || entityiterator instanceof LivingEntity && (_livEnt21 = (LivingEntity)entityiterator).m_21023_((MobEffect)PrimepunchModMobEffects.VFXEFFECT.get()) || !entityiterator.m_6084_() || !entity.m_6084_()) continue;
                            if (entityiterator instanceof LivingEntity && !(_entity4 = (LivingEntity)entityiterator).m_9236_().m_5776_()) {
                                _entity4.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.STAYSTILL.get(), 20, 1, false, false));
                            }
                            Entity _ent = entity;
                            _ent.m_6021_(entityiterator.m_20185_(), entityiterator.m_20186_(), entityiterator.m_20189_());
                            if (_ent instanceof ServerPlayer) {
                                ServerPlayer _serverPlayer = (ServerPlayer)_ent;
                                _serverPlayer.f_8906_.m_9774_(entityiterator.m_20185_(), entityiterator.m_20186_(), entityiterator.m_20189_(), _ent.m_146908_(), _ent.m_146909_());
                            }
                            if (entityiterator instanceof LivingEntity && !(_entity4 = (LivingEntity)entityiterator).m_9236_().m_5776_()) {
                                _entity4.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.STUNNED.get(), 30, 1, false, false));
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
                                entityiterator.m_6469_(new DamageSource((Holder)world.m_9598_().m_175515_(Registries.f_268580_).m_246971_(DamageTypes.f_268585_), entity), (float)(10.0 + ((PrimepunchModVariables.PlayerVariables)entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)new PrimepunchModVariables.PlayerVariables())).hugestrengthstat));
                                PrimepunchMod.queueServerWork(1, () -> {
                                    LivingEntity _entity;
                                    if (entityiterator instanceof LivingEntity && !(_entity = (LivingEntity)entityiterator).m_9236_().m_5776_()) {
                                        _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.IFRAME.get(), 25, 1, false, false));
                                    }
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
                                });
                            });
                        }
                    }
                }
            }
            if (((PrimepunchModVariables.PlayerVariables)entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)new PrimepunchModVariables.PlayerVariables())).racestyle.equals("esperv2") && ((PrimepunchModVariables.PlayerVariables)entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)new PrimepunchModVariables.PlayerVariables())).styleselected == 0.0) {
                PrimepunchModVariables.PlayerVariables playerVariables3 = new PrimepunchModVariables.PlayerVariables();
                if (((PrimepunchModVariables.PlayerVariables)entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)playerVariables3)).racecd5 < 0.0) {
                    LivingEntity _entity;
                    LivingEntity _entity5;
                    LivingEntity _entity6;
                    AbstractClientPlayer player;
                    if (world instanceof Level) {
                        Level _level = (Level)world;
                        if (!_level.m_5776_()) {
                            _level.m_5594_(null, BlockPos.m_274561_((double)x, (double)y, (double)z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("primepunch:espermeteorpull")), SoundSource.HOSTILE, 1.0f, 1.0f);
                        } else {
                            _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("primepunch:espermeteorpull")), SoundSource.HOSTILE, 1.0f, 1.0f, false);
                        }
                    }
                    double _setval = 100.0;
                    entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
                        capability.racecd5 = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (world.m_5776_() && entity instanceof AbstractClientPlayer && (animation = (ModifierLayer)PlayerAnimationAccess.getPlayerAssociatedData((AbstractClientPlayer)(player = (AbstractClientPlayer)entity)).get(new ResourceLocation("primepunch", "player_animation"))) != null) {
                        animation.setAnimation((IAnimation)new KeyframeAnimationPlayer(PlayerAnimationRegistry.getAnimation((ResourceLocation)new ResourceLocation("primepunch", "espermeteor"))));
                    }
                    if (entity instanceof LivingEntity && !(_entity6 = (LivingEntity)entity).m_9236_().m_5776_()) {
                        _entity6.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.STUNNED.get(), 60, 1, false, false));
                    }
                    if (entity instanceof LivingEntity && !(_entity5 = (LivingEntity)entity).m_9236_().m_5776_()) {
                        _entity5.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.ESPER.get(), 60, 1, false, false));
                    }
                    if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).m_9236_().m_5776_()) {
                        _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.IFRAME.get(), 60, 1, false, false));
                    }
                    if (world.m_6106_().m_5470_().m_46207_(PrimepunchModGameRules.ULTIMATEMUSIC) && world instanceof Level) {
                        Level _level = (Level)world;
                        if (!_level.m_5776_()) {
                            _level.m_5594_(null, BlockPos.m_274561_((double)x, (double)y, (double)z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("primepunch:esperult")), SoundSource.HOSTILE, 1.0f, 1.0f);
                        } else {
                            _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("primepunch:esperult")), SoundSource.HOSTILE, 1.0f, 1.0f, false);
                        }
                    }
                    for (int index1 = 0; index1 < 30 && !world.m_8055_(new BlockPos(entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0f), entity.m_20299_(1.0f).m_82549_(entity.m_20252_(1.0f).m_82490_(Scaling)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123341_(), entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0f), entity.m_20299_(1.0f).m_82549_(entity.m_20252_(1.0f).m_82490_(Scaling)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123342_(), entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0f), entity.m_20299_(1.0f).m_82549_(entity.m_20252_(1.0f).m_82490_(Scaling)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123343_())).m_60815_(); ++index1) {
                        Scaling += 1.1;
                    }
                    world.m_7106_((ParticleOptions)((SimpleParticleType)PrimepunchModParticleTypes.ESPERSHOCK.get()), (double)entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0f), entity.m_20299_(1.0f).m_82549_(entity.m_20252_(1.0f).m_82490_(Scaling)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123341_(), (double)entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0f), entity.m_20299_(1.0f).m_82549_(entity.m_20252_(1.0f).m_82490_(Scaling)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123342_(), (double)entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0f), entity.m_20299_(1.0f).m_82549_(entity.m_20252_(1.0f).m_82490_(Scaling)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123343_(), 0.0, 0.0, 0.0);
                    if (world instanceof ServerLevel) {
                        ServerLevel _level = (ServerLevel)world;
                        entityToSpawn = ((EntityType)PrimepunchModEntities.ESPERMETEOR.get()).m_262496_(_level, new BlockPos(entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0f), entity.m_20299_(1.0f).m_82549_(entity.m_20252_(1.0f).m_82490_(Scaling)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123341_(), entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0f), entity.m_20299_(1.0f).m_82549_(entity.m_20252_(1.0f).m_82490_(Scaling)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123342_(), entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0f), entity.m_20299_(1.0f).m_82549_(entity.m_20252_(1.0f).m_82490_(Scaling)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123343_()), MobSpawnType.MOB_SUMMONED);
                        if (entityToSpawn != null) {
                            entityToSpawn.m_146922_(world.m_213780_().m_188501_() * 360.0f);
                        }
                    }
                    metx = entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0f), entity.m_20299_(1.0f).m_82549_(entity.m_20252_(1.0f).m_82490_(Scaling)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123341_();
                    mety = entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0f), entity.m_20299_(1.0f).m_82549_(entity.m_20252_(1.0f).m_82490_(Scaling)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123342_();
                    metz = entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0f), entity.m_20299_(1.0f).m_82549_(entity.m_20252_(1.0f).m_82490_(Scaling)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123343_();
                    MeteorBOOOOOOMProcedure.execute(world, metx, mety, metz, entity);
                    PrimepunchMod.queueServerWork(20, () -> {
                        if (world instanceof Level) {
                            Level _level = (Level)world;
                            if (!_level.m_5776_()) {
                                _level.m_5594_(null, BlockPos.m_274561_((double)x, (double)y, (double)z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("primepunch:meteorkaboom")), SoundSource.HOSTILE, 1.0f, 1.0f);
                            } else {
                                _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("primepunch:meteorkaboom")), SoundSource.HOSTILE, 1.0f, 1.0f, false);
                            }
                        }
                    });
                }
            }
            if (((PrimepunchModVariables.PlayerVariables)entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)new PrimepunchModVariables.PlayerVariables())).racestyle.equals("cyborgv2") && ((PrimepunchModVariables.PlayerVariables)entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)new PrimepunchModVariables.PlayerVariables())).styleselected == 0.0) {
                PrimepunchModVariables.PlayerVariables playerVariables4 = new PrimepunchModVariables.PlayerVariables();
                if (((PrimepunchModVariables.PlayerVariables)entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)playerVariables4)).racecd5 < 0.0) {
                    LivingEntity _entity;
                    LivingEntity _entity7;
                    LivingEntity _entity8;
                    AbstractClientPlayer player;
                    if (world instanceof Level) {
                        Level _level = (Level)world;
                        if (!_level.m_5776_()) {
                            _level.m_5594_(null, BlockPos.m_274561_((double)x, (double)y, (double)z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("primepunch:incinerate1")), SoundSource.HOSTILE, 1.0f, 1.0f);
                        } else {
                            _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("primepunch:incinerate1")), SoundSource.HOSTILE, 1.0f, 1.0f, false);
                        }
                    }
                    if (world instanceof Level) {
                        Level _level = (Level)world;
                        if (!_level.m_5776_()) {
                            _level.m_5594_(null, BlockPos.m_274561_((double)x, (double)y, (double)z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("primepunch:incinerate2")), SoundSource.HOSTILE, 1.0f, 1.0f);
                        } else {
                            _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("primepunch:incinerate2")), SoundSource.HOSTILE, 1.0f, 1.0f, false);
                        }
                    }
                    double _setval = 85.0;
                    entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
                        capability.racecd5 = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (world.m_5776_() && entity instanceof AbstractClientPlayer && (animation = (ModifierLayer)PlayerAnimationAccess.getPlayerAssociatedData((AbstractClientPlayer)(player = (AbstractClientPlayer)entity)).get(new ResourceLocation("primepunch", "player_animation"))) != null) {
                        animation.setAnimation((IAnimation)new KeyframeAnimationPlayer(PlayerAnimationRegistry.getAnimation((ResourceLocation)new ResourceLocation("primepunch", "cyborgincinerate"))));
                    }
                    if (entity instanceof LivingEntity && !(_entity8 = (LivingEntity)entity).m_9236_().m_5776_()) {
                        _entity8.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.STUNNED.get(), 80, 1, false, false));
                    }
                    if (entity instanceof LivingEntity && !(_entity7 = (LivingEntity)entity).m_9236_().m_5776_()) {
                        _entity7.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.STAYSTILL.get(), 80, 1, false, false));
                    }
                    if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).m_9236_().m_5776_()) {
                        _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.IFRAME.get(), 80, 1, false, false));
                    }
                    if (world.m_6106_().m_5470_().m_46207_(PrimepunchModGameRules.ULTIMATEMUSIC) && world instanceof Level) {
                        Level _level = (Level)world;
                        if (!_level.m_5776_()) {
                            _level.m_5594_(null, BlockPos.m_274561_((double)x, (double)y, (double)z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("primepunch:genosult")), SoundSource.HOSTILE, 1.0f, 1.0f);
                        } else {
                            _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("primepunch:genosult")), SoundSource.HOSTILE, 1.0f, 1.0f, false);
                        }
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
                        IncineratehitboxProcedure.execute(world, entity);
                        PrimepunchMod.queueServerWork(5, () -> {
                            IncineratehitboxProcedure.execute(world, entity);
                            PrimepunchMod.queueServerWork(5, () -> {
                                IncineratehitboxProcedure.execute(world, entity);
                                PrimepunchMod.queueServerWork(5, () -> {
                                    IncineratehitboxProcedure.execute(world, entity);
                                    PrimepunchMod.queueServerWork(5, () -> {
                                        IncineratehitboxProcedure.execute(world, entity);
                                        PrimepunchMod.queueServerWork(5, () -> {
                                            IncineratehitboxProcedure.execute(world, entity);
                                            PrimepunchMod.queueServerWork(5, () -> {
                                                IncineratehitboxProcedure.execute(world, entity);
                                                PrimepunchMod.queueServerWork(5, () -> {
                                                    IncineratehitboxProcedure.execute(world, entity);
                                                    PrimepunchMod.queueServerWork(5, () -> {
                                                        IncineratehitboxProcedure.execute(world, entity);
                                                        PrimepunchMod.queueServerWork(5, () -> {
                                                            IncineratehitboxProcedure.execute(world, entity);
                                                            PrimepunchMod.queueServerWork(5, () -> {
                                                                IncineratehitboxProcedure.execute(world, entity);
                                                                PrimepunchMod.queueServerWork(5, () -> {
                                                                    IncineratehitboxProcedure.execute(world, entity);
                                                                    PrimepunchMod.queueServerWork(5, () -> IncineratehitboxProcedure.execute(world, entity));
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
            if (((PrimepunchModVariables.PlayerVariables)entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)new PrimepunchModVariables.PlayerVariables())).fightingstyle.equals("sonic") && ((PrimepunchModVariables.PlayerVariables)entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)new PrimepunchModVariables.PlayerVariables())).styleselected == 1.0) {
                PrimepunchModVariables.PlayerVariables playerVariables5 = new PrimepunchModVariables.PlayerVariables();
                if (((PrimepunchModVariables.PlayerVariables)entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)playerVariables5)).fightstylecd5 < 0.0) {
                    LivingEntity _entity;
                    LivingEntity _entity9;
                    LivingEntity _entity10;
                    AbstractClientPlayer player;
                    double _setval = 55.0;
                    entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
                        capability.fightstylecd5 = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (world.m_5776_() && entity instanceof AbstractClientPlayer && (animation = (ModifierLayer)PlayerAnimationAccess.getPlayerAssociatedData((AbstractClientPlayer)(player = (AbstractClientPlayer)entity)).get(new ResourceLocation("primepunch", "player_animation"))) != null) {
                        animation.setAnimation((IAnimation)new KeyframeAnimationPlayer(PlayerAnimationRegistry.getAnimation((ResourceLocation)new ResourceLocation("primepunch", "rushsonic"))));
                    }
                    if (entity instanceof LivingEntity && !(_entity10 = (LivingEntity)entity).m_9236_().m_5776_()) {
                        _entity10.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.STUNNED.get(), 100, 1, false, false));
                    }
                    if (entity instanceof LivingEntity && !(_entity9 = (LivingEntity)entity).m_9236_().m_5776_()) {
                        _entity9.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.SONICLIGHTNING.get(), 100, 1, false, false));
                    }
                    if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).m_9236_().m_5776_()) {
                        _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.USINGMOVE.get(), 2, 1, false, false));
                    }
                    if (world instanceof ServerLevel) {
                        ServerLevel _level = (ServerLevel)world;
                        entityToSpawn = ((EntityType)PrimepunchModEntities.SPEEDOFSOUNDVFX.get()).m_262496_(_level, BlockPos.m_274561_((double)x, (double)y, (double)z), MobSpawnType.MOB_SUMMONED);
                        if (entityToSpawn != null) {
                            entityToSpawn.m_146922_(world.m_213780_().m_188501_() * 360.0f);
                        }
                    }
                    if (world instanceof Level) {
                        Level _level = (Level)world;
                        if (!_level.m_5776_()) {
                            _level.m_5594_(null, BlockPos.m_274561_((double)x, (double)y, (double)z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("primepunch:sonicbass")), SoundSource.HOSTILE, 1.0f, 1.0f);
                        } else {
                            _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("primepunch:sonicbass")), SoundSource.HOSTILE, 1.0f, 1.0f, false);
                        }
                    }
                    if (world.m_6106_().m_5470_().m_46207_(PrimepunchModGameRules.ULTIMATEMUSIC) && world instanceof Level) {
                        Level _level = (Level)world;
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
                            if (world instanceof Level) {
                                Level _level = (Level)world;
                                if (!_level.m_5776_()) {
                                    _level.m_5594_(null, BlockPos.m_274561_((double)x, (double)y, (double)z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("primepunch:sonicrapidslice")), SoundSource.HOSTILE, 1.0f, 1.0f);
                                } else {
                                    _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("primepunch:sonicrapidslice")), SoundSource.HOSTILE, 1.0f, 1.0f, false);
                                }
                            }
                            SonicultdetectionProcedure.execute(world, entity);
                            PrimepunchMod.queueServerWork(5, () -> {
                                SonicultdetectionProcedure.execute(world, entity);
                                PrimepunchMod.queueServerWork(5, () -> {
                                    SonicultdetectionProcedure.execute(world, entity);
                                    PrimepunchMod.queueServerWork(5, () -> {
                                        if (world instanceof Level) {
                                            Level _level = (Level)world;
                                            if (!_level.m_5776_()) {
                                                _level.m_5594_(null, BlockPos.m_274561_((double)x, (double)y, (double)z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("primepunch:sonicslice2")), SoundSource.HOSTILE, 1.0f, 1.0f);
                                            } else {
                                                _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("primepunch:sonicslice2")), SoundSource.HOSTILE, 1.0f, 1.0f, false);
                                            }
                                        }
                                        SonicultdetectionProcedure.execute(world, entity);
                                        PrimepunchMod.queueServerWork(5, () -> {
                                            if (world instanceof Level) {
                                                Level _level = (Level)world;
                                                if (!_level.m_5776_()) {
                                                    _level.m_5594_(null, BlockPos.m_274561_((double)x, (double)y, (double)z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("primepunch:sonicslice3")), SoundSource.HOSTILE, 1.0f, 1.0f);
                                                } else {
                                                    _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("primepunch:sonicslice3")), SoundSource.HOSTILE, 1.0f, 1.0f, false);
                                                }
                                            }
                                            SonicultdetectionProcedure.execute(world, entity);
                                            PrimepunchMod.queueServerWork(10, () -> {
                                                if (world instanceof Level) {
                                                    Level _level = (Level)world;
                                                    if (!_level.m_5776_()) {
                                                        _level.m_5594_(null, BlockPos.m_274561_((double)x, (double)y, (double)z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("primepunch:sonicrapidslice")), SoundSource.HOSTILE, 1.0f, 1.0f);
                                                    } else {
                                                        _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("primepunch:sonicrapidslice")), SoundSource.HOSTILE, 1.0f, 1.0f, false);
                                                    }
                                                }
                                                SonicultdetectionProcedure.execute(world, entity);
                                                PrimepunchMod.queueServerWork(5, () -> {
                                                    SonicultdetectionProcedure.execute(world, entity);
                                                    PrimepunchMod.queueServerWork(5, () -> {
                                                        SonicultdetectionProcedure.execute(world, entity);
                                                        PrimepunchMod.queueServerWork(15, () -> {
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
                                                                if (world instanceof Level) {
                                                                    Level _level = (Level)world;
                                                                    if (!_level.m_5776_()) {
                                                                        _level.m_5594_(null, BlockPos.m_274561_((double)x, (double)y, (double)z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("primepunch:sonicfinalslice")), SoundSource.HOSTILE, 1.0f, 1.0f);
                                                                    } else {
                                                                        _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("primepunch:sonicfinalslice")), SoundSource.HOSTILE, 1.0f, 1.0f, false);
                                                                    }
                                                                }
                                                                SonicultdetectionProcedure.execute(world, entity);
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
            if (((PrimepunchModVariables.PlayerVariables)entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)new PrimepunchModVariables.PlayerVariables())).fightingstyle.equals("limitbroken") && ((PrimepunchModVariables.PlayerVariables)entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)new PrimepunchModVariables.PlayerVariables())).styleselected == 1.0) {
                PrimepunchModVariables.PlayerVariables playerVariables6 = new PrimepunchModVariables.PlayerVariables();
                if (((PrimepunchModVariables.PlayerVariables)entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)playerVariables6)).fightstylecd5 < 0.0) {
                    LivingEntity _entity;
                    LivingEntity _entity11;
                    AbstractClientPlayer player;
                    double _setval = 300.0;
                    entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
                        capability.fightstylecd5 = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (world.m_5776_() && entity instanceof AbstractClientPlayer && (animation = (ModifierLayer)PlayerAnimationAccess.getPlayerAssociatedData((AbstractClientPlayer)(player = (AbstractClientPlayer)entity)).get(new ResourceLocation("primepunch", "player_animation"))) != null) {
                        animation.setAnimation((IAnimation)new KeyframeAnimationPlayer(PlayerAnimationRegistry.getAnimation((ResourceLocation)new ResourceLocation("primepunch", "srspunch"))));
                    }
                    if (entity instanceof LivingEntity && !(_entity11 = (LivingEntity)entity).m_9236_().m_5776_()) {
                        _entity11.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.STUNNED.get(), 100, 1, false, false));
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
                        LivingEntity _entity12 = (LivingEntity)_ent;
                        _entity12.f_20884_ = _entity12.m_146908_();
                        _entity12.f_20886_ = _entity12.m_146908_();
                    }
                    if (world instanceof Level) {
                        Level _level = (Level)world;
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
                        SewiouspunchProcedure.execute(world, entity);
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

