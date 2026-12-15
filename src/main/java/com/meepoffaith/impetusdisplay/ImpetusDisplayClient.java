package com.meepoffaith.impetusdisplay;

import at.petrak.hexcasting.interop.HexInterop;

import com.meepoffaith.impetusdisplay.init.ImpDispPartialModels;
import com.meepoffaith.impetusdisplay.init.ImpDispScryingLensOverlays;

import com.meepoffaith.impetusdisplay.interop.ImpDispTrinketsApiInterop;
import com.meepoffaith.impetusdisplay.interop.Mods;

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
