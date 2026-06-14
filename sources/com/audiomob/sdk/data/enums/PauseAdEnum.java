package com.audiomob.sdk.data.enums;

import kc.a;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
public final class PauseAdEnum {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ PauseAdEnum[] $VALUES;
    public static final PauseAdEnum PhoneVolumeLowered = new PauseAdEnum("PhoneVolumeLowered", 0);
    public static final PauseAdEnum PauseMethodCalled = new PauseAdEnum("PauseMethodCalled", 1);
    public static final PauseAdEnum AppInBackground = new PauseAdEnum("AppInBackground", 2);

    private static final /* synthetic */ PauseAdEnum[] $values() {
        return new PauseAdEnum[]{PhoneVolumeLowered, PauseMethodCalled, AppInBackground};
    }

    static {
        PauseAdEnum[] pauseAdEnumArr$values = $values();
        $VALUES = pauseAdEnumArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(pauseAdEnumArr$values);
    }

    private PauseAdEnum(String str, int i10) {
    }

    @NotNull
    public static a getEntries() {
        return $ENTRIES;
    }

    public static PauseAdEnum valueOf(String str) {
        return (PauseAdEnum) Enum.valueOf(PauseAdEnum.class, str);
    }

    public static PauseAdEnum[] values() {
        return (PauseAdEnum[]) $VALUES.clone();
    }
}
