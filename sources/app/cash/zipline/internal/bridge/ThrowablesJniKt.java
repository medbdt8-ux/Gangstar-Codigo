package app.cash.zipline.internal.bridge;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class ThrowablesJniKt {
    @NotNull
    public static final String stacktraceString(@NotNull Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        StackTraceElement[] stackTrace = throwable.getStackTrace();
        Intrinsics.checkNotNullExpressionValue(stackTrace, "getStackTrace(...)");
        int length = stackTrace.length;
        int i10 = 0;
        while (true) {
            if (i10 >= length) {
                break;
            }
            String className = stackTrace[i10].getClassName();
            Intrinsics.checkNotNullExpressionValue(className, "getClassName(...)");
            String qualifiedName = Reflection.getOrCreateKotlinClass(Endpoint.class).getQualifiedName();
            Intrinsics.checkNotNull(qualifiedName);
            if (kotlin.text.j.startsWith$default(className, qualifiedName, false, 2, (Object) null)) {
                StackTraceElement[] stackTrace2 = throwable.getStackTrace();
                Intrinsics.checkNotNullExpressionValue(stackTrace2, "getStackTrace(...)");
                throwable.setStackTrace((StackTraceElement[]) kotlin.collections.n.sliceArray(stackTrace2, kotlin.ranges.m.until(0, i10)));
                break;
            }
            i10++;
        }
        return kotlin.text.j.trim(kotlin.c.stackTraceToString(throwable)).toString();
    }

    @NotNull
    public static final Throwable toInboundThrowable(@NotNull String stacktraceString, @NotNull oc.l constructor) {
        Intrinsics.checkNotNullParameter(stacktraceString, "stacktraceString");
        Intrinsics.checkNotNullParameter(constructor, "constructor");
        Throwable th = (Throwable) constructor.invoke(kotlin.text.j.trim(new Regex("\n+").replace(new Regex("\n[ ]+at ").replace(stacktraceString, "\n\tat "), "\n")).toString());
        StackTraceElement[] stackTrace = th.getStackTrace();
        int length = stackTrace.length;
        while (true) {
            length--;
            if (-1 >= length) {
                break;
            }
            if (Intrinsics.areEqual(stackTrace[length].getClassName(), Reflection.getOrCreateKotlinClass(OutboundCallHandler.class).getQualifiedName())) {
                Intrinsics.checkNotNull(stackTrace);
                th.setStackTrace((StackTraceElement[]) kotlin.collections.n.sliceArray(stackTrace, kotlin.ranges.m.until(length + 1, stackTrace.length)));
                break;
            }
        }
        return th;
    }
}
