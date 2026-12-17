/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.resources.ResourceLocation
 *  software.bernie.geckolib.model.GeoModel
 */
package net.mcreator.primepunch.entity.model;

import net.mcreator.primepunch.entity.HeavypunchvfxEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class HeavypunchvfxModel
extends GeoModel<HeavypunchvfxEntity> {
    public ResourceLocation getAnimationResource(HeavypunchvfxEntity entity) {
        return new ResourceLocation("primepunch", "animations/heavypunch.animation.json");
    }

    public ResourceLocation getModelResource(HeavypunchvfxEntity entity) {
        return new ResourceLocation("primepunch", "geo/heavypunch.geo.json");
    }

    public ResourceLocation getTextureResource(HeavypunchvfxEntity entity) {
        return new ResourceLocation("primepunch", "textures/entities/" + entity.getTexture() + ".png");
    }
}

