package io.odeeo.internal.w1;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public interface a {

    /* JADX INFO: renamed from: io.odeeo.internal.w1.a$a, reason: collision with other inner class name */
    public static final class C1045a {
        public static /* synthetic */ void d$default(a aVar, Throwable th, String str, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: d");
            }
            if ((i10 & 2) != 0) {
                str = null;
            }
            aVar.d(th, str);
        }

        public static /* synthetic */ void e$default(a aVar, String str, Throwable th, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: e");
            }
            if ((i10 & 2) != 0) {
                th = null;
            }
            aVar.e(str, th);
        }

        public static /* synthetic */ void i$default(a aVar, Throwable th, String str, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: i");
            }
            if ((i10 & 2) != 0) {
                str = null;
            }
            aVar.i(th, str);
        }

        public static /* synthetic */ void w$default(a aVar, Throwable th, String str, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: w");
            }
            if ((i10 & 2) != 0) {
                str = null;
            }
            aVar.w(th, str);
        }

        public static /* synthetic */ void e$default(a aVar, Throwable th, String str, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: e");
            }
            if ((i10 & 2) != 0) {
                str = null;
            }
            aVar.e(th, str);
        }
    }

    void d(@NotNull String str);

    void d(@NotNull String str, @NotNull Throwable th);

    void d(@NotNull Throwable th, @Nullable String str);

    void e(@NotNull String str, @Nullable Throwable th);

    void e(@NotNull Throwable th, @Nullable String str);

    void i(@NotNull String str);

    void i(@NotNull String str, @NotNull Throwable th);

    void i(@NotNull Throwable th, @Nullable String str);

    void w(@NotNull String str);

    void w(@NotNull String str, @NotNull Throwable th);

    void w(@NotNull Throwable th, @Nullable String str);
}
