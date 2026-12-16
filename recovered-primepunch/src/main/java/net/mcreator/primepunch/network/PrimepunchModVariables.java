/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.core.Direction
 *  net.minecraft.nbt.CompoundTag
 *  net.minecraft.nbt.Tag
 *  net.minecraft.network.FriendlyByteBuf
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.server.level.ServerPlayer
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.level.Level
 *  net.minecraftforge.common.capabilities.Capability
 *  net.minecraftforge.common.capabilities.CapabilityManager
 *  net.minecraftforge.common.capabilities.CapabilityToken
 *  net.minecraftforge.common.capabilities.ICapabilityProvider
 *  net.minecraftforge.common.capabilities.ICapabilitySerializable
 *  net.minecraftforge.common.capabilities.RegisterCapabilitiesEvent
 *  net.minecraftforge.common.util.FakePlayer
 *  net.minecraftforge.common.util.LazyOptional
 *  net.minecraftforge.event.AttachCapabilitiesEvent
 *  net.minecraftforge.event.entity.player.PlayerEvent$Clone
 *  net.minecraftforge.event.entity.player.PlayerEvent$PlayerChangedDimensionEvent
 *  net.minecraftforge.event.entity.player.PlayerEvent$PlayerLoggedInEvent
 *  net.minecraftforge.event.entity.player.PlayerEvent$PlayerRespawnEvent
 *  net.minecraftforge.eventbus.api.SubscribeEvent
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber$Bus
 *  net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent
 *  net.minecraftforge.network.NetworkEvent$Context
 *  net.minecraftforge.network.PacketDistributor
 */
package net.mcreator.primepunch.network;

import java.util.ArrayList;
import java.util.function.Supplier;
import net.mcreator.primepunch.PrimepunchMod;
import net.minecraft.client.Minecraft;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.CapabilityManager;
import net.minecraftforge.common.capabilities.CapabilityToken;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import net.minecraftforge.common.capabilities.ICapabilitySerializable;
import net.minecraftforge.common.capabilities.RegisterCapabilitiesEvent;
import net.minecraftforge.common.util.FakePlayer;
import net.minecraftforge.common.util.LazyOptional;
import net.minecraftforge.event.AttachCapabilitiesEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.network.NetworkEvent;
import net.minecraftforge.network.PacketDistributor;

@Mod.EventBusSubscriber(bus=Mod.EventBusSubscriber.Bus.MOD)
public class PrimepunchModVariables {
    public static final Capability<PlayerVariables> PLAYER_VARIABLES_CAPABILITY = CapabilityManager.get((CapabilityToken)new CapabilityToken<PlayerVariables>(){});

    @SubscribeEvent
    public static void init(FMLCommonSetupEvent event) {
        PrimepunchMod.addNetworkMessage(PlayerVariablesSyncMessage.class, PlayerVariablesSyncMessage::buffer, PlayerVariablesSyncMessage::new, PlayerVariablesSyncMessage::handler);
    }

    @SubscribeEvent
    public static void init(RegisterCapabilitiesEvent event) {
        event.register(PlayerVariables.class);
    }

    @SubscribeEvent
    public static void registerMessage(FMLCommonSetupEvent event) {
        PrimepunchMod.addNetworkMessage(PlayerVariablesSyncMessage.class, PlayerVariablesSyncMessage::buffer, PlayerVariablesSyncMessage::new, PlayerVariablesSyncMessage::handler);
    }

    public static class PlayerVariablesSyncMessage {
        private final int target;
        private final PlayerVariables data;

        public PlayerVariablesSyncMessage(FriendlyByteBuf buffer) {
            this.data = new PlayerVariables();
            this.data.readNBT((Tag)buffer.m_130260_());
            this.target = buffer.readInt();
        }

        public PlayerVariablesSyncMessage(PlayerVariables data, int entityid) {
            this.data = data;
            this.target = entityid;
        }

