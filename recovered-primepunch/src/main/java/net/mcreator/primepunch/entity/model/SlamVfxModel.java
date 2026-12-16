/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.resources.ResourceLocation
 *  software.bernie.geckolib.model.GeoModel
 */
package net.mcreator.primepunch.entity.model;

import net.mcreator.primepunch.entity.SlamVfxEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class SlamVfxModel
extends GeoModel<SlamVfxEntity> {
    public ResourceLocation getAnimationResource(SlamVfxEntity entity) {
        return new ResourceLocation("primepunch", "animations/slam.animation.json");
    }

    public ResourceLocation getModelResource(SlamVfxEntity entity) {
        return new ResourceLocation("primepunch", "geo/slam.geo.json");
    }

    public ResourceLocation getTextureResource(SlamVfxEntity entity) {
        return new ResourceLocation("primepunch", "textures/entities/" + entity.getTexture() + ".png");
    }
}

