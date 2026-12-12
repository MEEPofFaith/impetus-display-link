package com.meepoffaith.impetusdisplay.display.sources;

import java.util.ArrayList;
import java.util.List;

import com.meepoffaith.impetusdisplay.util.ImpetusDisplayLang;
import com.simibubi.create.api.behaviour.display.DisplaySource;
import com.simibubi.create.content.redstone.displayLink.DisplayLinkContext;
import com.simibubi.create.content.redstone.displayLink.target.DisplayTargetStats;

import at.petrak.hexcasting.api.casting.circles.BlockEntityAbstractImpetus;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.world.level.block.entity.BlockEntity;

public class ImpetusStackDisplaySource extends DisplaySource{
	@Override
	public List<MutableComponent> provideText(DisplayLinkContext context, DisplayTargetStats stats){
		BlockEntity sourceBE = context.getSourceBlockEntity();
		if(!(sourceBE instanceof BlockEntityAbstractImpetus impetus) || impetus.getExecutionState() == null)
			return List.of();

		var stack = impetus.getExecutionState().currentImage.getStack();
		int rows = Math.min(stack.size(), stats.maxRows());
		ArrayList<MutableComponent> out = new ArrayList<>();
		for(int i = 0; i < rows; i++){
			out.add(ImpetusDisplayLang.translate("display_source.impetus_stack.iota", i, stack.get(stack.size() - 1 - i).display()).component());
		}
		return out;
	}
}
