package com.meepoffaith.scroggling.content.equipment.goggles;

import com.google.common.collect.HashMultimap;
import com.google.common.collect.Multimap;
import com.meepoffaith.scroggling.init.ScrogglingDispItems;
import com.simibubi.create.content.equipment.goggles.GogglesItem;

import at.petrak.hexcasting.common.items.HexBaubleItem;
import at.petrak.hexcasting.common.items.ItemLens;
import at.petrak.hexcasting.common.lib.HexAttributes;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.item.ItemStack;

public class LensGogglesItem extends GogglesItem implements HexBaubleItem{
	static{
		GogglesItem.addIsWearingPredicate(player -> ScrogglingDispItems.HEX_GOGGLES.isIn(player.getItemBySlot(EquipmentSlot.HEAD)));
	}

	public LensGogglesItem(Properties properties){
		super(properties);
	}

	@Override
	public Multimap<Attribute, AttributeModifier> getDefaultAttributeModifiers(EquipmentSlot slot) {
		var out = HashMultimap.create(super.getDefaultAttributeModifiers(slot));
		if (slot == EquipmentSlot.HEAD) {
			out.put(HexAttributes.GRID_ZOOM, ItemLens.GRID_ZOOM);
			out.put(HexAttributes.SCRY_SIGHT, ItemLens.SCRY_SIGHT);
		}
		return out;
	}

	@Override
	public Multimap<Attribute, AttributeModifier> getHexBaubleAttrs(ItemStack stack) {
		HashMultimap<Attribute, AttributeModifier> out = HashMultimap.create();
		out.put(HexAttributes.GRID_ZOOM, ItemLens.GRID_ZOOM);
		out.put(HexAttributes.SCRY_SIGHT, ItemLens.SCRY_SIGHT);
		return out;
	}
}
