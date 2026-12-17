/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.world.entity.Entity
 *  net.minecraftforge.event.TickEvent$Phase
 *  net.minecraftforge.event.TickEvent$PlayerTickEvent
 *  net.minecraftforge.eventbus.api.Event
 *  net.minecraftforge.eventbus.api.SubscribeEvent
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 */
package net.mcreator.primepunch.procedures;

import javax.annotation.Nullable;
import net.mcreator.primepunch.network.PrimepunchModVariables;
import net.minecraft.world.entity.Entity;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber
public class CooldownhandlerProcedure {
    @SubscribeEvent
    public static void onPlayerTick(TickEvent.PlayerTickEvent event) {
        if (event.phase == TickEvent.Phase.END) {
            CooldownhandlerProcedure.execute((Event)event, (Entity)event.player);
        }
    }

    public static void execute(Entity entity) {
        CooldownhandlerProcedure.execute(null, entity);
    }

    private static void execute(@Nullable Event event, Entity entity) {
        if (entity == null) {
            return;
        }
        double _setval = ((PrimepunchModVariables.PlayerVariables)entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)new PrimepunchModVariables.PlayerVariables())).racecd1 - 0.07;
        entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
            capability.racecd1 = _setval;
            capability.syncPlayerVariables(entity);
        });
        _setval = ((PrimepunchModVariables.PlayerVariables)entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)new PrimepunchModVariables.PlayerVariables())).racecd2 - 0.07;
        entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
            capability.racecd2 = _setval;
            capability.syncPlayerVariables(entity);
        });
        _setval = ((PrimepunchModVariables.PlayerVariables)entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)new PrimepunchModVariables.PlayerVariables())).racecd3 - 0.07;
        entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
            capability.racecd3 = _setval;
            capability.syncPlayerVariables(entity);
        });
        _setval = ((PrimepunchModVariables.PlayerVariables)entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)new PrimepunchModVariables.PlayerVariables())).racecd4 - 0.07;
        entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
            capability.racecd4 = _setval;
            capability.syncPlayerVariables(entity);
        });
        _setval = ((PrimepunchModVariables.PlayerVariables)entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)new PrimepunchModVariables.PlayerVariables())).racecd5 - 0.07;
        entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
            capability.racecd5 = _setval;
            capability.syncPlayerVariables(entity);
        });
        _setval = ((PrimepunchModVariables.PlayerVariables)entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)new PrimepunchModVariables.PlayerVariables())).fightstylecd1 - 0.07;
        entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
            capability.fightstylecd1 = _setval;
            capability.syncPlayerVariables(entity);
        });
        _setval = ((PrimepunchModVariables.PlayerVariables)entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)new PrimepunchModVariables.PlayerVariables())).fightstylecd2 - 0.07;
        entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
            capability.fightstylecd2 = _setval;
            capability.syncPlayerVariables(entity);
        });
        _setval = ((PrimepunchModVariables.PlayerVariables)entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)new PrimepunchModVariables.PlayerVariables())).fightstylecd3 - 0.07;
        entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
            capability.fightstylecd3 = _setval;
            capability.syncPlayerVariables(entity);
        });
        _setval = ((PrimepunchModVariables.PlayerVariables)entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)new PrimepunchModVariables.PlayerVariables())).fightstylecd4 - 0.07;
        entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
            capability.fightstylecd4 = _setval;
            capability.syncPlayerVariables(entity);
        });
        _setval = ((PrimepunchModVariables.PlayerVariables)entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)new PrimepunchModVariables.PlayerVariables())).fightstylecd5 - 0.07;
        entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
            capability.fightstylecd5 = _setval;
            capability.syncPlayerVariables(entity);
        });
        PrimepunchModVariables.PlayerVariables playerVariables = new PrimepunchModVariables.PlayerVariables();
        if (((PrimepunchModVariables.PlayerVariables)entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)playerVariables)).rep > 99.0) {
            String _setval2 = "C";
            entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
                capability.rank = _setval2;
                capability.syncPlayerVariables(entity);
            });
        }
        PrimepunchModVariables.PlayerVariables playerVariables2 = new PrimepunchModVariables.PlayerVariables();
        if (((PrimepunchModVariables.PlayerVariables)entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)playerVariables2)).rep > 500.0) {
            String _setval3 = "B";
            entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
                capability.rank = _setval3;
                capability.syncPlayerVariables(entity);
            });
        }
        PrimepunchModVariables.PlayerVariables playerVariables3 = new PrimepunchModVariables.PlayerVariables();
        if (((PrimepunchModVariables.PlayerVariables)entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)playerVariables3)).rep > 1000.0) {
            String _setval4 = "A";
            entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
                capability.rank = _setval4;
                capability.syncPlayerVariables(entity);
            });
        }
        PrimepunchModVariables.PlayerVariables playerVariables4 = new PrimepunchModVariables.PlayerVariables();
        if (((PrimepunchModVariables.PlayerVariables)entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)playerVariables4)).rep > 4000.0) {
            String _setval5 = "S";
            entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
                capability.rank = _setval5;
                capability.syncPlayerVariables(entity);
            });
        }
        PrimepunchModVariables.PlayerVariables playerVariables5 = new PrimepunchModVariables.PlayerVariables();
        if (((PrimepunchModVariables.PlayerVariables)entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)playerVariables5)).rep > 9000.0) {
            String _setval6 = "S+";
            entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
                capability.rank = _setval6;
                capability.syncPlayerVariables(entity);
            });
        }
        PrimepunchModVariables.PlayerVariables playerVariables6 = new PrimepunchModVariables.PlayerVariables();
        if (((PrimepunchModVariables.PlayerVariables)entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)playerVariables6)).rep < -99.0) {
            String _setval7 = "WOLF";
            entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
                capability.rank = _setval7;
                capability.syncPlayerVariables(entity);
            });
        }
        PrimepunchModVariables.PlayerVariables playerVariables7 = new PrimepunchModVariables.PlayerVariables();
        if (((PrimepunchModVariables.PlayerVariables)entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)playerVariables7)).rep < -500.0) {
            String _setval8 = "TIGER";
            entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
                capability.rank = _setval8;
                capability.syncPlayerVariables(entity);
            });
        }
        PrimepunchModVariables.PlayerVariables playerVariables8 = new PrimepunchModVariables.PlayerVariables();
        if (((PrimepunchModVariables.PlayerVariables)entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)playerVariables8)).rep < -1000.0) {
            String _setval9 = "DEMON";
            entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
                capability.rank = _setval9;
                capability.syncPlayerVariables(entity);
            });
        }
        PrimepunchModVariables.PlayerVariables playerVariables9 = new PrimepunchModVariables.PlayerVariables();
        if (((PrimepunchModVariables.PlayerVariables)entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)playerVariables9)).rep < -4000.0) {
            String _setval10 = "DRAGON";
            entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
                capability.rank = _setval10;
                capability.syncPlayerVariables(entity);
            });
        }
        PrimepunchModVariables.PlayerVariables playerVariables10 = new PrimepunchModVariables.PlayerVariables();
        if (((PrimepunchModVariables.PlayerVariables)entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)playerVariables10)).rep < -8000.0) {
            String _setval11 = "GOD";
            entity.getCapability(PrimepunchModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
                capability.rank = _setval11;
                capability.syncPlayerVariables(entity);
            });
        }
    }
}

