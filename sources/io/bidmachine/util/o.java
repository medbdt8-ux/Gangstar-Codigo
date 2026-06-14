package io.bidmachine.util;

import android.app.Activity;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final o f64994a = new o();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static WeakReference f64995b;

    private o() {
    }

    @Nullable
    public final Activity getTopActivity() {
        WeakReference weakReference = f64995b;
        if (weakReference != null) {
            return (Activity) weakReference.get();
        }
        return null;
    }

    public final void setTopActivity(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        f64995b = new WeakReference(activity);
    }
}
