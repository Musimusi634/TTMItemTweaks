package io.github.musimusi634.ttmitemtweaks.mixin;

import io.github.kosianodangoo.trialmonolith.transformer.method.EntityMethods;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(EntityMethods.class)
public class EntityMethodsMixin {
    @Inject(method = "shouldReplaceIsPickable", at = @At("HEAD"), cancellable = true,remap = false)
    private static void onShouldReplaceHealthMethod(Entity entity, CallbackInfoReturnable<Boolean> cir) {
        cir.setReturnValue(false);
        cir.cancel();
    }
}
