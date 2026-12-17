package com.meepoffaith.scroggling.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.sugar.Local;
import com.simibubi.create.content.equipment.wrench.IWrenchable;

import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;

@Mixin(IWrenchable.class)
interface MixinIWrenchable{
	@ModifyReturnValue(method = "onWrenched", at = @At(value = "TAIL"))
	private InteractionResult scroggling$onWrenched(InteractionResult original, @Local(name = "level") Level level, @Local(name = "pos") BlockPos pos, @Local(ordinal = 0, argsOnly = true) BlockState state){
		return level.getBlockState(pos) != state ? InteractionResult.SUCCESS : InteractionResult.PASS;
	}
}
