package com.audiomob.sdk.data.callbacks;

import kc.a;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
public final class AdPlaybackStatus {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ AdPlaybackStatus[] $VALUES;
    public static final AdPlaybackStatus FAILED = new AdPlaybackStatus("FAILED", 0);
    public static final AdPlaybackStatus STARTED = new AdPlaybackStatus("STARTED", 1);
    public static final AdPlaybackStatus PAUSED = new AdPlaybackStatus("PAUSED", 2);
    public static final AdPlaybackStatus RESUMED = new AdPlaybackStatus("RESUMED", 3);
    public static final AdPlaybackStatus SKIPPED = new AdPlaybackStatus("SKIPPED", 4);
    public static final AdPlaybackStatus STOPPED = new AdPlaybackStatus("STOPPED", 5);
    public static final AdPlaybackStatus CANCELED = new AdPlaybackStatus("CANCELED", 6);
    public static final AdPlaybackStatus FINISHED = new AdPlaybackStatus("FINISHED", 7);

    private static final /* synthetic */ AdPlaybackStatus[] $values() {
        return new AdPlaybackStatus[]{FAILED, STARTED, PAUSED, RESUMED, SKIPPED, STOPPED, CANCELED, FINISHED};
    }

    static {
        AdPlaybackStatus[] adPlaybackStatusArr$values = $values();
        $VALUES = adPlaybackStatusArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(adPlaybackStatusArr$values);
    }

    private AdPlaybackStatus(String str, int i10) {
    }

    @NotNull
    public static a getEntries() {
        return $ENTRIES;
    }

    public static AdPlaybackStatus valueOf(String str) {
        return (AdPlaybackStatus) Enum.valueOf(AdPlaybackStatus.class, str);
    }

    public static AdPlaybackStatus[] values() {
        return (AdPlaybackStatus[]) $VALUES.clone();
    }
}
