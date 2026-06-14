package com.google.android.datatransport.runtime;

import e2.o;

/* JADX INFO: loaded from: classes5.dex */
public final class TransportRuntime_Factory implements b2.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final gc.a f20743a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final gc.a f20744b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final gc.a f20745c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final gc.a f20746d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final gc.a f20747e;

    public TransportRuntime_Factory(gc.a aVar, gc.a aVar2, gc.a aVar3, gc.a aVar4, gc.a aVar5) {
        this.f20743a = aVar;
        this.f20744b = aVar2;
        this.f20745c = aVar3;
        this.f20746d = aVar4;
        this.f20747e = aVar5;
    }

    public static TransportRuntime_Factory create(gc.a aVar, gc.a aVar2, gc.a aVar3, gc.a aVar4, gc.a aVar5) {
        return new TransportRuntime_Factory(aVar, aVar2, aVar3, aVar4, aVar5);
    }

    public static TransportRuntime newInstance(h2.a aVar, h2.a aVar2, d2.d dVar, o oVar, com.google.android.datatransport.runtime.scheduling.jobscheduling.c cVar) {
        return new TransportRuntime(aVar, aVar2, dVar, oVar, cVar);
    }

    @Override // b2.a, gc.a
    public TransportRuntime get() {
        return newInstance((h2.a) this.f20743a.get(), (h2.a) this.f20744b.get(), (d2.d) this.f20745c.get(), (o) this.f20746d.get(), (com.google.android.datatransport.runtime.scheduling.jobscheduling.c) this.f20747e.get());
    }
}
