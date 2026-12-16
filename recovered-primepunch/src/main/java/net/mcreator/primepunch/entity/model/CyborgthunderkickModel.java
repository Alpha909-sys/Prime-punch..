/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.resources.ResourceLocation
 *  software.bernie.geckolib.model.GeoModel
 */
package net.mcreator.primepunch.entity.model;

import net.mcreator.primepunch.entity.CyborgthunderkickEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class CyborgthunderkickModel
extends GeoModel<CyborgthunderkickEntity> {
    public ResourceLocation getAnimationResource(CyborgthunderkickEntity entity) {
        return new ResourceLocation("primepunch", "animations/cyborgthundervfx.animation.json");
    }

    public ResourceLocation getModelResource(CyborgthunderkickEntity entity) {
        return new ResourceLocation("primepunch", "geo/cyborgthundervfx.geo.json");
    }

    public ResourceLocation getTextureResource(CyborgthunderkickEntity entity) {
        return new ResourceLocation("primepunch", "textures/entities/" + entity.getTexture() + ".png");
    }
}

