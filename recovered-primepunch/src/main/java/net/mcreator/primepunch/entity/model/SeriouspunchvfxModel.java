/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.resources.ResourceLocation
 *  software.bernie.geckolib.model.GeoModel
 */
package net.mcreator.primepunch.entity.model;

import net.mcreator.primepunch.entity.SeriouspunchvfxEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class SeriouspunchvfxModel
extends GeoModel<SeriouspunchvfxEntity> {
    public ResourceLocation getAnimationResource(SeriouspunchvfxEntity entity) {
        return new ResourceLocation("primepunch", "animations/seriousvfx.animation.json");
    }

    public ResourceLocation getModelResource(SeriouspunchvfxEntity entity) {
        return new ResourceLocation("primepunch", "geo/seriousvfx.geo.json");
    }

    public ResourceLocation getTextureResource(SeriouspunchvfxEntity entity) {
        return new ResourceLocation("primepunch", "textures/entities/" + entity.getTexture() + ".png");
    }
}

