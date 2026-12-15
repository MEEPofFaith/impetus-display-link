package com.meepoffaith.impetusdisplay.content.equipment;

import com.meepoffaith.impetusdisplay.init.ImpDispPartialModels;
import com.mojang.blaze3d.vertex.PoseStack;

import io.github.fabricators_of_create.porting_lib.models.TransformTypeDependentItemBakedModel;
import net.fabricmc.fabric.api.renderer.v1.model.ForwardingBakedModel;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.world.item.ItemDisplayContext;

public class LensGogglesModel extends ForwardingBakedModel implements TransformTypeDependentItemBakedModel{
	protected BakedModel itemModel;

	public LensGogglesModel(BakedModel template) {
		this.itemModel = wrapped = template;
	}

	@Override
	public BakedModel applyTransform(ItemDisplayContext itemDisplayContext, PoseStack poseStack, boolean b, DefaultTransform defaultTransform){
		if (itemDisplayContext == ItemDisplayContext.HEAD){
			BakedModel headGoggles = ImpDispPartialModels.LENS_GOGGLES.get();
			defaultTransform.apply(headGoggles);
			return headGoggles;
		}
		defaultTransform.apply(this);
		return this;
	}
}
