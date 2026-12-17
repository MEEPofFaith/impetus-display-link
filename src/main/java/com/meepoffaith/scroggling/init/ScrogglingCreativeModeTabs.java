package com.meepoffaith.scroggling.init;

import java.util.function.Supplier;

import com.meepoffaith.scroggling.Scroggling;
import com.simibubi.create.AllCreativeModeTabs.TabInfo;

import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTab.DisplayItemsGenerator;
import net.minecraft.world.item.CreativeModeTab.ItemDisplayParameters;
import net.minecraft.world.item.CreativeModeTab.Output;

public class ScrogglingCreativeModeTabs{
	public static final TabInfo SCROGGLING_TAB = register("scroggling",
		() -> FabricItemGroup.builder()
			.title(Component.translatable("itemGroup.scroggling.scroggling"))
			.icon(() -> ScrogglingItems.STAFF_WRENCH.asStack())
			.displayItems(new RegistrateDisplayItemsGenerator(true, () -> ScrogglingCreativeModeTabs.SCROGGLING_TAB))
			.build());

	private static TabInfo register(String name, Supplier<CreativeModeTab> supplier) {
		ResourceLocation id = Scroggling.id(name);
		ResourceKey<CreativeModeTab> key = ResourceKey.create(Registries.CREATIVE_MODE_TAB, id);
		CreativeModeTab tab = supplier.get();
		Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, key, tab);
		return new TabInfo(key, tab);
	}

	public static void register(){}

	private static class RegistrateDisplayItemsGenerator implements DisplayItemsGenerator{
		private final boolean addItems;
		private final Supplier<TabInfo> tabFilter;

		public RegistrateDisplayItemsGenerator(boolean addItems, Supplier<TabInfo> tabFilter) {
			this.addItems = addItems;
			this.tabFilter = tabFilter;
		}

		@Override
		public void accept(ItemDisplayParameters itemDisplayParameters, Output output){
			output.accept(ScrogglingItems.HEX_GOGGLES);
			output.accept(ScrogglingItems.STAFF_WRENCH);
		}
	}
}
