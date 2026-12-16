/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.resources.ResourceLocation
 *  software.bernie.geckolib.model.GeoModel
 */
package net.mcreator.primepunch.entity.model;

import net.mcreator.primepunch.entity.CyborgEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class CyborgModel
extends GeoModel<CyborgEntity> {
    public ResourceLocation getAnimationResource(CyborgEntity entity) {
        return new ResourceLocation("primepunch", "animations/randomcyborg.animation.json");
    }

    public ResourceLocation getModelResource(CyborgEntity entity) {
        return new ResourceLocation("primepunch", "geo/randomcyborg.geo.json");
    }

    public ResourceLocation getTextureResource(CyborgEntity entity) {
        return new ResourceLocation("primepunch", "textures/entities/" + entity.getTexture() + ".png");
    }
}

