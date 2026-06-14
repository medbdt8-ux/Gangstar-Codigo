package com.applovin.impl;

import com.applovin.impl.d6;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes3.dex */
public class i6 extends i5 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final WeakReference f7614g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Object f7615h;

    protected i6(s4 s4Var, Object obj, String str, com.applovin.impl.sdk.k kVar) {
        super(str, kVar);
        this.f7614g = new WeakReference(s4Var);
        this.f7615h = obj;
    }

    public static void a(long j10, s4 s4Var, Object obj, String str, com.applovin.impl.sdk.k kVar) {
        if (j10 <= 0) {
            return;
        }
        kVar.q0().a(new i6(s4Var, obj, str, kVar), d6.b.TIMEOUT, j10);
    }

    @Override // java.lang.Runnable
    public void run() {
        s4 s4Var = (s4) this.f7614g.get();
        if (s4Var == null || s4Var.d()) {
            return;
        }
        this.f7608a.O();
        if (com.applovin.impl.sdk.o.a()) {
            this.f7608a.O().d(this.f7609b, "Attempting to timeout pending task " + s4Var.c() + " with " + this.f7615h);
        }
        s4Var.c(this.f7615h);
    }
}
