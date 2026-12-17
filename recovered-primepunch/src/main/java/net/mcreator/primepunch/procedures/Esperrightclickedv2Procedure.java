/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.Entity
 */
package net.mcreator.primepunch.procedures;

import net.mcreator.primepunch.network.PrimepunchModVariables;
import net.minecraft.world.entity.Entity;

public class Esperrightclickedv2Procedure {
    public static void execute(Entity entity) {
        if (entity == null) {
            return;
        }
        String _setval = "esperv2";
        entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
            capability.racestyle = _setval;
            capability.syncPlayerVariables(entity);
        });
        double _setval2 = 5.0;
        entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
            capability.amountofmoves = _setval2;
            capability.syncPlayerVariables(entity);
        });
    }
}

