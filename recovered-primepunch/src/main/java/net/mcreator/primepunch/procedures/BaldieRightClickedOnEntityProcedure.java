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

public class BaldieRightClickedOnEntityProcedure {
    public static void execute(LevelAccessor world, Entity entity, Entity sourceentity) {
        LivingEntity _livEnt0;
        if (entity == null || sourceentity == null) {
            return;
        }
        if (!(entity instanceof LivingEntity) || !(_livEnt0 = (LivingEntity)entity).m_21023_((MobEffect)PrimepunchModMobEffects.STUNNED.get())) {
            if (((PrimepunchModVariables.PlayerVariables)sourceentity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)new PrimepunchModVariables.PlayerVariables())).racestyle.equals("humanv1")) {
                ServerPlayer _plr32;
                ServerPlayer _plr16;
                ServerPlayer _plr15;
                Player _playerHasItem;
                ServerPlayer _plr3;
                ServerPlayer _plr2;
                Player _playerHasItem2;
                if (sourceentity instanceof Player && (_playerHasItem2 = (Player)sourceentity).m_150109_().m_36063_(new ItemStack((ItemLike)PrimepunchModItems.MONSTER_CELL.get())) && sourceentity instanceof ServerPlayer && (_plr2 = (ServerPlayer)sourceentity).m_9236_() instanceof ServerLevel && _plr2.m_8960_().m_135996_(_plr2.f_8924_.m_129889_().m_136041_(new ResourceLocation("primepunch:human_training"))).m_8193_() && sourceentity instanceof ServerPlayer && (_plr3 = (ServerPlayer)sourceentity).m_9236_() instanceof ServerLevel && _plr3.m_8960_().m_135996_(_plr3.f_8924_.m_129889_().m_136041_(new ResourceLocation("primepunch:human_progressing"))).m_8193_()) {
                    LivingEntity _entity;
                    Player _player;
                    if (sourceentity instanceof Player) {
                        _player = (Player)sourceentity;
                        ItemStack _stktoremove = new ItemStack((ItemLike)PrimepunchModItems.MONSTER_CELL.get());
                        _player.m_150109_().m_36022_(p -> _stktoremove.m_41720_() == p.m_41720_(), 1, (Container)_player.f_36095_.m_39730_());
                    }
                    if (sourceentity instanceof Player && !(_player = (Player)sourceentity).m_9236_().m_5776_()) {
                        _player.m_5661_((Component)Component.m_237113_((String)"<Saitama> Woah."), false);
                    }
                    entity.m_7618_(EntityAnchorArgument.Anchor.EYES, new Vec3(sourceentity.m_20185_(), sourceentity.m_20186_(), sourceentity.m_20189_()));
                    if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).m_9236_().m_5776_()) {
                        _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.STUNNED.get(), 100, 1, false, false));
                    }
                    PrimepunchMod.queueServerWork(40, () -> {
                        ServerPlayer _player;
                        if (sourceentity instanceof ServerPlayer) {
                            _player = (ServerPlayer)sourceentity;
                            Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("primepunch:human_advancing"));
                            AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
                            if (!_ap.m_8193_()) {
                                for (String criteria : _ap.m_8219_()) {
                                    _player.m_8960_().m_135988_(_adv, criteria);
                                }
                            }
                        }
                        if (sourceentity instanceof Player && !(_player = (Player)sourceentity).m_9236_().m_5776_()) {
                            _player.m_5661_((Component)Component.m_237113_((String)"<Saitama> Hey, nice work."), false);
                        }
                        String _setval = "humanv2";
                        sourceentity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
                            capability.racestyle = _setval;
                            capability.syncPlayerVariables(sourceentity);
                        });
                        double _setval2 = ((PrimepunchModVariables.PlayerVariables)sourceentity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)new PrimepunchModVariables.PlayerVariables())).exp + 2000.0;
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
                } else if (sourceentity instanceof Player && (_playerHasItem = (Player)sourceentity).m_150109_().m_36063_(new ItemStack((ItemLike)PrimepunchModItems.MONEY.get())) && sourceentity instanceof ServerPlayer && (_plr15 = (ServerPlayer)sourceentity).m_9236_() instanceof ServerLevel && _plr15.m_8960_().m_135996_(_plr15.f_8924_.m_129889_().m_136041_(new ResourceLocation("primepunch:human_training"))).m_8193_() && (!(sourceentity instanceof ServerPlayer) || !((_plr16 = (ServerPlayer)sourceentity).m_9236_() instanceof ServerLevel) || !_plr16.m_8960_().m_135996_(_plr16.f_8924_.m_129889_().m_136041_(new ResourceLocation("primepunch:human_progressing"))).m_8193_())) {
                    LivingEntity _entity;
                    Player _player;
                    if (sourceentity instanceof Player) {
                        _player = (Player)sourceentity;
                        ItemStack _stktoremove = new ItemStack((ItemLike)PrimepunchModItems.MONEY.get());
                        _player.m_150109_().m_36022_(p -> _stktoremove.m_41720_() == p.m_41720_(), 1, (Container)_player.f_36095_.m_39730_());
                    }
                    if (sourceentity instanceof Player && !(_player = (Player)sourceentity).m_9236_().m_5776_()) {
                        _player.m_5661_((Component)Component.m_237113_((String)"<Saitama> Hey, I told you,"), false);
                    }
                    entity.m_7618_(EntityAnchorArgument.Anchor.EYES, new Vec3(sourceentity.m_20185_(), sourceentity.m_20186_(), sourceentity.m_20189_()));
                    if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).m_9236_().m_5776_()) {
                        _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.STUNNED.get(), 100, 1, false, false));
                    }
                    PrimepunchMod.queueServerWork(40, () -> {
                        Player _player;
                        if (sourceentity instanceof Player && !(_player = (Player)sourceentity).m_9236_().m_5776_()) {
                            _player.m_5661_((Component)Component.m_237113_((String)"<Saitama> ..."), false);
                        }
                        if (sourceentity instanceof Player && !(_player = (Player)sourceentity).m_9236_().m_5776_()) {
                            _player.m_5661_((Component)Component.m_237113_((String)"Gave money.."), true);
                        }
                        PrimepunchMod.queueServerWork(40, () -> {
                            ServerPlayer _player;
                            if (sourceentity instanceof ServerPlayer) {
                                _player = (ServerPlayer)sourceentity;
                                Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("primepunch:human_progressing"));
                                AdvancementProgress _ap = _player.m_8960_().m_135996_(_adv);
                                if (!_ap.m_8193_()) {
                                    for (String criteria : _ap.m_8219_()) {
                                        _player.m_8960_().m_135988_(_adv, criteria);
                                    }
                                }
                            }
                            if (sourceentity instanceof Player && !(_player = (Player)sourceentity).m_9236_().m_5776_()) {
                                _player.m_5661_((Component)Component.m_237113_((String)"<Saitama> Did you bring a toothbrush?"), false);
                            }
                            double _setval = ((PrimepunchModVariables.PlayerVariables)sourceentity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)new PrimepunchModVariables.PlayerVariables())).exp + 1000.0;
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
                                    PrimepunchMod.queueServerWork(20, () -> {
                                        Player _player;
                                        if (sourceentity instanceof Player && !(_player = (Player)sourceentity).m_9236_().m_5776_()) {
                                            _player.m_5661_((Component)Component.m_237113_((String)"Bring saitama a monster cell!"), true);
                                        }
                                    });
                                }
                            }
                        });
                    });
                } else if (!(sourceentity instanceof ServerPlayer && (_plr32 = (ServerPlayer)sourceentity).m_9236_() instanceof ServerLevel && _plr32.m_8960_().m_135996_(_plr32.f_8924_.m_129889_().m_136041_(new ResourceLocation("primepunch:human_training"))).m_8193_())) {
                    LivingEntity _entity;
                    Player _player;
                    if (sourceentity instanceof Player && !(_player = (Player)sourceentity).m_9236_().m_5776_()) {
                        _player.m_5661_((Component)Component.m_237113_((String)"<Saitama> Hello?"), false);
                    }
                    entity.m_7618_(EntityAnchorArgument.Anchor.EYES, new Vec3(sourceentity.m_20185_(), sourceentity.m_20186_(), sourceentity.m_20189_()));
                    if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).m_9236_().m_5776_()) {
                        _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.STUNNED.get(), 100, 1, false, false));
                    }
                    PrimepunchMod.queueServerWork(20, () -> {
                        Player _player;
                        if (sourceentity instanceof Player && !(_player = (Player)sourceentity).m_9236_().m_5776_()) {
                            _player.m_5661_((Component)Component.m_237113_((String)"<Saitama> Move in and be my disciple?"), false);
                        }
                        PrimepunchMod.queueServerWork(40, () -> {
                            Player _player;
                            if (sourceentity instanceof Player && !(_player = (Player)sourceentity).m_9236_().m_5776_()) {
                                _player.m_5661_((Component)Component.m_237113_((String)"<Saitama> ..."), false);
                            }
                            PrimepunchMod.queueServerWork(20, () -> {
                                Player _player;
                                if (sourceentity instanceof Player && !(_player = (Player)sourceentity).m_9236_().m_5776_()) {
                                    _player.m_5661_((Component)Component.m_237113_((String)"<Saitama> Absolutely not."), false);
                                }
                                if (sourceentity instanceof ServerPlayer) {
                                    _player = (ServerPlayer)sourceentity;
                                    Advancement _adv = _player.f_8924_.m_129889_().m_136041_(new ResourceLocation("primepunch:human_training"));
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
                                PrimepunchMod.queueServerWork(20, () -> {
                                    Player _player;
                                    if (sourceentity instanceof Player && !(_player = (Player)sourceentity).m_9236_().m_5776_()) {
                                        _player.m_5661_((Component)Component.m_237113_((String)"Get money for saitama!"), true);
                                    }
                                });
                            });
                        });
                    });
                }
            } else if (((PrimepunchModVariables.PlayerVariables)sourceentity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)new PrimepunchModVariables.PlayerVariables())).racestyle.equals("humanv2")) {
                LivingEntity _entity;
                Player _player;
                if (sourceentity instanceof Player && !(_player = (Player)sourceentity).m_9236_().m_5776_()) {
                    _player.m_5661_((Component)Component.m_237113_((String)"<Saitama> Hey."), false);
                }
                entity.m_7618_(EntityAnchorArgument.Anchor.EYES, new Vec3(sourceentity.m_20185_(), sourceentity.m_20186_(), sourceentity.m_20189_()));
                if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).m_9236_().m_5776_()) {
                    _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.STUNNED.get(), 100, 1, false, false));
                }
            } else {
                LivingEntity _entity;
                Player _player;
                if (sourceentity instanceof Player && !(_player = (Player)sourceentity).m_9236_().m_5776_()) {
                    _player.m_5661_((Component)Component.m_237113_((String)"<Saitama> Hey."), false);
                }
                entity.m_7618_(EntityAnchorArgument.Anchor.EYES, new Vec3(sourceentity.m_20185_(), sourceentity.m_20186_(), sourceentity.m_20189_()));
                if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).m_9236_().m_5776_()) {
                    _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.STUNNED.get(), 100, 1, false, false));
                }
            }
        }
    }
}

