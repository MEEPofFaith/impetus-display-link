package com.meepoffaith.impetusdisplay.display.sources;

import at.petrak.hexcasting.api.casting.circles.BlockEntityAbstractImpetus;

import at.petrak.hexcasting.api.misc.MediaConstants;

import com.simibubi.create.content.redstone.displayLink.DisplayLinkContext;
import com.simibubi.create.content.redstone.displayLink.source.SingleLineDisplaySource;
import com.simibubi.create.content.redstone.displayLink.target.DisplayTargetStats;

import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.world.level.block.entity.BlockEntity;

public class ImpetusMediaDisplaySource extends SingleLineDisplaySource{
	@Override
	protected MutableComponent provideLine(DisplayLinkContext context, DisplayTargetStats stats){
		BlockEntity sourceBE = context.getSourceBlockEntity();
		if(!(sourceBE instanceof BlockEntityAbstractImpetus impetus))
			return EMPTY_LINE;

		long dust = impetus.getMedia() / MediaConstants.DUST_UNIT;

		return Component.literal("" + dust);
	}

	@Override
	protected String getTranslationKey(){
		return "impetus_media";
	}

	@Override
	protected boolean allowsLabeling(DisplayLinkContext context){
		return true;
	}
}
