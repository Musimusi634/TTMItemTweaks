package io.github.musimusi634.ttmitemtweaks.mixin;

import com.bawnorton.mixinsquared.TargetHandler;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemCooldowns;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = Player.class,priority = Integer.MAX_VALUE)
public class PlayerMixinMixin {
    @TargetHandler(mixin = "io.github.kosianodangoo.trialmonolith.mixin.PlayerMixin", name = "getCooldownMixin")
    @Inject(method = "@MixinSquared:Handler",at = @At("HEAD"),remap = false,cancellable = true)
    private void onGetCooldownMixin(CallbackInfoReturnable<ItemCooldowns> cir, CallbackInfo ci) {
        ci.cancel();
    }
}
