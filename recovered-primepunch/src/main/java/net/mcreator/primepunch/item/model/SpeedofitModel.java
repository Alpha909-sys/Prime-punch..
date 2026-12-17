/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.resources.ResourceLocation
 *  software.bernie.geckolib.model.GeoModel
 */
package net.mcreator.primepunch.item.model;

import net.mcreator.primepunch.item.SpeedofitItem;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class SpeedofitModel
extends GeoModel<SpeedofitItem> {
    public ResourceLocation getAnimationResource(SpeedofitItem object) {
        return new ResourceLocation("primepunch", "animations/speedofit.animation.json");
    }

    public ResourceLocation getModelResource(SpeedofitItem object) {
        return new ResourceLocation("primepunch", "geo/speedofit.geo.json");
    }

    public ResourceLocation getTextureResource(SpeedofitItem object) {
        return new ResourceLocation("primepunch", "textures/item/speedosoundfit.png");
    }
}

