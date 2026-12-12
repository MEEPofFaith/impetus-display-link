package com.meepoffaith.impetusdisplay.display.sources;

import at.petrak.hexcasting.api.casting.circles.BlockEntityAbstractImpetus;

import at.petrak.hexcasting.api.misc.MediaConstants;

import com.meepoffaith.impetusdisplay.util.ImpetusDisplayLang;
import com.simibubi.create.content.redstone.displayLink.DisplayLinkContext;
import com.simibubi.create.content.redstone.displayLink.source.SingleLineDisplaySource;
import com.simibubi.create.content.redstone.displayLink.target.DisplayTargetStats;

import com.simibubi.create.foundation.gui.ModularGuiLineBuilder;
import com.simibubi.create.foundation.utility.CreateLang;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.world.level.block.entity.BlockEntity;

public class ImpetusMediaDisplaySource extends SingleLineDisplaySource{
	@Override
	protected MutableComponent provideLine(DisplayLinkContext context, DisplayTargetStats stats){
		BlockEntity sourceBE = context.getSourceBlockEntity();
		if(!(sourceBE instanceof BlockEntityAbstractImpetus impetus))
			return EMPTY_LINE;

		return Component.literal(ImpetusDisplayLang.MEDIA_DECIMALS.format(impetus.getMedia() / getUnit(context)));
	}

	@Override
	protected String getTranslationKey(){
		return "impetus_media";
	}

	@Override
	protected boolean allowsLabeling(DisplayLinkContext context){
		return true;
	}

	protected double getUnit(DisplayLinkContext context){
		int unit = context.sourceConfig().getInt("MediaUnit");
		return switch(unit){
			case 0 -> MediaConstants.DUST_UNIT;
			case 1 -> MediaConstants.SHARD_UNIT;
			case 2 -> MediaConstants.CRYSTAL_UNIT;
			case 3 -> MediaConstants.QUENCHED_SHARD_UNIT;
			case 4 -> MediaConstants.QUENCHED_BLOCK_UNIT;
			default -> 1;
		};
	}

	@Override
	@Environment(EnvType.CLIENT)
	public void initConfigurationWidgets(DisplayLinkContext context, ModularGuiLineBuilder builder, boolean isFirstLine) {
		super.initConfigurationWidgets(context, builder, isFirstLine);
		if (!isFirstLine) {
			builder.addSelectionScrollInput(0, 75,
					(si, l) -> si.forOptions(ImpetusDisplayLang.translatedOptions("display_source.impetus_media", "dust", "shards", "charged", "quenched", "quenched_block", "media"))
							.titled(ImpetusDisplayLang.translate("display_source.impetus_media.display").component()),
					"MediaUnit");
		}
	}
}
