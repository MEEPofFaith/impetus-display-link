package com.meepoffaith.scroggling.init;

import com.meepoffaith.scroggling.Scroggling;
import com.meepoffaith.scroggling.content.equipment.LensGogglesItem;
import com.meepoffaith.scroggling.content.equipment.LensGogglesModel;
import com.simibubi.create.foundation.data.CreateRegistrate;
import com.tterrag.registrate.util.entry.ItemEntry;

public class ScrogglingDispItems{
	private static final CreateRegistrate REGISTRATE = Scroggling.registrate();

	public static final ItemEntry<LensGogglesItem> HEX_GOGGLES = REGISTRATE.item("lens_goggles", LensGogglesItem::new)
		.properties(p -> p.stacksTo(1))
		.onRegister(CreateRegistrate.itemModel(() -> LensGogglesModel::new))
		.lang("Hexgineer's Goggles")
		.register();

	public static void register(){}
}
