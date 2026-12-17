/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.EquipmentSlot
 *  net.minecraft.world.item.ArmorItem
 *  net.minecraft.world.item.Item
 *  net.minecraft.world.item.ItemStack
 *  net.minecraftforge.event.TickEvent$Phase
 *  net.minecraftforge.event.TickEvent$PlayerTickEvent
 *  net.minecraftforge.eventbus.api.SubscribeEvent
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  software.bernie.geckolib.animatable.GeoItem
 */
package net.mcreator.primepunch.init;

import net.mcreator.primepunch.item.EsperfitItem;
import net.mcreator.primepunch.item.MartialArtsGiItem;
import net.mcreator.primepunch.item.SpeedofitItem;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import software.bernie.geckolib.animatable.GeoItem;

@Mod.EventBusSubscriber
public class ArmorAnimationFactory {
    @SubscribeEvent
    public static void animatedArmors(TickEvent.PlayerTickEvent event) {
        String animation = "";
        if (event.phase == TickEvent.Phase.END) {
            ArmorItem animatable;
            Item item;
            if (event.player.m_6844_(EquipmentSlot.HEAD).m_41720_() != ItemStack.f_41583_.m_41720_() && event.player.m_6844_(EquipmentSlot.HEAD).m_41720_() instanceof GeoItem && !event.player.m_6844_(EquipmentSlot.HEAD).m_41784_().m_128461_("geckoAnim").equals("")) {
                animation = event.player.m_6844_(EquipmentSlot.HEAD).m_41784_().m_128461_("geckoAnim");
                event.player.m_6844_(EquipmentSlot.HEAD).m_41784_().m_128359_("geckoAnim", "");
                item = event.player.m_6844_(EquipmentSlot.HEAD).m_41720_();
                if (item instanceof MartialArtsGiItem) {
                    animatable = (MartialArtsGiItem)item;
                    if (event.player.m_9236_().m_5776_()) {
                        animatable.animationprocedure = animation;
                    }
                }
                if ((item = event.player.m_6844_(EquipmentSlot.HEAD).m_41720_()) instanceof SpeedofitItem) {
                    animatable = (SpeedofitItem)item;
                    if (event.player.m_9236_().m_5776_()) {
                        ((SpeedofitItem)animatable).animationprocedure = animation;
                    }
                }
                if ((item = event.player.m_6844_(EquipmentSlot.HEAD).m_41720_()) instanceof EsperfitItem) {
                    animatable = (EsperfitItem)item;
                    if (event.player.m_9236_().m_5776_()) {
                        ((EsperfitItem)animatable).animationprocedure = animation;
                    }
                }
            }
            if (event.player.m_6844_(EquipmentSlot.CHEST).m_41720_() != ItemStack.f_41583_.m_41720_() && event.player.m_6844_(EquipmentSlot.CHEST).m_41720_() instanceof GeoItem && !event.player.m_6844_(EquipmentSlot.CHEST).m_41784_().m_128461_("geckoAnim").equals("")) {
                animation = event.player.m_6844_(EquipmentSlot.CHEST).m_41784_().m_128461_("geckoAnim");
                event.player.m_6844_(EquipmentSlot.CHEST).m_41784_().m_128359_("geckoAnim", "");
                item = event.player.m_6844_(EquipmentSlot.CHEST).m_41720_();
                if (item instanceof MartialArtsGiItem) {
                    animatable = (MartialArtsGiItem)item;
                    if (event.player.m_9236_().m_5776_()) {
                        animatable.animationprocedure = animation;
                    }
                }
                if ((item = event.player.m_6844_(EquipmentSlot.CHEST).m_41720_()) instanceof SpeedofitItem) {
                    animatable = (SpeedofitItem)item;
                    if (event.player.m_9236_().m_5776_()) {
                        ((SpeedofitItem)animatable).animationprocedure = animation;
                    }
                }
                if ((item = event.player.m_6844_(EquipmentSlot.CHEST).m_41720_()) instanceof EsperfitItem) {
                    animatable = (EsperfitItem)item;
                    if (event.player.m_9236_().m_5776_()) {
                        ((EsperfitItem)animatable).animationprocedure = animation;
                    }
                }
            }
            if (event.player.m_6844_(EquipmentSlot.LEGS).m_41720_() != ItemStack.f_41583_.m_41720_() && event.player.m_6844_(EquipmentSlot.LEGS).m_41720_() instanceof GeoItem && !event.player.m_6844_(EquipmentSlot.LEGS).m_41784_().m_128461_("geckoAnim").equals("")) {
                animation = event.player.m_6844_(EquipmentSlot.LEGS).m_41784_().m_128461_("geckoAnim");
                event.player.m_6844_(EquipmentSlot.LEGS).m_41784_().m_128359_("geckoAnim", "");
                item = event.player.m_6844_(EquipmentSlot.LEGS).m_41720_();
                if (item instanceof MartialArtsGiItem) {
                    animatable = (MartialArtsGiItem)item;
                    if (event.player.m_9236_().m_5776_()) {
                        animatable.animationprocedure = animation;
                    }
                }
                if ((item = event.player.m_6844_(EquipmentSlot.LEGS).m_41720_()) instanceof SpeedofitItem) {
                    animatable = (SpeedofitItem)item;
                    if (event.player.m_9236_().m_5776_()) {
                        ((SpeedofitItem)animatable).animationprocedure = animation;
                    }
                }
                if ((item = event.player.m_6844_(EquipmentSlot.LEGS).m_41720_()) instanceof EsperfitItem) {
                    animatable = (EsperfitItem)item;
                    if (event.player.m_9236_().m_5776_()) {
                        ((EsperfitItem)animatable).animationprocedure = animation;
                    }
                }
            }
            if (event.player.m_6844_(EquipmentSlot.FEET).m_41720_() != ItemStack.f_41583_.m_41720_() && event.player.m_6844_(EquipmentSlot.FEET).m_41720_() instanceof GeoItem && !event.player.m_6844_(EquipmentSlot.FEET).m_41784_().m_128461_("geckoAnim").equals("")) {
                animation = event.player.m_6844_(EquipmentSlot.FEET).m_41784_().m_128461_("geckoAnim");
                event.player.m_6844_(EquipmentSlot.FEET).m_41784_().m_128359_("geckoAnim", "");
                item = event.player.m_6844_(EquipmentSlot.FEET).m_41720_();
                if (item instanceof MartialArtsGiItem) {
                    animatable = (MartialArtsGiItem)item;
                    if (event.player.m_9236_().m_5776_()) {
                        animatable.animationprocedure = animation;
                    }
                }
                if ((item = event.player.m_6844_(EquipmentSlot.FEET).m_41720_()) instanceof SpeedofitItem) {
                    animatable = (SpeedofitItem)item;
                    if (event.player.m_9236_().m_5776_()) {
                        ((SpeedofitItem)animatable).animationprocedure = animation;
                    }
                }
                if ((item = event.player.m_6844_(EquipmentSlot.FEET).m_41720_()) instanceof EsperfitItem) {
                    animatable = (EsperfitItem)item;
                    if (event.player.m_9236_().m_5776_()) {
                        ((EsperfitItem)animatable).animationprocedure = animation;
                    }
                }
            }
        }
    }
}

