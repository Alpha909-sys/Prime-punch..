/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.resources.ResourceLocation
 *  software.bernie.geckolib.model.GeoModel
 */
package net.mcreator.primepunch.entity.model;

import net.mcreator.primepunch.entity.CyborgkickvfxEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class CyborgkickvfxModel
extends GeoModel<CyborgkickvfxEntity> {
    public ResourceLocation getAnimationResource(CyborgkickvfxEntity entity) {
        return new ResourceLocation("primepunch", "animations/cyborgkickvfx.animation.json");
    }

    public ResourceLocation getModelResource(CyborgkickvfxEntity entity) {
        return new ResourceLocation("primepunch", "geo/cyborgkickvfx.geo.json");
    }

    public ResourceLocation getTextureResource(CyborgkickvfxEntity entity) {
        return new ResourceLocation("primepunch", "textures/entities/" + entity.getTexture() + ".png");
    }
}

