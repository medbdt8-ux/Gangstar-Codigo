package com.applovin.impl;

import android.content.Context;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
public abstract class c0 implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final com.applovin.impl.sdk.k f7012a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final String f7013b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final com.applovin.impl.sdk.o f7014c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final AtomicBoolean f7016e = new AtomicBoolean();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Context f7015d = com.applovin.impl.sdk.k.o();

    public c0(String str, com.applovin.impl.sdk.k kVar) {
        this.f7013b = str;
        this.f7012a = kVar;
        this.f7014c = kVar.O();
    }

    public Context a() {
        return this.f7015d;
    }

    public void a(boolean z10) {
        this.f7016e.set(z10);
    }
}
