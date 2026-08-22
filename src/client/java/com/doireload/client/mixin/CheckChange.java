package com.doireload.client.mixin;

import net.minecraft.client.gui.screens.packs.PackSelectionScreen;
import net.minecraft.client.gui.screens.packs.PackSelectionModel;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PackSelectionScreen.class)
abstract class SkipIfNotNeeded {

	private boolean hasChanges;
	@Shadow private PackSelectionModel model;
	@Shadow private void closeWatcher() {
	}

	@Inject(at = @At("HEAD"), method = "onClose", cancellable = true)
	private void PackSelectionScreen$onClose(CallbackInfo ci) {
		this.model.commit();
		if (this.hasChanges) {
			this.closeWatcher();
		}
		ci.cancel();
	}
}