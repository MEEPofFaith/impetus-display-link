package com.meepoffaith.impetusdisplay.blocks;

import at.petrak.hexcasting.api.pigment.FrozenPigment;
import at.petrak.hexcasting.common.blocks.entity.BlockEntityConjured;
import net.minecraft.world.level.LevelAccessor;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import com.meepoffaith.impetusdisplay.ImpetusDisplayBlockEntityTypes;

import at.petrak.hexcasting.common.blocks.BlockConjured;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public class BlockDisplayRelay extends BlockConjured{
	public BlockDisplayRelay(Properties properties){
		super(properties);
	}

	@Nullable
	@Override
	public BlockEntity newBlockEntity(@NotNull BlockPos pos, @NotNull BlockState state){
		return new BlockEntityDisplayRelay(ImpetusDisplayBlockEntityTypes.DISPLAY_RELAY.get(), pos, state);
	}

	public static void setTargetBlock(LevelAccessor pLevel, BlockPos pPos, BlockPos targetBlock) {
		BlockEntity blockentity = pLevel.getBlockEntity(pPos);
		if (blockentity instanceof BlockEntityDisplayRelay tile) {
			tile.setTargetBlock(targetBlock);
		}
	}
}
