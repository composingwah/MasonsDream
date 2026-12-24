package masons_dream;

import masons_dream.network.BiomeStaffSwingPayload;
import masons_dream.network.MasonsDreamNetwork;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;

public final class MDFabricNetworkHandler {

    public static void register() {
        PayloadTypeRegistry.serverboundPlay().register(
                BiomeStaffSwingPayload.TYPE,
                BiomeStaffSwingPayload.STREAM_CODEC
        );

        ServerPlayNetworking.registerGlobalReceiver(
                BiomeStaffSwingPayload.TYPE,
                ((payload, context) -> context.server().execute(() ->
                        MasonsDreamNetwork.handleBiomeStaffSwing(context.player())))
        );
    }
}
