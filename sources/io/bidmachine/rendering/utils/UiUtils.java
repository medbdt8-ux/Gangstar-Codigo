package io.bidmachine.rendering.utils;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.bidmachine.rendering.internal.t;
import io.bidmachine.util.f;
import x9.d;
import x9.e;

/* JADX INFO: loaded from: classes9.dex */
public class UiUtils {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final d f64709a = new e();

    public static void cancelOnUiThread(@NonNull Runnable runnable) {
        f64709a.cancel(runnable);
    }

    public static void onUiThread(@NonNull Runnable runnable) {
        f64709a.execute(runnable);
    }

    public static <I> void onUiThreadWithArgSafely(final I i10, @Nullable final f fVar) {
        if (fVar == null) {
            return;
        }
        io.bidmachine.util.UiUtils.onUiThread(new t() { // from class: w9.e
            @Override // io.bidmachine.rendering.internal.t, io.bidmachine.util.n
            public final void onRun() {
                fVar.execute(i10);
            }
        });
    }

    @NonNull
    public static String toString(int i10) {
        return i10 != 0 ? i10 != 4 ? i10 != 8 ? "unknown" : "GONE" : "INVISIBLE" : "VISIBLE";
    }

    public static void onUiThread(@NonNull Runnable runnable, long j10) {
        f64709a.schedule(runnable, j10);
    }
}
