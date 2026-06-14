package com.audiomob.sdk.data.enums;

import kc.a;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
public final class InitializationStatus {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ InitializationStatus[] $VALUES;
    public static final InitializationStatus SUCCESS = new InitializationStatus("SUCCESS", 0);
    public static final InitializationStatus FAILED = new InitializationStatus("FAILED", 1);

    private static final /* synthetic */ InitializationStatus[] $values() {
        return new InitializationStatus[]{SUCCESS, FAILED};
    }

    static {
        InitializationStatus[] initializationStatusArr$values = $values();
        $VALUES = initializationStatusArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(initializationStatusArr$values);
    }

    private InitializationStatus(String str, int i10) {
    }

    @NotNull
    public static a getEntries() {
        return $ENTRIES;
    }

    public static InitializationStatus valueOf(String str) {
        return (InitializationStatus) Enum.valueOf(InitializationStatus.class, str);
    }

    public static InitializationStatus[] values() {
        return (InitializationStatus[]) $VALUES.clone();
    }
}
