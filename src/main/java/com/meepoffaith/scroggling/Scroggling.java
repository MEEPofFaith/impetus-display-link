package com.meepoffaith.scroggling;

import com.meepoffaith.scroggling.init.ScrogglingCreativeModeTabs;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.meepoffaith.scroggling.display.ScrogglingDisplaySources;
import com.meepoffaith.scroggling.init.ScrogglingBlockEntityTypes;
import com.meepoffaith.scroggling.init.ScrogglingBlocks;
import com.meepoffaith.scroggling.init.ScrogglingItems;
import com.meepoffaith.scroggling.init.ScrogglingPatterns;
import com.meepoffaith.scroggling.interop.ScrogglingIoticBlocksInterop;
import com.meepoffaith.scroggling.interop.Mods;
import com.meepoffaith.scroggling.interop.ScrogglingTrinketsApiInterop;
import com.simibubi.create.foundation.data.CreateRegistrate;
import com.simibubi.create.foundation.item.ItemDescription;
import com.simibubi.create.foundation.item.KineticStats;
import com.simibubi.create.foundation.item.TooltipModifier;

import net.createmod.catnip.lang.FontHelper;
import net.fabricmc.api.ModInitializer;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTab;

public class Scroggling implements ModInitializer {
	public static final String ID = "scroggling";
	public static final String NAME = "Scroggling";
	public static final Logger LOGGER = LoggerFactory.getLogger(NAME);
	public static ScrogglingConfig CONFIG;

	private static final CreateRegistrate REGISTRATE = CreateRegistrate.create(ID)
			.defaultCreativeTab((ResourceKey<CreativeModeTab>) null)
			.setTooltipModifierFactory(item ->
					new ItemDescription.Modifier(item, FontHelper.Palette.STANDARD_CREATE)
							.andThen(TooltipModifier.mapNull(KineticStats.create(item)))
			);

	@Override
	public void onInitialize() {
		CONFIG = ScrogglingConfig.setup();

		ScrogglingCreativeModeTabs.register();

		ScrogglingBlocks.register();
		ScrogglingItems.register();
		ScrogglingBlockEntityTypes.register();

		ScrogglingDisplaySources.register();

		REGISTRATE.register();

		ScrogglingPatterns.INSTANCE.init();

		if(Mods.IOTICBLOCKS.isLoaded())
			ScrogglingIoticBlocksInterop.INSTANCE.register();

		if(Mods.TRINKETS.isLoaded())
			ScrogglingTrinketsApiInterop.init();
	}

	public static ResourceLocation id(String path) {
		return new ResourceLocation(ID, path);
	}

	public static CreateRegistrate registrate() {
		return REGISTRATE;
	}
}
