/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.resources.ResourceLocation
 *  software.bernie.geckolib.model.GeoModel
 */
package net.mcreator.primepunch.entity.model;

import net.mcreator.primepunch.entity.UppercutvfxEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class UppercutvfxModel
extends GeoModel<UppercutvfxEntity> {
    public ResourceLocation getAnimationResource(UppercutvfxEntity entity) {
        return new ResourceLocation("primepunch", "animations/uppercut.animation.json");
    }

    public ResourceLocation getModelResource(UppercutvfxEntity entity) {
        return new ResourceLocation("primepunch", "geo/uppercut.geo.json");
    }

    public ResourceLocation getTextureResource(UppercutvfxEntity entity) {
        return new ResourceLocation("primepunch", "textures/entities/" + entity.getTexture() + ".png");
    }
}

