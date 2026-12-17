/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.Entity
 */
package net.mcreator.primepunch.procedures;

import net.mcreator.primepunch.network.PrimepunchModVariables;
import net.minecraft.world.entity.Entity;

public class SpeedOSoundSonicStyleRightclickedProcedure {
    public static void execute(Entity entity) {
        if (entity == null) {
            return;
        }
        String _setval = "sonic";
        entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
            capability.fightingstyle = _setval;
            capability.syncPlayerVariables(entity);
        });
    }
}

