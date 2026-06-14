package io.ktor.util.logging;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import oc.a;
import org.jetbrains.annotations.NotNull;
import vd.c;

/* JADX INFO: loaded from: classes10.dex */
public final class LoggerKt {
    public static final void debug(@NotNull c cVar, @NotNull a message) {
        Intrinsics.checkNotNullParameter(cVar, "<this>");
        Intrinsics.checkNotNullParameter(message, "message");
        if (LoggerJvmKt.isDebugEnabled(cVar)) {
            cVar.debug((String) message.invoke());
        }
    }

    public static final void error(@NotNull c cVar, @NotNull Throwable exception) {
        Intrinsics.checkNotNullParameter(cVar, "<this>");
        Intrinsics.checkNotNullParameter(exception, "exception");
        String message = exception.getMessage();
        if (message == null) {
            message = "Exception of type " + Reflection.getOrCreateKotlinClass(exception.getClass());
        }
        cVar.error(message, exception);
    }

    public static final void trace(@NotNull c cVar, @NotNull a message) {
        Intrinsics.checkNotNullParameter(cVar, "<this>");
        Intrinsics.checkNotNullParameter(message, "message");
        if (LoggerJvmKt.isTraceEnabled(cVar)) {
            cVar.trace((String) message.invoke());
        }
    }
}
