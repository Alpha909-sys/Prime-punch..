/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.resources.ResourceLocation
 *  software.bernie.geckolib.model.GeoModel
 */
package net.mcreator.primepunch.entity.model;

import net.mcreator.primepunch.entity.EspervfxEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class EspervfxModel
extends GeoModel<EspervfxEntity> {
    public ResourceLocation getAnimationResource(EspervfxEntity entity) {
        return new ResourceLocation("primepunch", "animations/esperpushvfx.animation.json");
    }

    public ResourceLocation getModelResource(EspervfxEntity entity) {
        return new ResourceLocation("primepunch", "geo/esperpushvfx.geo.json");
    }

    public ResourceLocation getTextureResource(EspervfxEntity entity) {
        return new ResourceLocation("primepunch", "textures/entities/" + entity.getTexture() + ".png");
    }
}

