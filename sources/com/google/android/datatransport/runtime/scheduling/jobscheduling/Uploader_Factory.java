package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.content.Context;
import e2.o;
import e2.r;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes5.dex */
public final class Uploader_Factory implements b2.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final gc.a f20907a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final gc.a f20908b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final gc.a f20909c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final gc.a f20910d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final gc.a f20911e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final gc.a f20912f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final gc.a f20913g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final gc.a f20914h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final gc.a f20915i;

    public Uploader_Factory(gc.a aVar, gc.a aVar2, gc.a aVar3, gc.a aVar4, gc.a aVar5, gc.a aVar6, gc.a aVar7, gc.a aVar8, gc.a aVar9) {
        this.f20907a = aVar;
        this.f20908b = aVar2;
        this.f20909c = aVar3;
        this.f20910d = aVar4;
        this.f20911e = aVar5;
        this.f20912f = aVar6;
        this.f20913g = aVar7;
        this.f20914h = aVar8;
        this.f20915i = aVar9;
    }

    public static Uploader_Factory create(gc.a aVar, gc.a aVar2, gc.a aVar3, gc.a aVar4, gc.a aVar5, gc.a aVar6, gc.a aVar7, gc.a aVar8, gc.a aVar9) {
        return new Uploader_Factory(aVar, aVar2, aVar3, aVar4, aVar5, aVar6, aVar7, aVar8, aVar9);
    }

    public static o newInstance(Context context, z1.b bVar, f2.b bVar2, r rVar, Executor executor, g2.a aVar, h2.a aVar2, h2.a aVar3, f2.a aVar4) {
        return new o(context, bVar, bVar2, rVar, executor, aVar, aVar2, aVar3, aVar4);
    }

    @Override // b2.a, gc.a
    public o get() {
        return newInstance((Context) this.f20907a.get(), (z1.b) this.f20908b.get(), (f2.b) this.f20909c.get(), (r) this.f20910d.get(), (Executor) this.f20911e.get(), (g2.a) this.f20912f.get(), (h2.a) this.f20913g.get(), (h2.a) this.f20914h.get(), (f2.a) this.f20915i.get());
    }
}
