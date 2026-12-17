package org.scientificworld.exvent.platform;

import net.minecraft.server.level.ServerPlayer;
import org.scientificworld.exvent.Location;
import org.scientificworld.exvent.platform.services.IPlatformHelper;
import net.fabricmc.loader.api.FabricLoader;

public class FabricPlatformHelper implements IPlatformHelper {

    @Override
    public String getPlatformName() {
        return "Fabric";
    }

    @Override
    public boolean isModLoaded(String modId) {

        return FabricLoader.getInstance().isModLoaded(modId);
    }

    @Override
    public boolean isDevelopmentEnvironment() {

        return FabricLoader.getInstance().isDevelopmentEnvironment();
    }

    @Override
    public void firePlayerMove(ServerPlayer player, Location from, Location to) {
    }
}
