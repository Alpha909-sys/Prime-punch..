/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.resources.ResourceLocation
 *  software.bernie.geckolib.model.GeoModel
 */
package net.mcreator.primepunch.entity.model;

import net.mcreator.primepunch.entity.SpeedofsoundvfxEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class SpeedofsoundvfxModel
extends GeoModel<SpeedofsoundvfxEntity> {
    public ResourceLocation getAnimationResource(SpeedofsoundvfxEntity entity) {
        return new ResourceLocation("primepunch", "animations/speedofsoundvfx.animation.json");
    }

    public ResourceLocation getModelResource(SpeedofsoundvfxEntity entity) {
        return new ResourceLocation("primepunch", "geo/speedofsoundvfx.geo.json");
    }

    public ResourceLocation getTextureResource(SpeedofsoundvfxEntity entity) {
        return new ResourceLocation("primepunch", "textures/entities/" + entity.getTexture() + ".png");
    }
}

