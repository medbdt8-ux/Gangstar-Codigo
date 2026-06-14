package io.ktor.util.logging;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vd.c;

/* JADX INFO: loaded from: classes10.dex */
public final class LoggerJvmKt {
    public static final boolean isDebugEnabled(@NotNull c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<this>");
        return cVar.isDebugEnabled();
    }

    public static final boolean isTraceEnabled(@NotNull c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<this>");
        return cVar.isTraceEnabled();
    }
}
