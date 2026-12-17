/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.resources.ResourceLocation
 *  software.bernie.geckolib.model.GeoModel
 */
package net.mcreator.primepunch.entity.model;

import net.mcreator.primepunch.entity.NormalpunchvfxEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class NormalpunchvfxModel
extends GeoModel<NormalpunchvfxEntity> {
    public ResourceLocation getAnimationResource(NormalpunchvfxEntity entity) {
        return new ResourceLocation("primepunch", "animations/normalpunch.animation.json");
    }

    public ResourceLocation getModelResource(NormalpunchvfxEntity entity) {
        return new ResourceLocation("primepunch", "geo/normalpunch.geo.json");
    }

    public ResourceLocation getTextureResource(NormalpunchvfxEntity entity) {
        return new ResourceLocation("primepunch", "textures/entities/" + entity.getTexture() + ".png");
    }
}

