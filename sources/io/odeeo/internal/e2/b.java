package io.odeeo.internal.e2;

import android.media.AudioManager;
import io.odeeo.internal.a1.c;
import io.odeeo.internal.x1.h;

/* JADX INFO: loaded from: classes10.dex */
public final class b implements c<a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final io.odeeo.internal.n2.a<h> f71637a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final io.odeeo.internal.n2.a<AudioManager> f71638b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final io.odeeo.internal.n2.a<io.odeeo.internal.j2.a> f71639c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final io.odeeo.internal.n2.a<io.odeeo.internal.k1.b> f71640d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final io.odeeo.internal.n2.a<String> f71641e;

    public b(io.odeeo.internal.n2.a<h> aVar, io.odeeo.internal.n2.a<AudioManager> aVar2, io.odeeo.internal.n2.a<io.odeeo.internal.j2.a> aVar3, io.odeeo.internal.n2.a<io.odeeo.internal.k1.b> aVar4, io.odeeo.internal.n2.a<String> aVar5) {
        this.f71637a = aVar;
        this.f71638b = aVar2;
        this.f71639c = aVar3;
        this.f71640d = aVar4;
        this.f71641e = aVar5;
    }

    public static b create(io.odeeo.internal.n2.a<h> aVar, io.odeeo.internal.n2.a<AudioManager> aVar2, io.odeeo.internal.n2.a<io.odeeo.internal.j2.a> aVar3, io.odeeo.internal.n2.a<io.odeeo.internal.k1.b> aVar4, io.odeeo.internal.n2.a<String> aVar5) {
        return new b(aVar, aVar2, aVar3, aVar4, aVar5);
    }

    public static a newInstance(h hVar, AudioManager audioManager, io.odeeo.internal.j2.a aVar, io.odeeo.internal.k1.b bVar, String str) {
        return new a(hVar, audioManager, aVar, bVar, str);
    }

    @Override // io.odeeo.internal.a1.c, io.odeeo.internal.n2.a
    public a get() {
        return newInstance(this.f71637a.get(), this.f71638b.get(), this.f71639c.get(), this.f71640d.get(), this.f71641e.get());
    }
}
