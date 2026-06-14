package com.ironsource;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public interface Kf {
    static /* synthetic */ void a(Kf kf, Runnable runnable, long j10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: postReleaseTask");
        }
        if ((i10 & 2) != 0) {
            j10 = 0;
        }
        kf.a(runnable, j10);
    }

    void a(@NotNull Runnable runnable);

    void a(@NotNull Runnable runnable, long j10);
}
