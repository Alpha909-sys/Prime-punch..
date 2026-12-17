/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.level.LevelAccessor
 */
package net.mcreator.primepunch.procedures;

import net.mcreator.primepunch.PrimepunchMod;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.LevelAccessor;

public class CyborgmachinegunblowsOnEntityTickUpdateProcedure {
    public static void execute(LevelAccessor world, Entity entity) {
        if (entity == null) {
            return;
        }
        if (entity.m_20159_()) {
            Entity _ent = entity;
            _ent.m_146922_(entity.m_20202_().m_146908_());
            _ent.m_146926_(entity.m_20202_().m_146909_());
            _ent.m_5618_(_ent.m_146908_());
            _ent.m_5616_(_ent.m_146908_());
            _ent.f_19859_ = _ent.m_146908_();
            _ent.f_19860_ = _ent.m_146909_();
            if (_ent instanceof LivingEntity) {
                LivingEntity _entity = (LivingEntity)_ent;
                _entity.f_20884_ = _entity.m_146908_();
                _entity.f_20886_ = _entity.m_146908_();
            }
        }
        PrimepunchMod.queueServerWork(95, () -> {
            if (!entity.m_9236_().m_5776_()) {
                entity.m_146870_();
            }
        });
    }
}

