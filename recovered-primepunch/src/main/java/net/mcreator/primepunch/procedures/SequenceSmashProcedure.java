/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.level.LevelAccessor
 */
package net.mcreator.primepunch.procedures;

import net.mcreator.primepunch.PrimepunchMod;
import net.mcreator.primepunch.procedures.BlockSmash2Procedure;
import net.mcreator.primepunch.procedures.BlockSmash3Procedure;
import net.mcreator.primepunch.procedures.BlockSmashProcedure;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;

public class SequenceSmashProcedure {
    public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
        if (entity == null) {
            return;
        }
        BlockSmashProcedure.execute(world, x, y, z, entity);
        PrimepunchMod.queueServerWork(2, () -> {
            BlockSmash2Procedure.execute(world, x, y, z, entity);
            PrimepunchMod.queueServerWork(2, () -> BlockSmash3Procedure.execute(world, x, y, z, entity));
        });
    }
}

