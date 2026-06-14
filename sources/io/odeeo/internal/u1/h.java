package io.odeeo.internal.u1;

import android.os.Handler;
import android.os.Looper;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public interface h {

    public static final class a implements h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final Handler f75405a = new Handler(Looper.getMainLooper());

        @Override // io.odeeo.internal.u1.h
        public void post(@NotNull Runnable runnable) {
            Intrinsics.checkNotNullParameter(runnable, "runnable");
            this.f75405a.post(runnable);
        }
    }

    void post(@NotNull Runnable runnable);
}
