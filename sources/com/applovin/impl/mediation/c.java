package com.applovin.impl.mediation;

import com.applovin.impl.c3;

/* JADX INFO: loaded from: classes3.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.applovin.impl.sdk.k f8093a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.applovin.impl.sdk.o f8094b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f8095c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.applovin.impl.g0 f8096d;

    public interface a {
        void a(c3 c3Var);
    }

    c(com.applovin.impl.sdk.k kVar, a aVar) {
        this.f8093a = kVar;
        this.f8094b = kVar.O();
        this.f8095c = aVar;
    }

    public void a(final c3 c3Var, long j10) {
        if (com.applovin.impl.sdk.o.a()) {
            this.f8094b.a("AdHiddenCallbackTimeoutManager", "Scheduling in " + j10 + "ms...");
        }
        this.f8096d = com.applovin.impl.g0.a(j10, this.f8093a, new Runnable() { // from class: com.applovin.impl.mediation.s
            @Override // java.lang.Runnable
            public final void run() {
                this.f8337a.a(c3Var);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(c3 c3Var) {
        if (com.applovin.impl.sdk.o.a()) {
            this.f8094b.a("AdHiddenCallbackTimeoutManager", "Timing out...");
        }
        this.f8095c.a(c3Var);
    }

    public void a() {
        if (com.applovin.impl.sdk.o.a()) {
            this.f8094b.a("AdHiddenCallbackTimeoutManager", "Cancelling timeout");
        }
        com.applovin.impl.g0 g0Var = this.f8096d;
        if (g0Var != null) {
            g0Var.a();
            this.f8096d = null;
        }
    }
}
