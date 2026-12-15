package com.meepoffaith.impetusdisplay.display;

import java.util.ArrayList;
import java.util.function.Supplier;

import at.petrak.hexcasting.common.lib.HexBlockEntities;

import com.meepoffaith.impetusdisplay.ImpetusDisplay;
import com.meepoffaith.impetusdisplay.display.sources.ImpetusMediaDisplaySource;
import com.meepoffaith.impetusdisplay.display.sources.ImpetusMsgDisplaySource;
import com.meepoffaith.impetusdisplay.display.sources.ImpetusStackDisplaySource;
import com.meepoffaith.impetusdisplay.display.sources.IoticDisplaySource;
import com.meepoffaith.impetusdisplay.interop.Mods;
import com.simibubi.create.Create;
import com.simibubi.create.api.behaviour.display.DisplaySource;
import com.simibubi.create.foundation.data.CreateRegistrate;
import com.tterrag.registrate.util.entry.RegistryEntry;

import at.petrak.hexcasting.api.mod.HexTags.Blocks;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;


// https://github.com/Fabricators-of-Create/Create/blob/mc1.20.1/fabric/dev/src/main/java/com/simibubi/create/AllDisplaySources.java
public class AllImpetiDisplaySources{
	private static final CreateRegistrate REGISTRATE = ImpetusDisplay.registrate();

	// Information type selection is in the oppose order of declaration
	public static final RegistryEntry<ImpetusStackDisplaySource> IMPETUS_STACK = impeti("impetus_stack", ImpetusStackDisplaySource::new);
	public static final RegistryEntry<ImpetusMsgDisplaySource> IMPETUS_MESSAGE = impeti("impetus_message", ImpetusMsgDisplaySource::new);
	public static final RegistryEntry<ImpetusMediaDisplaySource> IMPETUS_MEDIA = impeti("impetus_media", ImpetusMediaDisplaySource::new);

	public static final RegistryEntry<IoticDisplaySource> IOTIC_DISPLAY = REGISTRATE.displaySource("iotic_display", IoticDisplaySource::new)
		.onRegisterAfter(Registries.BLOCK, source -> {
			ArrayList<ResourceLocation> types = new ArrayList<>();

			if(Mods.IOTICBLOCKS.isLoaded()){
				types.addAll(Mods.HEXCASTING.rls("akashic_record", "akashic_bookshelf", "slate"));
				types.add(new ResourceLocation("minecraft", "cake")); // lmfao
			}

			if(Mods.HEXDEBUG.isLoaded()){
				types.addAll(Mods.HEXDEBUG.rls("focus_holder", "splicing_table"));
			}

			if(Mods.SLATEWORKS.isLoaded()){
				types.add(Mods.SLATEWORKS.rl("listening_impetus"));
			}

			for(ResourceLocation id : types){
				if(BuiltInRegistries.BLOCK.containsKey(id)){
					var type = BuiltInRegistries.BLOCK.get(id);
					DisplaySource.BY_BLOCK.add(type, source);
				}else{
					ImpetusDisplay.LOGGER.warn("Could not find block {}. Outdated compat?", id);
				}
			}
		})
		.register();

	private static <T extends DisplaySource> RegistryEntry<T> impeti(String name, Supplier<T> supplier) {
		return REGISTRATE.displaySource(name, supplier)
			.associateBlockTag(Blocks.IMPETI)
			.register();
	}

	public static void register(){}
}
