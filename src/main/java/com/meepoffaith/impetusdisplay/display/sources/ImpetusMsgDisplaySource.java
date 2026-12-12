package com.meepoffaith.impetusdisplay.display.sources;

import at.petrak.hexcasting.api.casting.circles.BlockEntityAbstractImpetus;

import com.simibubi.create.content.redstone.displayLink.DisplayLinkContext;
import com.simibubi.create.content.redstone.displayLink.source.SingleLineDisplaySource;
import com.simibubi.create.content.redstone.displayLink.target.DisplayTargetStats;

import net.minecraft.network.chat.MutableComponent;
import net.minecraft.world.level.block.entity.BlockEntity;

public class ImpetusMsgDisplaySource extends SingleLineDisplaySource{
	@Override
	protected MutableComponent provideLine(DisplayLinkContext context, DisplayTargetStats stats){
		BlockEntity sourceBE = context.getSourceBlockEntity();
		if(!(sourceBE instanceof BlockEntityAbstractImpetus impetus) || impetus.getDisplayMsg() == null)
			return EMPTY_LINE;

		return impetus.getDisplayMsg().copy();
	}

	@Override
	protected boolean allowsLabeling(DisplayLinkContext context){
		return false;
	}
}
