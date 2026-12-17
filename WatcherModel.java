package com.watcher.client;

import com.watcher.WatcherEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class WatcherModel extends GeoModel<WatcherEntity> {
    @Override
    public ResourceLocation getModelResource(WatcherEntity entity) {
        return new ResourceLocation("watcher", "geo/watcher.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(WatcherEntity entity) {
        return new ResourceLocation("watcher", "textures/entity/watcher.png");
    }

    @Override
    public ResourceLocation getAnimationResource(WatcherEntity entity) {
        return new ResourceLocation("watcher", "animations/watcher.animation.json");
    }
}
