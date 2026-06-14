package com.moloco.sdk.internal.utils;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.j;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class b {
    @NotNull
    public static final String a(@NotNull String str, @NotNull String errorCode) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        return j.replace$default(str, "[ERROR_CODE]", errorCode, false, 4, (Object) null);
    }

    @NotNull
    public static final String b(@NotNull String str, @Nullable String str2) {
        String strReplace$default;
        Intrinsics.checkNotNullParameter(str, "<this>");
        return (str2 == null || (strReplace$default = j.replace$default(str, "[MTID]", str2, false, 4, (Object) null)) == null) ? str : strReplace$default;
    }

    @NotNull
    public static final String a(@NotNull String str, long j10) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return j.replace$default(str, "[HAPPENED_AT_TS]", String.valueOf(j10), false, 4, (Object) null);
    }

    @NotNull
    public static final String a(@NotNull String str, @NotNull String errorCode, long j10) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        return a(a(str, errorCode), j10);
    }

    @NotNull
    public static final String a(@NotNull String substituteCountDownTimeLeftMacro, int i10) {
        Intrinsics.checkNotNullParameter(substituteCountDownTimeLeftMacro, "$this$substituteCountDownTimeLeftMacro");
        return j.replace$default(substituteCountDownTimeLeftMacro, "[SECONDS_LEFT]", Long.toString(((long) i10) & 4294967295L, 10), false, 4, (Object) null);
    }
}
