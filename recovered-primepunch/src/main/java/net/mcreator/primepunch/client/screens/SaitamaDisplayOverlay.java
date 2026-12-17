/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.platform.GlStateManager$DestFactor
 *  com.mojang.blaze3d.platform.GlStateManager$SourceFactor
 *  com.mojang.blaze3d.systems.RenderSystem
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.player.LocalPlayer
 *  net.minecraft.client.renderer.GameRenderer
 *  net.minecraft.network.chat.Component
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.level.Level
 *  net.minecraftforge.api.distmarker.Dist
 *  net.minecraftforge.client.event.RenderGuiEvent$Pre
 *  net.minecraftforge.eventbus.api.EventPriority
 *  net.minecraftforge.eventbus.api.SubscribeEvent
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 */
package net.mcreator.primepunch.client.screens;

import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.blaze3d.systems.RenderSystem;
import net.mcreator.primepunch.procedures.SaitadisplayProcedure;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RenderGuiEvent;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(value={Dist.CLIENT})
public class SaitamaDisplayOverlay {
    @SubscribeEvent(priority=EventPriority.NORMAL)
    public static void eventHandler(RenderGuiEvent.Pre event) {
        int w = event.getWindow().m_85445_();
        int h = event.getWindow().m_85446_();
        Level world = null;
        double x = 0.0;
        double y = 0.0;
        double z = 0.0;
        LocalPlayer entity = Minecraft.m_91087_().f_91074_;
        if (entity != null) {
            world = entity.m_9236_();
            x = entity.m_20185_();
            y = entity.m_20186_();
            z = entity.m_20189_();
        }
        RenderSystem.disableDepthTest();
        RenderSystem.depthMask((boolean)false);
        RenderSystem.enableBlend();
        RenderSystem.setShader(GameRenderer::m_172817_);
        RenderSystem.blendFuncSeparate((GlStateManager.SourceFactor)GlStateManager.SourceFactor.SRC_ALPHA, (GlStateManager.DestFactor)GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA, (GlStateManager.SourceFactor)GlStateManager.SourceFactor.ONE, (GlStateManager.DestFactor)GlStateManager.DestFactor.ZERO);
        RenderSystem.setShaderColor((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
        if (SaitadisplayProcedure.execute((Entity)entity)) {
            event.getGuiGraphics().m_280163_(new ResourceLocation("primepunch:textures/screens/saitama1.png"), w / 2 + 99, h / 2 + 95, 0.0f, 0.0f, 16, 16, 16, 16);
            event.getGuiGraphics().m_280163_(new ResourceLocation("primepunch:textures/screens/saitama2.png"), w / 2 + 117, h / 2 + 95, 0.0f, 0.0f, 16, 16, 16, 16);
            event.getGuiGraphics().m_280163_(new ResourceLocation("primepunch:textures/screens/serious.png"), w / 2 + 135, h / 2 + 95, 0.0f, 0.0f, 16, 16, 16, 16);
            event.getGuiGraphics().m_280163_(new ResourceLocation("primepunch:textures/screens/saitamaomni.png"), w / 2 + 153, h / 2 + 95, 0.0f, 0.0f, 16, 16, 16, 16);
            event.getGuiGraphics().m_280163_(new ResourceLocation("primepunch:textures/screens/saitamaseriouspunch.png"), w / 2 + 171, h / 2 + 95, 0.0f, 0.0f, 16, 16, 16, 16);
            event.getGuiGraphics().m_280614_(Minecraft.m_91087_().f_91062_, (Component)Component.m_237115_((String)"gui.primepunch.saitama_display.label_x"), w / 2 + 122, h / 2 + 84, -65536, false);
            event.getGuiGraphics().m_280614_(Minecraft.m_91087_().f_91062_, (Component)Component.m_237115_((String)"gui.primepunch.saitama_display.label_c"), w / 2 + 140, h / 2 + 84, -65536, false);
            event.getGuiGraphics().m_280614_(Minecraft.m_91087_().f_91062_, (Component)Component.m_237115_((String)"gui.primepunch.saitama_display.label_v"), w / 2 + 158, h / 2 + 84, -65536, false);
            event.getGuiGraphics().m_280614_(Minecraft.m_91087_().f_91062_, (Component)Component.m_237115_((String)"gui.primepunch.saitama_display.label_g"), w / 2 + 176, h / 2 + 84, -65536, false);
            event.getGuiGraphics().m_280614_(Minecraft.m_91087_().f_91062_, (Component)Component.m_237115_((String)"gui.primepunch.saitama_display.label_z"), w / 2 + 104, h / 2 + 84, -65536, false);
        }
        RenderSystem.depthMask((boolean)true);
        RenderSystem.defaultBlendFunc();
        RenderSystem.enableDepthTest();
        RenderSystem.disableBlend();
        RenderSystem.setShaderColor((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
    }
}

