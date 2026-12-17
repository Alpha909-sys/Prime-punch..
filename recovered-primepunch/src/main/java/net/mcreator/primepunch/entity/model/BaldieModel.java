/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.resources.ResourceLocation
 *  software.bernie.geckolib.model.GeoModel
 */
package net.mcreator.primepunch.entity.model;

import net.mcreator.primepunch.entity.BaldieEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class BaldieModel
extends GeoModel<BaldieEntity> {
    public ResourceLocation getAnimationResource(BaldieEntity entity) {
        return new ResourceLocation("primepunch", "animations/saitama.animation.json");
    }

    public ResourceLocation getModelResource(BaldieEntity entity) {
        return new ResourceLocation("primepunch", "geo/saitama.geo.json");
    }

    public ResourceLocation getTextureResource(BaldieEntity entity) {
        return new ResourceLocation("primepunch", "textures/entities/" + entity.getTexture() + ".png");
    }
}

