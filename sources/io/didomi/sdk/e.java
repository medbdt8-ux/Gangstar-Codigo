package io.didomi.sdk;

import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes10.dex */
public final class e implements dagger.internal.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final dagger.internal.c f65590a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final dagger.internal.c f65591b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final dagger.internal.c f65592c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final dagger.internal.c f65593d;

    private e(dagger.internal.c cVar, dagger.internal.c cVar2, dagger.internal.c cVar3, dagger.internal.c cVar4) {
        this.f65590a = cVar;
        this.f65591b = cVar2;
        this.f65592c = cVar3;
        this.f65593d = cVar4;
    }

    @Override // dagger.internal.b, dagger.internal.c, gc.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public d get() {
        return a((n0) this.f65590a.get(), (wl) this.f65591b.get(), (dc) this.f65592c.get(), (SharedPreferences) this.f65593d.get());
    }

    public static e a(dagger.internal.c cVar, dagger.internal.c cVar2, dagger.internal.c cVar3, dagger.internal.c cVar4) {
        return new e(cVar, cVar2, cVar3, cVar4);
    }

    public static d a(n0 n0Var, wl wlVar, dc dcVar, SharedPreferences sharedPreferences) {
        return new d(n0Var, wlVar, dcVar, sharedPreferences);
    }
}
