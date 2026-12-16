package com.meepoffaith.scroggling.interop;

import java.util.Optional;

import com.meepoffaith.scroggling.init.ScrogglingDispItems;
import com.simibubi.create.compat.trinkets.GoggleTrinketRenderer;
import com.simibubi.create.content.equipment.goggles.GogglesItem;

import at.petrak.hexcasting.fabric.interop.trinkets.LensTrinketRenderer;
import dev.emi.trinkets.api.TrinketComponent;
import dev.emi.trinkets.api.TrinketsApi;
import dev.emi.trinkets.api.client.TrinketRendererRegistry;

public class ScrogglingTrinketsApiInterop{
	public static void init(){
		GogglesItem.addIsWearingPredicate(player -> {
			Optional<TrinketComponent> optional = TrinketsApi.getTrinketComponent(player);
			if(optional.isPresent()){
				TrinketComponent component = optional.get();
				return component.isEquipped(ScrogglingDispItems.HEX_GOGGLES.get());
			}
			return false;
		});
	}

	public static void clientInit(){
		TrinketRendererRegistry.registerRenderer(ScrogglingDispItems.HEX_GOGGLES.get(), new LensTrinketRenderer());
		TrinketRendererRegistry.registerRenderer(ScrogglingDispItems.HEX_GOGGLES.get(), new GoggleTrinketRenderer());
	}
}
