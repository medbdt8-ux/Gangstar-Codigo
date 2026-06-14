package com.google.android.datatransport.runtime.scheduling.persistence;

/* JADX INFO: loaded from: classes5.dex */
public final class SQLiteEventStore_Factory implements b2.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final gc.a f20936a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final gc.a f20937b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final gc.a f20938c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final gc.a f20939d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final gc.a f20940e;

    public SQLiteEventStore_Factory(gc.a aVar, gc.a aVar2, gc.a aVar3, gc.a aVar4, gc.a aVar5) {
        this.f20936a = aVar;
        this.f20937b = aVar2;
        this.f20938c = aVar3;
        this.f20939d = aVar4;
        this.f20940e = aVar5;
    }

    public static SQLiteEventStore_Factory create(gc.a aVar, gc.a aVar2, gc.a aVar3, gc.a aVar4, gc.a aVar5) {
        return new SQLiteEventStore_Factory(aVar, aVar2, aVar3, aVar4, aVar5);
    }

    public static g0 newInstance(h2.a aVar, h2.a aVar2, Object obj, Object obj2, gc.a aVar3) {
        return new g0(aVar, aVar2, (c) obj, (o0) obj2, aVar3);
    }

    @Override // b2.a, gc.a
    public g0 get() {
        return newInstance((h2.a) this.f20936a.get(), (h2.a) this.f20937b.get(), this.f20938c.get(), this.f20939d.get(), this.f20940e);
    }
}
