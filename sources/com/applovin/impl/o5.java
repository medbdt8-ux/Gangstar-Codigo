package com.applovin.impl;

import com.applovin.impl.v;

/* JADX INFO: loaded from: classes3.dex */
public class o5 extends i5 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final a f8538g;

    public interface a {
        void a(v.a aVar);
    }

    public o5(com.applovin.impl.sdk.k kVar, a aVar) {
        super("TaskCollectAdvertisingId", kVar, true);
        this.f8538g = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f8538g.a(this.f7608a.A().f());
    }
}
