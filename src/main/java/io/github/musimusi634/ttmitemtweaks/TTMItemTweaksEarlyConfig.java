package io.github.musimusi634.ttmitemtweaks;

import com.electronwill.nightconfig.core.file.CommentedFileConfig;
import com.electronwill.nightconfig.core.io.WritingMode;
import net.minecraftforge.fml.loading.FMLPaths;

import java.nio.file.Path;

public class TTMItemTweaksEarlyConfig {
    private static boolean disableTeleporter;
    private static boolean nerfHighDimensionalBarrier;
    private static boolean nerfOverClocker;
    private static boolean useTransformer;

    static {
        load();
    }

    public static void load() {
        Path path = FMLPaths.CONFIGDIR.get().resolve(TTMItemTweaks.MODID + "-early.toml");
        CommentedFileConfig config = CommentedFileConfig.builder(path).sync().autosave().writingMode(WritingMode.REPLACE).build();
        try (config) {
            config.load();

            disableTeleporter = getAndInit(config,"disable_dimensional_teleporter","Disable the Dimensional Teleporter.",true);
            nerfHighDimensionalBarrier = getAndInit(config,"nerf_high_dimensional_barrier","Disable the modify isPickable() and cancelling attack/interact feature of High Dimensional Barrier.",true);
            nerfOverClocker = getAndInit(config,"nerf_overclocker","Disable the item cooldown bypass feature of OverClocker.",true);
            useTransformer = getAndInit(config,"use_transformer","Use ASM transformer to nerf OverClocker",false);
        }
    }

    private static boolean getAndInit(CommentedFileConfig config,String key,String comment,Boolean defaultValue) {
        if (!config.contains(key)) config.set(key,defaultValue);
        config.setComment(key,comment);
        return config.getOrElse(key,defaultValue);
    }

    public static boolean shouldDisableTeleporter() {return disableTeleporter;}
    public static boolean shouldNerfHighDimensionalBarrier() {return nerfHighDimensionalBarrier;}
    public static boolean shouldNerfOverClocker() {return nerfOverClocker;}
    public static boolean shouldUseTransformer() {return useTransformer;}
}
