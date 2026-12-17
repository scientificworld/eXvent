package org.scientificworld.exvent;

import net.minecraft.network.chat.Component;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.PlayerEvent.PlayerLoggedInEvent;
import org.scientificworld.exvent.event.PlayerMoveEvent;

@EventBusSubscriber(modid = Constants.MOD_ID)
public class PlayerMoveHandler {
    @SubscribeEvent
    public static void onJoin(PlayerLoggedInEvent event) {
        Constants.LOG.info("PlayerMoveHandler loaded");
    }

    @SubscribeEvent
    public static void onMove(PlayerMoveEvent event) {
        if (!event.hasChangedBlock())
            return;
        Location loc = event.getTo();
        int x = loc.getBlockX(), y = loc.getBlockY(), z = loc.getBlockZ();
        if (x % 10 == 0) {
            String msg = String.format("x=%d y=%d z=%d", x, y, z);
            event.getPlayer().sendSystemMessage(Component.literal(msg));
        }
    }
}
