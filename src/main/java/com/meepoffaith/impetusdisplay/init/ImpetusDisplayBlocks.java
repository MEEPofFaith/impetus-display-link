package com.meepoffaith.impetusdisplay.init;

import static com.simibubi.create.foundation.data.BlockStateGen.simpleCubeAll;

import com.meepoffaith.impetusdisplay.ImpetusDisplay;
import com.meepoffaith.impetusdisplay.blocks.BlockDisplayRelay;
import com.simibubi.create.foundation.data.CreateRegistrate;
import com.tterrag.registrate.util.entry.BlockEntry;

import at.petrak.hexcasting.api.mod.HexTags.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.material.MapColor;

public class ImpetusDisplayBlocks{
	private static final CreateRegistrate REGISTRATE = ImpetusDisplay.registrate();

	private static boolean never(Object... args) {
		return false;
	}

	public static final BlockEntry<BlockDisplayRelay> DISPLAY_RELAY = REGISTRATE.block("display_relay", BlockDisplayRelay::new)
			.properties(properties -> properties
				.mapColor(MapColor.COLOR_MAGENTA)
				.sound(SoundType.AMETHYST)
				.noLootTable()
				.isValidSpawn(ImpetusDisplayBlocks::never)
				.instabreak()
				.isSuffocating(ImpetusDisplayBlocks::never)
			)
			.blockstate(simpleCubeAll("display_relay"))
			.tag(Blocks.CHEAP_TO_BREAK_BLOCK)
			.register();

	public static void register(){}
}
