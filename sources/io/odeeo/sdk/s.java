package io.odeeo.sdk;

import android.media.AudioManager;

/* JADX INFO: loaded from: classes10.dex */
public final class s implements io.odeeo.internal.a1.c<C4089r> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final io.odeeo.internal.n2.a<AudioManager> f76874a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final io.odeeo.internal.n2.a<y> f76875b;

    public s(io.odeeo.internal.n2.a<AudioManager> aVar, io.odeeo.internal.n2.a<y> aVar2) {
        this.f76874a = aVar;
        this.f76875b = aVar2;
    }

    public static s create(io.odeeo.internal.n2.a<AudioManager> aVar, io.odeeo.internal.n2.a<y> aVar2) {
        return new s(aVar, aVar2);
    }

    public static C4089r newInstance(AudioManager audioManager, y yVar) {
        return new C4089r(audioManager, yVar);
    }

    @Override // io.odeeo.internal.a1.c, io.odeeo.internal.n2.a
    public C4089r get() {
        return newInstance(this.f76874a.get(), this.f76875b.get());
    }
}
