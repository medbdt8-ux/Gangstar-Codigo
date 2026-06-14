package io.odeeo.internal.l1;

import android.app.Activity;
import androidx.annotation.GuardedBy;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public interface a {

    /* JADX INFO: renamed from: io.odeeo.internal.l1.a$a, reason: collision with other inner class name */
    public static final class C0982a implements a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @GuardedBy("this")
        @Nullable
        public WeakReference<Activity> f72971a;

        @Override // io.odeeo.internal.l1.a
        public synchronized void clearActivity() {
            WeakReference<Activity> weakReference = this.f72971a;
            if (weakReference != null) {
                weakReference.clear();
            }
            this.f72971a = null;
        }

        @Override // io.odeeo.internal.l1.a
        @Nullable
        public synchronized Activity getActivity() {
            WeakReference<Activity> weakReference;
            weakReference = this.f72971a;
            return weakReference == null ? null : weakReference.get();
        }

        @Override // io.odeeo.internal.l1.a
        public synchronized void setActivity(@NotNull Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            this.f72971a = new WeakReference<>(activity);
        }
    }

    void clearActivity();

    @Nullable
    Activity getActivity();

    void setActivity(@NotNull Activity activity);
}
