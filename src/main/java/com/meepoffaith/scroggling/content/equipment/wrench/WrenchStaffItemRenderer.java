package com.meepoffaith.scroggling.content.equipment.wrench;

import com.meepoffaith.scroggling.Scroggling;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import com.simibubi.create.Create;
import com.simibubi.create.foundation.blockEntity.behaviour.scrollValue.ScrollValueHandler;
import com.simibubi.create.foundation.item.render.CustomRenderedItemModel;
import com.simibubi.create.foundation.item.render.CustomRenderedItemModelRenderer;

import com.simibubi.create.foundation.item.render.PartialItemModelRenderer;

import dev.engine_room.flywheel.lib.model.baked.PartialModel;
import net.createmod.catnip.animation.AnimationTickHolder;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;

public class WrenchStaffItemRenderer extends CustomRenderedItemModelRenderer{
	protected static final PartialModel COG = PartialModel.of(Scroggling.id("item/staff_wrench/cog"));
	protected static final PartialModel HEAD = PartialModel.of(Scroggling.id("item/staff_wrench/head"));

	@Override
	protected void render(ItemStack stack, CustomRenderedItemModel model, PartialItemModelRenderer renderer, ItemDisplayContext transformType,
						  PoseStack ms, MultiBufferSource buffer, int light, int overlay) {
		renderer.render(model.getOriginalModel(), light);

		float st = AnimationTickHolder.getRenderTime() / 20;
		float mag = 0.5f/16f;
		double headOffset = mag * (Math.sin(st) + 1);
		ms.translate(0, headOffset, 0);
		renderer.renderGlowing(HEAD.get(), light);
		ms.translate(0, -headOffset, 0);

		float yOffset = -1f/16f;
		ms.translate(0, -yOffset, 0);
		ms.mulPose(Axis.ZP.rotationDegrees(ScrollValueHandler.getScroll(AnimationTickHolder.getPartialTicks())));
		ms.translate(0, yOffset, 0);
		renderer.render(COG.get(), light);
	}
}
