package com.shenfnx.fissionevolved.mixin.late;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.shenfnx.fissionevolved.RadioHatchFuel;

import gregtech.nei.RecipeDisplayInfo;

/** Keep the native localized NEI formatter and supply the actual interval for our own rods. */
@Mixin(targets = "bartworks.API.recipe.RadioHatchFrontend$RadioHatchSpecialInfoFormatter", remap = false)
public abstract class MixinRadioHatchFormatter {

    @ModifyExpressionValue(
        method = "format",
        at = @At(value = "INVOKE", target = "Lbartworks/common/tileentities/tiered/MTERadioHatch;calcDecayTicks(I)J"),
        require = 1)
    private long fissionevolved$displayDuration(long original, RecipeDisplayInfo info) {
        if (info.recipe.mInputs.length == 0) return original;
        RadioHatchFuel source = RadioHatchFuel.find(info.recipe.mInputs[0]);
        return source == null ? original : source.durationTicks();
    }
}
