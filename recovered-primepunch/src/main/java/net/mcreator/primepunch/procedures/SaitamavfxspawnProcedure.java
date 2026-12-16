/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.effect.MobEffect
 *  net.minecraft.world.effect.MobEffectInstance
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.LivingEntity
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
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public class SaitamavfxspawnProcedure {
    public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
        LivingEntity _entity;
        if (entity == null) {
            return;
        }
        if (entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).m_9236_().m_5776_()) {
            _entity.m_7292_(new MobEffectInstance((MobEffect)PrimepunchModMobEffects.VFXEFFECT.get(), 900, 1, false, false));
        }
        Vec3 _center = new Vec3(x, y, z);
        List<Entity> _entfound = world.m_6443_(Entity.class, new AABB(_center, _center).m_82400_(2.5), e -> true).stream().sorted(Comparator.comparingDouble(_entcnd -> _entcnd.m_20238_(_center))).toList();
        for (Entity entityiterator : _entfound) {
            LivingEntity _livEnt2;
            LivingEntity _livEnt1;
            if (!((PrimepunchModVariables.PlayerVariables)entityiterator.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)new PrimepunchModVariables.PlayerVariables())).fightingstyle.equals("limitbroken") && (!(entityiterator instanceof LivingEntity) || !(_livEnt1 = (LivingEntity)entityiterator).m_21023_((MobEffect)PrimepunchModMobEffects.SAITAMA.get())) || !(entityiterator instanceof LivingEntity) || !(_livEnt2 = (LivingEntity)entityiterator).m_21023_((MobEffect)PrimepunchModMobEffects.USINGMOVE.get())) continue;
            entity.m_20329_(entityiterator);
        }
        PrimepunchMod.queueServerWork(100, () -> entity.m_8127_());
    }
}

