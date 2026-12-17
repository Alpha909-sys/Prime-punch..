/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.resources.ResourceLocation
 *  software.bernie.geckolib.model.GeoModel
 */
package net.mcreator.primepunch.entity.model;

import net.mcreator.primepunch.entity.GenosEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class GenosModel
extends GeoModel<GenosEntity> {
    public ResourceLocation getAnimationResource(GenosEntity entity) {
        return new ResourceLocation("primepunch", "animations/genos.animation.json");
    }

    public ResourceLocation getModelResource(GenosEntity entity) {
        return new ResourceLocation("primepunch", "geo/genos.geo.json");
    }

    public ResourceLocation getTextureResource(GenosEntity entity) {
        return new ResourceLocation("primepunch", "textures/entities/" + entity.getTexture() + ".png");
    }
}

