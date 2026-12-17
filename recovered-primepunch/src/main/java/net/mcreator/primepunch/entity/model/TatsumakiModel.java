/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.resources.ResourceLocation
 *  software.bernie.geckolib.model.GeoModel
 */
package net.mcreator.primepunch.entity.model;

import net.mcreator.primepunch.entity.TatsumakiEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class TatsumakiModel
extends GeoModel<TatsumakiEntity> {
    public ResourceLocation getAnimationResource(TatsumakiEntity entity) {
        return new ResourceLocation("primepunch", "animations/tatsumaki.animation.json");
    }

    public ResourceLocation getModelResource(TatsumakiEntity entity) {
        return new ResourceLocation("primepunch", "geo/tatsumaki.geo.json");
    }

    public ResourceLocation getTextureResource(TatsumakiEntity entity) {
        return new ResourceLocation("primepunch", "textures/entities/" + entity.getTexture() + ".png");
    }
}

