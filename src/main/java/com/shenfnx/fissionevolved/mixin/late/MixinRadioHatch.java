package com.shenfnx.fissionevolved.mixin.late;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.shenfnx.fissionevolved.RadioHatchFuel;

import bartworks.common.tileentities.tiered.MTERadioHatch;

@Mixin(value = MTERadioHatch.class, remap = false)
public abstract class MixinRadioHatch {

    // BartWorks calculates decay separately for a new input and for another copy of the previous rod.
    @ModifyExpressionValue(
        method = "onPostTick",
        at = @At(value = "INVOKE", target = "Lbartworks/common/tileentities/tiered/MTERadioHatch;calcDecayTicks(I)J"),
        require = 2,
        expect = 2)
    private long fissionevolved$rodDuration(long original) {
        MTERadioHatch hatch = (MTERadioHatch) (Object) this;
        RadioHatchFuel source = RadioHatchFuel.find(hatch.mInventory[0]);
        if (source == null) return original;

        // The native timer starts at 1 and is incremented before testing for expiry. Reset only on consumption.
        hatch.setTimer(0);
        return source.durationTicks();
    }
}
