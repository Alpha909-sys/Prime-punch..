/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.systems.RenderSystem
 *  net.minecraft.client.gui.GuiGraphics
 *  net.minecraft.client.gui.components.Button
 *  net.minecraft.client.gui.components.events.GuiEventListener
 *  net.minecraft.client.gui.screens.inventory.AbstractContainerScreen
 *  net.minecraft.network.chat.Component
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.player.Inventory
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.inventory.AbstractContainerMenu
 *  net.minecraft.world.level.Level
 */
package net.mcreator.primepunch.client.gui;

import com.mojang.blaze3d.systems.RenderSystem;
import java.util.HashMap;
import net.mcreator.primepunch.PrimepunchMod;
import net.mcreator.primepunch.network.StatmenuButtonMessage;
import net.mcreator.primepunch.procedures.HealthstatdisplayProcedure;
import net.mcreator.primepunch.procedures.LeveldisplayProcedure;
import net.mcreator.primepunch.procedures.MaxxpdisplayProcedure;
import net.mcreator.primepunch.procedures.RankdisplayProcedure;
import net.mcreator.primepunch.procedures.StatpointdisplayProcedure;
import net.mcreator.primepunch.procedures.StrengthstatdisplayProcedure;
import net.mcreator.primepunch.procedures.XpdisplayProcedure;
import net.mcreator.primepunch.world.inventory.StatmenuMenu;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.level.Level;

public class StatmenuScreen
extends AbstractContainerScreen<StatmenuMenu> {
    private static final HashMap<String, Object> guistate = StatmenuMenu.guistate;
    private final Level world;
    private final int x;
    private final int y;
    private final int z;
    private final Player entity;
    Button button_add;
    Button button_add1;
    private static final ResourceLocation texture = new ResourceLocation("primepunch:textures/screens/statmenu.png");

    public StatmenuScreen(StatmenuMenu container, Inventory inventory, Component text) {
        super((AbstractContainerMenu)container, inventory, text);
        this.world = container.world;
        this.x = container.x;
        this.y = container.y;
        this.z = container.z;
        this.entity = container.entity;
        this.f_97726_ = 176;
        this.f_97727_ = 166;
    }

    public void m_88315_(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTicks) {
        this.m_280273_(guiGraphics);
        super.m_88315_(guiGraphics, mouseX, mouseY, partialTicks);
        this.m_280072_(guiGraphics, mouseX, mouseY);
    }

    protected void m_7286_(GuiGraphics guiGraphics, float partialTicks, int gx, int gy) {
        RenderSystem.setShaderColor((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        guiGraphics.m_280163_(texture, this.f_97735_, this.f_97736_, 0.0f, 0.0f, this.f_97726_, this.f_97727_, this.f_97726_, this.f_97727_);
        guiGraphics.m_280163_(new ResourceLocation("primepunch:textures/screens/screengui.png"), this.f_97735_ + -27, this.f_97736_ + -38, 0.0f, 0.0f, 230, 230, 230, 230);
        RenderSystem.disableBlend();
    }

    public boolean m_7933_(int key, int b, int c) {
        if (key == 256) {
            this.f_96541_.f_91074_.m_6915_();
            return true;
        }
        return super.m_7933_(key, b, c);
    }

    public void m_181908_() {
        super.m_181908_();
    }

    protected void m_280003_(GuiGraphics guiGraphics, int mouseX, int mouseY) {
        guiGraphics.m_280056_(this.f_96547_, StrengthstatdisplayProcedure.execute((Entity)this.entity), 33, -15, -12829636, false);
        guiGraphics.m_280056_(this.f_96547_, XpdisplayProcedure.execute((Entity)this.entity), 3, 89, -12829636, false);
        guiGraphics.m_280056_(this.f_96547_, MaxxpdisplayProcedure.execute((Entity)this.entity), 48, 89, -12829636, false);
        guiGraphics.m_280056_(this.f_96547_, StatpointdisplayProcedure.execute((Entity)this.entity), 43, 64, -12829636, false);
        guiGraphics.m_280056_(this.f_96547_, LeveldisplayProcedure.execute((Entity)this.entity), 43, 77, -12829636, false);
        guiGraphics.m_280614_(this.f_96547_, (Component)Component.m_237115_((String)"gui.primepunch.statmenu.label_level"), -15, 78, -12829636, false);
        guiGraphics.m_280614_(this.f_96547_, (Component)Component.m_237115_((String)"gui.primepunch.statmenu.label_strength"), -13, -15, -12829636, false);
        guiGraphics.m_280614_(this.f_96547_, (Component)Component.m_237115_((String)"gui.primepunch.statmenu.label_stat_points"), -15, 64, -12829636, false);
        guiGraphics.m_280614_(this.f_96547_, (Component)Component.m_237115_((String)"gui.primepunch.statmenu.label_xp"), -14, 89, -12829636, false);
        guiGraphics.m_280614_(this.f_96547_, (Component)Component.m_237115_((String)"gui.primepunch.statmenu.label_empty"), 42, 89, -12829636, false);
        guiGraphics.m_280614_(this.f_96547_, (Component)Component.m_237115_((String)"gui.primepunch.statmenu.label_rank"), 87, 160, -12829636, false);
        guiGraphics.m_280056_(this.f_96547_, RankdisplayProcedure.execute((Entity)this.entity), 114, 160, -12829636, false);
        guiGraphics.m_280614_(this.f_96547_, (Component)Component.m_237115_((String)"gui.primepunch.statmenu.label_health"), -13, 6, -12829636, false);
        guiGraphics.m_280056_(this.f_96547_, HealthstatdisplayProcedure.execute((Entity)this.entity), 33, 6, -12829636, false);
    }

    public void m_7379_() {
        super.m_7379_();
    }

    public void m_7856_() {
        super.m_7856_();
        this.button_add = Button.m_253074_((Component)Component.m_237115_((String)"gui.primepunch.statmenu.button_add"), e -> {
            PrimepunchMod.PACKET_HANDLER.sendToServer((Object)new StatmenuButtonMessage(0, this.x, this.y, this.z));
            StatmenuButtonMessage.handleButtonAction(this.entity, 0, this.x, this.y, this.z);
        }).m_252987_(this.f_97735_ + 141, this.f_97736_ + -19, 40, 20).m_253136_();
        guistate.put("button:button_add", this.button_add);
        this.m_142416_((GuiEventListener)this.button_add);
        this.button_add1 = Button.m_253074_((Component)Component.m_237115_((String)"gui.primepunch.statmenu.button_add1"), e -> {
            PrimepunchMod.PACKET_HANDLER.sendToServer((Object)new StatmenuButtonMessage(1, this.x, this.y, this.z));
            StatmenuButtonMessage.handleButtonAction(this.entity, 1, this.x, this.y, this.z);
        }).m_252987_(this.f_97735_ + 141, this.f_97736_ + 3, 40, 20).m_253136_();
        guistate.put("button:button_add1", this.button_add1);
        this.m_142416_((GuiEventListener)this.button_add1);
    }
}

