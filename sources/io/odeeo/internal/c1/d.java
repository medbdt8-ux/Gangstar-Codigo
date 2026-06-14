package io.odeeo.internal.c1;

import android.content.Context;
import io.odeeo.internal.x1.n;
import io.odeeo.sdk.advertisement.AdLoader;
import kotlinx.coroutines.s;

/* JADX INFO: loaded from: classes10.dex */
public final class d implements io.odeeo.internal.a1.c<AdLoader> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final io.odeeo.internal.n2.a<io.odeeo.internal.x1.h> f70760a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final io.odeeo.internal.n2.a<io.odeeo.internal.f2.d> f70761b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final io.odeeo.internal.n2.a<io.odeeo.internal.y1.a> f70762c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final io.odeeo.internal.n2.a<Context> f70763d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final io.odeeo.internal.n2.a<s> f70764e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final io.odeeo.internal.n2.a<g> f70765f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final io.odeeo.internal.n2.a<n> f70766g;

    public d(io.odeeo.internal.n2.a<io.odeeo.internal.x1.h> aVar, io.odeeo.internal.n2.a<io.odeeo.internal.f2.d> aVar2, io.odeeo.internal.n2.a<io.odeeo.internal.y1.a> aVar3, io.odeeo.internal.n2.a<Context> aVar4, io.odeeo.internal.n2.a<s> aVar5, io.odeeo.internal.n2.a<g> aVar6, io.odeeo.internal.n2.a<n> aVar7) {
        this.f70760a = aVar;
        this.f70761b = aVar2;
        this.f70762c = aVar3;
        this.f70763d = aVar4;
        this.f70764e = aVar5;
        this.f70765f = aVar6;
        this.f70766g = aVar7;
    }

    public static d create(io.odeeo.internal.n2.a<io.odeeo.internal.x1.h> aVar, io.odeeo.internal.n2.a<io.odeeo.internal.f2.d> aVar2, io.odeeo.internal.n2.a<io.odeeo.internal.y1.a> aVar3, io.odeeo.internal.n2.a<Context> aVar4, io.odeeo.internal.n2.a<s> aVar5, io.odeeo.internal.n2.a<g> aVar6, io.odeeo.internal.n2.a<n> aVar7) {
        return new d(aVar, aVar2, aVar3, aVar4, aVar5, aVar6, aVar7);
    }

    public static AdLoader newInstance(io.odeeo.internal.x1.h hVar, io.odeeo.internal.f2.d dVar, io.odeeo.internal.y1.a aVar, Context context, s sVar, g gVar) {
        return new AdLoader(hVar, dVar, aVar, context, sVar, gVar);
    }

    @Override // io.odeeo.internal.a1.c, io.odeeo.internal.n2.a
    public AdLoader get() {
        AdLoader adLoaderNewInstance = newInstance(this.f70760a.get(), this.f70761b.get(), this.f70762c.get(), this.f70763d.get(), this.f70764e.get(), this.f70765f.get());
        e.injectRetryManagerProvider(adLoaderNewInstance, this.f70766g);
        return adLoaderNewInstance;
    }
}
