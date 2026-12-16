/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.Entity
 */
package net.mcreator.primepunch.procedures;

import java.text.DecimalFormat;
import net.mcreator.primepunch.network.PrimepunchModVariables;
import net.minecraft.world.entity.Entity;

public class StrengthstatdisplayProcedure {
    public static String execute(Entity entity) {
        if (entity == null) {
            return "";
        }
        return new DecimalFormat("###").format(((PrimepunchModVariables.PlayerVariables)entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)new PrimepunchModVariables.PlayerVariables())).bigstrengthstat);
    }
}

