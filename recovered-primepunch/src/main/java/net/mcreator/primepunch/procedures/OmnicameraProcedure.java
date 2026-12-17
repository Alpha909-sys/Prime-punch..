/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.server.level.ServerPlayer
 *  net.minecraft.world.effect.MobEffect
 *  net.minecraft.world.effect.MobEffectInstance
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.level.LevelAccessor
 */
package net.mcreator.primepunch.procedures;

import net.mcreator.primepunch.PrimepunchMod;
import net.mcreator.primepunch.init.PrimepunchModMobEffects;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.LevelAccessor;

public class OmnicameraProcedure {
    public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
        if (entity == null) {
            return;
        }
        double pitch = 0.0;
        double add = 0.0;
        PrimepunchMod.queueServerWork(1, () -> {
            Entity _ent = entity;
            _ent.m_146922_(entity.m_146908_());
            _ent.m_146926_(-10.0f);
            _ent.m_5618_(_ent.m_146908_());
            _ent.m_5616_(_ent.m_146908_());
            _ent.f_19859_ = _ent.m_146908_();
            _ent.f_19860_ = _ent.m_146909_();
            if (_ent instanceof LivingEntity) {
                LivingEntity _entity = (LivingEntity)_ent;
                _entity.f_20884_ = _entity.m_146908_();
                _entity.f_20886_ = _entity.m_146908_();
            }
            _ent = entity;
            _ent.m_6021_(x, y, z);
            if (_ent instanceof ServerPlayer) {
                ServerPlayer _serverPlayer = (ServerPlayer)_ent;
                _serverPlayer.f_8906_.m_9774_(x, y, z, _ent.m_146908_(), _ent.m_146909_());
            }
            PrimepunchMod.queueServerWork(1, () -> {
                Entity _ent = entity;
                _ent.m_146922_(entity.m_146908_());
                _ent.m_146926_(-15.0f);
                _ent.m_5618_(_ent.m_146908_());
                _ent.m_5616_(_ent.m_146908_());
                _ent.f_19859_ = _ent.m_146908_();
                _ent.f_19860_ = _ent.m_146909_();
                if (_ent instanceof LivingEntity) {
                    LivingEntity _entity = (LivingEntity)_ent;
                    _entity.f_20884_ = _entity.m_146908_();
                    _entity.f_20886_ = _entity.m_146908_();
                }
                _ent = entity;
                _ent.m_6021_(x, y, z);
                if (_ent instanceof ServerPlayer) {
                    ServerPlayer _serverPlayer = (ServerPlayer)_ent;
                    _serverPlayer.f_8906_.m_9774_(x, y, z, _ent.m_146908_(), _ent.m_146909_());
                }
                PrimepunchMod.queueServerWork(1, () -> {
                    Entity _ent = entity;
                    _ent.m_146922_(entity.m_146908_());
                    _ent.m_146926_(-19.5f);
                    _ent.m_5618_(_ent.m_146908_());
                    _ent.m_5616_(_ent.m_146908_());
                    _ent.f_19859_ = _ent.m_146908_();
                    _ent.f_19860_ = _ent.m_146909_();
                    if (_ent instanceof LivingEntity) {
                        LivingEntity _entity = (LivingEntity)_ent;
                        _entity.f_20884_ = _entity.m_146908_();
                        _entity.f_20886_ = _entity.m_146908_();
                    }
                    _ent = entity;
                    _ent.m_6021_(x, y, z);
                    if (_ent instanceof ServerPlayer) {
                        ServerPlayer _serverPlayer = (ServerPlayer)_ent;
                        _serverPlayer.f_8906_.m_9774_(x, y, z, _ent.m_146908_(), _ent.m_146909_());
                    }
                    PrimepunchMod.queueServerWork(1, () -> {
                        Entity _ent = entity;
                        _ent.m_146922_(entity.m_146908_());
                        _ent.m_146926_(-23.5f);
                        _ent.m_5618_(_ent.m_146908_());
                        _ent.m_5616_(_ent.m_146908_());
                        _ent.f_19859_ = _ent.m_146908_();
                        _ent.f_19860_ = _ent.m_146909_();
                        if (_ent instanceof LivingEntity) {
                            LivingEntity _entity = (LivingEntity)_ent;
                            _entity.f_20884_ = _entity.m_146908_();
                            _entity.f_20886_ = _entity.m_146908_();
                        }
                        _ent = entity;
                        _ent.m_6021_(x, y, z);
                        if (_ent instanceof ServerPlayer) {
                            ServerPlayer _serverPlayer = (ServerPlayer)_ent;
                            _serverPlayer.f_8906_.m_9774_(x, y, z, _ent.m_146908_(), _ent.m_146909_());
                        }
                        PrimepunchMod.queueServerWork(1, () -> {
                            Entity _ent = entity;
                            _ent.m_146922_(entity.m_146908_());
                            _ent.m_146926_(-27.0f);
                            _ent.m_5618_(_ent.m_146908_());
                            _ent.m_5616_(_ent.m_146908_());
                            _ent.f_19859_ = _ent.m_146908_();
                            _ent.f_19860_ = _ent.m_146909_();
                            if (_ent instanceof LivingEntity) {
                                LivingEntity _entity = (LivingEntity)_ent;
                                _entity.f_20884_ = _entity.m_146908_();
                                _entity.f_20886_ = _entity.m_146908_();
                            }
                            _ent = entity;
                            _ent.m_6021_(x, y, z);
                            if (_ent instanceof ServerPlayer) {
                                ServerPlayer _serverPlayer = (ServerPlayer)_ent;
                                _serverPlayer.f_8906_.m_9774_(x, y, z, _ent.m_146908_(), _ent.m_146909_());
                            }
                            PrimepunchMod.queueServerWork(1, () -> {
                                Entity _ent = entity;
                                _ent.m_146922_(entity.m_146908_());
                                _ent.m_146926_(-30.0f);
                                _ent.m_5618_(_ent.m_146908_());
                                _ent.m_5616_(_ent.m_146908_());
                                _ent.f_19859_ = _ent.m_146908_();
                                _ent.f_19860_ = _ent.m_146909_();
                                if (_ent instanceof LivingEntity) {
                                    LivingEntity _entity = (LivingEntity)_ent;
                                    _entity.f_20884_ = _entity.m_146908_();
                                    _entity.f_20886_ = _entity.m_146908_();
                                }
                                _ent = entity;
                                _ent.m_6021_(x, y, z);
                                if (_ent instanceof ServerPlayer) {
                                    ServerPlayer _serverPlayer = (ServerPlayer)_ent;
                                    _serverPlayer.f_8906_.m_9774_(x, y, z, _ent.m_146908_(), _ent.m_146909_());
                                }
                                PrimepunchMod.queueServerWork(1, () -> {
                                    Entity _ent = entity;
                                    _ent.m_146922_(entity.m_146908_());
                                    _ent.m_146926_(-32.5f);
                                    _ent.m_5618_(_ent.m_146908_());
                                    _ent.m_5616_(_ent.m_146908_());
                                    _ent.f_19859_ = _ent.m_146908_();
                                    _ent.f_19860_ = _ent.m_146909_();
                                    if (_ent instanceof LivingEntity) {
                                        LivingEntity _entity = (LivingEntity)_ent;
                                        _entity.f_20884_ = _entity.m_146908_();
                                        _entity.f_20886_ = _entity.m_146908_();
                                    }
                                    _ent = entity;
                                    _ent.m_6021_(x, y, z);
                                    if (_ent instanceof ServerPlayer) {
                                        ServerPlayer _serverPlayer = (ServerPlayer)_ent;
                                        _serverPlayer.f_8906_.m_9774_(x, y, z, _ent.m_146908_(), _ent.m_146909_());
                                    }
                                    PrimepunchMod.queueServerWork(1, () -> {
                                        Entity _ent = entity;
                                        _ent.m_146922_(entity.m_146908_());
                                        _ent.m_146926_(-34.5f);
                                        _ent.m_5618_(_ent.m_146908_());
                                        _ent.m_5616_(_ent.m_146908_());
                                        _ent.f_19859_ = _ent.m_146908_();
                                        _ent.f_19860_ = _ent.m_146909_();
                                        if (_ent instanceof LivingEntity) {
                                            LivingEntity _entity = (LivingEntity)_ent;
                                            _entity.f_20884_ = _entity.m_146908_();
                                            _entity.f_20886_ = _entity.m_146908_();
                                        }
                                        _ent = entity;
                                        _ent.m_6021_(x, y, z);
                                        if (_ent instanceof ServerPlayer) {
                                            ServerPlayer _serverPlayer = (ServerPlayer)_ent;
                                            _serverPlayer.f_8906_.m_9774_(x, y, z, _ent.m_146908_(), _ent.m_146909_());
                                        }
                                        PrimepunchMod.queueServerWork(1, () -> {
                                            Entity _ent = entity;
                                            _ent.m_146922_(entity.m_146908_());
                                            _ent.m_146926_(-36.0f);
                                            _ent.m_5618_(_ent.m_146908_());
                                            _ent.m_5616_(_ent.m_146908_());
                                            _ent.f_19859_ = _ent.m_146908_();
                                            _ent.f_19860_ = _ent.m_146909_();
                                            if (_ent instanceof LivingEntity) {
                                                LivingEntity _entity = (LivingEntity)_ent;
                                                _entity.f_20884_ = _entity.m_146908_();
                                                _entity.f_20886_ = _entity.m_146908_();
                                            }
                                            _ent = entity;
                                            _ent.m_6021_(x, y, z);
                                            if (_ent instanceof ServerPlayer) {
                                                ServerPlayer _serverPlayer = (ServerPlayer)_ent;
                                                _serverPlayer.f_8906_.m_9774_(x, y, z, _ent.m_146908_(), _ent.m_146909_());
                                            }
                                            PrimepunchMod.queueServerWork(1, () -> {
                                                Entity _ent = entity;
                                                _ent.m_146922_(entity.m_146908_());
                                                _ent.m_146926_(-37.0f);
                                                _ent.m_5618_(_ent.m_146908_());
                                                _ent.m_5616_(_ent.m_146908_());
                                                _ent.f_19859_ = _ent.m_146908_();
                                                _ent.f_19860_ = _ent.m_146909_();
                                                if (_ent instanceof LivingEntity) {
                                                    LivingEntity _entity = (LivingEntity)_ent;
                                                    _entity.f_20884_ = _entity.m_146908_();
                                                    _entity.f_20886_ = _entity.m_146908_();
                                                }
                                                _ent = entity;
                                                _ent.m_6021_(x, y, z);
                                                if (_ent instanceof ServerPlayer) {
                                                    ServerPlayer _serverPlayer = (ServerPlayer)_ent;
                                                    _serverPlayer.f_8906_.m_9774_(x, y, z, _ent.m_146908_(), _ent.m_146909_());
                                                }
                                                PrimepunchMod.queueServerWork(1, () -> {
                                                    LivingEntity _entity;
                                                    Entity _ent = entity;
                                                    _ent.m_146922_(entity.m_146908_());
                                                    _ent.m_146926_(-37.5f);
                                                    _ent.m_5618_(_ent.m_146908_());
                                                    _ent.m_5616_(_ent.m_146908_());
                                                    _ent.f_19859_ = _ent.m_146908_();
                                                    _ent.f_19860_ = _ent.m_146909_();
                                                    if (_ent instanceof LivingEntity) {
                                                        LivingEntity _entity2 = (LivingEntity)_ent;
                                                        _entity2.f_20884_ = _entity2.m_146908_();
                                                        _entity2.f_20886_ = _entity2.m_146908_();
                                                    }
                                                    _ent = entity;
                                                    _ent.m_6021_(x, y, z);
                                                    if (_ent instanceof ServerPlayer) {
                                                        ServerPlayer _serverPlayer = (ServerPlayer)_ent;
                                                        _serverPlayer.f_8906_.m_9774_(x, y, z, _ent.m_146908_(), _ent.m_146909_());
                                                    }
                                                    if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).m_9236_().m_5776_()) {
                                                        _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.STAYSTILL.get(), 60, 1, false, false));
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
    }
}

