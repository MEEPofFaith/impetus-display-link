package com.meepoffaith.scroggling.foundation.events;

import com.meepoffaith.scroggling.content.equipment.wrench.StaffValueHandler;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.Minecraft;

public class ScrogglingClientEvents{
	public static void onTick(Minecraft client){
		if(!isGameActive())
			return;

		StaffValueHandler.tick();
	}

	protected static boolean isGameActive() {
		return !(Minecraft.getInstance().level == null || Minecraft.getInstance().player == null);
	}

	public static void register(){
		ClientTickEvents.END_CLIENT_TICK.register(ScrogglingClientEvents::onTick);
	}
}
