package com.watcher.client;

import com.watcher.WatcherEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class WatcherRenderer extends GeoEntityRenderer<WatcherEntity> {
    public WatcherRenderer(EntityRendererProvider.Context context) {
        super(context, new WatcherModel());
        this.shadowRadius = 0.55F;
    }
}
