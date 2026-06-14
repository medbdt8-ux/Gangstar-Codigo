package com.audiomob.sdk.data.requests;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class Settings {

    @SerializedName("background_mode")
    private final boolean backgroundMode;

    @SerializedName("send_consent_strings")
    private final boolean sendConsentStrings;

    @SerializedName("send_geo_location")
    private final boolean sendGeoLocation;

    @SerializedName("tracking_preference")
    @NotNull
    private final TrackingPreference trackingPreference;

    public Settings(boolean z10, boolean z11, boolean z12, @NotNull TrackingPreference trackingPreference) {
        Intrinsics.checkNotNullParameter(trackingPreference, "trackingPreference");
        this.backgroundMode = z10;
        this.sendGeoLocation = z11;
        this.sendConsentStrings = z12;
        this.trackingPreference = trackingPreference;
    }

    public static /* synthetic */ Settings copy$default(Settings settings, boolean z10, boolean z11, boolean z12, TrackingPreference trackingPreference, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = settings.backgroundMode;
        }
        if ((i10 & 2) != 0) {
            z11 = settings.sendGeoLocation;
        }
        if ((i10 & 4) != 0) {
            z12 = settings.sendConsentStrings;
        }
        if ((i10 & 8) != 0) {
            trackingPreference = settings.trackingPreference;
        }
        return settings.copy(z10, z11, z12, trackingPreference);
    }

    public final boolean component1() {
        return this.backgroundMode;
    }

    public final boolean component2() {
        return this.sendGeoLocation;
    }

    public final boolean component3() {
        return this.sendConsentStrings;
    }

    @NotNull
    public final TrackingPreference component4() {
        return this.trackingPreference;
    }

    @NotNull
    public final Settings copy(boolean z10, boolean z11, boolean z12, @NotNull TrackingPreference trackingPreference) {
        Intrinsics.checkNotNullParameter(trackingPreference, "trackingPreference");
        return new Settings(z10, z11, z12, trackingPreference);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Settings)) {
            return false;
        }
        Settings settings = (Settings) obj;
        return this.backgroundMode == settings.backgroundMode && this.sendGeoLocation == settings.sendGeoLocation && this.sendConsentStrings == settings.sendConsentStrings && this.trackingPreference == settings.trackingPreference;
    }

    public final boolean getBackgroundMode() {
        return this.backgroundMode;
    }

    public final boolean getSendConsentStrings() {
        return this.sendConsentStrings;
    }

    public final boolean getSendGeoLocation() {
        return this.sendGeoLocation;
    }

    @NotNull
    public final TrackingPreference getTrackingPreference() {
        return this.trackingPreference;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    public int hashCode() {
        boolean z10 = this.backgroundMode;
        ?? r02 = z10;
        if (z10) {
            r02 = 1;
        }
        int i10 = r02 * 31;
        boolean z11 = this.sendGeoLocation;
        ?? r22 = z11;
        if (z11) {
            r22 = 1;
        }
        int i11 = (i10 + r22) * 31;
        boolean z12 = this.sendConsentStrings;
        return ((i11 + (z12 ? 1 : z12)) * 31) + this.trackingPreference.hashCode();
    }

    @NotNull
    public String toString() {
        return "Settings(backgroundMode=" + this.backgroundMode + ", sendGeoLocation=" + this.sendGeoLocation + ", sendConsentStrings=" + this.sendConsentStrings + ", trackingPreference=" + this.trackingPreference + ')';
    }
}
