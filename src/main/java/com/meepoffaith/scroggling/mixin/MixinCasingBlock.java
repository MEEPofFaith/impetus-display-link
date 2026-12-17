package com.meepoffaith.scroggling.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.simibubi.create.content.decoration.encasing.CasingBlock;

import net.minecraft.world.InteractionResult;

@Mixin(CasingBlock.class)
abstract class MixinCasingBlock{
	@ModifyReturnValue(method = "onWrenched", at = @At(value = "RETURN"))
	private InteractionResult scroggling$onWrenched(InteractionResult original){
		return InteractionResult.PASS;
	}
}
