package io.odeeo.internal.h1;

import android.content.Context;
import io.odeeo.sdk.y;

/* JADX INFO: loaded from: classes10.dex */
public final class i implements io.odeeo.internal.a1.c<h> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final io.odeeo.internal.n2.a<io.odeeo.internal.x1.h> f72431a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final io.odeeo.internal.n2.a<io.odeeo.internal.j2.a> f72432b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final io.odeeo.internal.n2.a<io.odeeo.internal.e1.d> f72433c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final io.odeeo.internal.n2.a<a> f72434d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final io.odeeo.internal.n2.a<Context> f72435e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final io.odeeo.internal.n2.a<y> f72436f;

    public i(io.odeeo.internal.n2.a<io.odeeo.internal.x1.h> aVar, io.odeeo.internal.n2.a<io.odeeo.internal.j2.a> aVar2, io.odeeo.internal.n2.a<io.odeeo.internal.e1.d> aVar3, io.odeeo.internal.n2.a<a> aVar4, io.odeeo.internal.n2.a<Context> aVar5, io.odeeo.internal.n2.a<y> aVar6) {
        this.f72431a = aVar;
        this.f72432b = aVar2;
        this.f72433c = aVar3;
        this.f72434d = aVar4;
        this.f72435e = aVar5;
        this.f72436f = aVar6;
    }

    public static i create(io.odeeo.internal.n2.a<io.odeeo.internal.x1.h> aVar, io.odeeo.internal.n2.a<io.odeeo.internal.j2.a> aVar2, io.odeeo.internal.n2.a<io.odeeo.internal.e1.d> aVar3, io.odeeo.internal.n2.a<a> aVar4, io.odeeo.internal.n2.a<Context> aVar5, io.odeeo.internal.n2.a<y> aVar6) {
        return new i(aVar, aVar2, aVar3, aVar4, aVar5, aVar6);
    }

    public static h newInstance(io.odeeo.internal.x1.h hVar, io.odeeo.internal.j2.a aVar, io.odeeo.internal.e1.d dVar, a aVar2, Context context, y yVar) {
        return new h(hVar, aVar, dVar, aVar2, context, yVar);
    }

    @Override // io.odeeo.internal.a1.c, io.odeeo.internal.n2.a
    public h get() {
        return newInstance(this.f72431a.get(), this.f72432b.get(), this.f72433c.get(), this.f72434d.get(), this.f72435e.get(), this.f72436f.get());
    }
}
