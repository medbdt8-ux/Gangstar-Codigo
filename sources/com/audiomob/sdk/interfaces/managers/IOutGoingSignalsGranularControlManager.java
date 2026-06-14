package com.audiomob.sdk.interfaces.managers;

/* JADX INFO: loaded from: classes3.dex */
public interface IOutGoingSignalsGranularControlManager {
    boolean getDoNotSendAnyDeviceIdsForNonConsentedUsers();

    boolean getOnlySendContextualSignals();

    boolean getSendAdvertisingId();

    boolean getSendAndroidIdAsAFallback();

    void setDoNotSendAnyDeviceIdsForNonConsentedUsers(boolean z10);

    void setOnlySendContextualSignals(boolean z10);

    void setSendAdvertisingId(boolean z10);

    void setSendAndroidIdAsAFallback(boolean z10);
}
