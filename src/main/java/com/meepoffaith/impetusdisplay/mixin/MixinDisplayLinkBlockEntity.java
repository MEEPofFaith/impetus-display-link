package com.meepoffaith.impetusdisplay.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.meepoffaith.impetusdisplay.blocks.BlockEntityDisplayRelay;
import com.simibubi.create.content.redstone.displayLink.DisplayLinkBlockEntity;
import com.simibubi.create.content.redstone.displayLink.LinkWithBulbBlockEntity;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

@Mixin(DisplayLinkBlockEntity.class)
abstract class MixinDisplayLinkBlockEntity extends LinkWithBulbBlockEntity{
	public MixinDisplayLinkBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state){
		super(type, pos, state);
	}

	@ModifyReturnValue(method = "getSourcePosition", at = @At(value = "RETURN"))
	private BlockPos impdisp$getSourcePosition(BlockPos original){
		if(level != null && level.isLoaded(original)){
			BlockEntity block = level.getBlockEntity(original);
			if(block instanceof BlockEntityDisplayRelay relay){
				return relay.getTargetBlock();
			}
		}
		return original;
	}
}
