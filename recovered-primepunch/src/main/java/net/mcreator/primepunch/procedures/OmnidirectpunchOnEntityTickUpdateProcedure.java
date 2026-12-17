/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.level.LevelAccessor
 */
package net.mcreator.primepunch.procedures;

import net.mcreator.primepunch.PrimepunchMod;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class OmnidirectpunchOnEntityTickUpdateProcedure {
    public static void execute(LevelAccessor world, Entity entity) {
        if (entity == null) {
            return;
        }
        PrimepunchMod.queueServerWork(180, () -> {
            if (!entity.m_9236_().m_5776_()) {
                entity.m_146870_();
            }
        });
        PrimepunchMod.queueServerWork(80, () -> {
            if (entity.m_20159_()) {
                entity.m_8127_();
            }
        });
    }
}

