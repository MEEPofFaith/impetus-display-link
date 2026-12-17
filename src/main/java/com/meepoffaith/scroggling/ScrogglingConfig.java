package com.meepoffaith.scroggling;

import com.google.gson.GsonBuilder;

import me.shedaniel.autoconfig.AutoConfig;
import me.shedaniel.autoconfig.ConfigData;
import me.shedaniel.autoconfig.annotation.Config;
import me.shedaniel.autoconfig.annotation.ConfigEntry;
import me.shedaniel.autoconfig.serializer.GsonConfigSerializer;
import me.shedaniel.autoconfig.serializer.PartitioningSerializer;
import net.minecraft.resources.ResourceLocation;

@Config(name = Scroggling.ID)
@Config.Gui.Background("hexcasting:textures/block/deco/slate_amethyst_tiles.png")
public class ScrogglingConfig extends PartitioningSerializer.GlobalData {
	@ConfigEntry.Category("common")
	@ConfigEntry.Gui.TransitiveObject
	public final Common common = new Common();

	public static ScrogglingConfig setup() {
		var gson = new GsonBuilder()
				.setPrettyPrinting()
				.registerTypeAdapter(ResourceLocation.class, new ResourceLocation.Serializer())
				.create();
		AutoConfig.register(ScrogglingConfig.class, PartitioningSerializer.wrap((cfg, clazz) ->
				new GsonConfigSerializer<>(cfg, clazz, gson)));

		return AutoConfig.getConfigHolder(ScrogglingConfig.class).getConfig();
	}

	private interface CommonConfigAccess{
		String[] ioticBlocks();

		String[] DEFAULT_IOTIC_BLOCKS = {
				"hexdebug:focus_holder",
				"hexdebug:splicing_table",
				"hexdebug:enlightened_splicing_table",
				"slate_work:listening_impetus"
		};
	}

	@Config(name = "common")
	public static final class Common implements CommonConfigAccess, ConfigData{
		@ConfigEntry.Gui.RequiresRestart
		private String[] iotic_blocks = DEFAULT_IOTIC_BLOCKS;

		@Override
		public String[] ioticBlocks(){
			return iotic_blocks;
		}
	}
}
