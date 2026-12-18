package com.shenfnx.fissionevolved;

import static gregtech.api.metatileentity.BaseTileEntity.TOOLTIP_DELAY;

import net.minecraft.util.StatCollector;

import com.cleanroommc.modularui.api.drawable.IKey;
import com.cleanroommc.modularui.api.widget.IWidget;
import com.cleanroommc.modularui.drawable.DynamicDrawable;
import com.cleanroommc.modularui.screen.ModularPanel;
import com.cleanroommc.modularui.value.sync.BooleanSyncValue;
import com.cleanroommc.modularui.value.sync.IntSyncValue;
import com.cleanroommc.modularui.value.sync.PanelSyncManager;
import com.cleanroommc.modularui.value.sync.StringSyncValue;
import com.cleanroommc.modularui.widgets.ButtonWidget;
import com.cleanroommc.modularui.widgets.ListWidget;
import com.cleanroommc.modularui.widgets.TextWidget;
import com.cleanroommc.modularui.widgets.layout.Flow;

import gregtech.api.modularui2.GTGuiTextures;
import gregtech.common.gui.modularui.multiblock.base.MTEMultiBlockBaseGui;

/** Player-facing status and wireless controls for the fission reactor. */
public final class FissionReactorGui extends MTEMultiBlockBaseGui<MTEFissionReactor> {

    private int displayedSeconds = -1;
    private String displayedTime;

    public FissionReactorGui(MTEFissionReactor reactor) {
        super(reactor);
    }

    @Override
    protected boolean shouldDisplayVoidExcess() {
        return multiblock.supportsVoidProtection();
    }

    @Override
    protected void registerSyncValues(PanelSyncManager syncManager) {
        super.registerSyncValues(syncManager);
        syncManager.syncValue(
            "fissionWirelessMode",
            new BooleanSyncValue(multiblock::getWirelessMode, multiblock::setWirelessEnabled).allowC2S());
        if (multiblock.usesCoolantBoost()) {
            syncManager.syncValue("fissionCoolant", new StringSyncValue(multiblock::getActiveCoolantKey));
            syncManager
                .syncValue("fissionCoolantMultiplier", new IntSyncValue(multiblock::getCoolantMultiplierPercent));
        }
        syncManager.syncValue("fissionEnergyBuffer", new StringSyncValue(multiblock::getEnergyBufferText));
        syncManager.syncValue("fissionMaxParallel", new IntSyncValue(multiblock::getTrueParallel));
        syncManager.syncValue("fissionActiveParallel", new IntSyncValue(multiblock::getActiveFuelParallel));
        syncManager.syncValue("fissionGeneration", new StringSyncValue(multiblock::getCurrentGenerationText));
        syncManager.syncValue("fissionActiveFuel", new StringSyncValue(multiblock::getActiveFuelNameKey));
        syncManager
            .syncValue("fissionEstimatedRunGeneration", new StringSyncValue(multiblock::getEstimatedRunGenerationText));
        syncManager.syncValue("fissionPauseReason", new StringSyncValue(multiblock::getPauseReasonKey));
        syncManager.syncValue("fissionDynamoCount", new IntSyncValue(multiblock::getDynamoOutputCount));
    }

