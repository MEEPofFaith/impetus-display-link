package com.meepoffaith.scroggling.display.sources;

import com.meepoffaith.scroggling.interop.Mods;
import com.simibubi.create.content.redstone.displayLink.DisplayLinkContext;
import com.simibubi.create.content.redstone.displayLink.source.SingleLineDisplaySource;
import com.simibubi.create.content.redstone.displayLink.target.DisplayTargetStats;

import at.petrak.hexcasting.api.addldata.ADIotaHolder;
import at.petrak.hexcasting.api.casting.iota.Iota;
import gay.object.ioticblocks.api.IoticBlocksAPI;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.server.level.ServerLevel;
import ram.talia.moreiotas.api.casting.iota.StringIota;

public class IoticDisplaySource extends SingleLineDisplaySource{
	@Override
	protected MutableComponent provideLine(DisplayLinkContext context, DisplayTargetStats stats){
		if(!(context.level() instanceof ServerLevel serverLevel))
			return EMPTY_LINE;

		ADIotaHolder holder = IoticBlocksAPI.INSTANCE.findIotaHolder(serverLevel, context.getSourcePos());
		if(holder == null)
			return EMPTY_LINE;

		Iota iota = holder.readIota(serverLevel);
		if(Mods.MOREIOTAS.isLoaded() && iota instanceof StringIota str)
			return Component.literal(str.getString());
		return iota != null ? iota.display().copy() : EMPTY_LINE;
	}

	@Override
	protected boolean allowsLabeling(DisplayLinkContext context){
		return true;
	}
}
