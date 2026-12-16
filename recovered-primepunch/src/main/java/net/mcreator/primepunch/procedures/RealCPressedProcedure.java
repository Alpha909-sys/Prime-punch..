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

import dev.kosmx.playerAnim.api.layered.IAnimation;
import dev.kosmx.playerAnim.api.layered.KeyframeAnimationPlayer;
import dev.kosmx.playerAnim.api.layered.ModifierLayer;
import dev.kosmx.playerAnim.minecraftApi.PlayerAnimationAccess;
import dev.kosmx.playerAnim.minecraftApi.PlayerAnimationRegistry;
import java.util.Comparator;
import java.util.List;
import net.mcreator.primepunch.PrimepunchMod;
import net.mcreator.primepunch.entity.SonicshurikenEntity;
import net.mcreator.primepunch.init.PrimepunchModEntities;
import net.mcreator.primepunch.init.PrimepunchModMobEffects;
import net.mcreator.primepunch.init.PrimepunchModParticleTypes;
import net.mcreator.primepunch.network.PrimepunchModVariables;
import net.mcreator.primepunch.procedures.SequenceSmashProcedure;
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
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.registries.ForgeRegistries;

public class RealCPressedProcedure {
    public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
        LivingEntity _livEnt0;
        if (entity == null) {
            return;
        }
        PrimepunchModVariables.PlayerVariables playerVariables = new PrimepunchModVariables.PlayerVariables();
        if (!(!(((PrimepunchModVariables.PlayerVariables)entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)playerVariables)).level > 9.0) || entity instanceof LivingEntity && (_livEnt0 = (LivingEntity)entity).m_21023_((MobEffect)PrimepunchModMobEffects.STUNNED.get()))) {
            ServerLevel _level;
            LivingEntity _entity;
            List<Entity> _entfound;
            Vec3 _center;
            Entity entityToSpawn;
            ModifierLayer animation;
            if (((PrimepunchModVariables.PlayerVariables)entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)new PrimepunchModVariables.PlayerVariables())).racestyle.equals("humanv2") && ((PrimepunchModVariables.PlayerVariables)entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)new PrimepunchModVariables.PlayerVariables())).styleselected == 0.0) {
                PrimepunchModVariables.PlayerVariables playerVariables2 = new PrimepunchModVariables.PlayerVariables();
                if (((PrimepunchModVariables.PlayerVariables)entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)playerVariables2)).racecd3 < 0.0) {
                    LivingEntity _entity2;
                    LivingEntity _entity3;
                    LivingEntity _entity4;
                    LivingEntity _entity5;
                    LivingEntity _entity6;
                    AbstractClientPlayer player;
                    double _setval = 10.0;
                    entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
                        capability.racecd3 = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (world.m_5776_() && entity instanceof AbstractClientPlayer && (animation = (ModifierLayer)PlayerAnimationAccess.getPlayerAssociatedData((AbstractClientPlayer)(player = (AbstractClientPlayer)entity)).get(new ResourceLocation("primepunch", "player_animation"))) != null) {
                        animation.setAnimation((IAnimation)new KeyframeAnimationPlayer(PlayerAnimationRegistry.getAnimation((ResourceLocation)new ResourceLocation("primepunch", "slam"))));
                    }
                    if (entity instanceof LivingEntity && !(_entity6 = (LivingEntity)entity).m_9236_().m_5776_()) {
                        _entity6.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.STUNNED.get(), 20, 1, false, false));
                    }
                    if (entity instanceof LivingEntity && !(_entity5 = (LivingEntity)entity).m_9236_().m_5776_()) {
                        _entity5.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.STAYSTILL.get(), 20, 1, false, false));
                    }
                    if (entity instanceof LivingEntity && !(_entity4 = (LivingEntity)entity).m_9236_().m_5776_()) {
                        _entity4.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.SMOKEKABOOMEY.get(), 5, 1, false, false));
                    }
                    if (entity instanceof LivingEntity && !(_entity3 = (LivingEntity)entity).m_9236_().m_5776_()) {
                        _entity3.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.USINGMOVE.get(), 2, 1, false, false));
                    }
                    if (world instanceof ServerLevel) {
                        ServerLevel _level2 = (ServerLevel)world;
                        entityToSpawn = ((EntityType)PrimepunchModEntities.SLAM_VFX.get()).m_262496_(_level2, BlockPos.m_274561_((double)x, (double)y, (double)z), MobSpawnType.MOB_SUMMONED);
                        if (entityToSpawn != null) {
                            entityToSpawn.m_146922_(world.m_213780_().m_188501_() * 360.0f);
                        }
                    }
                    if (world instanceof Level) {
                        Level _level3 = (Level)world;
                        if (!_level3.m_5776_()) {
                            _level3.m_5594_(null, BlockPos.m_274561_((double)x, (double)y, (double)z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("primepunch:hardpunch")), SoundSource.HOSTILE, 1.0f, 1.0f);
                        } else {
                            _level3.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("primepunch:hardpunch")), SoundSource.HOSTILE, 1.0f, 1.0f, false);
                        }
                    }
                    if (entity instanceof LivingEntity && !(_entity2 = (LivingEntity)entity).m_9236_().m_5776_()) {
                        _entity2.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.CLASH.get(), 4, 1, false, false));
                    }
                    _center = new Vec3(x, y, z);
                    _entfound = world.m_6443_(Entity.class, new AABB(_center, _center).m_82400_(4.5), e -> true).stream().sorted(Comparator.comparingDouble(_entcnd -> _entcnd.m_20238_(_center))).toList();
                    for (Entity entityiterator : _entfound) {
                        LivingEntity _livEnt10;
                        if (entityiterator == entity || entityiterator instanceof LivingEntity && (_livEnt10 = (LivingEntity)entityiterator).m_21023_((MobEffect)PrimepunchModMobEffects.VFXEFFECT.get()) || !entityiterator.m_6084_()) continue;
                        entityiterator.m_6469_(new DamageSource((Holder)world.m_9598_().m_175515_(Registries.f_268580_).m_246971_(DamageTypes.f_268585_), entity), (float)(4.0 + ((PrimepunchModVariables.PlayerVariables)entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)new PrimepunchModVariables.PlayerVariables())).strengthstat));
                        if (entityiterator instanceof LivingEntity && !(_entity = (LivingEntity)entityiterator).m_9236_().m_5776_()) {
                            _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.DOWNEFFECT_2.get(), 1, 1, false, false));
                        }
                        PrimepunchMod.queueServerWork(1, () -> {
                            LivingEntity _entity;
                            entityiterator.getPersistentData().m_128379_("nofalldamage", true);
                            if (entityiterator instanceof LivingEntity && !(_entity = (LivingEntity)entityiterator).m_9236_().m_5776_()) {
                                _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.FALL.get(), 200, 1, false, false));
                            }
                            if (entityiterator instanceof LivingEntity && !(_entity = (LivingEntity)entityiterator).m_9236_().m_5776_()) {
                                _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.IFRAME.get(), 20, 1, false, false));
                            }
                        });
                        if (!(entityiterator instanceof LivingEntity) || (_entity = (LivingEntity)entityiterator).m_9236_().m_5776_()) continue;
                        _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.STUNNED.get(), 20, 1, false, false));
                    }
                    entity.getPersistentData().m_128379_("nofalldamage", true);
                    if (world.m_8055_(BlockPos.m_274561_((double)x, (double)(y - 1.0), (double)z)).m_60815_()) {
                        LivingEntity _entity7;
                        if (entity instanceof LivingEntity && !(_entity7 = (LivingEntity)entity).m_9236_().m_5776_()) {
                            _entity7.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.IFRAME.get(), 4, 1, false, false));
                        }
                        if (entity instanceof LivingEntity && !(_entity7 = (LivingEntity)entity).m_9236_().m_5776_()) {
                            _entity7.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.CLASH.get(), 4, 1, false, false));
                        }
                        SequenceSmashProcedure.execute(world, x, y, z, entity);
                        if (world instanceof Level && !(_level = (Level)world).m_5776_()) {
                            _level.m_254849_(null, x, y, z, 3.0f, Level.ExplosionInteraction.BLOCK);
                        }
                        if (world instanceof ServerLevel) {
                            _level = (ServerLevel)world;
                            _level.m_8767_((ParticleOptions)((SimpleParticleType)PrimepunchModParticleTypes.ROCKPARTICLES.get()), x, y, z, 30, 0.0, 0.0, 0.0, 1.0);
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
                    }
                }
            }
            if (((PrimepunchModVariables.PlayerVariables)entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)new PrimepunchModVariables.PlayerVariables())).racestyle.equals("esperv2") && ((PrimepunchModVariables.PlayerVariables)entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)new PrimepunchModVariables.PlayerVariables())).styleselected == 0.0) {
                PrimepunchModVariables.PlayerVariables playerVariables3 = new PrimepunchModVariables.PlayerVariables();
                if (((PrimepunchModVariables.PlayerVariables)entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)playerVariables3)).racecd3 < 0.0) {
                    LivingEntity _entity8;
                    LivingEntity _entity9;
                    LivingEntity _entity10;
                    AbstractClientPlayer player;
                    double _setval = 15.0;
                    entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
                        capability.racecd3 = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (world.m_5776_() && entity instanceof AbstractClientPlayer && (animation = (ModifierLayer)PlayerAnimationAccess.getPlayerAssociatedData((AbstractClientPlayer)(player = (AbstractClientPlayer)entity)).get(new ResourceLocation("primepunch", "player_animation"))) != null) {
                        animation.setAnimation((IAnimation)new KeyframeAnimationPlayer(PlayerAnimationRegistry.getAnimation((ResourceLocation)new ResourceLocation("primepunch", "espercombo"))));
                    }
                    if (entity instanceof LivingEntity && !(_entity10 = (LivingEntity)entity).m_9236_().m_5776_()) {
                        _entity10.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.STUNNED.get(), 60, 1, false, false));
                    }
                    if (entity instanceof LivingEntity && !(_entity9 = (LivingEntity)entity).m_9236_().m_5776_()) {
                        _entity9.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.ESPER.get(), 60, 1, false, false));
                    }
                    if (world instanceof Level) {
                        Level _level4 = (Level)world;
                        if (!_level4.m_5776_()) {
                            _level4.m_5594_(null, BlockPos.m_274561_((double)x, (double)y, (double)z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("primepunch:esperpush")), SoundSource.HOSTILE, 1.0f, 1.0f);
                        } else {
                            _level4.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("primepunch:esperpush")), SoundSource.HOSTILE, 1.0f, 1.0f, false);
                        }
                    }
                    if (entity instanceof LivingEntity && !(_entity8 = (LivingEntity)entity).m_9236_().m_5776_()) {
                        _entity8.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.CLASH.get(), 4, 1, false, false));
                    }
                    _center = new Vec3(x, y, z);
                    _entfound = world.m_6443_(Entity.class, new AABB(_center, _center).m_82400_(7.5), e -> true).stream().sorted(Comparator.comparingDouble(_entcnd -> _entcnd.m_20238_(_center))).toList();
                    for (Entity entityiterator : _entfound) {
                        LivingEntity _livEnt36;
                        if (entityiterator == entity || entityiterator instanceof LivingEntity && (_livEnt36 = (LivingEntity)entityiterator).m_21023_((MobEffect)PrimepunchModMobEffects.VFXEFFECT.get()) || !entityiterator.m_6084_() || entity instanceof ItemEntity) continue;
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
                        Entity _ent = entityiterator;
                        _ent.m_146922_(entity.m_146908_() + 180.0f);
                        _ent.m_146926_(entity.m_146909_());
                        _ent.m_5618_(_ent.m_146908_());
                        _ent.m_5616_(_ent.m_146908_());
                        _ent.f_19859_ = _ent.m_146908_();
                        _ent.f_19860_ = _ent.m_146909_();
                        if (_ent instanceof LivingEntity) {
                            LivingEntity _entity11 = (LivingEntity)_ent;
                            _entity11.f_20884_ = _entity11.m_146908_();
                            _entity11.f_20886_ = _entity11.m_146908_();
                        }
                        PrimepunchMod.queueServerWork(1, () -> {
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
                                Level _level;
                                LivingEntity _entity;
                                entityiterator.m_6469_(new DamageSource((Holder)world.m_9598_().m_175515_(Registries.f_268580_).m_246971_(DamageTypes.f_268585_), entity), (float)(6.0 + ((PrimepunchModVariables.PlayerVariables)entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)new PrimepunchModVariables.PlayerVariables())).strengthstat));
                                if (entityiterator instanceof LivingEntity && !(_entity = (LivingEntity)entityiterator).m_9236_().m_5776_()) {
                                    _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.SMOKEKABOOMEY.get(), 2, 1, false, false));
                                }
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
                                if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).m_9236_().m_5776_()) {
                                    _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.IFRAME.get(), 10, 1, false, false));
                                }
                                PrimepunchMod.queueServerWork(1, () -> {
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
                                });
                            });
                        });
                    }
                    if (world instanceof ServerLevel) {
                        _level = (ServerLevel)world;
                        entityToSpawn = ((EntityType)PrimepunchModEntities.ESPERVFX.get()).m_262496_(_level, BlockPos.m_274561_((double)x, (double)y, (double)z), MobSpawnType.MOB_SUMMONED);
                        if (entityToSpawn != null) {
                            entityToSpawn.m_146922_(world.m_213780_().m_188501_() * 360.0f);
                        }
                    }
                }
            }
            if (((PrimepunchModVariables.PlayerVariables)entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)new PrimepunchModVariables.PlayerVariables())).racestyle.equals("cyborgv2") && ((PrimepunchModVariables.PlayerVariables)entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)new PrimepunchModVariables.PlayerVariables())).styleselected == 0.0) {
                PrimepunchModVariables.PlayerVariables playerVariables4 = new PrimepunchModVariables.PlayerVariables();
                if (((PrimepunchModVariables.PlayerVariables)entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)playerVariables4)).racecd3 < 0.0) {
                    LivingEntity _entity12;
                    LivingEntity _entity13;
                    AbstractClientPlayer player;
                    double _setval = 20.0;
                    entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
                        capability.racecd3 = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (world.m_5776_() && entity instanceof AbstractClientPlayer && (animation = (ModifierLayer)PlayerAnimationAccess.getPlayerAssociatedData((AbstractClientPlayer)(player = (AbstractClientPlayer)entity)).get(new ResourceLocation("primepunch", "player_animation"))) != null) {
                        animation.setAnimation((IAnimation)new KeyframeAnimationPlayer(PlayerAnimationRegistry.getAnimation((ResourceLocation)new ResourceLocation("primepunch", "cyborgthunderkick"))));
                    }
                    if (entity instanceof LivingEntity && !(_entity13 = (LivingEntity)entity).m_9236_().m_5776_()) {
                        _entity13.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.STUNNED.get(), 70, 1, false, false));
                    }
                    if (entity instanceof LivingEntity && !(_entity12 = (LivingEntity)entity).m_9236_().m_5776_()) {
                        _entity12.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.USINGMOVE.get(), 2, 1, false, false));
                    }
                    if (world instanceof ServerLevel) {
                        ServerLevel _level5 = (ServerLevel)world;
                        entityToSpawn = ((EntityType)PrimepunchModEntities.CYBORGTHUNDERKICK.get()).m_262496_(_level5, BlockPos.m_274561_((double)x, (double)y, (double)z), MobSpawnType.MOB_SUMMONED);
                        if (entityToSpawn != null) {
                            entityToSpawn.m_146922_(world.m_213780_().m_188501_() * 360.0f);
                        }
                    }
                    if (world instanceof Level) {
                        Level _level6 = (Level)world;
                        if (!_level6.m_5776_()) {
                            _level6.m_5594_(null, BlockPos.m_274561_((double)x, (double)y, (double)z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("primepunch:cyborgthunderkick")), SoundSource.HOSTILE, 1.0f, 1.0f);
                        } else {
                            _level6.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("primepunch:cyborgthunderkick")), SoundSource.HOSTILE, 1.0f, 1.0f, false);
                        }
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
                            LivingEntity _entity;
                            if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).m_9236_().m_5776_()) {
                                _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.CLASH.get(), 4, 1, false, false));
                            }
                            Vec3 _center = new Vec3((double)entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0f), entity.m_20299_(1.0f).m_82549_(entity.m_20252_(1.0f).m_82490_(3.0)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123341_(), (double)entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0f), entity.m_20299_(1.0f).m_82549_(entity.m_20252_(1.0f).m_82490_(3.0)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123342_(), (double)entity.m_9236_().m_45547_(new ClipContext(entity.m_20299_(1.0f), entity.m_20299_(1.0f).m_82549_(entity.m_20252_(1.0f).m_82490_(3.0)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).m_82425_().m_123343_());
                            List<Entity> _entfound = world.m_6443_(Entity.class, new AABB(_center, _center).m_82400_(3.5), e -> true).stream().sorted(Comparator.comparingDouble(_entcnd -> _entcnd.m_20238_(_center))).toList();
                            for (Entity entityiterator : _entfound) {
                                LivingEntity _entity2;
                                LivingEntity _livEnt106;
                                if (entityiterator == entity || entityiterator instanceof LivingEntity && (_livEnt106 = (LivingEntity)entityiterator).m_21023_((MobEffect)PrimepunchModMobEffects.VFXEFFECT.get()) || !entityiterator.m_6084_() || entity instanceof ItemEntity) continue;
                                entityiterator.m_6469_(new DamageSource((Holder)world.m_9598_().m_175515_(Registries.f_268580_).m_246971_(DamageTypes.f_268585_), entity), (float)(2.0 + ((PrimepunchModVariables.PlayerVariables)entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)new PrimepunchModVariables.PlayerVariables())).smallstrengthstat));
                                if (entityiterator instanceof LivingEntity && !(_entity2 = (LivingEntity)entityiterator).m_9236_().m_5776_()) {
                                    _entity2.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.STUNNED.get(), 20, 1, false, false));
                                }
                                if (entityiterator instanceof LivingEntity && !(_entity2 = (LivingEntity)entityiterator).m_9236_().m_5776_()) {
                                    _entity2.m_7292_(new MobEffectInstance(MobEffects.f_19597_, 20, 1, false, false));
                                }
                                if (!(entityiterator instanceof LivingEntity) || (_entity2 = (LivingEntity)entityiterator).m_9236_().m_5776_()) continue;
                                _entity2.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.KNOCKBACKEFFECT_2.get(), 1, 1, false, false));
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
                                        if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).m_9236_().m_5776_()) {
                                            _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.CYBORGLIGHTNING.get(), 20, 1, false, false));
                                        }
                                        PrimepunchMod.queueServerWork(15, () -> {
                                            LivingEntity _entity;
                                            if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).m_9236_().m_5776_()) {
                                                _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.DOWNEFFECT_2.get(), 1, 1, false, false));
                                            }
                                            entity.getPersistentData().m_128379_("nofalldamage", true);
                                            if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).m_9236_().m_5776_()) {
                                                _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.IFRAME.get(), 25, 1, false, false));
                                            }
                                            PrimepunchMod.queueServerWork(10, () -> {
                                                LivingEntity _entity;
                                                if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).m_9236_().m_5776_()) {
                                                    _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.IFRAME.get(), 5, 1, false, false));
                                                }
                                                Vec3 _center = new Vec3(entity.m_20185_(), entity.m_20186_(), entity.m_20189_());
                                                List<Entity> _entfound = world.m_6443_(Entity.class, new AABB(_center, _center).m_82400_(10.0), e -> true).stream().sorted(Comparator.comparingDouble(_entcnd -> _entcnd.m_20238_(_center))).toList();
                                                for (Entity entityiterator : _entfound) {
                                                    LivingEntity _livEnt145;
                                                    if (entityiterator == entity || entityiterator instanceof LivingEntity && (_livEnt145 = (LivingEntity)entityiterator).m_21023_((MobEffect)PrimepunchModMobEffects.VFXEFFECT.get()) || !entityiterator.m_6084_() || entity instanceof ItemEntity) continue;
                                                    entityiterator.m_6469_(new DamageSource((Holder)world.m_9598_().m_175515_(Registries.f_268580_).m_246971_(DamageTypes.f_268585_), entity), (float)(5.0 + ((PrimepunchModVariables.PlayerVariables)entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)new PrimepunchModVariables.PlayerVariables())).bigstrengthstat));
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
                                                    if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).m_9236_().m_5776_()) {
                                                        _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.SMOKEKABOOMEY.get(), 4, 1, false, false));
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
            }
            if (((PrimepunchModVariables.PlayerVariables)entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)new PrimepunchModVariables.PlayerVariables())).fightingstyle.equals("sonic") && ((PrimepunchModVariables.PlayerVariables)entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)new PrimepunchModVariables.PlayerVariables())).styleselected == 1.0) {
                PrimepunchModVariables.PlayerVariables playerVariables5 = new PrimepunchModVariables.PlayerVariables();
                if (((PrimepunchModVariables.PlayerVariables)entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)playerVariables5)).fightstylecd3 < 0.0) {
                    LivingEntity _entity14;
                    AbstractClientPlayer player;
                    double _setval = 20.0;
                    entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
                        capability.fightstylecd3 = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (world.m_5776_() && entity instanceof AbstractClientPlayer && (animation = (ModifierLayer)PlayerAnimationAccess.getPlayerAssociatedData((AbstractClientPlayer)(player = (AbstractClientPlayer)entity)).get(new ResourceLocation("primepunch", "player_animation"))) != null) {
                        animation.setAnimation((IAnimation)new KeyframeAnimationPlayer(PlayerAnimationRegistry.getAnimation((ResourceLocation)new ResourceLocation("primepunch", "shurikens"))));
                    }
                    if (entity instanceof LivingEntity && !(_entity14 = (LivingEntity)entity).m_9236_().m_5776_()) {
                        _entity14.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.STUNNED.get(), 10, 1, false, false));
                    }
                    PrimepunchMod.queueServerWork(1, () -> {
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
                            }.getArrow(projectileLevel, entity, (float)(3.0 + ((PrimepunchModVariables.PlayerVariables)entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)new PrimepunchModVariables.PlayerVariables())).smallstrengthstat), 0);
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
                                }.getArrow(projectileLevel, entity, (float)(3.0 + ((PrimepunchModVariables.PlayerVariables)entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)new PrimepunchModVariables.PlayerVariables())).smallstrengthstat), 0);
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
                                    }.getArrow(projectileLevel, entity, (float)(3.0 + ((PrimepunchModVariables.PlayerVariables)entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)new PrimepunchModVariables.PlayerVariables())).smallstrengthstat), 0);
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
                            });
                        });
                    });
                }
            }
            if (((PrimepunchModVariables.PlayerVariables)entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)new PrimepunchModVariables.PlayerVariables())).fightingstyle.equals("limitbroken") && ((PrimepunchModVariables.PlayerVariables)entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)new PrimepunchModVariables.PlayerVariables())).styleselected == 1.0) {
                PrimepunchModVariables.PlayerVariables playerVariables6 = new PrimepunchModVariables.PlayerVariables();
                if (((PrimepunchModVariables.PlayerVariables)entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)playerVariables6)).fightstylecd3 < 0.0) {
                    LivingEntity _entity15;
                    LivingEntity _entity16;
                    LivingEntity _entity17;
                    AbstractClientPlayer player;
                    double _setval = 20.0;
                    entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
                        capability.fightstylecd3 = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (world.m_5776_() && entity instanceof AbstractClientPlayer && (animation = (ModifierLayer)PlayerAnimationAccess.getPlayerAssociatedData((AbstractClientPlayer)(player = (AbstractClientPlayer)entity)).get(new ResourceLocation("primepunch", "player_animation"))) != null) {
                        animation.setAnimation((IAnimation)new KeyframeAnimationPlayer(PlayerAnimationRegistry.getAnimation((ResourceLocation)new ResourceLocation("primepunch", "seriouscrack"))));
                    }
                    if (entity instanceof LivingEntity && !(_entity17 = (LivingEntity)entity).m_9236_().m_5776_()) {
                        _entity17.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.STUNNED.get(), 20, 1, false, false));
                    }
                    if (entity instanceof LivingEntity && !(_entity16 = (LivingEntity)entity).m_9236_().m_5776_()) {
                        _entity16.m_7292_(new MobEffectInstance(MobEffects.f_19597_, 20, 5, false, false));
                    }
                    if (entity instanceof LivingEntity && !(_entity15 = (LivingEntity)entity).m_9236_().m_5776_()) {
                        _entity15.m_7292_(new MobEffectInstance(MobEffects.f_19610_, 20, 5, false, false));
                    }
                    PrimepunchMod.queueServerWork(20, () -> {
                        LivingEntity _entity;
                        Level _level;
                        if (world instanceof Level) {
                            _level = (Level)world;
                            if (!_level.m_5776_()) {
                                _level.m_5594_(null, BlockPos.m_274561_((double)x, (double)y, (double)z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("primepunch:opmknuckle")), SoundSource.HOSTILE, 1.0f, 1.0f);
                            } else {
                                _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("primepunch:opmknuckle")), SoundSource.HOSTILE, 1.0f, 1.0f, false);
                            }
                        }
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
            }
        }
    }
}

