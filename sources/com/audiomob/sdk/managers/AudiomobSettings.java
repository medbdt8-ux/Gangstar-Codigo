package com.audiomob.sdk.managers;

import android.location.Location;
import com.audiomob.sdk.data.requests.TrackingPreference;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class AudiomobSettings {

    @Nullable
    private String apiKey;
    private boolean backgroundModeEnabled;

    @Nullable
    private String bundleId;
    private boolean doNotSendAnyDeviceIdsForNonConsentedUsers;

    @Nullable
    private Location geoLocation;
    private boolean onlySendContextualSignals;
    private boolean sendAndroidIdAsFallback;
    private boolean sendGeoLocation;

    @NotNull
    private final String NOT_FOUND = "NOT_FOUND";

    @NotNull
    private final String ADVERTISING_ID_EMPTY = "00000000-0000-0000-0000";
    private boolean sendAdvertisingId = true;

    @NotNull
    private TrackingPreference trackingPreference = TrackingPreference.NO_ADVERTISING_ID;

    @Nullable
    public final String getApiKey() {
        return this.apiKey;
    }

    public final boolean getBackgroundModeEnabled() {
        return this.backgroundModeEnabled;
    }

    @Nullable
    public final String getBundleId() {
        return this.bundleId;
    }

    public final boolean getDoNotSendAnyDeviceIdsForNonConsentedUsers() {
        return this.doNotSendAnyDeviceIdsForNonConsentedUsers;
    }

    @Nullable
    public final Location getGeoLocation() {
        return this.geoLocation;
    }

    public final boolean getOnlySendContextualSignals() {
        return this.onlySendContextualSignals;
    }

    public final boolean getSendAdvertisingId() {
        return this.sendAdvertisingId;
    }

    public final boolean getSendAndroidIdAsFallback() {
        return this.sendAndroidIdAsFallback;
    }

    public final boolean getSendGeoLocation() {
        return this.sendGeoLocation;
    }

    @NotNull
    public final TrackingPreference getTrackingPreference() {
        return this.trackingPreference;
    }

    public final boolean isAdvertisingIdValid(@NotNull String advertisingId) {
        Intrinsics.checkNotNullParameter(advertisingId, "advertisingId");
        return this.sendAdvertisingId && advertisingId.length() > 0 && !Intrinsics.areEqual(advertisingId, this.NOT_FOUND) && !kotlin.text.j.contains$default((CharSequence) advertisingId, (CharSequence) this.ADVERTISING_ID_EMPTY, false, 2, (Object) null);
    }

    public final void setApiKey(@Nullable String str) {
        this.apiKey = str;
    }

    public final void setBackgroundModeEnabled(boolean z10) {
        this.backgroundModeEnabled = z10;
    }

    public final void setBundleId(@Nullable String str) {
        this.bundleId = str;
    }

    public final void setDoNotSendAnyDeviceIdsForNonConsentedUsers(boolean z10) {
        this.doNotSendAnyDeviceIdsForNonConsentedUsers = z10;
    }

    public final void setGeoLocation(@Nullable Location location) {
        this.geoLocation = location;
    }

    public final void setOnlySendContextualSignals(boolean z10) {
        this.onlySendContextualSignals = z10;
    }

    public final void setSendAdvertisingId(boolean z10) {
        this.sendAdvertisingId = z10;
    }

    public final void setSendAndroidIdAsFallback(boolean z10) {
        this.sendAndroidIdAsFallback = z10;
    }

    public final void setSendGeoLocation(boolean z10) {
        this.sendGeoLocation = z10;
    }

    public final void setTrackingPreference(@NotNull TrackingPreference trackingPreference) {
        Intrinsics.checkNotNullParameter(trackingPreference, "<set-?>");
        this.trackingPreference = trackingPreference;
    }
}
