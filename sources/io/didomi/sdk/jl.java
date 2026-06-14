package io.didomi.sdk;

import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes10.dex */
public final class jl implements dagger.internal.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final dagger.internal.c f66273a;

    private jl(dagger.internal.c cVar) {
        this.f66273a = cVar;
    }

    @Override // dagger.internal.b, dagger.internal.c, gc.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public il get() {
        return a((SharedPreferences) this.f66273a.get());
    }

    public static jl a(dagger.internal.c cVar) {
        return new jl(cVar);
    }

    public static il a(SharedPreferences sharedPreferences) {
        return new il(sharedPreferences);
    }
}
