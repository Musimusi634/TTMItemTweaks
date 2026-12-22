package io.github.musimusi634.ttmitemtweaks.mixin;

import io.github.kosianodangoo.trialmonolith.common.handler.TTMForgeEventHandler;
import net.minecraftforge.event.entity.player.AttackEntityEvent;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(TTMForgeEventHandler.class)
public class TTMForgeEventHandlerMixin {
    @Inject(method = "onPlayerInteractedToEntity",at = @At("HEAD"), cancellable = true,remap = false)
    private static void onOnPlayerInteractedToEntity(PlayerInteractEvent.EntityInteract event, CallbackInfo ci) {
        ci.cancel();
    }
    @Inject(method = "onAttackEntity",at = @At("HEAD"),cancellable = true,remap = false)
    private static void onOnAttackEntity(AttackEntityEvent event, CallbackInfo ci) {
        ci.cancel();
    }
}
