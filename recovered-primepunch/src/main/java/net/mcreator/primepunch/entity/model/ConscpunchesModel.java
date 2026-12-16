/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.resources.ResourceLocation
 *  software.bernie.geckolib.constant.DataTickets
 *  software.bernie.geckolib.core.animatable.model.CoreGeoBone
 *  software.bernie.geckolib.core.animation.AnimationState
 *  software.bernie.geckolib.model.GeoModel
 *  software.bernie.geckolib.model.data.EntityModelData
 */
package net.mcreator.primepunch.entity.model;

import net.mcreator.primepunch.entity.ConscpunchesEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.constant.DataTickets;
import software.bernie.geckolib.core.animatable.model.CoreGeoBone;
import software.bernie.geckolib.core.animation.AnimationState;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.model.data.EntityModelData;

public class ConscpunchesModel
extends GeoModel<ConscpunchesEntity> {
    public ResourceLocation getAnimationResource(ConscpunchesEntity entity) {
        return new ResourceLocation("primepunch", "animations/consecutivenrm.animation.json");
    }

    public ResourceLocation getModelResource(ConscpunchesEntity entity) {
        return new ResourceLocation("primepunch", "geo/consecutivenrm.geo.json");
    }

    public ResourceLocation getTextureResource(ConscpunchesEntity entity) {
        return new ResourceLocation("primepunch", "textures/entities/" + entity.getTexture() + ".png");
    }

    public void setCustomAnimations(ConscpunchesEntity animatable, long instanceId, AnimationState animationState) {
        CoreGeoBone head = this.getAnimationProcessor().getBone("bone10");
        if (head != null) {
            EntityModelData entityData = (EntityModelData)animationState.getData(DataTickets.ENTITY_MODEL_DATA);
            head.setRotX(entityData.headPitch() * ((float)Math.PI / 180));
            head.setRotY(entityData.netHeadYaw() * ((float)Math.PI / 180));
        }
    }
}

