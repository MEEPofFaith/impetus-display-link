package com.meepoffaith.scroggling;

import com.meepoffaith.scroggling.foundation.events.ScrogglingClientEvents;
import com.meepoffaith.scroggling.init.ScrogglingPartialModels;
import com.meepoffaith.scroggling.init.ScrogglingScryingLensOverlays;
import com.meepoffaith.scroggling.interop.Mods;
import com.meepoffaith.scroggling.interop.ScrogglingTrinketsApiInterop;

import at.petrak.hexcasting.interop.HexInterop;
import net.fabricmc.api.ClientModInitializer;
import vazkii.patchouli.api.PatchouliAPI;

public class ScrogglingClient implements ClientModInitializer{

	@Override
	public void onInitializeClient(){
		PatchouliAPI.get().setConfigFlag(HexInterop.PATCHOULI_ANY_INTEROP_FLAG, true);
		ScrogglingScryingLensOverlays.addScryingLensStuff();
		ScrogglingPartialModels.init();

		if(Mods.TRINKETS.isLoaded())
			ScrogglingTrinketsApiInterop.clientInit();

		ScrogglingClientEvents.register();
	}
}
