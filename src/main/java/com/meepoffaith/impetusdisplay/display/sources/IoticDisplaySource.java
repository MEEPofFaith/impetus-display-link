package com.meepoffaith.impetusdisplay.display.sources;

import com.simibubi.create.content.redstone.displayLink.DisplayLinkContext;
import com.simibubi.create.content.redstone.displayLink.source.SingleLineDisplaySource;
import com.simibubi.create.content.redstone.displayLink.target.DisplayTargetStats;

import at.petrak.hexcasting.api.addldata.ADIotaHolder;
import at.petrak.hexcasting.api.casting.iota.Iota;
import gay.object.ioticblocks.IoticBlocks;
import gay.object.ioticblocks.api.IoticBlocksAPI;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.entity.BlockEntity;

public class IoticDisplaySource extends SingleLineDisplaySource{
	@Override
	protected MutableComponent provideLine(DisplayLinkContext context, DisplayTargetStats stats){
		if(!(context.level() instanceof ServerLevel serverLevel))
			return EMPTY_LINE;

		ADIotaHolder holder = IoticBlocksAPI.INSTANCE.findIotaHolder(serverLevel, context.getSourcePos());
		if(holder == null)
			return EMPTY_LINE;

		Iota iota = holder.readIota(serverLevel);
		return iota != null ? iota.display().copy() : EMPTY_LINE;
	}

	@Override
	protected boolean allowsLabeling(DisplayLinkContext context){
		return true;
	}
}
