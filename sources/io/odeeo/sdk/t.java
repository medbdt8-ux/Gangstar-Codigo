package io.odeeo.sdk;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class t implements LifecycleOwner {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public LifecycleRegistry f76877a = new LifecycleRegistry(this);

    @Override // androidx.lifecycle.LifecycleOwner
    @NotNull
    public Lifecycle getLifecycle() {
        return this.f76877a;
    }

    public final void onCreate() {
        this.f76877a.markState(Lifecycle.State.INITIALIZED);
        this.f76877a.markState(Lifecycle.State.CREATED);
    }

    public final void onDestroyed() {
        io.odeeo.internal.w1.b.f76269a.i("onDestroyed");
        this.f76877a.markState(Lifecycle.State.DESTROYED);
    }

    public final void onResume() {
        this.f76877a.markState(Lifecycle.State.RESUMED);
    }

    public final void onStart() {
        this.f76877a.markState(Lifecycle.State.STARTED);
    }

    public final void setLifecycleRegistry$odeeoSdk_release(@NotNull LifecycleRegistry newValue) {
        Intrinsics.checkNotNullParameter(newValue, "newValue");
        io.odeeo.internal.w1.b.f76269a.i(Intrinsics.stringPlus("setLifecycleRegistry newValue: ", newValue));
        this.f76877a = newValue;
    }
}
