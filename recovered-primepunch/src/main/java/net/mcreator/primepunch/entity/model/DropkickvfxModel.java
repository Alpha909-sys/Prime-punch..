/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.resources.ResourceLocation
 *  software.bernie.geckolib.model.GeoModel
 */
package net.mcreator.primepunch.entity.model;

import net.mcreator.primepunch.entity.DropkickvfxEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class DropkickvfxModel
extends GeoModel<DropkickvfxEntity> {
    public ResourceLocation getAnimationResource(DropkickvfxEntity entity) {
        return new ResourceLocation("primepunch", "animations/dropkickvfx.animation.json");
    }

    public ResourceLocation getModelResource(DropkickvfxEntity entity) {
        return new ResourceLocation("primepunch", "geo/dropkickvfx.geo.json");
    }

    public ResourceLocation getTextureResource(DropkickvfxEntity entity) {
        return new ResourceLocation("primepunch", "textures/entities/" + entity.getTexture() + ".png");
    }
}

