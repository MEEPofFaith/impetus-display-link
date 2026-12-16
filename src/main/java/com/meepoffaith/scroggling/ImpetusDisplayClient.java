package com.meepoffaith.scroggling;

import com.meepoffaith.scroggling.init.ImpDispPartialModels;
import com.meepoffaith.scroggling.init.ImpDispScryingLensOverlays;
import com.meepoffaith.scroggling.interop.ImpDispTrinketsApiInterop;
import com.meepoffaith.scroggling.interop.Mods;

import at.petrak.hexcasting.interop.HexInterop;
import net.fabricmc.api.ClientModInitializer;
import vazkii.patchouli.api.PatchouliAPI;

public class ImpetusDisplayClient implements ClientModInitializer{
	@Override
	public void onInitializeClient(){
		PatchouliAPI.get().setConfigFlag(HexInterop.PATCHOULI_ANY_INTEROP_FLAG, true);
		ImpDispScryingLensOverlays.addScryingLensStuff();
		ImpDispPartialModels.init();

		if(Mods.TRINKETS.isLoaded())
			ImpDispTrinketsApiInterop.clientInit();
	}
}
