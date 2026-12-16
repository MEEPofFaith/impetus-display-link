package com.meepoffaith.scroggling.init;

import com.meepoffaith.scroggling.Scroggling;

import dev.engine_room.flywheel.lib.model.baked.PartialModel;

public class ScrogglingPartialModels{
	public static final PartialModel
		LENS_GOGGLES = block("lens_goggles");

	private static PartialModel block(String path) {
		return PartialModel.of(Scroggling.id("block/" + path));
	}

	public static void init(){}
}
