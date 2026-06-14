package io.didomi.sdk.lifecycle;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleObserver;
import io.didomi.sdk.Didomi;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class DidomiLifecycleHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f66486a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f66487b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private FragmentActivity f66488c;

    public final void b(@NotNull FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.f66488c = activity;
        this.f66486a = false;
        this.f66487b = false;
        activity.getLifecycle().addObserver(a(activity));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean a() {
        if (!this.f66486a && !this.f66487b) {
            return false;
        }
        Didomi companion = Didomi.Companion.getInstance();
        return companion.isReady() && !companion.isInitializeInProgress$android_release();
    }

    private final LifecycleObserver a(FragmentActivity fragmentActivity) {
        return new DidomiLifecycleHandler$createLifecycleObserver$lifecycleObserver$1(this, fragmentActivity);
    }
}
