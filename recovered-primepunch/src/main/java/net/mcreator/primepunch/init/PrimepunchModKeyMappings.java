/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.KeyMapping
 *  net.minecraft.client.Minecraft
 *  net.minecraft.world.entity.player.Player
 *  net.minecraftforge.api.distmarker.Dist
 *  net.minecraftforge.client.event.RegisterKeyMappingsEvent
 *  net.minecraftforge.event.TickEvent$ClientTickEvent
 *  net.minecraftforge.eventbus.api.SubscribeEvent
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber$Bus
 */
package net.mcreator.primepunch.init;

import net.mcreator.primepunch.PrimepunchMod;
import net.mcreator.primepunch.network.CMessage;
import net.mcreator.primepunch.network.GMessage;
import net.mcreator.primepunch.network.HMessage;
import net.mcreator.primepunch.network.MMessage;
import net.mcreator.primepunch.network.RMessage;
import net.mcreator.primepunch.network.VMessage;
import net.mcreator.primepunch.network.XMessage;
import net.mcreator.primepunch.network.ZMessage;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RegisterKeyMappingsEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(bus=Mod.EventBusSubscriber.Bus.MOD, value={Dist.CLIENT})
public class PrimepunchModKeyMappings {
    public static final KeyMapping Z = new KeyMapping("key.primepunch.z", 90, "key.categories.misc"){
        private boolean isDownOld = false;

        public void m_7249_(boolean isDown) {
            super.m_7249_(isDown);
            if (this.isDownOld != isDown && isDown) {
                PrimepunchMod.PACKET_HANDLER.sendToServer((Object)new ZMessage(0, 0));
                ZMessage.pressAction((Player)Minecraft.m_91087_().f_91074_, 0, 0);
            }
            this.isDownOld = isDown;
        }
    };
    public static final KeyMapping X = new KeyMapping("key.primepunch.x", 88, "key.categories.misc"){
        private boolean isDownOld = false;

        public void m_7249_(boolean isDown) {
            super.m_7249_(isDown);
            if (this.isDownOld != isDown && isDown) {
                PrimepunchMod.PACKET_HANDLER.sendToServer((Object)new XMessage(0, 0));
                XMessage.pressAction((Player)Minecraft.m_91087_().f_91074_, 0, 0);
            }
            this.isDownOld = isDown;
        }
    };
    public static final KeyMapping C = new KeyMapping("key.primepunch.c", 67, "key.categories.misc"){
        private boolean isDownOld = false;

        public void m_7249_(boolean isDown) {
            super.m_7249_(isDown);
            if (this.isDownOld != isDown && isDown) {
                PrimepunchMod.PACKET_HANDLER.sendToServer((Object)new CMessage(0, 0));
                CMessage.pressAction((Player)Minecraft.m_91087_().f_91074_, 0, 0);
            }
            this.isDownOld = isDown;
        }
    };
    public static final KeyMapping V = new KeyMapping("key.primepunch.v", 86, "key.categories.misc"){
        private boolean isDownOld = false;

        public void m_7249_(boolean isDown) {
            super.m_7249_(isDown);
            if (this.isDownOld != isDown && isDown) {
                PrimepunchMod.PACKET_HANDLER.sendToServer((Object)new VMessage(0, 0));
                VMessage.pressAction((Player)Minecraft.m_91087_().f_91074_, 0, 0);
            }
            this.isDownOld = isDown;
        }
    };
    public static final KeyMapping G = new KeyMapping("key.primepunch.g", 71, "key.categories.misc"){
        private boolean isDownOld = false;

        public void m_7249_(boolean isDown) {
            super.m_7249_(isDown);
            if (this.isDownOld != isDown && isDown) {
                PrimepunchMod.PACKET_HANDLER.sendToServer((Object)new GMessage(0, 0));
                GMessage.pressAction((Player)Minecraft.m_91087_().f_91074_, 0, 0);
            }
            this.isDownOld = isDown;
        }
    };
    public static final KeyMapping M = new KeyMapping("key.primepunch.m", 77, "key.categories.misc"){
        private boolean isDownOld = false;

        public void m_7249_(boolean isDown) {
            super.m_7249_(isDown);
            if (this.isDownOld != isDown && isDown) {
                PrimepunchMod.PACKET_HANDLER.sendToServer((Object)new MMessage(0, 0));
                MMessage.pressAction((Player)Minecraft.m_91087_().f_91074_, 0, 0);
            }
            this.isDownOld = isDown;
        }
    };
    public static final KeyMapping R = new KeyMapping("key.primepunch.r", 82, "key.categories.misc"){
        private boolean isDownOld = false;

        public void m_7249_(boolean isDown) {
            super.m_7249_(isDown);
            if (this.isDownOld != isDown && isDown) {
                PrimepunchMod.PACKET_HANDLER.sendToServer((Object)new RMessage(0, 0));
                RMessage.pressAction((Player)Minecraft.m_91087_().f_91074_, 0, 0);
            }
            this.isDownOld = isDown;
        }
    };
    public static final KeyMapping H = new KeyMapping("key.primepunch.h", 72, "key.categories.misc"){
        private boolean isDownOld = false;

        public void m_7249_(boolean isDown) {
            super.m_7249_(isDown);
            if (this.isDownOld != isDown && isDown) {
                PrimepunchMod.PACKET_HANDLER.sendToServer((Object)new HMessage(0, 0));
                HMessage.pressAction((Player)Minecraft.m_91087_().f_91074_, 0, 0);
            }
            this.isDownOld = isDown;
        }
    };

    @SubscribeEvent
    public static void registerKeyMappings(RegisterKeyMappingsEvent event) {
        event.register(Z);
        event.register(X);
        event.register(C);
        event.register(V);
        event.register(G);
        event.register(M);
        event.register(R);
        event.register(H);
    }

    @Mod.EventBusSubscriber(value={Dist.CLIENT})
    public static class KeyEventListener {
        @SubscribeEvent
        public static void onClientTick(TickEvent.ClientTickEvent event) {
            if (Minecraft.m_91087_().f_91080_ == null) {
                Z.m_90859_();
                X.m_90859_();
                C.m_90859_();
                V.m_90859_();
                G.m_90859_();
                M.m_90859_();
                R.m_90859_();
                H.m_90859_();
            }
        }
    }
}

