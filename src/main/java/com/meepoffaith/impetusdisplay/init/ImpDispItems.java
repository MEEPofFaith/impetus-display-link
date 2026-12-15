package com.meepoffaith.impetusdisplay.init;

import com.meepoffaith.impetusdisplay.ImpetusDisplay;
import com.meepoffaith.impetusdisplay.content.equipment.LensGogglesItem;
import com.meepoffaith.impetusdisplay.content.equipment.LensGogglesModel;
import com.simibubi.create.foundation.data.CreateRegistrate;
import com.tterrag.registrate.util.entry.ItemEntry;

public class ImpDispItems{
	private static final CreateRegistrate REGISTRATE = ImpetusDisplay.registrate();

	public static final ItemEntry<LensGogglesItem> HEX_GOGGLES = REGISTRATE.item("lens_goggles", LensGogglesItem::new)
		.properties(p -> p.stacksTo(1))
		.onRegister(CreateRegistrate.itemModel(() -> LensGogglesModel::new))
		.lang("Hexgineer's Goggles")
		.register();

	public static void register(){}
}
