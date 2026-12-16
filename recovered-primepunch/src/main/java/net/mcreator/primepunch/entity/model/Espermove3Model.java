/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.resources.ResourceLocation
 *  software.bernie.geckolib.model.GeoModel
 */
package net.mcreator.primepunch.entity.model;

import net.mcreator.primepunch.entity.Espermove3Entity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class Espermove3Model
extends GeoModel<Espermove3Entity> {
    public ResourceLocation getAnimationResource(Espermove3Entity entity) {
        return new ResourceLocation("primepunch", "animations/espermove3.animation.json");
    }

    public ResourceLocation getModelResource(Espermove3Entity entity) {
        return new ResourceLocation("primepunch", "geo/espermove3.geo.json");
    }

    public ResourceLocation getTextureResource(Espermove3Entity entity) {
        return new ResourceLocation("primepunch", "textures/entities/" + entity.getTexture() + ".png");
    }
}

