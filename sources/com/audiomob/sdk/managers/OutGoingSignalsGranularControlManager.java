package com.audiomob.sdk.managers;

import com.audiomob.sdk.interfaces.managers.IOutGoingSignalsGranularControlManager;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class OutGoingSignalsGranularControlManager implements IOutGoingSignalsGranularControlManager {

    @NotNull
    private AudiomobSettings audiomobSettings;

    public OutGoingSignalsGranularControlManager(@NotNull AudiomobSettings audiomobSettings) {
        Intrinsics.checkNotNullParameter(audiomobSettings, "audiomobSettings");
        this.audiomobSettings = audiomobSettings;
    }

    @Override // com.audiomob.sdk.interfaces.managers.IOutGoingSignalsGranularControlManager
    public boolean getDoNotSendAnyDeviceIdsForNonConsentedUsers() {
        return this.audiomobSettings.getDoNotSendAnyDeviceIdsForNonConsentedUsers();
    }

    @Override // com.audiomob.sdk.interfaces.managers.IOutGoingSignalsGranularControlManager
    public boolean getOnlySendContextualSignals() {
        return this.audiomobSettings.getOnlySendContextualSignals();
    }

    @Override // com.audiomob.sdk.interfaces.managers.IOutGoingSignalsGranularControlManager
    public boolean getSendAdvertisingId() {
        return this.audiomobSettings.getSendAdvertisingId();
    }

    @Override // com.audiomob.sdk.interfaces.managers.IOutGoingSignalsGranularControlManager
    public boolean getSendAndroidIdAsAFallback() {
        return this.audiomobSettings.getSendAndroidIdAsFallback();
    }

    @Override // com.audiomob.sdk.interfaces.managers.IOutGoingSignalsGranularControlManager
    public void setDoNotSendAnyDeviceIdsForNonConsentedUsers(boolean z10) {
        this.audiomobSettings.setDoNotSendAnyDeviceIdsForNonConsentedUsers(z10);
        if (this.audiomobSettings.getDoNotSendAnyDeviceIdsForNonConsentedUsers()) {
            this.audiomobSettings.setSendAdvertisingId(true);
            this.audiomobSettings.setSendAndroidIdAsFallback(false);
            this.audiomobSettings.setOnlySendContextualSignals(false);
        }
    }

    @Override // com.audiomob.sdk.interfaces.managers.IOutGoingSignalsGranularControlManager
    public void setOnlySendContextualSignals(boolean z10) {
        this.audiomobSettings.setOnlySendContextualSignals(z10);
        if (this.audiomobSettings.getOnlySendContextualSignals()) {
            this.audiomobSettings.setSendAdvertisingId(false);
            this.audiomobSettings.setSendAndroidIdAsFallback(false);
            this.audiomobSettings.setDoNotSendAnyDeviceIdsForNonConsentedUsers(false);
        }
    }

    @Override // com.audiomob.sdk.interfaces.managers.IOutGoingSignalsGranularControlManager
    public void setSendAdvertisingId(boolean z10) {
        this.audiomobSettings.setSendAdvertisingId(z10);
        if (this.audiomobSettings.getSendAdvertisingId()) {
            this.audiomobSettings.setOnlySendContextualSignals(false);
        } else {
            this.audiomobSettings.setSendAndroidIdAsFallback(false);
            this.audiomobSettings.setDoNotSendAnyDeviceIdsForNonConsentedUsers(false);
        }
    }

    @Override // com.audiomob.sdk.interfaces.managers.IOutGoingSignalsGranularControlManager
    public void setSendAndroidIdAsAFallback(boolean z10) {
        this.audiomobSettings.setSendAndroidIdAsFallback(z10);
        if (this.audiomobSettings.getSendAndroidIdAsFallback()) {
            this.audiomobSettings.setSendAdvertisingId(true);
            this.audiomobSettings.setDoNotSendAnyDeviceIdsForNonConsentedUsers(false);
            this.audiomobSettings.setOnlySendContextualSignals(false);
        }
    }
}
