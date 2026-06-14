package io.didomi.sdk;

import android.content.SharedPreferences;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes10.dex */
public final class da implements dagger.internal.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ca f65551a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final dagger.internal.c f65552b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final dagger.internal.c f65553c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final dagger.internal.c f65554d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final dagger.internal.c f65555e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final dagger.internal.c f65556f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final dagger.internal.c f65557g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final dagger.internal.c f65558h;

    private da(ca caVar, dagger.internal.c cVar, dagger.internal.c cVar2, dagger.internal.c cVar3, dagger.internal.c cVar4, dagger.internal.c cVar5, dagger.internal.c cVar6, dagger.internal.c cVar7) {
        this.f65551a = caVar;
        this.f65552b = cVar;
        this.f65553c = cVar2;
        this.f65554d = cVar3;
        this.f65555e = cVar4;
        this.f65556f = cVar5;
        this.f65557g = cVar6;
        this.f65558h = cVar7;
    }

    @Override // dagger.internal.b, dagger.internal.c, gc.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public ba get() {
        return a(this.f65551a, (n0) this.f65552b.get(), (d7) this.f65553c.get(), (io.didomi.sdk.apiEvents.b) this.f65554d.get(), (b1) this.f65555e.get(), (uk) this.f65556f.get(), (al) this.f65557g.get(), (SharedPreferences) this.f65558h.get());
    }

    public static da a(ca caVar, dagger.internal.c cVar, dagger.internal.c cVar2, dagger.internal.c cVar3, dagger.internal.c cVar4, dagger.internal.c cVar5, dagger.internal.c cVar6, dagger.internal.c cVar7) {
        return new da(caVar, cVar, cVar2, cVar3, cVar4, cVar5, cVar6, cVar7);
    }

    public static ba a(ca caVar, n0 n0Var, d7 d7Var, io.didomi.sdk.apiEvents.b bVar, b1 b1Var, uk ukVar, al alVar, SharedPreferences sharedPreferences) {
        return (ba) Preconditions.checkNotNullFromProvides(caVar.a(n0Var, d7Var, bVar, b1Var, ukVar, alVar, sharedPreferences));
    }
}
