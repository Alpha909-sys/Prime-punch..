/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.level.LevelAccessor
 *  net.minecraft.world.level.block.Block
 *  net.minecraft.world.level.block.state.BlockState
 */
package net.mcreator.primepunch.procedures;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;

public class BlockSmash3Procedure {
    public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
        if (entity == null) {
            return;
        }
        double xRadius = 0.0;
        double zRadius = 0.0;
        double degree = 0.0;
        double x_pos = 0.0;
        double y_pos = 0.0;
        double z_pos = 0.0;
        degree = Math.toRadians(entity.m_146908_());
        xRadius = 3.0;
        zRadius = 3.0;
        for (int index0 = 0; index0 < 36; ++index0) {
            x_pos = x + Math.cos(degree) * xRadius;
            y_pos = y + 0.0;
            z_pos = z + Math.sin(degree) * zRadius;
            if (Math.random() < 0.3) {
                world.m_46796_(2001, BlockPos.m_274561_((double)x_pos, (double)y_pos, (double)z_pos), Block.m_49956_((BlockState)world.m_8055_(BlockPos.m_274561_((double)x_pos, (double)(y_pos - 1.0), (double)z_pos))));
            }
            degree += Math.toRadians(20.0);
        }
    }
}

