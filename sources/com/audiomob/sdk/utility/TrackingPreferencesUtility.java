package com.audiomob.sdk.utility;

import com.audiomob.sdk.data.requests.TrackingPreference;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class TrackingPreferencesUtility {
    @NotNull
    public final TrackingPreference getTrackingPreferences(boolean z10, boolean z11, boolean z12, boolean z13) {
        return (!z11 || z12 || z13 || z10) ? (z11 && z12) ? TrackingPreference.ADVERTISING_ID_WITH_FALLBACK : (z11 && z13) ? TrackingPreference.ONLY_ADVERTISING_ID : z10 ? TrackingPreference.ONLY_CONTEXTUAL_SIGNALS : TrackingPreference.NO_ADVERTISING_ID : TrackingPreference.ADVERTISING_ID;
    }
}
