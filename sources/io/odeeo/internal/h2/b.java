package io.odeeo.internal.h2;

import android.media.AudioManager;
import io.odeeo.internal.a1.c;
import io.odeeo.internal.x1.h;

/* JADX INFO: loaded from: classes10.dex */
public final class b implements c<a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final io.odeeo.internal.n2.a<h> f72450a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final io.odeeo.internal.n2.a<AudioManager> f72451b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final io.odeeo.internal.n2.a<io.odeeo.internal.k1.b> f72452c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final io.odeeo.internal.n2.a<String> f72453d;

    public b(io.odeeo.internal.n2.a<h> aVar, io.odeeo.internal.n2.a<AudioManager> aVar2, io.odeeo.internal.n2.a<io.odeeo.internal.k1.b> aVar3, io.odeeo.internal.n2.a<String> aVar4) {
        this.f72450a = aVar;
        this.f72451b = aVar2;
        this.f72452c = aVar3;
        this.f72453d = aVar4;
    }

    public static b create(io.odeeo.internal.n2.a<h> aVar, io.odeeo.internal.n2.a<AudioManager> aVar2, io.odeeo.internal.n2.a<io.odeeo.internal.k1.b> aVar3, io.odeeo.internal.n2.a<String> aVar4) {
        return new b(aVar, aVar2, aVar3, aVar4);
    }

    public static a newInstance(h hVar, AudioManager audioManager, io.odeeo.internal.k1.b bVar, String str) {
        return new a(hVar, audioManager, bVar, str);
    }

    @Override // io.odeeo.internal.a1.c, io.odeeo.internal.n2.a
    public a get() {
        return newInstance(this.f72450a.get(), this.f72451b.get(), this.f72452c.get(), this.f72453d.get());
    }
}
