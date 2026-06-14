package com.applovin.impl.sdk;

import com.applovin.impl.g7;
import com.applovin.impl.sdk.a;
import com.applovin.impl.x4;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes3.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k f9105a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final WeakReference f9106b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final WeakReference f9107c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private g7 f9108d;

    private b(com.applovin.impl.t1 t1Var, a.InterfaceC0145a interfaceC0145a, k kVar) {
        this.f9106b = new WeakReference(t1Var);
        this.f9107c = new WeakReference(interfaceC0145a);
        this.f9105a = kVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c() {
        d();
        this.f9105a.f().a(this);
    }

    public com.applovin.impl.t1 b() {
        return (com.applovin.impl.t1) this.f9106b.get();
    }

    public void d() {
        a();
        com.applovin.impl.t1 t1VarB = b();
        if (t1VarB == null) {
            return;
        }
        t1VarB.setExpired();
        a.InterfaceC0145a interfaceC0145a = (a.InterfaceC0145a) this.f9107c.get();
        if (interfaceC0145a == null) {
            return;
        }
        interfaceC0145a.onAdExpired(t1VarB);
    }

    public static b a(com.applovin.impl.t1 t1Var, a.InterfaceC0145a interfaceC0145a, k kVar) {
        b bVar = new b(t1Var, interfaceC0145a, kVar);
        bVar.a(t1Var.getTimeToLiveMillis());
        return bVar;
    }

    public void a(long j10) {
        a();
        if (((Boolean) this.f9105a.a(x4.f9805b1)).booleanValue() || !this.f9105a.m0().isApplicationPaused()) {
            this.f9108d = g7.a(j10, this.f9105a, new Runnable() { // from class: com.applovin.impl.sdk.z
                @Override // java.lang.Runnable
                public final void run() {
                    this.f9506a.c();
                }
            });
        }
    }

    public void a() {
        g7 g7Var = this.f9108d;
        if (g7Var != null) {
            g7Var.a();
            this.f9108d = null;
        }
    }
}
