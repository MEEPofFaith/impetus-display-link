package com.meepoffaith.impetusdisplay;

import com.meepoffaith.impetusdisplay.blocks.BlockEntityDisplayRelay;
import com.simibubi.create.foundation.data.CreateRegistrate;
import com.tterrag.registrate.util.entry.BlockEntityEntry;

public class ImpetusDisplayBlockEntityTypes{
	private static final CreateRegistrate REGISTRATE = ImpetusDisplay.registrate();

	public static final BlockEntityEntry<BlockEntityDisplayRelay> DISPLAY_RELAY = REGISTRATE
			.blockEntity("display_relay", BlockEntityDisplayRelay::new)
			.register();

	public static void register(){}
}
