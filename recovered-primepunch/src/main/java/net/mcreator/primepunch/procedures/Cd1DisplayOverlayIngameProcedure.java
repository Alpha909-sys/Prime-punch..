/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.Entity
 */
package net.mcreator.primepunch.procedures;

import net.mcreator.primepunch.network.PrimepunchModVariables;
import net.minecraft.world.entity.Entity;

public class Cd1DisplayOverlayIngameProcedure {
    public static boolean execute(Entity entity) {
        if (entity == null) {
            return false;
        }
        if (((PrimepunchModVariables.PlayerVariables)entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)new PrimepunchModVariables.PlayerVariables())).styleselected == 0.0) {
            PrimepunchModVariables.PlayerVariables playerVariables = new PrimepunchModVariables.PlayerVariables();
            if (((PrimepunchModVariables.PlayerVariables)entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)playerVariables)).racecd1 > 0.0) {
                return true;
            }
        }
        return false;
    }
}

