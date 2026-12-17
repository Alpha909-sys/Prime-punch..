/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.resources.ResourceLocation
 *  software.bernie.geckolib.model.GeoModel
 */
package net.mcreator.primepunch.entity.model;

import net.mcreator.primepunch.entity.BarragevfxEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class BarragevfxModel
extends GeoModel<BarragevfxEntity> {
    public ResourceLocation getAnimationResource(BarragevfxEntity entity) {
        return new ResourceLocation("primepunch", "animations/barrage.animation.json");
    }

    public ResourceLocation getModelResource(BarragevfxEntity entity) {
        return new ResourceLocation("primepunch", "geo/barrage.geo.json");
    }

    public ResourceLocation getTextureResource(BarragevfxEntity entity) {
        return new ResourceLocation("primepunch", "textures/entities/" + entity.getTexture() + ".png");
    }
}

