package com.audiomob.sdk.data.enums;

import kc.a;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
public final class FailureReason {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ FailureReason[] $VALUES;
    public static final FailureReason REQUEST_FAILED = new FailureReason("REQUEST_FAILED", 0);
    public static final FailureReason PLAYBACK_FAILED = new FailureReason("PLAYBACK_FAILED", 1);

    private static final /* synthetic */ FailureReason[] $values() {
        return new FailureReason[]{REQUEST_FAILED, PLAYBACK_FAILED};
    }

    static {
        FailureReason[] failureReasonArr$values = $values();
        $VALUES = failureReasonArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(failureReasonArr$values);
    }

    private FailureReason(String str, int i10) {
    }

    @NotNull
    public static a getEntries() {
        return $ENTRIES;
    }

    public static FailureReason valueOf(String str) {
        return (FailureReason) Enum.valueOf(FailureReason.class, str);
    }

    public static FailureReason[] values() {
        return (FailureReason[]) $VALUES.clone();
    }
}
