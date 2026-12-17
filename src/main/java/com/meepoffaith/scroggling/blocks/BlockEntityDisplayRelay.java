package com.meepoffaith.scroggling.blocks;

import at.petrak.hexcasting.api.block.HexBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

public class BlockEntityDisplayRelay extends HexBlockEntity{
	private BlockPos targetBlock = BlockPos.ZERO;

	public static final String TAG_TARGET = "tag_target";

	public BlockEntityDisplayRelay(BlockEntityType<?> type, BlockPos pos, BlockState blockState){
		super(type, pos, blockState);
	}

	@Override
	protected void saveModData(CompoundTag tag){
		tag.putLong(TAG_TARGET, targetBlock.asLong());
	}

	@Override
	protected void loadModData(CompoundTag tag){
		targetBlock = BlockPos.of(tag.getLong(TAG_TARGET));
	}

	public BlockPos getTargetBlock(){
		return targetBlock;
	}

	public void setTargetBlock(BlockPos targetBlock){
		this.targetBlock = targetBlock;
		this.sync();
	}
}
