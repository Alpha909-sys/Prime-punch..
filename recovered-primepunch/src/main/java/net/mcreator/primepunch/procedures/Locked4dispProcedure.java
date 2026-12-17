/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.Entity
 */
package net.mcreator.primepunch.procedures;

import net.mcreator.primepunch.network.PrimepunchModVariables;
import net.minecraft.world.entity.Entity;

public class Locked4dispProcedure {
    public static boolean execute(Entity entity) {
        if (entity == null) {
            return false;
        }
        PrimepunchModVariables.PlayerVariables playerVariables = new PrimepunchModVariables.PlayerVariables();
        if (((PrimepunchModVariables.PlayerVariables)entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)playerVariables)).level < 20.0) {
            PrimepunchModVariables.PlayerVariables playerVariables2 = new PrimepunchModVariables.PlayerVariables();
            if (((PrimepunchModVariables.PlayerVariables)entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)playerVariables2)).amountofmoves > 3.0) {
                return true;
            }
        }
        return false;
    }
}

