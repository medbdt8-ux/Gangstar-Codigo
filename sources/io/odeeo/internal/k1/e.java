package io.odeeo.internal.k1;

import android.content.Context;
import android.media.AudioManager;

/* JADX INFO: loaded from: classes10.dex */
public final class e implements io.odeeo.internal.a1.c<AudioManager> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f72784a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final io.odeeo.internal.n2.a<Context> f72785b;

    public e(d dVar, io.odeeo.internal.n2.a<Context> aVar) {
        this.f72784a = dVar;
        this.f72785b = aVar;
    }

    public static e create(d dVar, io.odeeo.internal.n2.a<Context> aVar) {
        return new e(dVar, aVar);
    }

    public static AudioManager provideAudioManager(d dVar, Context context) {
        return (AudioManager) io.odeeo.internal.a1.e.checkNotNullFromProvides(dVar.provideAudioManager(context));
    }

    @Override // io.odeeo.internal.a1.c, io.odeeo.internal.n2.a
    public AudioManager get() {
        return provideAudioManager(this.f72784a, this.f72785b.get());
    }
}
