package io.odeeo.internal.h1;

import android.content.Context;
import io.odeeo.internal.x1.n;
import kotlinx.coroutines.s;

/* JADX INFO: loaded from: classes10.dex */
public final class b implements io.odeeo.internal.a1.c<a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final io.odeeo.internal.n2.a<io.odeeo.internal.x1.h> f72401a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final io.odeeo.internal.n2.a<io.odeeo.internal.j2.a> f72402b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final io.odeeo.internal.n2.a<s> f72403c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final io.odeeo.internal.n2.a<io.odeeo.internal.e2.a> f72404d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final io.odeeo.internal.n2.a<io.odeeo.internal.h2.a> f72405e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final io.odeeo.internal.n2.a<io.odeeo.internal.y1.a> f72406f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final io.odeeo.internal.n2.a<Context> f72407g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final io.odeeo.internal.n2.a<n> f72408h;

    public b(io.odeeo.internal.n2.a<io.odeeo.internal.x1.h> aVar, io.odeeo.internal.n2.a<io.odeeo.internal.j2.a> aVar2, io.odeeo.internal.n2.a<s> aVar3, io.odeeo.internal.n2.a<io.odeeo.internal.e2.a> aVar4, io.odeeo.internal.n2.a<io.odeeo.internal.h2.a> aVar5, io.odeeo.internal.n2.a<io.odeeo.internal.y1.a> aVar6, io.odeeo.internal.n2.a<Context> aVar7, io.odeeo.internal.n2.a<n> aVar8) {
        this.f72401a = aVar;
        this.f72402b = aVar2;
        this.f72403c = aVar3;
        this.f72404d = aVar4;
        this.f72405e = aVar5;
        this.f72406f = aVar6;
        this.f72407g = aVar7;
        this.f72408h = aVar8;
    }

    public static b create(io.odeeo.internal.n2.a<io.odeeo.internal.x1.h> aVar, io.odeeo.internal.n2.a<io.odeeo.internal.j2.a> aVar2, io.odeeo.internal.n2.a<s> aVar3, io.odeeo.internal.n2.a<io.odeeo.internal.e2.a> aVar4, io.odeeo.internal.n2.a<io.odeeo.internal.h2.a> aVar5, io.odeeo.internal.n2.a<io.odeeo.internal.y1.a> aVar6, io.odeeo.internal.n2.a<Context> aVar7, io.odeeo.internal.n2.a<n> aVar8) {
        return new b(aVar, aVar2, aVar3, aVar4, aVar5, aVar6, aVar7, aVar8);
    }

    public static a newInstance(io.odeeo.internal.x1.h hVar, io.odeeo.internal.j2.a aVar, s sVar, io.odeeo.internal.e2.a aVar2, io.odeeo.internal.h2.a aVar3, io.odeeo.internal.y1.a aVar4, Context context) {
        return new a(hVar, aVar, sVar, aVar2, aVar3, aVar4, context);
    }

    @Override // io.odeeo.internal.a1.c, io.odeeo.internal.n2.a
    public a get() {
        a aVarNewInstance = newInstance(this.f72401a.get(), this.f72402b.get(), this.f72403c.get(), this.f72404d.get(), this.f72405e.get(), this.f72406f.get(), this.f72407g.get());
        c.injectRetryManagerProvider(aVarNewInstance, this.f72408h);
        return aVarNewInstance;
    }
}
