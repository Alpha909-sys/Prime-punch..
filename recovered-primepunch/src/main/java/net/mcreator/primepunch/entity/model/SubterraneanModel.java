/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.resources.ResourceLocation
 *  software.bernie.geckolib.model.GeoModel
 */
package net.mcreator.primepunch.entity.model;

import net.mcreator.primepunch.entity.SubterraneanEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class SubterraneanModel
extends GeoModel<SubterraneanEntity> {
    public ResourceLocation getAnimationResource(SubterraneanEntity entity) {
        return new ResourceLocation("primepunch", "animations/subterranian.animation.json");
    }

    public ResourceLocation getModelResource(SubterraneanEntity entity) {
        return new ResourceLocation("primepunch", "geo/subterranian.geo.json");
    }

    public ResourceLocation getTextureResource(SubterraneanEntity entity) {
        return new ResourceLocation("primepunch", "textures/entities/" + entity.getTexture() + ".png");
    }
}

