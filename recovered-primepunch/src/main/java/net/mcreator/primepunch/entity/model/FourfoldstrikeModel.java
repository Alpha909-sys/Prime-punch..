/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.resources.ResourceLocation
 *  software.bernie.geckolib.model.GeoModel
 */
package net.mcreator.primepunch.entity.model;

import net.mcreator.primepunch.entity.FourfoldstrikeEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class FourfoldstrikeModel
extends GeoModel<FourfoldstrikeEntity> {
    public ResourceLocation getAnimationResource(FourfoldstrikeEntity entity) {
        return new ResourceLocation("primepunch", "animations/fourfoldvfx.animation.json");
    }

    public ResourceLocation getModelResource(FourfoldstrikeEntity entity) {
        return new ResourceLocation("primepunch", "geo/fourfoldvfx.geo.json");
    }

    public ResourceLocation getTextureResource(FourfoldstrikeEntity entity) {
        return new ResourceLocation("primepunch", "textures/entities/" + entity.getTexture() + ".png");
    }
}

