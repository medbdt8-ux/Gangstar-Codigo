package com.audiomob.sdk.data.requests;

import kc.a;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
public final class TrackingPreference {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ TrackingPreference[] $VALUES;
    public static final TrackingPreference NO_ADVERTISING_ID = new TrackingPreference("NO_ADVERTISING_ID", 0);
    public static final TrackingPreference ADVERTISING_ID = new TrackingPreference("ADVERTISING_ID", 1);
    public static final TrackingPreference ADVERTISING_ID_WITH_FALLBACK = new TrackingPreference("ADVERTISING_ID_WITH_FALLBACK", 2);
    public static final TrackingPreference ONLY_ADVERTISING_ID = new TrackingPreference("ONLY_ADVERTISING_ID", 3);
    public static final TrackingPreference ONLY_CONTEXTUAL_SIGNALS = new TrackingPreference("ONLY_CONTEXTUAL_SIGNALS", 4);

    private static final /* synthetic */ TrackingPreference[] $values() {
        return new TrackingPreference[]{NO_ADVERTISING_ID, ADVERTISING_ID, ADVERTISING_ID_WITH_FALLBACK, ONLY_ADVERTISING_ID, ONLY_CONTEXTUAL_SIGNALS};
    }

    static {
        TrackingPreference[] trackingPreferenceArr$values = $values();
        $VALUES = trackingPreferenceArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(trackingPreferenceArr$values);
    }

    private TrackingPreference(String str, int i10) {
    }

    @NotNull
    public static a getEntries() {
        return $ENTRIES;
    }

    public static TrackingPreference valueOf(String str) {
        return (TrackingPreference) Enum.valueOf(TrackingPreference.class, str);
    }

    public static TrackingPreference[] values() {
        return (TrackingPreference[]) $VALUES.clone();
    }
}
