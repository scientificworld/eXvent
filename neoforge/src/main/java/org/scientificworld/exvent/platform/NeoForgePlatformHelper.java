package org.scientificworld.exvent.platform;

import net.minecraft.server.level.ServerPlayer;
import net.neoforged.neoforge.common.NeoForge;
import org.scientificworld.exvent.Location;
import org.scientificworld.exvent.event.PlayerMoveEvent;
import org.scientificworld.exvent.platform.services.IPlatformHelper;
import net.neoforged.fml.ModList;
import net.neoforged.fml.loading.FMLLoader;

public class NeoForgePlatformHelper implements IPlatformHelper {

    @Override
    public String getPlatformName() {

        return "NeoForge";
    }

    @Override
    public boolean isModLoaded(String modId) {

        return ModList.get().isLoaded(modId);
    }

    @Override
    public boolean isDevelopmentEnvironment() {

        return !FMLLoader.isProduction();
    }

    @Override
    public void firePlayerMove(ServerPlayer player, Location from, Location to) {
        var event = new PlayerMoveEvent(player, from, to);
        NeoForge.EVENT_BUS.post(event);
    }
}