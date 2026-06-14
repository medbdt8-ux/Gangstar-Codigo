package com.audiomob.sdk.data.enums;

import kc.a;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
public final class AdStatus {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ AdStatus[] $VALUES;
    public static final AdStatus IDLE = new AdStatus("IDLE", 0);
    public static final AdStatus PLAYING = new AdStatus("PLAYING", 1);
    public static final AdStatus PAUSED = new AdStatus("PAUSED", 2);

    private static final /* synthetic */ AdStatus[] $values() {
        return new AdStatus[]{IDLE, PLAYING, PAUSED};
    }

    static {
        AdStatus[] adStatusArr$values = $values();
        $VALUES = adStatusArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(adStatusArr$values);
    }

    private AdStatus(String str, int i10) {
    }

    @NotNull
    public static a getEntries() {
        return $ENTRIES;
    }

    public static AdStatus valueOf(String str) {
        return (AdStatus) Enum.valueOf(AdStatus.class, str);
    }

    public static AdStatus[] values() {
        return (AdStatus[]) $VALUES.clone();
    }
}
