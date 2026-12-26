package org.polyfrost.mountopacity.config;

import org.polyfrost.mountopacity.MountOpacity;
import org.polyfrost.oneconfig.api.config.v1.Config;
import org.polyfrost.oneconfig.api.config.v1.annotations.Slider;

public class MountOpacityConfig extends Config {
    public MountOpacityConfig() {
        super(MountOpacity.ID + ".json", MountOpacity.NAME, Category.QOL);

        loadFrom("patcher.toml");
    }

    @Slider(
        title = "mountopacity.config.ridden-horse-opacity",
        description = "mountopacity.config.ridden-horse-opacity.description",
        min = 0F, max = 100
    )
    public int riddenHorseOpacity = 100;

    @Slider(
        title = "mountopacity.config.ridden-pig-opacity",
        description = "mountopacity.config.ridden-pig-opacity.description",
        min = 0F, max = 100
    )
    public int riddenPigOpacity = 100;

}
