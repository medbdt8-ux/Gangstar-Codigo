package io.bidmachine.util;

import androidx.annotation.CallSuper;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public interface n extends Runnable {
    void onRun() throws Throwable;

    default void onThrows(@NotNull Throwable throwable) throws Throwable {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
    }

    @Override // java.lang.Runnable
    @CallSuper
    default void run() {
        try {
            onRun();
        } catch (Throwable th) {
            try {
                onThrows(th);
                kotlin.m mVar = kotlin.m.f77947a;
            } catch (Throwable unused) {
            }
        }
    }
}
