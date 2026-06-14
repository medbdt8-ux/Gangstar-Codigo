package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import e2.r;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes5.dex */
public final class WorkInitializer_Factory implements b2.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final gc.a f20916a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final gc.a f20917b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final gc.a f20918c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final gc.a f20919d;

    public WorkInitializer_Factory(gc.a aVar, gc.a aVar2, gc.a aVar3, gc.a aVar4) {
        this.f20916a = aVar;
        this.f20917b = aVar2;
        this.f20918c = aVar3;
        this.f20919d = aVar4;
    }

    public static WorkInitializer_Factory create(gc.a aVar, gc.a aVar2, gc.a aVar3, gc.a aVar4) {
        return new WorkInitializer_Factory(aVar, aVar2, aVar3, aVar4);
    }

    public static c newInstance(Executor executor, f2.b bVar, r rVar, g2.a aVar) {
        return new c(executor, bVar, rVar, aVar);
    }

    @Override // b2.a, gc.a
    public c get() {
        return newInstance((Executor) this.f20916a.get(), (f2.b) this.f20917b.get(), (r) this.f20918c.get(), (g2.a) this.f20919d.get());
    }
}
