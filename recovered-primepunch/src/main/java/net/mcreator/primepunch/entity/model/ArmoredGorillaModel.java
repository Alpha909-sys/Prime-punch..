/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.resources.ResourceLocation
 *  software.bernie.geckolib.model.GeoModel
 */
package net.mcreator.primepunch.entity.model;

import net.mcreator.primepunch.entity.ArmoredGorillaEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class ArmoredGorillaModel
extends GeoModel<ArmoredGorillaEntity> {
    public ResourceLocation getAnimationResource(ArmoredGorillaEntity entity) {
        return new ResourceLocation("primepunch", "animations/amoredgorilla.animation.json");
    }

    public ResourceLocation getModelResource(ArmoredGorillaEntity entity) {
        return new ResourceLocation("primepunch", "geo/amoredgorilla.geo.json");
    }

    public ResourceLocation getTextureResource(ArmoredGorillaEntity entity) {
        return new ResourceLocation("primepunch", "textures/entities/" + entity.getTexture() + ".png");
    }
}

