package com.shenfnx.fissionevolved;

import java.util.IdentityHashMap;
import java.util.Map;

import javax.annotation.Nullable;

import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

import bartworks.common.loaders.RadioHatchMaterialLoader;

/** Radio Hatch properties, independent of IC2 radiation, reactor burn time and EU output. */
public record RadioHatchFuel(int sievert, int hours) {

    private static final Map<Item, RadioHatchFuel> SOURCES = new IdentityHashMap<>();

    static void register() {
        if (!SOURCES.isEmpty()) return;

        // Register during init. BartWorks builds the NEI and automated input map from this list in post-init.
        add(SuperFuelRods.SUPERNOVA_EMBER, 92, 24);
        add(SuperFuelRods.INFERNAL_PLUTONIUM_CORE, 94, 48);
        add(SuperFuelRods.NAQUADAH_STARHEART, 140, 72);
        add(SuperFuelRods.RIFT_SINGULARITY, 150, 168);
        // The UEV Xenoxene route needs >=140 Sv. Keep the exact 140 Sv medium recipes usable too.
        add(SuperFuelRods.TIBERIUM_CATACLYSM, 140, 336);
        FissionEvolved.LOG.info("Registered {} long-lasting Radio Hatch fuels", SOURCES.size());
    }

    private static void add(SuperFuelRodItem rod, int sievert, int hours) {
        SOURCES.put(rod, new RadioHatchFuel(sievert, hours));
        // One mass unit gives one uninterrupted decay interval and a full-rod countdown in the hatch GUI.
        RadioHatchMaterialLoader.radioHatchMaterialAdder(new ItemStack(rod), sievert, (byte) 1);
    }

    @Nullable
    public static RadioHatchFuel find(@Nullable ItemStack stack) {
        if (stack == null) return null;
        RadioHatchFuel source = SOURCES.get(stack.getItem());
        return source != null && stack.getItemDamage() == 0 ? source : null;
    }

    public long durationTicks() {
        return hours * 60L * 60 * 20;
    }
}
