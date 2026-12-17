package com.meepoffaith.scroggling.display;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

import com.meepoffaith.scroggling.Scroggling;
import com.meepoffaith.scroggling.display.sources.ImpetusMediaDisplaySource;
import com.meepoffaith.scroggling.display.sources.ImpetusMsgDisplaySource;
import com.meepoffaith.scroggling.display.sources.ImpetusStackDisplaySource;
import com.meepoffaith.scroggling.display.sources.IoticDisplaySource;
import com.meepoffaith.scroggling.interop.Mods;
import com.simibubi.create.api.behaviour.display.DisplaySource;
import com.simibubi.create.foundation.data.CreateRegistrate;
import com.tterrag.registrate.util.entry.RegistryEntry;

import at.petrak.hexcasting.api.mod.HexTags.Blocks;
import at.petrak.hexcasting.common.lib.HexBlockEntities;
import at.petrak.hexcasting.common.lib.HexBlocks;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;


// https://github.com/Fabricators-of-Create/Create/blob/mc1.20.1/fabric/dev/src/main/java/com/simibubi/create/AllDisplaySources.java
public class ScrogglingDisplaySources{
	private static final CreateRegistrate REGISTRATE = Scroggling.registrate();

	// Information type selection is in the oppose order of declaration
	public static final RegistryEntry<ImpetusStackDisplaySource> IMPETUS_STACK = impeti("impetus_stack", ImpetusStackDisplaySource::new);
	public static final RegistryEntry<ImpetusMsgDisplaySource> IMPETUS_MESSAGE = impeti("impetus_message", ImpetusMsgDisplaySource::new);
	public static final RegistryEntry<ImpetusMediaDisplaySource> IMPETUS_MEDIA = impeti("impetus_media", ImpetusMediaDisplaySource::new);

	// TODO Find a better way to do this
	public static final RegistryEntry<IoticDisplaySource> IOTIC_DISPLAY = REGISTRATE.displaySource("iotic_display", IoticDisplaySource::new)
			.onRegisterAfter(Registries.BLOCK, source -> {
				if(Mods.IOTICBLOCKS.isLoaded()){
					var direct = List.of(HexBlocks.AKASHIC_RECORD, net.minecraft.world.level.block.Blocks.CAKE);
					for(var block : direct){
						DisplaySource.BY_BLOCK.add(block, source);
					}
				}

				ArrayList<ResourceLocation> types = new ArrayList<>();

				if(Mods.HEXDEBUG.isLoaded()){
					types.addAll(Mods.HEXDEBUG.rls("focus_holder", "splicing_table", "enlightened_splicing_table"));
				}

				for(ResourceLocation id : types){
					Scroggling.LOGGER.info("Looking for block {}...", id);
					if(BuiltInRegistries.BLOCK.containsKey(id)){
						var type = BuiltInRegistries.BLOCK.get(id);
						DisplaySource.BY_BLOCK.add(type, source);
					}else{
						Scroggling.LOGGER.warn("Could not find block {}. Outdated compat?", id);
					}
				}
			})
			.onRegisterAfter(Registries.BLOCK_ENTITY_TYPE, source -> {
				if(Mods.IOTICBLOCKS.isLoaded()){
					var direct = List.of(HexBlockEntities.AKASHIC_BOOKSHELF_TILE, HexBlockEntities.SLATE_TILE);
					for(var tile : direct){
						DisplaySource.BY_BLOCK_ENTITY.add(tile, source);
					}
				}else{
					return;
				}

				ArrayList<ResourceLocation> types = new ArrayList<>();

				if(Mods.SLATEWORKS.isLoaded()){
					types.add(Mods.SLATEWORKS.rl("listening_impetus"));
				}

				for(ResourceLocation id : types){
					Scroggling.LOGGER.info("Looking for block entity type {}...", id);
					if(BuiltInRegistries.BLOCK_ENTITY_TYPE.containsKey(id)){
						var type = BuiltInRegistries.BLOCK_ENTITY_TYPE.get(id);
						DisplaySource.BY_BLOCK_ENTITY.add(type, source);
					}else{
						Scroggling.LOGGER.warn("Could not find block entity type {}. Outdated compat?", id);
					}
				}
			})
			.register();

	private static <T extends DisplaySource> RegistryEntry<T> impeti(String name, Supplier<T> supplier) {
		return REGISTRATE.displaySource(name, supplier)
			.associateBlockTag(Blocks.IMPETI) // I swear if someone doesn't put their impetus in the impetus tag
			.register();
	}

	public static void register(){}
}
