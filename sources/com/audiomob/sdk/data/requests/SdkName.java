package com.audiomob.sdk.data.requests;

import kc.a;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
public final class SdkName {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ SdkName[] $VALUES;
    public static final SdkName ANDROID = new SdkName("ANDROID", 0);

    private static final /* synthetic */ SdkName[] $values() {
        return new SdkName[]{ANDROID};
    }

    static {
        SdkName[] sdkNameArr$values = $values();
        $VALUES = sdkNameArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(sdkNameArr$values);
    }

    private SdkName(String str, int i10) {
    }

    @NotNull
    public static a getEntries() {
        return $ENTRIES;
    }

    public static SdkName valueOf(String str) {
        return (SdkName) Enum.valueOf(SdkName.class, str);
    }

    public static SdkName[] values() {
        return (SdkName[]) $VALUES.clone();
    }
}
