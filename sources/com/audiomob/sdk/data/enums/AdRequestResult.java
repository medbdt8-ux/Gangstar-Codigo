package com.audiomob.sdk.data.enums;

import kc.a;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
public final class AdRequestResult {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ AdRequestResult[] $VALUES;
    public static final AdRequestResult UNKNOWN = new AdRequestResult("UNKNOWN", 0);
    public static final AdRequestResult FINISHED = new AdRequestResult("FINISHED", 1);
    public static final AdRequestResult NO_AD_AVAILABLE = new AdRequestResult("NO_AD_AVAILABLE", 2);
    public static final AdRequestResult FREQUENCY_CAP_REACHED = new AdRequestResult("FREQUENCY_CAP_REACHED", 3);
    public static final AdRequestResult INVALID_AD_UNIT = new AdRequestResult("INVALID_AD_UNIT", 4);
    public static final AdRequestResult AD_UNIT_NOT_FOUND = new AdRequestResult("AD_UNIT_NOT_FOUND", 5);
    public static final AdRequestResult DEVICE_NOT_AUDIBLE = new AdRequestResult("DEVICE_NOT_AUDIBLE", 6);
    public static final AdRequestResult FAILED = new AdRequestResult("FAILED", 7);
    public static final AdRequestResult SKIPPABLE_REQUEST_VOLUME_NOT_AUDIBLE = new AdRequestResult("SKIPPABLE_REQUEST_VOLUME_NOT_AUDIBLE", 8);

    private static final /* synthetic */ AdRequestResult[] $values() {
        return new AdRequestResult[]{UNKNOWN, FINISHED, NO_AD_AVAILABLE, FREQUENCY_CAP_REACHED, INVALID_AD_UNIT, AD_UNIT_NOT_FOUND, DEVICE_NOT_AUDIBLE, FAILED, SKIPPABLE_REQUEST_VOLUME_NOT_AUDIBLE};
    }

    static {
        AdRequestResult[] adRequestResultArr$values = $values();
        $VALUES = adRequestResultArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(adRequestResultArr$values);
    }

    private AdRequestResult(String str, int i10) {
    }

    @NotNull
    public static a getEntries() {
        return $ENTRIES;
    }

    public static AdRequestResult valueOf(String str) {
        return (AdRequestResult) Enum.valueOf(AdRequestResult.class, str);
    }

    public static AdRequestResult[] values() {
        return (AdRequestResult[]) $VALUES.clone();
    }
}
