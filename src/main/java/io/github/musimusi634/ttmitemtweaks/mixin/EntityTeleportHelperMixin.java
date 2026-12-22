package io.github.musimusi634.ttmitemtweaks.mixin;

import io.github.kosianodangoo.trialmonolith.common.helper.EntityTeleportHelper;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(EntityTeleportHelper.class)
public class EntityTeleportHelperMixin {
    @Inject(method = "teleport(Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/phys/Vec3;)Z", at = @At("HEAD"), cancellable = true,remap = false)
    private static void onTeleport(Entity entity, Vec3 target, CallbackInfoReturnable<Boolean> cir) {
        cir.setReturnValue(false);
        cir.cancel();
    }
    @Inject(method = "teleport(Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/server/level/ServerLevel;)Z", at = @At("HEAD"), cancellable = true,remap = false)
    private static void onTeleportDimension(Entity entity, Vec3 target, ServerLevel level, CallbackInfoReturnable<Boolean> cir) {
        cir.setReturnValue(false);
        cir.cancel();
    }
}
