package io.odeeo.internal.j1;

import android.content.Context;
import io.odeeo.internal.x1.h;
import io.odeeo.internal.x1.n;

/* JADX INFO: loaded from: classes10.dex */
public final class b implements io.odeeo.internal.a1.c<a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final io.odeeo.internal.n2.a<Context> f72693a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final io.odeeo.internal.n2.a<io.odeeo.internal.g2.a> f72694b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final io.odeeo.internal.n2.a<io.odeeo.internal.g2.c> f72695c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final io.odeeo.internal.n2.a<n> f72696d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final io.odeeo.internal.n2.a<io.odeeo.internal.y1.a> f72697e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final io.odeeo.internal.n2.a<h> f72698f;

    public b(io.odeeo.internal.n2.a<Context> aVar, io.odeeo.internal.n2.a<io.odeeo.internal.g2.a> aVar2, io.odeeo.internal.n2.a<io.odeeo.internal.g2.c> aVar3, io.odeeo.internal.n2.a<n> aVar4, io.odeeo.internal.n2.a<io.odeeo.internal.y1.a> aVar5, io.odeeo.internal.n2.a<h> aVar6) {
        this.f72693a = aVar;
        this.f72694b = aVar2;
        this.f72695c = aVar3;
        this.f72696d = aVar4;
        this.f72697e = aVar5;
        this.f72698f = aVar6;
    }

    public static b create(io.odeeo.internal.n2.a<Context> aVar, io.odeeo.internal.n2.a<io.odeeo.internal.g2.a> aVar2, io.odeeo.internal.n2.a<io.odeeo.internal.g2.c> aVar3, io.odeeo.internal.n2.a<n> aVar4, io.odeeo.internal.n2.a<io.odeeo.internal.y1.a> aVar5, io.odeeo.internal.n2.a<h> aVar6) {
        return new b(aVar, aVar2, aVar3, aVar4, aVar5, aVar6);
    }

    public static a newInstance(Context context, io.odeeo.internal.g2.a aVar, io.odeeo.internal.g2.c cVar, io.odeeo.internal.n2.a<n> aVar2, io.odeeo.internal.y1.a aVar3, h hVar) {
        return new a(context, aVar, cVar, aVar2, aVar3, hVar);
    }

    @Override // io.odeeo.internal.a1.c, io.odeeo.internal.n2.a
    public a get() {
        return newInstance(this.f72693a.get(), this.f72694b.get(), this.f72695c.get(), this.f72696d, this.f72697e.get(), this.f72698f.get());
    }
}
