package com.audiomob.sdk.services.openmeasurement.util;

import kc.a;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
public final class AdFormat {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ AdFormat[] $VALUES;
    public static final AdFormat rewarded = new AdFormat("rewarded", 0, 0);
    public static final AdFormat skippable = new AdFormat("skippable", 1, 1);

    private static final /* synthetic */ AdFormat[] $values() {
        return new AdFormat[]{rewarded, skippable};
    }

    static {
        AdFormat[] adFormatArr$values = $values();
        $VALUES = adFormatArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(adFormatArr$values);
    }

    private AdFormat(String str, int i10, int i11) {
    }

    @NotNull
    public static a getEntries() {
        return $ENTRIES;
    }

    public static AdFormat valueOf(String str) {
        return (AdFormat) Enum.valueOf(AdFormat.class, str);
    }

    public static AdFormat[] values() {
        return (AdFormat[]) $VALUES.clone();
    }
}
