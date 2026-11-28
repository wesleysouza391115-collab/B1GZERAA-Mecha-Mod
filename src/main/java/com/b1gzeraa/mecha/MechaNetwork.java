package com.b1gzeraa.mecha;

import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.network.NetworkRegistry;
import net.minecraftforge.network.simple.SimpleChannel;
import net.minecraftforge.network.NetworkEvent;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import java.util.function.Supplier;

public final class MechaNetwork {
    private static final String VERSION = "1";
    private static int id = 0;
    public static final SimpleChannel CHANNEL = NetworkRegistry.newSimpleChannel(
            new ResourceLocation(MechaMod.MOD_ID, "main"), () -> VERSION, VERSION::equals, VERSION::equals);

    private MechaNetwork() {}

    public static void register() {
        CHANNEL.messageBuilder(ActionPacket.class, id++)
                .encoder(ActionPacket::encode).decoder(ActionPacket::decode)
                .consumerMainThread(ActionPacket::handle).add();
    }

    public static void sendAction(byte action) {
        CHANNEL.sendToServer(new ActionPacket(action));
    }

    public record ActionPacket(byte action) {
        void encode(FriendlyByteBuf buf) { buf.writeByte(action); }
        static ActionPacket decode(FriendlyByteBuf buf) { return new ActionPacket(buf.readByte()); }
        static void handle(ActionPacket packet, Supplier<NetworkEvent.Context> supplier) {
            NetworkEvent.Context ctx = supplier.get();
            ctx.enqueueWork(() -> {
                ServerPlayer player = ctx.getSender();
                if (player == null) return;
                switch (packet.action) {
                    case 0 -> MechaState.toggle(player);
                    case 1 -> MechaState.fireCannon(player);
                    case 2 -> MechaState.fireMissile(player);
                }
            });
            ctx.setPacketHandled(true);
        }
    }
}
