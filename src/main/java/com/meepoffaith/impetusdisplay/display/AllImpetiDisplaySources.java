package com.meepoffaith.impetusdisplay.display;

import java.util.List;
import java.util.function.Supplier;

import com.meepoffaith.impetusdisplay.ImpetusDisplay;
import com.meepoffaith.impetusdisplay.display.sources.ImpetusMediaDisplaySource;
import com.simibubi.create.api.behaviour.display.DisplaySource;
import com.simibubi.create.foundation.data.CreateRegistrate;
import com.tterrag.registrate.util.entry.RegistryEntry;

import at.petrak.hexcasting.common.lib.HexBlocks;
import net.minecraft.core.registries.Registries;


// https://github.com/Fabricators-of-Create/Create/blob/mc1.20.1/fabric/dev/src/main/java/com/simibubi/create/AllDisplaySources.java
public class AllImpetiDisplaySources{
	private static final CreateRegistrate REGISTRATE = ImpetusDisplay.registrate();

	public static final RegistryEntry<ImpetusMediaDisplaySource> IMPETUS_MEDIA = REGISTRATE.displaySource("impetus_media", ImpetusMediaDisplaySource::new)
			.onRegisterAfter(Registries.BLOCK_ENTITY_TYPE, source -> {
				for(var impetus : List.of(HexBlocks.IMPETUS_RIGHTCLICK, HexBlocks.IMPETUS_LOOK, HexBlocks.IMPETUS_REDSTONE)){
					DisplaySource.BY_BLOCK.add(impetus, source);
				}
				// TODO: Include seer and librarian

				ImpetusDisplay.LOGGER.info("Hello?");
			})
			.register();

	private static <T extends DisplaySource> RegistryEntry<T> simple(String name, Supplier<T> supplier) {
		return REGISTRATE.displaySource(name, supplier).register();
	}

	public static void register(){
	}
}
