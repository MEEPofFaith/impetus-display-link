package com.meepoffaith.scroggling;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.meepoffaith.scroggling.display.AllImpetiDisplaySources;
import com.meepoffaith.scroggling.init.ImpDispBlockEntityTypes;
import com.meepoffaith.scroggling.init.ImpDispBlocks;
import com.meepoffaith.scroggling.init.ImpDispItems;
import com.meepoffaith.scroggling.init.ImpDispPatterns;
import com.meepoffaith.scroggling.interop.DisplayRW;
import com.meepoffaith.scroggling.interop.ImpDispTrinketsApiInterop;
import com.meepoffaith.scroggling.interop.Mods;
import com.simibubi.create.foundation.data.CreateRegistrate;
import com.simibubi.create.foundation.item.ItemDescription;
import com.simibubi.create.foundation.item.KineticStats;
import com.simibubi.create.foundation.item.TooltipModifier;

import net.createmod.catnip.lang.FontHelper;
import net.fabricmc.api.ModInitializer;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTab;

public class ImpetusDisplay implements ModInitializer {
	public static final String ID = "scroggling";
	public static final String NAME = "Scroggling";
	public static final Logger LOGGER = LoggerFactory.getLogger(NAME);

	private static final CreateRegistrate REGISTRATE = CreateRegistrate.create(ID)
			.defaultCreativeTab((ResourceKey<CreativeModeTab>) null)
			.setTooltipModifierFactory(item ->
					new ItemDescription.Modifier(item, FontHelper.Palette.STANDARD_CREATE)
							.andThen(TooltipModifier.mapNull(KineticStats.create(item)))
			);

	@Override
	public void onInitialize() {
		ImpDispBlocks.register();
		ImpDispItems.register();
		ImpDispBlockEntityTypes.register();

		AllImpetiDisplaySources.register();

		REGISTRATE.register();

		ImpDispPatterns.INSTANCE.init();

		if(Mods.IOTICBLOCKS.isLoaded())
			DisplayRW.INSTANCE.register();

		if(Mods.TRINKETS.isLoaded())
			ImpDispTrinketsApiInterop.init();
	}

	public static ResourceLocation id(String path) {
		return new ResourceLocation(ID, path);
	}

	public static CreateRegistrate registrate() {
		return REGISTRATE;
	}
}
