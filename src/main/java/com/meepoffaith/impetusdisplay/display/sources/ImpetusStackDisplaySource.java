package com.meepoffaith.impetusdisplay.display.sources;

import java.util.ArrayList;
import java.util.List;

import com.meepoffaith.impetusdisplay.util.ImpetusDisplayLang;
import com.simibubi.create.api.behaviour.display.DisplaySource;
import com.simibubi.create.content.redstone.displayLink.DisplayLinkContext;
import com.simibubi.create.content.redstone.displayLink.target.DisplayTargetStats;

import at.petrak.hexcasting.api.casting.circles.BlockEntityAbstractImpetus;

import com.simibubi.create.foundation.gui.ModularGuiLineBuilder;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.network.chat.Component;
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
		int indexType = context.sourceConfig().getInt("IndexDisplay");

		ArrayList<MutableComponent> out = new ArrayList<>();
		for(int i = 0; i < rows; i++){
			Component iota = stack.get(stack.size() - 1 - i).display();
			if(indexType == 2){
				out.add(iota.copy());
			}else{
				out.add(ImpetusDisplayLang.translate(
						"display_source.impetus_stack.iota",
						indexType == 1 ? i : rows - 1 - i, iota
				).component());
			}
		}
		return out;
	}

	@Override
	@Environment(EnvType.CLIENT)
	public void initConfigurationWidgets(DisplayLinkContext context, ModularGuiLineBuilder builder, boolean isFirstLine){
		super.initConfigurationWidgets(context, builder, isFirstLine);
		if(!isFirstLine){
			builder.addSelectionScrollInput(0, 75,
					(si, l) -> si.forOptions(ImpetusDisplayLang.translatedOptions("display_source.impetus_stack", "standard", "reversed", "none"))
							.titled(ImpetusDisplayLang.translate("display_source.impetus_stack.display").component()),
					"IndexDisplay");
		}
	}
}
