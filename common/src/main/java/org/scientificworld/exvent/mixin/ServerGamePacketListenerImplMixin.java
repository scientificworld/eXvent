package org.scientificworld.exvent.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.network.ServerGamePacketListenerImpl;
import org.scientificworld.exvent.Location;
import org.scientificworld.exvent.platform.Services;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ServerGamePacketListenerImpl.class)
public class ServerGamePacketListenerImplMixin {
    @Shadow public ServerPlayer player;

    @Inject(method = "handleMovePlayer",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/server/level/ServerPlayer;isPassenger()Z"))
    private void eXvent$onPlayerMove(ServerboundMovePlayerPacket packet, CallbackInfo ci,
                                     @Local(ordinal = 0) double x, @Local(ordinal = 1) double y, @Local(ordinal = 2) double z,
                                     @Local(ordinal = 0) float yaw, @Local(ordinal = 1) float pitch) {
        var from = new Location(
            this.player.getX(),
            this.player.getY(),
            this.player.getZ(),
            this.player.getYRot(),
            this.player.getXRot()
        );
        var to = new Location(
            x, y, z, yaw, pitch
        );
        if (!from.equals(to))
            Services.PLATFORM.firePlayerMove(player, from, to);
    }
}