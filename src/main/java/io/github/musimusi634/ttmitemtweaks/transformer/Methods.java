package io.github.musimusi634.ttmitemtweaks.transformer;

import io.github.musimusi634.ttmitemtweaks.TTMItemTweaks;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemCooldowns;

import java.lang.reflect.Field;

@SuppressWarnings("unused")
public class Methods {
    private static final ItemCooldowns EMPTY_ITEM_COOLDOWNS;

    static {
        ItemCooldowns emptyItemCooldowns = null;
        try {
            @SuppressWarnings("JavaReflectionMemberAccess")
            Field field = Player.class.getDeclaredField("the_trial_monolith$EMPTY_ITEM_COOLDOWNS");
            field.setAccessible(true);
            emptyItemCooldowns = (ItemCooldowns) field.get(null);
        } catch (NoSuchFieldException | IllegalAccessException e) {
            TTMItemTweaks.LOGGER.error("Failed to get the_trial_monolith$EMPTY_ITEM_COOLDOWNS!",e);
            throw new RuntimeException(e);
        } finally {
            EMPTY_ITEM_COOLDOWNS = emptyItemCooldowns;
        }
    }

    public static ItemCooldowns modifyGetCooldowns(ItemCooldowns originalValue, Player player) {
        if (EMPTY_ITEM_COOLDOWNS == null) return originalValue;
        if (originalValue == EMPTY_ITEM_COOLDOWNS) return player.cooldowns;
        return originalValue;
    }
}
