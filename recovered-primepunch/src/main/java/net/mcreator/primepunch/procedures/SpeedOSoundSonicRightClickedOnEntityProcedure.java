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
 *  net.minecraft.world.Container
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
import net.minecraft.world.Container;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.phys.Vec3;

public class SpeedOSoundSonicRightClickedOnEntityProcedure {
    public static void execute(LevelAccessor world, Entity entity, Entity sourceentity) {
        LivingEntity _livEnt0;
        if (entity == null || sourceentity == null) {
            return;
        }
        if (!(entity instanceof LivingEntity) || !(_livEnt0 = (LivingEntity)entity).m_21023_((MobEffect)PrimepunchModMobEffects.STUNNED.get())) {
            if (!((PrimepunchModVariables.PlayerVariables)sourceentity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)new PrimepunchModVariables.PlayerVariables())).fightingstyle.equals("sonic")) {
                ServerPlayer _plr13;
                ServerPlayer _plr2;
                Player _playerHasItem;
                if (sourceentity instanceof Player && (_playerHasItem = (Player)sourceentity).m_150109_().m_36063_(new ItemStack((ItemLike)PrimepunchModItems.MONSTER_CELL.get())) && sourceentity instanceof ServerPlayer && (_plr2 = (ServerPlayer)sourceentity).m_9236_() instanceof ServerLevel && _plr2.m_8960_().m_135996_(_plr2.f_8924_.m_129889_().m_136041_(new ResourceLocation("primepunch:ninja_training"))).m_8193_()) {
                    LivingEntity _entity;
                    Player _player;
                    if (sourceentity instanceof Player) {
                        _player = (Player)sourceentity;
                        ItemStack _stktoremove = new ItemStack((ItemLike)PrimepunchModItems.MONSTER_CELL.get());
                        _player.m_150109_().m_36022_(p -> _stktoremove.m_41720_() == p.m_41720_(), 1, (Container)_player.f_36095_.m_39730_());
                    }
                    if (sourceentity instanceof Player && !(_player = (Player)sourceentity).m_9236_().m_5776_()) {
                        _player.m_5661_((Component)Component.m_237113_((String)"<SpeedOSoundSonic> YES!!"), false);
                    }
                    entity.m_7618_(EntityAnchorArgument.Anchor.EYES, new Vec3(sourceentity.m_20185_(), sourceentity.m_20186_(), sourceentity.m_20189_()));
                    if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).m_9236_().m_5776_()) {
                        _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.STUNNED.get(), 100, 1, false, false));
                    }
                    PrimepunchMod.queueServerWork(40, () -> {
                        ServerPlayer _player;
                        String _setval = "sonic";
                        sourceentity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
                            capability.fightingstyle = _setval;
                            capability.syncPlayerVariables(sourceentity);
                        });
                        if (sourceentity instanceof ServerPlayer) {
                            _player = (ServerPlayer)sourceentity;
                            Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("primepunch:ninja_advancing"));
                            AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
                            if (!_ap.m_8193_()) {
                                for (String criteria : _ap.m_8219_()) {
                                    _player.m_8960_().m_135988_(_adv, criteria);
                                }
                            }
                        }
                        if (sourceentity instanceof Player && !(_player = (Player)sourceentity).m_9236_().m_5776_()) {
                            _player.m_5661_((Component)Component.m_237113_((String)"<SpeedOSoundSonic> I mean.. Good job... Thanks.."), false);
                        }
                        double _setval2 = ((PrimepunchModVariables.PlayerVariables)sourceentity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)new PrimepunchModVariables.PlayerVariables())).exp + 1000.0;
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
                } else if (!(sourceentity instanceof ServerPlayer && (_plr13 = (ServerPlayer)sourceentity).m_9236_() instanceof ServerLevel && _plr13.m_8960_().m_135996_(_plr13.f_8924_.m_129889_().m_136041_(new ResourceLocation("primepunch:ninja_training"))).m_8193_())) {
                    LivingEntity _entity;
                    Player _player;
                    if (sourceentity instanceof Player && !(_player = (Player)sourceentity).m_9236_().m_5776_()) {
                        _player.m_5661_((Component)Component.m_237113_((String)"<SpeedOSoundSonic> ?"), false);
                    }
                    entity.m_7618_(EntityAnchorArgument.Anchor.EYES, new Vec3(sourceentity.m_20185_(), sourceentity.m_20186_(), sourceentity.m_20189_()));
                    if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).m_9236_().m_5776_()) {
                        _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.STUNNED.get(), 100, 1, false, false));
                    }
                    PrimepunchMod.queueServerWork(20, () -> {
                        Player _player;
                        if (sourceentity instanceof Player && !(_player = (Player)sourceentity).m_9236_().m_5776_()) {
                            _player.m_5661_((Component)Component.m_237113_((String)"<SpeedOSoundSonic> You? A ninja?"), false);
                        }
                        PrimepunchMod.queueServerWork(40, () -> {
                            Player _player;
                            if (sourceentity instanceof Player && !(_player = (Player)sourceentity).m_9236_().m_5776_()) {
                                _player.m_5661_((Component)Component.m_237113_((String)"<SpeedOSoundSonic> HAH!... well.."), false);
                            }
                            PrimepunchMod.queueServerWork(20, () -> {
                                Player _player;
                                if (sourceentity instanceof Player && !(_player = (Player)sourceentity).m_9236_().m_5776_()) {
                                    _player.m_5661_((Component)Component.m_237113_((String)"<SpeedOSoundSonic> I do need to beat saitama.. I could use a monster cell.."), false);
                                }
                                if (sourceentity instanceof ServerPlayer) {
                                    _player = (ServerPlayer)sourceentity;
                                    Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("primepunch:ninja_training"));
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
            } else if (((PrimepunchModVariables.PlayerVariables)sourceentity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)new PrimepunchModVariables.PlayerVariables())).fightingstyle.equals("sonic")) {
                LivingEntity _entity;
                Player _player;
                if (sourceentity instanceof Player && !(_player = (Player)sourceentity).m_9236_().m_5776_()) {
                    _player.m_5661_((Component)Component.m_237113_((String)"<SpeedOSoundSonic> ...?"), false);
                }
                entity.m_7618_(EntityAnchorArgument.Anchor.EYES, new Vec3(sourceentity.m_20185_(), sourceentity.m_20186_(), sourceentity.m_20189_()));
                if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).m_9236_().m_5776_()) {
                    _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.STUNNED.get(), 100, 1, false, false));
                }
            } else {
                LivingEntity _entity;
                Player _player;
                if (sourceentity instanceof Player && !(_player = (Player)sourceentity).m_9236_().m_5776_()) {
                    _player.m_5661_((Component)Component.m_237113_((String)"<SpeedOSoundSonic> ..What do you want?"), false);
                }
                entity.m_7618_(EntityAnchorArgument.Anchor.EYES, new Vec3(sourceentity.m_20185_(), sourceentity.m_20186_(), sourceentity.m_20189_()));
                if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).m_9236_().m_5776_()) {
                    _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.STUNNED.get(), 100, 1, false, false));
                }
            }
        }
    }
}

