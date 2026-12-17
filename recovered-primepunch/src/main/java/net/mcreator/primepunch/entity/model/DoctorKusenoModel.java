/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.resources.ResourceLocation
 *  software.bernie.geckolib.model.GeoModel
 */
package net.mcreator.primepunch.entity.model;

import net.mcreator.primepunch.entity.DoctorKusenoEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class DoctorKusenoModel
extends GeoModel<DoctorKusenoEntity> {
    public ResourceLocation getAnimationResource(DoctorKusenoEntity entity) {
        return new ResourceLocation("primepunch", "animations/kuseno.animation.json");
    }

    public ResourceLocation getModelResource(DoctorKusenoEntity entity) {
        return new ResourceLocation("primepunch", "geo/kuseno.geo.json");
    }

    public ResourceLocation getTextureResource(DoctorKusenoEntity entity) {
        return new ResourceLocation("primepunch", "textures/entities/" + entity.getTexture() + ".png");
    }
}

