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

public class SonicshurikenWhileProjectileFlyingTickProcedure {
    public static void execute(LevelAccessor world, Entity immediatesourceentity) {
        if (immediatesourceentity == null) {
            return;
        }
        immediatesourceentity.m_20242_(true);
        PrimepunchMod.queueServerWork(60, () -> {
            if (!immediatesourceentity.m_9236_().m_5776_()) {
                immediatesourceentity.m_146870_();
            }
        });
    }
}

