package com.meepoffaith.scroggling.mixin;

import at.petrak.hexcasting.api.casting.math.HexDir;
import at.petrak.hexcasting.api.casting.math.HexPattern;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import com.meepoffaith.scroggling.content.equipment.wrench.StaffValueHandler;

import at.petrak.hexcasting.client.gui.GuiSpellcasting;

@Mixin(GuiSpellcasting.class)
abstract class MixinGuiSpellcasting{
	@Inject(method = "drawMove", at = @At(value = "NEW", target = "at/petrak/hexcasting/api/casting/math/HexPattern"), remap = false)
	private void scroggling$drawStart(CallbackInfoReturnable<Boolean> cir){
		StaffValueHandler.staffTick.bump(3, 10);
	}

	@WrapOperation(method = "drawMove", at = @At(value = "INVOKE", target = "Lat/petrak/hexcasting/api/casting/math/HexPattern;tryAppendDir(Lat/petrak/hexcasting/api/casting/math/HexDir;)Z"), remap = false)
	private boolean scroggling$drawFwd(HexPattern instance, HexDir newDir, Operation<Boolean> original){
		boolean success = original.call(instance, newDir);
		if(success)
			StaffValueHandler.staffTick.bump(3, 10);
		return success;
	}

	@Inject(method = "drawMove", at = @At(value = "INVOKE", target = "Ljava/util/List;isEmpty()Z"), remap = false)
	private void scroggling$drawBack(CallbackInfoReturnable<Boolean> cir){
		StaffValueHandler.staffTick.bump(3, -10);
	}
}
