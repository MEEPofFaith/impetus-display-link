package com.meepoffaith.scroggling.init;

import com.meepoffaith.scroggling.Scroggling;
import com.meepoffaith.scroggling.content.equipment.goggles.LensGogglesItem;
import com.meepoffaith.scroggling.content.equipment.goggles.LensGogglesModel;
import com.meepoffaith.scroggling.content.equipment.wrench.WrenchStaffItem;
import com.meepoffaith.scroggling.content.equipment.wrench.WrenchStaffItemRenderer;
import com.simibubi.create.AllTags.AllItemTags;
import com.simibubi.create.foundation.data.AssetLookup;
import com.simibubi.create.foundation.data.CreateRegistrate;
import com.tterrag.registrate.util.entry.ItemEntry;

import at.petrak.hexcasting.api.mod.HexTags.Items;

public class ScrogglingItems{
	private static final CreateRegistrate REGISTRATE = Scroggling.registrate();

	static{
		REGISTRATE.setCreativeTab(ScrogglingCreativeModeTabs.SCROGGLING_TAB.key());
	}

	public static final ItemEntry<LensGogglesItem> HEX_GOGGLES = REGISTRATE.item("lens_goggles", LensGogglesItem::new)
		.properties(p -> p.stacksTo(1))
		.onRegister(CreateRegistrate.itemModel(() -> LensGogglesModel::new))
		.lang("Hexgineer's Goggles")
		.register();

	public static final ItemEntry<WrenchStaffItem> STAFF_WRENCH = REGISTRATE.item("staff_wrench", WrenchStaffItem::new)
		.properties(p -> p.stacksTo(1))
		.transform(CreateRegistrate.customRenderedItem(() -> WrenchStaffItemRenderer::new))
		.model(AssetLookup.itemModelWithPartials())
		.tag(AllItemTags.WRENCH.tag)
		.tag(Items.STAVES)
		.lang("Hexgineer's Wrench")
		.register();

	public static void register(){}
}
