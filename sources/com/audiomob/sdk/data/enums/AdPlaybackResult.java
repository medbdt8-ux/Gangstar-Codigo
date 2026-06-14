package com.audiomob.sdk.data.enums;

import kc.a;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
public final class AdPlaybackResult {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ AdPlaybackResult[] $VALUES;
    public static final AdPlaybackResult FINISHED = new AdPlaybackResult("FINISHED", 0);
    public static final AdPlaybackResult FINISHED_MUTED = new AdPlaybackResult("FINISHED_MUTED", 1);
    public static final AdPlaybackResult STOPPED = new AdPlaybackResult("STOPPED", 2);
    public static final AdPlaybackResult SKIPPED = new AdPlaybackResult("SKIPPED", 3);
    public static final AdPlaybackResult FAILED = new AdPlaybackResult("FAILED", 4);
    public static final AdPlaybackResult CANCELED = new AdPlaybackResult("CANCELED", 5);

    private static final /* synthetic */ AdPlaybackResult[] $values() {
        return new AdPlaybackResult[]{FINISHED, FINISHED_MUTED, STOPPED, SKIPPED, FAILED, CANCELED};
    }

    static {
        AdPlaybackResult[] adPlaybackResultArr$values = $values();
        $VALUES = adPlaybackResultArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(adPlaybackResultArr$values);
    }

    private AdPlaybackResult(String str, int i10) {
    }

    @NotNull
    public static a getEntries() {
        return $ENTRIES;
    }

    public static AdPlaybackResult valueOf(String str) {
        return (AdPlaybackResult) Enum.valueOf(AdPlaybackResult.class, str);
    }

    public static AdPlaybackResult[] values() {
        return (AdPlaybackResult[]) $VALUES.clone();
    }
}
