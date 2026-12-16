/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.resources.ResourceLocation
 *  software.bernie.geckolib.model.GeoModel
 */
package net.mcreator.primepunch.entity.model;

import net.mcreator.primepunch.entity.EspermeteorEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class EspermeteorModel
extends GeoModel<EspermeteorEntity> {
    public ResourceLocation getAnimationResource(EspermeteorEntity entity) {
        return new ResourceLocation("primepunch", "animations/espermeteor.animation.json");
    }

    public ResourceLocation getModelResource(EspermeteorEntity entity) {
        return new ResourceLocation("primepunch", "geo/espermeteor.geo.json");
    }

    public ResourceLocation getTextureResource(EspermeteorEntity entity) {
        return new ResourceLocation("primepunch", "textures/entities/" + entity.getTexture() + ".png");
    }
}