    @Override
    protected ListWidget<IWidget, ?> createTerminalTextWidget(PanelSyncManager syncManager, ModularPanel parent) {
        BooleanSyncValue wireless = syncManager.findSyncHandler("fissionWirelessMode", BooleanSyncValue.class);
        StringSyncValue energyBuffer = syncManager.findSyncHandler("fissionEnergyBuffer", StringSyncValue.class);
        IntSyncValue maxParallel = syncManager.findSyncHandler("fissionMaxParallel", IntSyncValue.class);
        IntSyncValue activeParallel = syncManager.findSyncHandler("fissionActiveParallel", IntSyncValue.class);
        StringSyncValue generation = syncManager.findSyncHandler("fissionGeneration", StringSyncValue.class);
        StringSyncValue activeFuel = syncManager.findSyncHandler("fissionActiveFuel", StringSyncValue.class);
        StringSyncValue estimatedRunGeneration = syncManager
            .findSyncHandler("fissionEstimatedRunGeneration", StringSyncValue.class);
        StringSyncValue pauseReason = syncManager.findSyncHandler("fissionPauseReason", StringSyncValue.class);
        IntSyncValue dynamoCount = syncManager.findSyncHandler("fissionDynamoCount", IntSyncValue.class);

        ListWidget<IWidget, ?> status = super.createTerminalTextWidget(syncManager, parent)
            .child(
                statusText(
                    IKey.dynamic(
                        () -> StatCollector.translateToLocalFormatted(
                            "fissionevolved.reactor.gui.pause_reason",
                            StatCollector.translateToLocal(pauseReason.getValue()))),
                    0xFF6655)
                        .setEnabledIf(w -> "fissionevolved.reactor.pause.buffer_full".equals(pauseReason.getValue())))
            .child(
                statusText(
                    IKey.dynamic(
                        () -> StatCollector
                            .translateToLocalFormatted("fissionevolved.reactor.gui.generation", generation.getValue())),
                    0x55FF55))
            .child(
                statusText(
                    IKey.dynamic(
                        () -> StatCollector.translateToLocalFormatted(
                            "fissionevolved.reactor.gui.remaining",
                            formatDuration(multiblock.getRemainingTicks()))),
                    0xFFFF55))
            .child(
                statusText(
                    IKey.dynamic(
                        () -> StatCollector.translateToLocalFormatted(
                            "fissionevolved.reactor.gui.parallel",
                            activeParallel.getIntValue(),
                            maxParallel.getIntValue())),
                    0xFFAA00))
            .child(
                statusText(
                    IKey.dynamic(
                        () -> StatCollector.translateToLocalFormatted(
                            "fissionevolved.reactor.gui.fuel",
                            StatCollector.translateToLocal(activeFuel.getValue()))),
                    0xFFAA55));
        if (multiblock.usesCoolantBoost()) {
            StringSyncValue coolant = syncManager.findSyncHandler("fissionCoolant", StringSyncValue.class);
            IntSyncValue coolantMultiplier = syncManager
                .findSyncHandler("fissionCoolantMultiplier", IntSyncValue.class);
            status.child(
                statusText(
                    IKey.dynamic(
                        () -> StatCollector.translateToLocalFormatted(
                            "fissionevolved.reactor.gui.coolant",
                            StatCollector.translateToLocal(coolant.getValue()),
                            coolantMultiplier.getIntValue())),
                    0x55FFFF));
        }
        return status
            .child(
                statusText(
                    IKey.dynamic(
                        () -> StatCollector
                            .translateToLocalFormatted("fissionevolved.reactor.gui.buffer", energyBuffer.getValue())),
                    0xFFFF55))
            .child(
                statusText(
                    IKey.dynamic(
                        () -> StatCollector.translateToLocalFormatted(
                            "fissionevolved.reactor.gui.output_target",
                            StatCollector.translateToLocalFormatted(
                                wireless.getBoolValue() ? "fissionevolved.reactor.output.wireless"
                                    : dynamoCount.getIntValue() > 0 ? "fissionevolved.reactor.output.dynamos"
                                        : "fissionevolved.reactor.output.none",
                                dynamoCount.getIntValue()))),
                    0x55FFFF))
            .child(
                statusText(
                    IKey.dynamic(
                        () -> StatCollector.translateToLocalFormatted(
                            "fissionevolved.reactor.gui.estimated_total",
                            estimatedRunGeneration.getValue())),
                    0xFF55FF));
    }

    private static TextWidget<?> statusText(IKey key, int color) {
        return new TextWidget<>(key).color(color)
            .fullWidth();
    }

    // GT already synchronizes progress and duration. Only reformat when the displayed second changes.
    private String formatDuration(int ticks) {
        int totalSeconds = ticks <= 0 ? 0 : 1 + (ticks - 1) / 20;
        if (displayedSeconds == totalSeconds) return displayedTime;
        displayedSeconds = totalSeconds;
        int hours = totalSeconds / 3_600;
        int minutes = totalSeconds / 60 % 60;
        int seconds = totalSeconds % 60;
        displayedTime = hours > 0 ? String.format("%d:%02d:%02d", hours, minutes, seconds)
            : String.format("%02d:%02d", minutes, seconds);
        return displayedTime;
    }

    @Override
    protected Flow createLeftPanelGapRow(ModularPanel parent, PanelSyncManager syncManager) {
        Flow row = super.createLeftPanelGapRow(parent, syncManager);
        if (multiblock instanceof MTEColossalFissionReactor) {
            return row;
        }
        BooleanSyncValue wireless = syncManager.findSyncHandler("fissionWirelessMode", BooleanSyncValue.class);
        return row.child(
            new ButtonWidget<>().size(18, 18)
                .playClickSound(true)
                .overlay(
                    new DynamicDrawable(
                        () -> wireless.getBoolValue() ? GTGuiTextures.OVERLAY_BUTTON_WIRELESS_ON
                            : GTGuiTextures.OVERLAY_BUTTON_WIRELESS_OFF))
                .onMousePressed(mouseButton -> {
                    wireless.setBoolValue(!wireless.getBoolValue());
                    return true;
                })
                .tooltipBuilder(
                    tooltip -> tooltip.addLine(IKey.lang("fissionevolved.reactor.gui.wireless.tooltip"))
                        .addLine(
                            IKey.dynamic(
                                () -> StatCollector.translateToLocal(
                                    wireless.getBoolValue() ? "fissionevolved.reactor.wireless.enabled"
                                        : "fissionevolved.reactor.wireless.disabled"))))
                .tooltipShowUpTimer(TOOLTIP_DELAY));
    }
}
