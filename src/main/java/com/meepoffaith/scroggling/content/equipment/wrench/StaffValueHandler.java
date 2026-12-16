package com.meepoffaith.scroggling.content.equipment.wrench;

import net.createmod.catnip.animation.PhysicalFloat;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.Minecraft;

public class StaffValueHandler{
	public static final PhysicalFloat staffTick = PhysicalFloat.create()
			.withDrag(0.3);

	@Environment(EnvType.CLIENT)
	public static void tick() {
		if (!Minecraft.getInstance()
				.isPaused()) {
			staffTick.tick();
		}
	}
}
