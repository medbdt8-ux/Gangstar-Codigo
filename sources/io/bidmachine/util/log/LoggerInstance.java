package io.bidmachine.util.log;

import oc.a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public interface LoggerInstance {
    static /* synthetic */ void d$default(LoggerInstance loggerInstance, Object obj, a aVar, int i10, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: d");
        }
        if ((i10 & 1) != 0) {
            obj = null;
        }
        loggerInstance.d(obj, aVar);
    }

    static /* synthetic */ void e$default(LoggerInstance loggerInstance, Object obj, a aVar, int i10, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: e");
        }
        if ((i10 & 1) != 0) {
            obj = null;
        }
        loggerInstance.e(obj, aVar);
    }

    static /* synthetic */ void w$default(LoggerInstance loggerInstance, Object obj, a aVar, int i10, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: w");
        }
        if ((i10 & 1) != 0) {
            obj = null;
        }
        loggerInstance.w(obj, aVar);
    }

    void d(@Nullable Object obj, @NotNull a aVar);

    void e(@Nullable Object obj, @NotNull Throwable th);

    void e(@Nullable Object obj, @NotNull a aVar);

    void w(@Nullable Object obj, @NotNull Throwable th);

    void w(@Nullable Object obj, @NotNull a aVar);

    static /* synthetic */ void e$default(LoggerInstance loggerInstance, Object obj, Throwable th, int i10, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: e");
        }
        if ((i10 & 1) != 0) {
            obj = null;
        }
        loggerInstance.e(obj, th);
    }

    static /* synthetic */ void w$default(LoggerInstance loggerInstance, Object obj, Throwable th, int i10, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: w");
        }
        if ((i10 & 1) != 0) {
            obj = null;
        }
        loggerInstance.w(obj, th);
    }
}
