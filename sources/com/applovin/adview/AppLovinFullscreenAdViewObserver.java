package com.applovin.adview;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.OnLifecycleEvent;
import com.applovin.impl.n2;
import com.applovin.impl.w1;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
public class AppLovinFullscreenAdViewObserver implements LifecycleObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Lifecycle f6699a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private n2 f6700b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AtomicBoolean f6701c = new AtomicBoolean(true);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private w1 f6702d;

    public AppLovinFullscreenAdViewObserver(Lifecycle lifecycle, n2 n2Var) {
        this.f6699a = lifecycle;
        this.f6700b = n2Var;
        lifecycle.addObserver(this);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onDestroy() {
        this.f6699a.removeObserver(this);
        n2 n2Var = this.f6700b;
        if (n2Var != null) {
            n2Var.a();
            this.f6700b = null;
        }
        w1 w1Var = this.f6702d;
        if (w1Var != null) {
            w1Var.a("lifecycle_on_destroy");
            this.f6702d.r();
            this.f6702d = null;
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public void onPause() {
        w1 w1Var = this.f6702d;
        if (w1Var != null) {
            w1Var.s();
            this.f6702d.v();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public void onResume() {
        w1 w1Var;
        if (this.f6701c.getAndSet(false) || (w1Var = this.f6702d) == null) {
            return;
        }
        w1Var.t();
        this.f6702d.b(0L);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public void onStop() {
        w1 w1Var = this.f6702d;
        if (w1Var != null) {
            w1Var.u();
        }
    }

    public void setPresenter(w1 w1Var) {
        this.f6702d = w1Var;
    }
}
