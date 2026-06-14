package io.didomi.sdk;

import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: loaded from: classes10.dex */
public final class jm implements dagger.internal.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final dagger.internal.c f66274a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final dagger.internal.c f66275b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final dagger.internal.c f66276c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final dagger.internal.c f66277d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final dagger.internal.c f66278e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final dagger.internal.c f66279f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final dagger.internal.c f66280g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final dagger.internal.c f66281h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final dagger.internal.c f66282i;

    private jm(dagger.internal.c cVar, dagger.internal.c cVar2, dagger.internal.c cVar3, dagger.internal.c cVar4, dagger.internal.c cVar5, dagger.internal.c cVar6, dagger.internal.c cVar7, dagger.internal.c cVar8, dagger.internal.c cVar9) {
        this.f66274a = cVar;
        this.f66275b = cVar2;
        this.f66276c = cVar3;
        this.f66277d = cVar4;
        this.f66278e = cVar5;
        this.f66279f = cVar6;
        this.f66280g = cVar7;
        this.f66281h = cVar8;
        this.f66282i = cVar9;
    }

    @Override // dagger.internal.b, dagger.internal.c, gc.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public im get() {
        return a((io.didomi.sdk.apiEvents.b) this.f66274a.get(), (n0) this.f66275b.get(), (d7) this.f66276c.get(), (h9) this.f66277d.get(), (ok) this.f66278e.get(), (al) this.f66279f.get(), (wl) this.f66280g.get(), (p9) this.f66281h.get(), (CoroutineDispatcher) this.f66282i.get());
    }

    public static jm a(dagger.internal.c cVar, dagger.internal.c cVar2, dagger.internal.c cVar3, dagger.internal.c cVar4, dagger.internal.c cVar5, dagger.internal.c cVar6, dagger.internal.c cVar7, dagger.internal.c cVar8, dagger.internal.c cVar9) {
        return new jm(cVar, cVar2, cVar3, cVar4, cVar5, cVar6, cVar7, cVar8, cVar9);
    }

    public static im a(io.didomi.sdk.apiEvents.b bVar, n0 n0Var, d7 d7Var, h9 h9Var, ok okVar, al alVar, wl wlVar, p9 p9Var, CoroutineDispatcher coroutineDispatcher) {
        return new im(bVar, n0Var, d7Var, h9Var, okVar, alVar, wlVar, p9Var, coroutineDispatcher);
    }
}
