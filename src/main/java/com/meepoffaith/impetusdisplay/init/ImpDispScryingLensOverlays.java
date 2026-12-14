package com.meepoffaith.impetusdisplay.init;

import at.petrak.hexcasting.api.casting.iota.Vec3Iota;

import com.meepoffaith.impetusdisplay.blocks.BlockEntityDisplayRelay;
import com.mojang.datafixers.util.Pair;

import at.petrak.hexcasting.api.client.ScryingLensOverlayRegistry;
import net.minecraft.core.BlockPos;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;

public class ImpDispScryingLensOverlays{
	public static void addScryingLensStuff(){
		ScryingLensOverlayRegistry.addDisplayer(ImpDispBlocks.DISPLAY_RELAY.get(),
			(lines, state, pos, observer, world, direction) -> {
				if(world.getBlockEntity(pos) instanceof BlockEntityDisplayRelay tile){
					BlockPos target = tile.getTargetBlock();
					lines.add(new Pair<>(Items.COMPASS.getDefaultInstance(), Vec3Iota.display(target.getCenter())));
					if(world.isLoaded(target)){
						Block targetBlock = world.getBlockState(target).getBlock();
						lines.add(new Pair<>(targetBlock.asItem().getDefaultInstance(), targetBlock.getName()));
					}
				}
			});
	}
}
