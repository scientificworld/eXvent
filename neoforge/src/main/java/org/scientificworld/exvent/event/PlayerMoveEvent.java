package org.scientificworld.exvent.event;

import net.minecraft.server.level.ServerPlayer;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import org.scientificworld.exvent.Location;

public class PlayerMoveEvent extends PlayerEvent {
    private final Location from;
    private final Location to;

    public PlayerMoveEvent(ServerPlayer player, Location from, Location to) {
        super(player);
        this.from = from;
        this.to = to;
    }

    public ServerPlayer getPlayer() {
        return (ServerPlayer)super.getEntity();
    }

    public Location getFrom() {
        return this.from;
    }

    public Location getTo() {
        return this.to;
    }

    public boolean hasChangedBlock() {
        return this.from.hasChangedBlock(this.to);
    }
}
