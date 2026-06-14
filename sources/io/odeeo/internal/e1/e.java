package io.odeeo.internal.e1;

import android.content.Context;
import android.media.AudioManager;
import io.odeeo.sdk.C4089r;

/* JADX INFO: loaded from: classes10.dex */
public final class e implements io.odeeo.internal.a1.c<d> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final io.odeeo.internal.n2.a<io.odeeo.internal.j2.a> f71621a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final io.odeeo.internal.n2.a<io.odeeo.internal.h1.a> f71622b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final io.odeeo.internal.n2.a<AudioManager> f71623c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final io.odeeo.internal.n2.a<C4089r> f71624d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final io.odeeo.internal.n2.a<io.odeeo.internal.c2.e> f71625e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final io.odeeo.internal.n2.a<Context> f71626f;

    public e(io.odeeo.internal.n2.a<io.odeeo.internal.j2.a> aVar, io.odeeo.internal.n2.a<io.odeeo.internal.h1.a> aVar2, io.odeeo.internal.n2.a<AudioManager> aVar3, io.odeeo.internal.n2.a<C4089r> aVar4, io.odeeo.internal.n2.a<io.odeeo.internal.c2.e> aVar5, io.odeeo.internal.n2.a<Context> aVar6) {
        this.f71621a = aVar;
        this.f71622b = aVar2;
        this.f71623c = aVar3;
        this.f71624d = aVar4;
        this.f71625e = aVar5;
        this.f71626f = aVar6;
    }

    public static e create(io.odeeo.internal.n2.a<io.odeeo.internal.j2.a> aVar, io.odeeo.internal.n2.a<io.odeeo.internal.h1.a> aVar2, io.odeeo.internal.n2.a<AudioManager> aVar3, io.odeeo.internal.n2.a<C4089r> aVar4, io.odeeo.internal.n2.a<io.odeeo.internal.c2.e> aVar5, io.odeeo.internal.n2.a<Context> aVar6) {
        return new e(aVar, aVar2, aVar3, aVar4, aVar5, aVar6);
    }

    public static d newInstance(io.odeeo.internal.j2.a aVar, io.odeeo.internal.h1.a aVar2, AudioManager audioManager, C4089r c4089r, io.odeeo.internal.c2.e eVar, Context context) {
        return new d(aVar, aVar2, audioManager, c4089r, eVar, context);
    }

    @Override // io.odeeo.internal.a1.c, io.odeeo.internal.n2.a
    public d get() {
        return newInstance(this.f71621a.get(), this.f71622b.get(), this.f71623c.get(), this.f71624d.get(), this.f71625e.get(), this.f71626f.get());
    }
}
