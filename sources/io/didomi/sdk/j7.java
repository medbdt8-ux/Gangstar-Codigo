package io.didomi.sdk;

import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: loaded from: classes10.dex */
public final class j7 implements dagger.internal.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final dagger.internal.c f66232a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final dagger.internal.c f66233b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final dagger.internal.c f66234c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final dagger.internal.c f66235d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final dagger.internal.c f66236e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final dagger.internal.c f66237f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final dagger.internal.c f66238g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final dagger.internal.c f66239h;

    private j7(dagger.internal.c cVar, dagger.internal.c cVar2, dagger.internal.c cVar3, dagger.internal.c cVar4, dagger.internal.c cVar5, dagger.internal.c cVar6, dagger.internal.c cVar7, dagger.internal.c cVar8) {
        this.f66232a = cVar;
        this.f66233b = cVar2;
        this.f66234c = cVar3;
        this.f66235d = cVar4;
        this.f66236e = cVar5;
        this.f66237f = cVar6;
        this.f66238g = cVar7;
        this.f66239h = cVar8;
    }

    @Override // dagger.internal.b, dagger.internal.c, gc.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public i7 get() {
        return a((n0) this.f66232a.get(), this.f66233b, (wa) this.f66234c.get(), (CoroutineDispatcher) this.f66235d.get(), (kotlin.f) this.f66236e.get(), (kotlin.f) this.f66237f.get(), (kotlin.f) this.f66238g.get(), (kotlin.f) this.f66239h.get());
    }

    public static j7 a(dagger.internal.c cVar, dagger.internal.c cVar2, dagger.internal.c cVar3, dagger.internal.c cVar4, dagger.internal.c cVar5, dagger.internal.c cVar6, dagger.internal.c cVar7, dagger.internal.c cVar8) {
        return new j7(cVar, cVar2, cVar3, cVar4, cVar5, cVar6, cVar7, cVar8);
    }

    public static i7 a(n0 n0Var, gc.a aVar, wa waVar, CoroutineDispatcher coroutineDispatcher, kotlin.f fVar, kotlin.f fVar2, kotlin.f fVar3, kotlin.f fVar4) {
        return new i7(n0Var, aVar, waVar, coroutineDispatcher, fVar, fVar2, fVar3, fVar4);
    }
}
