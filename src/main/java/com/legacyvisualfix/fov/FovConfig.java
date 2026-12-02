package com.legacyvisualfix.fov;

import java.io.File;

import net.minecraftforge.common.config.Configuration;

/** Client configuration, independent of resource reload themes and tooltip animation. */
public final class FovConfig {

    // At 20 TPS, closing half the remaining gap per tick reaches 95% in about 216 ms.
    private static final int DEFAULT_TRANSITION_MS = 216;
    public static boolean enabled = true;
    public static int transitionMs = DEFAULT_TRANSITION_MS;

    private FovConfig() {}

    public static void load(File configDirectory) {
        Configuration config = new Configuration(new File(configDirectory, "legacyvisualfix/fov.cfg"), "1");
        boolean legacyConfig = config.getLoadedConfigVersion() == null;
        enabled = config.getBoolean("enabled", "fov", true, "Smooth movement FOV transitions. Restart to apply.");
        transitionMs = config.getInt(
            "transitionMs",
            "fov",
            DEFAULT_TRANSITION_MS,
            0,
            2000,
            "Time to cover 95% of a FOV multiplier change at 20 TPS. 0 restores vanilla smoothing. Restart to apply.");
        if (legacyConfig && transitionMs == 300) {
            transitionMs = DEFAULT_TRANSITION_MS;
            config.getCategory("fov")
                .get("transitionMs")
                .set(transitionMs);
        }
        if (config.hasChanged() || legacyConfig) config.save();
    }
}
