package com.meepoffaith.impetusdisplay.blocks;

import at.petrak.hexcasting.api.block.HexBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

public class BlockEntityDisplayRelay extends HexBlockEntity{
	private BlockPos targetBlock;

	public BlockEntityDisplayRelay(BlockEntityType<?> type, BlockPos pos, BlockState blockState){
		super(type, pos, blockState);
	}

	@Override
	protected void saveModData(CompoundTag tag){

	}

	@Override
	protected void loadModData(CompoundTag tag){

	}

	public void setTargetBlock(BlockPos targetBlock){
		this.targetBlock = targetBlock;
		this.sync();
	}
}
