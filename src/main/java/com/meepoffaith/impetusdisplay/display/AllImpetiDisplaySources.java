package com.meepoffaith.impetusdisplay.display;

import java.util.function.Supplier;

import com.meepoffaith.impetusdisplay.ImpetusDisplay;
import com.meepoffaith.impetusdisplay.display.sources.ImpetusMediaDisplaySource;
import com.meepoffaith.impetusdisplay.display.sources.ImpetusMsgDisplaySource;
import com.meepoffaith.impetusdisplay.display.sources.ImpetusStackDisplaySource;
import com.simibubi.create.api.behaviour.display.DisplaySource;
import com.simibubi.create.foundation.data.CreateRegistrate;
import com.tterrag.registrate.util.entry.RegistryEntry;

import at.petrak.hexcasting.api.mod.HexTags.Blocks;


// https://github.com/Fabricators-of-Create/Create/blob/mc1.20.1/fabric/dev/src/main/java/com/simibubi/create/AllDisplaySources.java
public class AllImpetiDisplaySources{
	private static final CreateRegistrate REGISTRATE = ImpetusDisplay.registrate();

	// Information type selection is in the oppose order of declaration
	public static final RegistryEntry<ImpetusStackDisplaySource> IMPETUS_STACK = impeti("impetus_stack", ImpetusStackDisplaySource::new);
	public static final RegistryEntry<ImpetusMsgDisplaySource> IMPETUS_MESSAGE = impeti("impetus_message", ImpetusMsgDisplaySource::new);
	public static final RegistryEntry<ImpetusMediaDisplaySource> IMPETUS_MEDIA = impeti("impetus_media", ImpetusMediaDisplaySource::new);

	private static <T extends DisplaySource> RegistryEntry<T> impeti(String name, Supplier<T> supplier) {
		return REGISTRATE.displaySource(name, supplier)
				.associateBlockTag(Blocks.IMPETI)
				.register();
	}

	public static void register(){
	}
}
