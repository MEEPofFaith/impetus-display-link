package com.meepoffaith.impetusdisplay;

import com.meepoffaith.impetusdisplay.blocks.BlockDisplayRelay;
import com.simibubi.create.foundation.data.CreateRegistrate;
import com.tterrag.registrate.util.entry.BlockEntry;

public class ImpetusDisplayBlocks{
	private static final CreateRegistrate REGISTRATE = ImpetusDisplay.registrate();

	public static final BlockEntry<BlockDisplayRelay> DISPLAY_RELAY = REGISTRATE.block("display_relay", BlockDisplayRelay::new)
			.register();

	public static void register(){}
}
