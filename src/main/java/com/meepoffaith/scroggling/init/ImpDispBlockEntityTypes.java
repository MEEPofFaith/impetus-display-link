package com.meepoffaith.scroggling.init;

import com.meepoffaith.scroggling.ImpetusDisplay;
import com.meepoffaith.scroggling.blocks.BlockEntityDisplayRelay;
import com.simibubi.create.foundation.data.CreateRegistrate;
import com.tterrag.registrate.util.entry.BlockEntityEntry;

public class ImpDispBlockEntityTypes{
	private static final CreateRegistrate REGISTRATE = ImpetusDisplay.registrate();

	public static final BlockEntityEntry<BlockEntityDisplayRelay> DISPLAY_RELAY = REGISTRATE
			.blockEntity("display_relay", BlockEntityDisplayRelay::new)
			.validBlocks(ImpDispBlocks.DISPLAY_RELAY)
			.register();

	public static void register(){}
}
