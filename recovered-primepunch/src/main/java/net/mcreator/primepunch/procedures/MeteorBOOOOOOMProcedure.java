/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.Holder
 *  net.minecraft.core.registries.Registries
 *  net.minecraft.world.damagesource.DamageSource
 *  net.minecraft.world.damagesource.DamageTypes
 *  net.minecraft.world.effect.MobEffect
 *  net.minecraft.world.effect.MobEffectInstance
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.level.GameRules
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.level.Level$ExplosionInteraction
 *  net.minecraft.world.level.LevelAccessor
 *  net.minecraft.world.phys.AABB
 *  net.minecraft.world.phys.Vec3
 */
package net.mcreator.primepunch.procedures;

import java.util.Comparator;
import java.util.List;
import net.mcreator.primepunch.PrimepunchMod;
import net.mcreator.primepunch.init.PrimepunchModMobEffects;
import net.mcreator.primepunch.network.PrimepunchModVariables;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.GameRules;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public class MeteorBOOOOOOMProcedure {
    public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
        if (entity == null) {
            return;
        }
        double meteorpositionx = 0.0;
        double meteorpositiony = 0.0;
        double meteorpositionz = 0.0;
        double Scaling = 0.0;
        PrimepunchMod.queueServerWork(40, () -> {
            Vec3 _center = new Vec3(x, y, z);
            List<Entity> _entfound = world.m_6443_(Entity.class, new AABB(_center, _center).m_82400_(35.0), e -> true).stream().sorted(Comparator.comparingDouble(_entcnd -> _entcnd.m_20238_(_center))).toList();
            for (Entity entityiterator : _entfound) {
                if (entityiterator == entity || !entity.m_6084_()) continue;
                entityiterator.m_6469_(new DamageSource((Holder)world.m_9598_().m_175515_(Registries.f_268580_).m_246971_(DamageTypes.f_268585_), entity), (float)(30.0 + ((PrimepunchModVariables.PlayerVariables)entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)new PrimepunchModVariables.PlayerVariables())).hugestrengthstat));
                PrimepunchMod.queueServerWork(1, () -> {
                    LivingEntity _entity;
                    if (entityiterator instanceof LivingEntity && !(_entity = (LivingEntity)entityiterator).m_9236_().m_5776_()) {
                        _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.IFRAME.get(), 20, 1, false, false));
                    }
                    if (entityiterator instanceof LivingEntity && !(_entity = (LivingEntity)entityiterator).m_9236_().m_5776_()) {
                        _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.STUNNED.get(), 20, 1, false, false));
                    }
                });
            }
            if (world.m_6106_().m_5470_().m_46207_(GameRules.f_46132_)) {
                PrimepunchMod.queueServerWork(3, () -> {
                    Level _level;
                    if (world instanceof Level && !(_level = (Level)world).m_5776_()) {
                        _level.m_254849_(null, x, y, z, 8.0f, Level.ExplosionInteraction.BLOCK);
                    }
                    PrimepunchMod.queueServerWork(3, () -> {
                        Level _level;
                        if (world instanceof Level && !(_level = (Level)world).m_5776_()) {
                            _level.m_254849_(null, x, y, z, 16.0f, Level.ExplosionInteraction.BLOCK);
                        }
                        PrimepunchMod.queueServerWork(3, () -> {
                            Level _level;
                            if (world instanceof Level && !(_level = (Level)world).m_5776_()) {
                                _level.m_254849_(null, x, y, z, 20.0f, Level.ExplosionInteraction.BLOCK);
                            }
                            PrimepunchMod.queueServerWork(3, () -> {
                                Level _level;
                                if (world instanceof Level && !(_level = (Level)world).m_5776_()) {
                                    _level.m_254849_(null, x, y, z, 25.0f, Level.ExplosionInteraction.BLOCK);
                                }
                            });
                        });
                    });
                });
            }
        });
    }
}