        public static void buffer(PlayerVariablesSyncMessage message, FriendlyByteBuf buffer) {
            buffer.m_130079_((CompoundTag)message.data.writeNBT());
            buffer.writeInt(message.target);
        }

        public static void handler(PlayerVariablesSyncMessage message, Supplier<NetworkEvent.Context> contextSupplier) {
            NetworkEvent.Context context = contextSupplier.get();
            context.enqueueWork(() -> {
                if (!context.getDirection().getReceptionSide().isServer()) {
                    PlayerVariables variables = (PlayerVariables)Minecraft.m_91087_().f_91074_.m_9236_().m_6815_(message.target).getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)new PlayerVariables());
                    variables.racestyle = message.data.racestyle;
                    variables.fightingstyle = message.data.fightingstyle;
                    variables.styleselected = message.data.styleselected;
                    variables.racecd1 = message.data.racecd1;
                    variables.racecd2 = message.data.racecd2;
                    variables.racecd3 = message.data.racecd3;
                    variables.racecd4 = message.data.racecd4;
                    variables.racecd5 = message.data.racecd5;
                    variables.strengthstat = message.data.strengthstat;
                    variables.smallstrengthstat = message.data.smallstrengthstat;
                    variables.bigstrengthstat = message.data.bigstrengthstat;
                    variables.hugestrengthstat = message.data.hugestrengthstat;
                    variables.statpoints = message.data.statpoints;
                    variables.exp = message.data.exp;
                    variables.expcap = message.data.expcap;
                    variables.level = message.data.level;
                    variables.amountofmoves = message.data.amountofmoves;
                    variables.healthstat = message.data.healthstat;
                    variables.rank = message.data.rank;
                    variables.fightstylecd1 = message.data.fightstylecd1;
                    variables.fightstylecd2 = message.data.fightstylecd2;
                    variables.fightstylecd3 = message.data.fightstylecd3;
                    variables.fightstylecd4 = message.data.fightstylecd4;
                    variables.fightstylecd5 = message.data.fightstylecd5;
                    variables.rep = message.data.rep;
                    variables.raceintellect = message.data.raceintellect;
                }
            });
            context.setPacketHandled(true);
        }
    }

    public static class PlayerVariables {
        public String racestyle = "none";
        public String fightingstyle = "none";
        public double styleselected = 0.0;
        public double racecd1 = 0.0;
        public double racecd2 = 0.0;
        public double racecd3 = 0.0;
        public double racecd4 = 0.0;
        public double racecd5 = 0.0;
        public double strengthstat = 0.0;
        public double smallstrengthstat = 0.0;
        public double bigstrengthstat = 0.0;
        public double hugestrengthstat = 0.0;
        public double statpoints = 0.0;
        public double exp = 0.0;
        public double expcap = 100.0;
        public double level = -0.1;
        public double amountofmoves = 0.0;
        public double healthstat = 0.0;
        public String rank = "D";
        public double fightstylecd1 = 0.0;
        public double fightstylecd2 = 0.0;
        public double fightstylecd3 = 0.0;
        public double fightstylecd4 = 0.0;
        public double fightstylecd5 = 0.0;
        public double rep = 0.0;
        public double raceintellect = 0.0;

        public void syncPlayerVariables(Entity entity) {
            if (entity instanceof ServerPlayer) {
                ServerPlayer serverPlayer = (ServerPlayer)entity;
                PrimepunchMod.PACKET_HANDLER.send(PacketDistributor.DIMENSION.with(() -> ((Level)entity.m_9236_()).m_46472_()), (Object)new PlayerVariablesSyncMessage(this, entity.m_19879_()));
            }
        }

        public Tag writeNBT() {
            CompoundTag nbt = new CompoundTag();
            nbt.m_128359_("racestyle", this.racestyle);
            nbt.m_128359_("fightingstyle", this.fightingstyle);
            nbt.m_128347_("styleselected", this.styleselected);
            nbt.m_128347_("racecd1", this.racecd1);
            nbt.m_128347_("racecd2", this.racecd2);
            nbt.m_128347_("racecd3", this.racecd3);
            nbt.m_128347_("racecd4", this.racecd4);
            nbt.m_128347_("racecd5", this.racecd5);
            nbt.m_128347_("strengthstat", this.strengthstat);
            nbt.m_128347_("smallstrengthstat", this.smallstrengthstat);
            nbt.m_128347_("bigstrengthstat", this.bigstrengthstat);
            nbt.m_128347_("hugestrengthstat", this.hugestrengthstat);
            nbt.m_128347_("statpoints", this.statpoints);
            nbt.m_128347_("exp", this.exp);
            nbt.m_128347_("expcap", this.expcap);
            nbt.m_128347_("level", this.level);
            nbt.m_128347_("amountofmoves", this.amountofmoves);
            nbt.m_128347_("healthstat", this.healthstat);
            nbt.m_128359_("rank", this.rank);
            nbt.m_128347_("fightstylecd1", this.fightstylecd1);
            nbt.m_128347_("fightstylecd2", this.fightstylecd2);
            nbt.m_128347_("fightstylecd3", this.fightstylecd3);
            nbt.m_128347_("fightstylecd4", this.fightstylecd4);
            nbt.m_128347_("fightstylecd5", this.fightstylecd5);
            nbt.m_128347_("rep", this.rep);
            nbt.m_128347_("raceintellect", this.raceintellect);
            return nbt;
        }

        public void readNBT(Tag Tag2) {
            CompoundTag nbt = (CompoundTag)Tag2;
            this.racestyle = nbt.m_128461_("racestyle");
            this.fightingstyle = nbt.m_128461_("fightingstyle");
            this.styleselected = nbt.m_128459_("styleselected");
            this.racecd1 = nbt.m_128459_("racecd1");
            this.racecd2 = nbt.m_128459_("racecd2");
            this.racecd3 = nbt.m_128459_("racecd3");
            this.racecd4 = nbt.m_128459_("racecd4");
            this.racecd5 = nbt.m_128459_("racecd5");
            this.strengthstat = nbt.m_128459_("strengthstat");
            this.smallstrengthstat = nbt.m_128459_("smallstrengthstat");
            this.bigstrengthstat = nbt.m_128459_("bigstrengthstat");
            this.hugestrengthstat = nbt.m_128459_("hugestrengthstat");
            this.statpoints = nbt.m_128459_("statpoints");
            this.exp = nbt.m_128459_("exp");
            this.expcap = nbt.m_128459_("expcap");
            this.level = nbt.m_128459_("level");
            this.amountofmoves = nbt.m_128459_("amountofmoves");
            this.healthstat = nbt.m_128459_("healthstat");
            this.rank = nbt.m_128461_("rank");
            this.fightstylecd1 = nbt.m_128459_("fightstylecd1");
            this.fightstylecd2 = nbt.m_128459_("fightstylecd2");
            this.fightstylecd3 = nbt.m_128459_("fightstylecd3");
            this.fightstylecd4 = nbt.m_128459_("fightstylecd4");
            this.fightstylecd5 = nbt.m_128459_("fightstylecd5");
            this.rep = nbt.m_128459_("rep");
            this.raceintellect = nbt.m_128459_("raceintellect");
        }
    }

    @Mod.EventBusSubscriber
    private static class PlayerVariablesProvider
    implements ICapabilitySerializable<Tag> {
        private final PlayerVariables playerVariables = new PlayerVariables();
        private final LazyOptional<PlayerVariables> instance = LazyOptional.of(() -> this.playerVariables);

        private PlayerVariablesProvider() {
        }

        @SubscribeEvent
        public static void onAttachCapabilities(AttachCapabilitiesEvent<Entity> event) {
            if (event.getObject() instanceof Player && !(event.getObject() instanceof FakePlayer)) {
                event.addCapability(new ResourceLocation("primepunch", "player_variables"), (ICapabilityProvider)new PlayerVariablesProvider());
            }
        }

        public <T> LazyOptional<T> getCapability(Capability<T> cap, Direction side) {
            return cap == PLAYER_VARIABLES_CAPABILITY ? this.instance.cast() : LazyOptional.empty();
        }

        public Tag serializeNBT() {
            return this.playerVariables.writeNBT();
        }

        public void deserializeNBT(Tag nbt) {
            this.playerVariables.readNBT(nbt);
        }
    }

    @Mod.EventBusSubscriber
    public static class EventBusVariableHandlers {
        @SubscribeEvent
        public static void onPlayerLoggedInSyncPlayerVariables(PlayerEvent.PlayerLoggedInEvent event) {
            if (!event.getEntity().m_9236_().m_5776_()) {
                for (Entity entityiterator : new ArrayList(event.getEntity().m_9236_().m_6907_())) {
                    ((PlayerVariables)entityiterator.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)new PlayerVariables())).syncPlayerVariables(entityiterator);
                }
            }
        }

        @SubscribeEvent
        public static void onPlayerRespawnedSyncPlayerVariables(PlayerEvent.PlayerRespawnEvent event) {
            if (!event.getEntity().m_9236_().m_5776_()) {
                for (Entity entityiterator : new ArrayList(event.getEntity().m_9236_().m_6907_())) {
                    ((PlayerVariables)entityiterator.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)new PlayerVariables())).syncPlayerVariables(entityiterator);
                }
            }
        }

        @SubscribeEvent
        public static void onPlayerChangedDimensionSyncPlayerVariables(PlayerEvent.PlayerChangedDimensionEvent event) {
            if (!event.getEntity().m_9236_().m_5776_()) {
                for (Entity entityiterator : new ArrayList(event.getEntity().m_9236_().m_6907_())) {
                    ((PlayerVariables)entityiterator.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)new PlayerVariables())).syncPlayerVariables(entityiterator);
                }
            }
        }

        @SubscribeEvent
        public static void clonePlayer(PlayerEvent.Clone event) {
            event.getOriginal().revive();
            PlayerVariables original = (PlayerVariables)event.getOriginal().getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)new PlayerVariables());
            PlayerVariables clone = (PlayerVariables)event.getEntity().getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)new PlayerVariables());
            clone.racestyle = original.racestyle;
            clone.fightingstyle = original.fightingstyle;
            clone.styleselected = original.styleselected;
            clone.racecd1 = original.racecd1;
            clone.racecd2 = original.racecd2;
            clone.racecd3 = original.racecd3;
            clone.racecd4 = original.racecd4;
            clone.racecd5 = original.racecd5;
            clone.strengthstat = original.strengthstat;
            clone.smallstrengthstat = original.smallstrengthstat;
            clone.bigstrengthstat = original.bigstrengthstat;
            clone.hugestrengthstat = original.hugestrengthstat;
            clone.statpoints = original.statpoints;
            clone.exp = original.exp;
            clone.expcap = original.expcap;
            clone.level = original.level;
            clone.amountofmoves = original.amountofmoves;
            clone.healthstat = original.healthstat;
            clone.rank = original.rank;
            clone.fightstylecd1 = original.fightstylecd1;
            clone.fightstylecd2 = original.fightstylecd2;
            clone.fightstylecd3 = original.fightstylecd3;
            clone.fightstylecd4 = original.fightstylecd4;
            clone.fightstylecd5 = original.fightstylecd5;
            clone.rep = original.rep;
            clone.raceintellect = original.raceintellect;
            if (!event.isWasDeath()) {
                // empty if block
            }
            if (!event.getEntity().m_9236_().m_5776_()) {
                for (Entity entityiterator : new ArrayList(event.getEntity().m_9236_().m_6907_())) {
                    ((PlayerVariables)entityiterator.getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)new PlayerVariables())).syncPlayerVariables(entityiterator);
                }
            }
        }
    }
}

