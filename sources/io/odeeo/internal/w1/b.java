package io.odeeo.internal.w1;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class b implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final b f76269a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f76270b;

    static {
        if (io.odeeo.internal.t2.a.forest().isEmpty()) {
            io.odeeo.internal.t2.a.plant(new io.odeeo.internal.g1.b());
        }
        f76270b = true;
    }

    @Override // io.odeeo.internal.w1.a
    public void d(@NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (f76270b) {
            io.odeeo.internal.t2.a.d(message, new Object[0]);
        }
    }

    @Override // io.odeeo.internal.w1.a
    public void e(@NotNull String message, @Nullable Throwable th) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (f76270b) {
            io.odeeo.internal.t2.a.e(th, message, new Object[0]);
        }
    }

    @Override // io.odeeo.internal.w1.a
    public void i(@NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (f76270b) {
            io.odeeo.internal.t2.a.i(message, new Object[0]);
        }
    }

    public final boolean isLoggingEnabled() {
        return f76270b;
    }

    public final void setLoggingEnabled(boolean z10) {
        f76270b = z10;
    }

    @Override // io.odeeo.internal.w1.a
    public void w(@NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (f76270b) {
            io.odeeo.internal.t2.a.w(message, new Object[0]);
        }
    }

    @Override // io.odeeo.internal.w1.a
    public void d(@NotNull Throwable e10, @Nullable String str) {
        Intrinsics.checkNotNullParameter(e10, "e");
        if (f76270b) {
            io.odeeo.internal.t2.a.d(e10, str, new Object[0]);
        }
    }

    @Override // io.odeeo.internal.w1.a
    public void i(@NotNull Throwable e10, @Nullable String str) {
        Intrinsics.checkNotNullParameter(e10, "e");
        if (f76270b) {
            io.odeeo.internal.t2.a.i(e10, str, new Object[0]);
        }
    }

    @Override // io.odeeo.internal.w1.a
    public void w(@NotNull String message, @NotNull Throwable e10) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(e10, "e");
        if (f76270b) {
            io.odeeo.internal.t2.a.w(e10, message, new Object[0]);
        }
    }

    @Override // io.odeeo.internal.w1.a
    public void e(@NotNull Throwable throwable, @Nullable String str) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        if (f76270b) {
            io.odeeo.internal.t2.a.e(throwable, str, new Object[0]);
        }
    }

    @Override // io.odeeo.internal.w1.a
    public void d(@NotNull String message, @NotNull Throwable e10) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(e10, "e");
        if (f76270b) {
            io.odeeo.internal.t2.a.d(e10, message, new Object[0]);
        }
    }

    @Override // io.odeeo.internal.w1.a
    public void i(@NotNull String message, @NotNull Throwable e10) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(e10, "e");
        if (f76270b) {
            io.odeeo.internal.t2.a.i(e10, message, new Object[0]);
        }
    }

    @Override // io.odeeo.internal.w1.a
    public void w(@NotNull Throwable throwable, @Nullable String str) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        if (f76270b) {
            io.odeeo.internal.t2.a.w(throwable, str, new Object[0]);
        }
    }
}
