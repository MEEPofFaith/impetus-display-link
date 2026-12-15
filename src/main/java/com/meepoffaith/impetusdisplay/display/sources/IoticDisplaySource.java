package com.meepoffaith.impetusdisplay.display.sources;

import at.petrak.hexcasting.api.casting.iota.Iota;

import com.simibubi.create.content.redstone.displayLink.DisplayLinkContext;
import com.simibubi.create.content.redstone.displayLink.source.SingleLineDisplaySource;
import com.simibubi.create.content.redstone.displayLink.target.DisplayTargetStats;

import at.petrak.hexcasting.api.addldata.ADIotaHolder;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.entity.BlockEntity;

public class IoticDisplaySource extends SingleLineDisplaySource{
	@Override
	protected MutableComponent provideLine(DisplayLinkContext context, DisplayTargetStats stats){
		BlockEntity sourceBE = context.getSourceBlockEntity();
		if(!(sourceBE instanceof ADIotaHolder iotaHolder))
			return EMPTY_LINE;

		Iota iota = iotaHolder.readIota((ServerLevel)context.level());
		return iota != null ? iota.display().copy() : EMPTY_LINE;
	}

	@Override
	protected boolean allowsLabeling(DisplayLinkContext context){
		return true;
	}
}
