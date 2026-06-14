package com.moloco.sdk.internal.ortb.model;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class f {
    @NotNull
    public static final String a(@NotNull c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<this>");
        String strE = cVar.g().e();
        return strE == null ? "UNKNOWN_MTID" : strE;
    }
}
