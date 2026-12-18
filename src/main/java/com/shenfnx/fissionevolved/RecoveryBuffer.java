package com.shenfnx.fissionevolved;

import java.util.ArrayList;
import java.util.List;

import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraftforge.common.util.Constants;
import net.minecraftforge.fluids.FluidStack;

import gregtech.api.interfaces.IOutputBus;
import gregtech.api.interfaces.IOutputHatch;
import gregtech.api.util.FluidEjectionHelper;
import gregtech.api.util.GTUtility;
import gregtech.api.util.ItemEjectionHelper;

/** The uncollected portion of one completed run. GT clears its output arrays even when a hatch was full. */
final class RecoveryBuffer {

    private final List<ItemStack> items = new ArrayList<>();
    private final List<FluidStack> fluids = new ArrayList<>();

    boolean hasItems() {
        return !items.isEmpty();
    }

    boolean hasFluids() {
        return !fluids.isEmpty();
    }

    boolean isEmpty() {
        return items.isEmpty() && fluids.isEmpty();
    }

    void acceptItems(ItemStack[] outputs) {
        for (ItemStack stack : outputs) {
            if (stack != null && stack.stackSize > 0) items.add(stack.copy());
        }
    }

    void acceptFluids(FluidStack[] outputs) {
        for (FluidStack stack : outputs) {
            if (stack != null && stack.amount > 0) fluids.add(stack.copy());
        }
    }

    // GT subtracts just the accepted amount when protected, or the whole stack when excess may be voided.
    // In either case it fills all available space before committing the transaction.
    boolean sendItems(List<IOutputBus> busses, boolean protect) {
        if (items.isEmpty() || (protect && busses.isEmpty())) return false;
        ItemEjectionHelper helper = new ItemEjectionHelper(busses, protect);
        boolean changed = false;
        for (ItemStack stack : items) {
            changed |= helper.ejectStack(stack) > 0;
        }
        if (changed) {
            helper.commit();
            items.removeIf(stack -> stack.stackSize == 0);
        }
        return changed;
    }

    boolean sendFluids(List<IOutputHatch> hatches, boolean protect) {
        if (fluids.isEmpty() || (protect && hatches.isEmpty())) return false;
        FluidEjectionHelper helper = new FluidEjectionHelper(hatches, protect);
        boolean changed = false;
        FluidStack blocked = null;
        for (FluidStack stack : fluids) {
            // A large recovery may span many consecutive stacks of the same fluid.
            if (blocked != null && blocked.isFluidEqual(stack)) continue;
            changed |= helper.ejectStack(stack) > 0;
            blocked = stack.amount > 0 ? stack : null;
        }
        if (changed) {
            helper.commit();
            fluids.removeIf(stack -> stack.amount == 0);
        }
        return changed;
    }

    void save(NBTTagCompound tag) {
        if (isEmpty()) {
            tag.removeTag("FissionPendingRecovery");
            return;
        }
        NBTTagCompound pending = new NBTTagCompound();
        pending.setBoolean("UsesVoidingMode", true);
        NBTTagList solids = new NBTTagList();
        for (ItemStack stack : items) solids.appendTag(GTUtility.saveItem(stack));
        pending.setTag("Items", solids);
        NBTTagList liquids = new NBTTagList();
        for (FluidStack stack : fluids) liquids.appendTag(stack.writeToNBT(new NBTTagCompound()));
        pending.setTag("Fluids", liquids);
        tag.setTag("FissionPendingRecovery", pending);
    }

    /** @return whether there are unsent products from a build that always protected its outputs. */
    boolean loadLegacyOrCurrent(NBTTagCompound tag) {
        items.clear();
        fluids.clear();
        if (!tag.hasKey("FissionPendingRecovery")) return false;
        NBTTagCompound pending = tag.getCompoundTag("FissionPendingRecovery");
        NBTTagList solids = pending.getTagList("Items", Constants.NBT.TAG_COMPOUND);
        for (int i = 0; i < solids.tagCount(); i++) {
            ItemStack stack = GTUtility.loadItem(solids.getCompoundTagAt(i));
            if (stack != null && stack.stackSize > 0) items.add(stack);
        }
        NBTTagList liquids = pending.getTagList("Fluids", Constants.NBT.TAG_COMPOUND);
        for (int i = 0; i < liquids.tagCount(); i++) {
            FluidStack stack = GTUtility.loadFluid(liquids.getCompoundTagAt(i));
            if (stack != null && stack.amount > 0) fluids.add(stack);
        }
        return !isEmpty() && !pending.getBoolean("UsesVoidingMode");
    }
}
