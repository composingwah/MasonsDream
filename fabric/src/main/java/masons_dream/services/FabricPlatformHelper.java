package masons_dream.services;

import masons_dream.services.types.IPlatformHelper;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;

public class FabricPlatformHelper implements IPlatformHelper {

    @Override
    public String getPlatformName() {
        return "Fabric";
    }

    @Override
    public boolean isModLoaded(String modId) {
        if (FabricLoader.getInstance() != null) {
            return FabricLoader.getInstance().isModLoaded(modId);
        } else {
            return false;
        }
    }

    @Override
    public boolean isInitialized() {
        return (FabricLoader.getInstance() != null);
    }

    @Override
    public boolean isDevelopmentEnvironment() {

        return FabricLoader.getInstance().isDevelopmentEnvironment();
    }

    @Override
    public boolean isDatagenEnvironment() {
        return System.getProperty("fabric-api.datagen") != null;
    }

    @Override
    public void sendToServer(CustomPacketPayload payload) {
        ClientPlayNetworking.send(payload);
    }
}
