/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.advancements.Advancement
 *  net.minecraft.advancements.AdvancementProgress
 *  net.minecraft.commands.arguments.EntityAnchorArgument$Anchor
 *  net.minecraft.network.chat.Component
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.server.level.ServerLevel
 *  net.minecraft.server.level.ServerPlayer
 *  net.minecraft.world.effect.MobEffect
 *  net.minecraft.world.effect.MobEffectInstance
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.level.ItemLike
 *  net.minecraft.world.level.LevelAccessor
 *  net.minecraft.world.phys.Vec3
 */
package net.mcreator.primepunch.procedures;

import net.mcreator.primepunch.PrimepunchMod;
import net.mcreator.primepunch.entity.DoctorKusenoEntity;
import net.mcreator.primepunch.init.PrimepunchModItems;
import net.mcreator.primepunch.init.PrimepunchModMobEffects;
import net.mcreator.primepunch.network.PrimepunchModVariables;
import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.AdvancementProgress;
import net.minecraft.commands.arguments.EntityAnchorArgument;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.phys.Vec3;

public class DoctorKusenoRightClickedOnEntityProcedure {
    public static void execute(LevelAccessor world, Entity entity, Entity sourceentity) {
        LivingEntity _livEnt0;
        if (entity == null || sourceentity == null) {
            return;
        }
        if (!(entity instanceof LivingEntity) || !(_livEnt0 = (LivingEntity)entity).m_21023_((MobEffect)PrimepunchModMobEffects.STUNNED.get())) {
            if (((PrimepunchModVariables.PlayerVariables)sourceentity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)new PrimepunchModVariables.PlayerVariables())).racestyle.equals("cyborgv1")) {
                ServerPlayer _plr15;
                ServerPlayer _plr4;
                ServerPlayer _plr3;
                Player _playerHasItem;
                Player _playerHasItem2;
                if (sourceentity instanceof Player && (_playerHasItem2 = (Player)sourceentity).m_150109_().m_36063_(new ItemStack((ItemLike)PrimepunchModItems.CYBORG_CORE.get())) && sourceentity instanceof Player && (_playerHasItem = (Player)sourceentity).m_150109_().m_36063_(new ItemStack((ItemLike)PrimepunchModItems.CYBORG_SHARD.get())) && sourceentity instanceof ServerPlayer && (_plr3 = (ServerPlayer)sourceentity).m_9236_() instanceof ServerLevel && _plr3.m_8960_().m_135996_(_plr3.f_8924_.m_129889_().m_136041_(new ResourceLocation("primepunch:cyborg_training"))).m_8193_() && (!(sourceentity instanceof ServerPlayer) || !((_plr4 = (ServerPlayer)sourceentity).m_9236_() instanceof ServerLevel) || !_plr4.m_8960_().m_135996_(_plr4.f_8924_.m_129889_().m_136041_(new ResourceLocation("primepunch:cyborg_advancing"))).m_8193_())) {
                    LivingEntity _entity;
                    Player _player;
                    if (sourceentity instanceof Player && !(_player = (Player)sourceentity).m_9236_().m_5776_()) {
                        _player.m_5661_((Component)Component.m_237113_((String)"<DoctorKuseno> And.. there!"), false);
                    }
                    entity.m_7618_(EntityAnchorArgument.Anchor.EYES, new Vec3(sourceentity.m_20185_(), sourceentity.m_20186_(), sourceentity.m_20189_()));
                    if (entity instanceof DoctorKusenoEntity) {
                        ((DoctorKusenoEntity)entity).setAnimation("fix");
                    }
                    if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).m_9236_().m_5776_()) {
                        _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.STUNNED.get(), 100, 1, false, false));
                    }
                    PrimepunchMod.queueServerWork(40, () -> {
                        ServerPlayer _player;
                        if (sourceentity instanceof ServerPlayer) {
                            _player = (ServerPlayer)sourceentity;
                            Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("primepunch:cyborg_advancing"));
                            AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
                            if (!_ap.m_8193_()) {
                                for (String criteria : _ap.m_8219_()) {
                                    _player.m_8960_().m_135988_(_adv, criteria);
                                }
                            }
                        }
                        if (sourceentity instanceof Player && !(_player = (Player)sourceentity).m_9236_().m_5776_()) {
                            _player.m_5661_((Component)Component.m_237113_((String)"<DoctorKuseno> Well done, young cyborg."), false);
                        }
                        String _setval = "cyborgv2";
                        sourceentity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
                            capability.racestyle = _setval;
                            capability.syncPlayerVariables(sourceentity);
                        });
                        double _setval2 = ((PrimepunchModVariables.PlayerVariables)sourceentity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)new PrimepunchModVariables.PlayerVariables())).exp + 3000.0;
                        sourceentity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
                            capability.exp = _setval2;
                            capability.syncPlayerVariables(sourceentity);
                        });
                        PrimepunchModVariables.PlayerVariables playerVariables = new PrimepunchModVariables.PlayerVariables();
                        PrimepunchModVariables.PlayerVariables playerVariables2 = new PrimepunchModVariables.PlayerVariables();
                        if (((PrimepunchModVariables.PlayerVariables)sourceentity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)playerVariables)).exp >= ((PrimepunchModVariables.PlayerVariables)sourceentity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)playerVariables2)).expcap) {
                            while (true) {
                                PrimepunchModVariables.PlayerVariables playerVariables3 = new PrimepunchModVariables.PlayerVariables();
                                PrimepunchModVariables.PlayerVariables playerVariables4 = new PrimepunchModVariables.PlayerVariables();
                                if (!(((PrimepunchModVariables.PlayerVariables)sourceentity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)playerVariables3)).exp >= ((PrimepunchModVariables.PlayerVariables)sourceentity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)playerVariables4)).expcap)) break;
                                _setval2 = ((PrimepunchModVariables.PlayerVariables)sourceentity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)new PrimepunchModVariables.PlayerVariables())).exp - ((PrimepunchModVariables.PlayerVariables)sourceentity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)new PrimepunchModVariables.PlayerVariables())).expcap;
                                sourceentity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
                                    capability.exp = _setval2;
                                    capability.syncPlayerVariables(sourceentity);
                                });
                                _setval2 = ((PrimepunchModVariables.PlayerVariables)sourceentity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)new PrimepunchModVariables.PlayerVariables())).level + 1.0;
                                sourceentity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
                                    capability.level = _setval2;
                                    capability.syncPlayerVariables(sourceentity);
                                });
                                _setval2 = ((PrimepunchModVariables.PlayerVariables)sourceentity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)new PrimepunchModVariables.PlayerVariables())).statpoints + 2.0;
                                sourceentity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
                                    capability.statpoints = _setval2;
                                    capability.syncPlayerVariables(sourceentity);
                                });
                                _setval2 = ((PrimepunchModVariables.PlayerVariables)sourceentity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)new PrimepunchModVariables.PlayerVariables())).expcap + 20.0;
                                sourceentity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
                                    capability.expcap = _setval2;
                                    capability.syncPlayerVariables(sourceentity);
                                });
                            }
                        }
                    });
                } else if (!(sourceentity instanceof ServerPlayer && (_plr15 = (ServerPlayer)sourceentity).m_9236_() instanceof ServerLevel && _plr15.m_8960_().m_135996_(_plr15.f_8924_.m_129889_().m_136041_(new ResourceLocation("primepunch:cyborg_training"))).m_8193_())) {
                    LivingEntity _entity;
                    Player _player;
                    if (sourceentity instanceof Player && !(_player = (Player)sourceentity).m_9236_().m_5776_()) {
                        _player.m_5661_((Component)Component.m_237113_((String)"<DoctorKuseno> Why hello young cyborg."), false);
                    }
                    entity.m_7618_(EntityAnchorArgument.Anchor.EYES, new Vec3(sourceentity.m_20185_(), sourceentity.m_20186_(), sourceentity.m_20189_()));
                    if (entity instanceof DoctorKusenoEntity) {
                        ((DoctorKusenoEntity)entity).setAnimation("greeting");
                    }
                    if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).m_9236_().m_5776_()) {
                        _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.STUNNED.get(), 100, 1, false, false));
                    }
                    PrimepunchMod.queueServerWork(20, () -> {
                        Player _player;
                        if (sourceentity instanceof Player && !(_player = (Player)sourceentity).m_9236_().m_5776_()) {
                            _player.m_5661_((Component)Component.m_237113_((String)"<DoctorKuseno> I am Doctor Kuseno, an engineer and scientist."), false);
                        }
                        PrimepunchMod.queueServerWork(40, () -> {
                            Player _player;
                            if (sourceentity instanceof Player && !(_player = (Player)sourceentity).m_9236_().m_5776_()) {
                                _player.m_5661_((Component)Component.m_237113_((String)"<DoctorKuseno> It seems you could use some upgrades."), false);
                            }
                            PrimepunchMod.queueServerWork(20, () -> {
                                Player _player;
                                if (sourceentity instanceof Player && !(_player = (Player)sourceentity).m_9236_().m_5776_()) {
                                    _player.m_5661_((Component)Component.m_237113_((String)"<DoctorKuseno> Venture out and get me a cyborg core and a cyborg shard, then I can upgrade you."), false);
                                }
                                if (sourceentity instanceof ServerPlayer) {
                                    _player = (ServerPlayer)sourceentity;
                                    Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("primepunch:cyborg_training"));
                                    AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
                                    if (!_ap.m_8193_()) {
                                        for (String criteria : _ap.m_8219_()) {
                                            _player.m_8960_().m_135988_(_adv, criteria);
                                        }
                                    }
                                }
                                double _setval = ((PrimepunchModVariables.PlayerVariables)sourceentity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)new PrimepunchModVariables.PlayerVariables())).exp + 500.0;
                                sourceentity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
                                    capability.exp = _setval;
                                    capability.syncPlayerVariables(sourceentity);
                                });
                                PrimepunchModVariables.PlayerVariables playerVariables = new PrimepunchModVariables.PlayerVariables();
                                PrimepunchModVariables.PlayerVariables playerVariables2 = new PrimepunchModVariables.PlayerVariables();
                                if (((PrimepunchModVariables.PlayerVariables)sourceentity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)playerVariables)).exp >= ((PrimepunchModVariables.PlayerVariables)sourceentity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)playerVariables2)).expcap) {
                                    while (true) {
                                        PrimepunchModVariables.PlayerVariables playerVariables3 = new PrimepunchModVariables.PlayerVariables();
                                        PrimepunchModVariables.PlayerVariables playerVariables4 = new PrimepunchModVariables.PlayerVariables();
                                        if (!(((PrimepunchModVariables.PlayerVariables)sourceentity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)playerVariables3)).exp >= ((PrimepunchModVariables.PlayerVariables)sourceentity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)playerVariables4)).expcap)) break;
                                        _setval = ((PrimepunchModVariables.PlayerVariables)sourceentity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)new PrimepunchModVariables.PlayerVariables())).exp - ((PrimepunchModVariables.PlayerVariables)sourceentity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)new PrimepunchModVariables.PlayerVariables())).expcap;
                                        sourceentity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
                                            capability.exp = _setval;
                                            capability.syncPlayerVariables(sourceentity);
                                        });
                                        _setval = ((PrimepunchModVariables.PlayerVariables)sourceentity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)new PrimepunchModVariables.PlayerVariables())).level + 1.0;
                                        sourceentity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
                                            capability.level = _setval;
                                            capability.syncPlayerVariables(sourceentity);
                                        });
                                        _setval = ((PrimepunchModVariables.PlayerVariables)sourceentity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)new PrimepunchModVariables.PlayerVariables())).statpoints + 2.0;
                                        sourceentity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
                                            capability.statpoints = _setval;
                                            capability.syncPlayerVariables(sourceentity);
                                        });
                                        _setval = ((PrimepunchModVariables.PlayerVariables)sourceentity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)new PrimepunchModVariables.PlayerVariables())).expcap + 20.0;
                                        sourceentity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
                                            capability.expcap = _setval;
                                            capability.syncPlayerVariables(sourceentity);
                                        });
                                    }
                                }
                            });
                        });
                    });
                }
            } else if (((PrimepunchModVariables.PlayerVariables)sourceentity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)new PrimepunchModVariables.PlayerVariables())).racestyle.equals("cyborgv2")) {
                LivingEntity _entity;
                Player _player;
                if (sourceentity instanceof Player && !(_player = (Player)sourceentity).m_9236_().m_5776_()) {
                    _player.m_5661_((Component)Component.m_237113_((String)"<DoctorKuseno> What a fine cyborg you are."), false);
                }
                entity.m_7618_(EntityAnchorArgument.Anchor.EYES, new Vec3(sourceentity.m_20185_(), sourceentity.m_20186_(), sourceentity.m_20189_()));
                if (entity instanceof DoctorKusenoEntity) {
                    ((DoctorKusenoEntity)entity).setAnimation("dialogue");
                }
                if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).m_9236_().m_5776_()) {
                    _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.STUNNED.get(), 100, 1, false, false));
                }
            } else {
                LivingEntity _entity;
                Player _player;
                if (sourceentity instanceof Player && !(_player = (Player)sourceentity).m_9236_().m_5776_()) {
                    _player.m_5661_((Component)Component.m_237113_((String)"<DoctorKuseno> Good day."), false);
                }
                entity.m_7618_(EntityAnchorArgument.Anchor.EYES, new Vec3(sourceentity.m_20185_(), sourceentity.m_20186_(), sourceentity.m_20189_()));
                if (entity instanceof DoctorKusenoEntity) {
                    ((DoctorKusenoEntity)entity).setAnimation("dialogue");
                }
                if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).m_9236_().m_5776_()) {
                    _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.STUNNED.get(), 100, 1, false, false));
                }
            }
        }
    }
}

