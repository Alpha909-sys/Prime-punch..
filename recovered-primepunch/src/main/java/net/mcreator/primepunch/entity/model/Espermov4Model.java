/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.resources.ResourceLocation
 *  software.bernie.geckolib.model.GeoModel
 */
package net.mcreator.primepunch.entity.model;

import net.mcreator.primepunch.entity.Espermov4Entity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class Espermov4Model
extends GeoModel<Espermov4Entity> {
    public ResourceLocation getAnimationResource(Espermov4Entity entity) {
        return new ResourceLocation("primepunch", "animations/espermov4.animation.json");
    }

    public ResourceLocation getModelResource(Espermov4Entity entity) {
        return new ResourceLocation("primepunch", "geo/espermov4.geo.json");
    }

    public ResourceLocation getTextureResource(Espermov4Entity entity) {
        return new ResourceLocation("primepunch", "textures/entities/" + entity.getTexture() + ".png");
    }
}

