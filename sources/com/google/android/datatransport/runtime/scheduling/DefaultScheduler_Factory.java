package com.google.android.datatransport.runtime.scheduling;

import d2.c;
import e2.r;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes5.dex */
public final class DefaultScheduler_Factory implements b2.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final gc.a f20891a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final gc.a f20892b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final gc.a f20893c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final gc.a f20894d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final gc.a f20895e;

    public DefaultScheduler_Factory(gc.a aVar, gc.a aVar2, gc.a aVar3, gc.a aVar4, gc.a aVar5) {
        this.f20891a = aVar;
        this.f20892b = aVar2;
        this.f20893c = aVar3;
        this.f20894d = aVar4;
        this.f20895e = aVar5;
    }

    public static DefaultScheduler_Factory create(gc.a aVar, gc.a aVar2, gc.a aVar3, gc.a aVar4, gc.a aVar5) {
        return new DefaultScheduler_Factory(aVar, aVar2, aVar3, aVar4, aVar5);
    }

    public static c newInstance(Executor executor, z1.b bVar, r rVar, f2.b bVar2, g2.a aVar) {
        return new c(executor, bVar, rVar, bVar2, aVar);
    }

    @Override // b2.a, gc.a
    public c get() {
        return newInstance((Executor) this.f20891a.get(), (z1.b) this.f20892b.get(), (r) this.f20893c.get(), (f2.b) this.f20894d.get(), (g2.a) this.f20895e.get());
    }
}
