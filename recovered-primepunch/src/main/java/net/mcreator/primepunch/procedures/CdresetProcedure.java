/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.Entity
 */
package net.mcreator.primepunch.procedures;

import net.mcreator.primepunch.network.PrimepunchModVariables;
import net.minecraft.world.entity.Entity;

public class CdresetProcedure {
    public static void execute(Entity entity) {
        if (entity == null) {
            return;
        }
        double _setval = 0.0;
        entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
            capability.racecd1 = _setval;
            capability.syncPlayerVariables(entity);
        });
        _setval = 0.0;
        entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
            capability.racecd2 = _setval;
            capability.syncPlayerVariables(entity);
        });
        _setval = 0.0;
        entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
            capability.racecd3 = _setval;
            capability.syncPlayerVariables(entity);
        });
        _setval = 0.0;
        entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
            capability.racecd4 = _setval;
            capability.syncPlayerVariables(entity);
        });
        _setval = 0.0;
        entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
            capability.racecd5 = _setval;
            capability.syncPlayerVariables(entity);
        });
        _setval = 0.0;
        entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
            capability.fightstylecd1 = _setval;
            capability.syncPlayerVariables(entity);
        });
        _setval = 0.0;
        entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
            capability.fightstylecd2 = _setval;
            capability.syncPlayerVariables(entity);
        });
        _setval = 0.0;
        entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
            capability.fightstylecd3 = _setval;
            capability.syncPlayerVariables(entity);
        });
        _setval = 0.0;
        entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
            capability.fightstylecd4 = _setval;
            capability.syncPlayerVariables(entity);
        });
        _setval = 0.0;
        entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
            capability.fightstylecd5 = _setval;
            capability.syncPlayerVariables(entity);
        });
    }
}

