package com.applovin.impl.mediation;

import android.app.Activity;
import android.os.Bundle;
import com.applovin.impl.c3;
import com.applovin.impl.n7;

/* JADX INFO: loaded from: classes3.dex */
public class a extends com.applovin.impl.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.applovin.impl.c f7940a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.applovin.impl.sdk.o f7941b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f7942c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private InterfaceC0140a f7943d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private c3 f7944e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f7945f;

    /* JADX INFO: renamed from: com.applovin.impl.mediation.a$a, reason: collision with other inner class name */
    public interface InterfaceC0140a {
        void b(c3 c3Var);
    }

    a(com.applovin.impl.sdk.k kVar) {
        this.f7941b = kVar.O();
        this.f7940a = kVar.e();
        this.f7942c = n7.a(com.applovin.impl.sdk.k.o(), "AdActivityObserver", kVar);
    }

    public void a(c3 c3Var, InterfaceC0140a interfaceC0140a) {
        if (com.applovin.impl.sdk.o.a()) {
            this.f7941b.a("AdActivityObserver", "Starting for ad " + c3Var.getAdUnitId() + "...");
        }
        a();
        this.f7943d = interfaceC0140a;
        this.f7944e = c3Var;
        this.f7940a.a(this);
    }

    @Override // com.applovin.impl.b, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        if (activity.getClass().getName().equals(this.f7942c) && this.f7944e.y0()) {
            if (com.applovin.impl.sdk.o.a()) {
                this.f7941b.a("AdActivityObserver", "App relaunched via launcher without an ad hidden callback, manually invoking ad hidden");
            }
            if (this.f7943d != null) {
                if (com.applovin.impl.sdk.o.a()) {
                    this.f7941b.a("AdActivityObserver", "Invoking callback...");
                }
                this.f7943d.b(this.f7944e);
            }
            a();
            return;
        }
        if (this.f7945f == null) {
            this.f7945f = activity.getClass().getName();
            if (com.applovin.impl.sdk.o.a()) {
                this.f7941b.a("AdActivityObserver", "Started tracking ad Activity: " + this.f7945f);
            }
        }
    }

    @Override // com.applovin.impl.b, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        if (activity.getClass().getName().equals(this.f7945f)) {
            if (com.applovin.impl.sdk.o.a()) {
                this.f7941b.a("AdActivityObserver", "Ad Activity destroyed: " + this.f7945f);
            }
            if (this.f7943d != null) {
                if (com.applovin.impl.sdk.o.a()) {
                    this.f7941b.a("AdActivityObserver", "Invoking callback...");
                }
                this.f7943d.b(this.f7944e);
            }
            a();
        }
    }

    public void a() {
        if (com.applovin.impl.sdk.o.a()) {
            this.f7941b.a("AdActivityObserver", "Cancelling...");
        }
        this.f7940a.b(this);
        this.f7943d = null;
        this.f7944e = null;
        this.f7945f = null;
    }
}
