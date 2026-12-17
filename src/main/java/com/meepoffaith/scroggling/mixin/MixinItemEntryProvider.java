package com.meepoffaith.scroggling.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import com.meepoffaith.scroggling.init.ScrogglingItems;
import com.simibubi.create.content.equipment.wrench.WrenchItem;
import com.tterrag.registrate.AbstractRegistrate;
import com.tterrag.registrate.fabric.RegistryObject;
import com.tterrag.registrate.util.entry.ItemProviderEntry;
import com.tterrag.registrate.util.entry.RegistryEntry;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;

// The chain of 'borrowing' must continue
// https://github.com/vercte/extended-wrenches/blob/1.20.1/create-6.0.0/src/main/java/net/vercte/extendedwrenches/mixin/ItemProviderEntryMixin.java
@Mixin(ItemProviderEntry.class)
abstract class MixinItemEntryProvider<T extends ItemLike> extends RegistryEntry<T>{
	public MixinItemEntryProvider(AbstractRegistrate<?> owner, RegistryObject<T> delegate){
		super(owner, delegate);
	}

	@Inject(method = "isIn", at = @At("HEAD"), cancellable = true)
	public void isIn(ItemStack stack, CallbackInfoReturnable<Boolean> cir) {
		if (stack.getItem() == ScrogglingItems.STAFF_WRENCH.get()
				&& this.get().asItem() instanceof WrenchItem) {
			cir.setReturnValue(true);
		}
	}
}
