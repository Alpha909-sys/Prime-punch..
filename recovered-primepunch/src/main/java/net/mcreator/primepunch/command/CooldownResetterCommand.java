/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  net.minecraft.commands.CommandSourceStack
 *  net.minecraft.commands.Commands
 *  net.minecraft.core.Direction
 *  net.minecraft.server.level.ServerLevel
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.level.Level
 *  net.minecraftforge.common.util.FakePlayerFactory
 *  net.minecraftforge.event.RegisterCommandsEvent
 *  net.minecraftforge.eventbus.api.SubscribeEvent
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 */
package net.mcreator.primepunch.command;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import net.mcreator.primepunch.procedures.CdresetProcedure;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraftforge.common.util.FakePlayerFactory;
import net.minecraftforge.event.RegisterCommandsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber
public class CooldownResetterCommand {
    @SubscribeEvent
    public static void registerCommand(RegisterCommandsEvent event) {
        event.getDispatcher().register((LiteralArgumentBuilder)((LiteralArgumentBuilder)Commands.m_82127_((String)"cooldownresetter").requires(s -> s.m_6761_(2))).executes(arguments -> {
            Level world = ((CommandSourceStack)arguments.getSource()).getUnsidedLevel();
            double x = ((CommandSourceStack)arguments.getSource()).m_81371_().m_7096_();
            double y = ((CommandSourceStack)arguments.getSource()).m_81371_().m_7098_();
            double z = ((CommandSourceStack)arguments.getSource()).m_81371_().m_7094_();
            Entity entity = ((CommandSourceStack)arguments.getSource()).m_81373_();
            if (entity == null && world instanceof ServerLevel) {
                ServerLevel _servLevel = (ServerLevel)world;
                entity = FakePlayerFactory.getMinecraft((ServerLevel)_servLevel);
            }
            Direction direction = Direction.DOWN;
            if (entity != null) {
                direction = entity.m_6350_();
            }
            CdresetProcedure.execute(entity);
            return 0;
        }));
    }
}

