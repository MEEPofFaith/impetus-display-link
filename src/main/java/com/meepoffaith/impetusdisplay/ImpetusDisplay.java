package com.meepoffaith.impetusdisplay;

import com.meepoffaith.impetusdisplay.init.ImpetusDisplayBlockEntityTypes;
import com.meepoffaith.impetusdisplay.init.ImpetusDisplayBlocks;

import com.meepoffaith.impetusdisplay.init.Patterns;

import net.minecraft.data.DataGenerator;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.meepoffaith.impetusdisplay.display.AllImpetiDisplaySources;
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
	public static final String ID = "impetus-display";
	public static final String NAME = "Impetus Display";
	public static final Logger LOGGER = LoggerFactory.getLogger(NAME);

	private static final CreateRegistrate REGISTRATE = CreateRegistrate.create(ID)
			.defaultCreativeTab((ResourceKey<CreativeModeTab>) null)
			.setTooltipModifierFactory(item ->
					new ItemDescription.Modifier(item, FontHelper.Palette.STANDARD_CREATE)
							.andThen(TooltipModifier.mapNull(KineticStats.create(item)))
			);

	@Override
	public void onInitialize() {
		ImpetusDisplayBlocks.register();
		ImpetusDisplayBlockEntityTypes.register();

		AllImpetiDisplaySources.register();

		REGISTRATE.register();

		Patterns.INSTANCE.init();
	}

	public static ResourceLocation id(String path) {
		return new ResourceLocation(ID, path);
	}

	public static CreateRegistrate registrate() {
		return REGISTRATE;
	}
}
