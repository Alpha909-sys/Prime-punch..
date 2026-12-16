/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.resources.ResourceLocation
 *  software.bernie.geckolib.model.GeoModel
 */
package net.mcreator.primepunch.entity.model;

import net.mcreator.primepunch.entity.SonicFlashVfxEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class SonicFlashVfxModel
extends GeoModel<SonicFlashVfxEntity> {
    public ResourceLocation getAnimationResource(SonicFlashVfxEntity entity) {
        return new ResourceLocation("primepunch", "animations/sonicflashvfx.animation.json");
    }

    public ResourceLocation getModelResource(SonicFlashVfxEntity entity) {
        return new ResourceLocation("primepunch", "geo/sonicflashvfx.geo.json");
    }

    public ResourceLocation getTextureResource(SonicFlashVfxEntity entity) {
        return new ResourceLocation("primepunch", "textures/entities/" + entity.getTexture() + ".png");
    }
}

