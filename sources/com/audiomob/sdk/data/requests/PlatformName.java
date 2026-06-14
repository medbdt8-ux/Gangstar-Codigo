package com.audiomob.sdk.data.requests;

import kc.a;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
public final class PlatformName {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ PlatformName[] $VALUES;
    public static final PlatformName ANDROID = new PlatformName("ANDROID", 0);

    private static final /* synthetic */ PlatformName[] $values() {
        return new PlatformName[]{ANDROID};
    }

    static {
        PlatformName[] platformNameArr$values = $values();
        $VALUES = platformNameArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(platformNameArr$values);
    }

    private PlatformName(String str, int i10) {
    }

    @NotNull
    public static a getEntries() {
        return $ENTRIES;
    }

    public static PlatformName valueOf(String str) {
        return (PlatformName) Enum.valueOf(PlatformName.class, str);
    }

    public static PlatformName[] values() {
        return (PlatformName[]) $VALUES.clone();
    }
}
