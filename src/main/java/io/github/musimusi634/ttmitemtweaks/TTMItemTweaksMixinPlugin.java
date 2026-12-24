package io.github.musimusi634.ttmitemtweaks;

import io.github.musimusi634.ttmitemtweaks.transformer.GenericTransformer;
import org.objectweb.asm.tree.ClassNode;
import org.spongepowered.asm.mixin.extensibility.IMixinConfigPlugin;
import org.spongepowered.asm.mixin.extensibility.IMixinInfo;

import java.util.List;
import java.util.Set;

public class TTMItemTweaksMixinPlugin implements IMixinConfigPlugin {
    @Override
    public void onLoad(String mixinPackage) {

    }

    @Override
    public String getRefMapperConfig() {
        return "";
    }

    @Override
    public boolean shouldApplyMixin(String targetClassName, String mixinClassName) {
        return switch (mixinClassName) {
            case "io.github.musimusi634.ttmitemtweaks.mixin.EntityMethodsMixin",
                 "io.github.musimusi634.ttmitemtweaks.mixin.TTMForgeEventHandlerMixin" ->
                    TTMItemTweaksEarlyConfig.shouldNerfHighDimensionalBarrier();
            case "io.github.musimusi634.ttmitemtweaks.mixin.PlayerMixinMixin" ->
                    TTMItemTweaksEarlyConfig.shouldNerfOverClocker();
            case "io.github.musimusi634.ttmitemtweaks.mixin.EntityTeleportHelperMixin" ->
                    TTMItemTweaksEarlyConfig.shouldDisableTeleporter();
            default -> true;
        };

    }

    @Override
    public void acceptTargets(Set<String> myTargets, Set<String> otherTargets) {

    }

    @Override
    public List<String> getMixins() {
        return List.of();
    }

    @Override
    public void preApply(String targetClassName, ClassNode targetClass, String mixinClassName, IMixinInfo mixinInfo) {

    }

    @Override
    public void postApply(String targetClassName, ClassNode targetClass, String mixinClassName, IMixinInfo mixinInfo) {
        if (!TTMItemTweaksEarlyConfig.shouldUseTransformer() || !mixinClassName.equals("io.github.musimusi634.ttmitemtweaks.mixin.PlayerMixin")) return;
        GenericTransformer.transform(targetClass);
    }
}
