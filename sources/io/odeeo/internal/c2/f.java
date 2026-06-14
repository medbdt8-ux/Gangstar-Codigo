package io.odeeo.internal.c2;

import android.content.Context;
import io.odeeo.internal.x1.n;
import kotlinx.coroutines.s;

/* JADX INFO: loaded from: classes10.dex */
public final class f implements io.odeeo.internal.a1.c<e> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final io.odeeo.internal.n2.a<s> f70821a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final io.odeeo.internal.n2.a<Context> f70822b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final io.odeeo.internal.n2.a<io.odeeo.internal.y1.a> f70823c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final io.odeeo.internal.n2.a<io.odeeo.internal.i2.a> f70824d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final io.odeeo.internal.n2.a<io.odeeo.internal.i2.c> f70825e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final io.odeeo.internal.n2.a<io.odeeo.internal.i2.e> f70826f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final io.odeeo.internal.n2.a<n> f70827g;

    public f(io.odeeo.internal.n2.a<s> aVar, io.odeeo.internal.n2.a<Context> aVar2, io.odeeo.internal.n2.a<io.odeeo.internal.y1.a> aVar3, io.odeeo.internal.n2.a<io.odeeo.internal.i2.a> aVar4, io.odeeo.internal.n2.a<io.odeeo.internal.i2.c> aVar5, io.odeeo.internal.n2.a<io.odeeo.internal.i2.e> aVar6, io.odeeo.internal.n2.a<n> aVar7) {
        this.f70821a = aVar;
        this.f70822b = aVar2;
        this.f70823c = aVar3;
        this.f70824d = aVar4;
        this.f70825e = aVar5;
        this.f70826f = aVar6;
        this.f70827g = aVar7;
    }

    public static f create(io.odeeo.internal.n2.a<s> aVar, io.odeeo.internal.n2.a<Context> aVar2, io.odeeo.internal.n2.a<io.odeeo.internal.y1.a> aVar3, io.odeeo.internal.n2.a<io.odeeo.internal.i2.a> aVar4, io.odeeo.internal.n2.a<io.odeeo.internal.i2.c> aVar5, io.odeeo.internal.n2.a<io.odeeo.internal.i2.e> aVar6, io.odeeo.internal.n2.a<n> aVar7) {
        return new f(aVar, aVar2, aVar3, aVar4, aVar5, aVar6, aVar7);
    }

    public static e newInstance(io.odeeo.internal.n2.a<s> aVar, Context context, io.odeeo.internal.y1.a aVar2, io.odeeo.internal.i2.a aVar3, io.odeeo.internal.i2.c cVar, io.odeeo.internal.i2.e eVar) {
        return new e(aVar, context, aVar2, aVar3, cVar, eVar);
    }

    @Override // io.odeeo.internal.a1.c, io.odeeo.internal.n2.a
    public e get() {
        e eVarNewInstance = newInstance(this.f70821a, this.f70822b.get(), this.f70823c.get(), this.f70824d.get(), this.f70825e.get(), this.f70826f.get());
        g.injectRetryManagerProvider(eVarNewInstance, this.f70827g);
        return eVarNewInstance;
    }
}
