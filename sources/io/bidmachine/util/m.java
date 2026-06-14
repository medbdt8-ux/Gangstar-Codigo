package io.bidmachine.util;

import androidx.annotation.CallSuper;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public interface m extends f {
    @Override // io.bidmachine.util.f
    @CallSuper
    default void execute(Object obj) {
        try {
            onExecute(obj);
        } catch (Throwable th) {
            try {
                onThrows(th);
                kotlin.m mVar = kotlin.m.f77947a;
            } catch (Throwable unused) {
            }
        }
    }

    @Override // io.bidmachine.util.f
    /* bridge */ /* synthetic */ default boolean executeSafely(@Nullable Object obj) {
        return super.executeSafely(obj);
    }

    void onExecute(Object obj) throws Throwable;

    default void onThrows(@NotNull Throwable throwable) throws Throwable {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
    }
}
