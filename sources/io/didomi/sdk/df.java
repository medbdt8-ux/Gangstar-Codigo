package io.didomi.sdk;

/* JADX INFO: loaded from: classes10.dex */
public final class df implements dagger.internal.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final dagger.internal.c f65573a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final dagger.internal.c f65574b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final dagger.internal.c f65575c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final dagger.internal.c f65576d;

    private df(dagger.internal.c cVar, dagger.internal.c cVar2, dagger.internal.c cVar3, dagger.internal.c cVar4) {
        this.f65573a = cVar;
        this.f65574b = cVar2;
        this.f65575c = cVar3;
        this.f65576d = cVar4;
    }

    @Override // dagger.internal.b, dagger.internal.c, gc.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public cf get() {
        return a((n0) this.f65573a.get(), (d7) this.f65574b.get(), (p9) this.f65575c.get(), (h9) this.f65576d.get());
    }

    public static df a(dagger.internal.c cVar, dagger.internal.c cVar2, dagger.internal.c cVar3, dagger.internal.c cVar4) {
        return new df(cVar, cVar2, cVar3, cVar4);
    }

    public static cf a(n0 n0Var, d7 d7Var, p9 p9Var, h9 h9Var) {
        return new cf(n0Var, d7Var, p9Var, h9Var);
    }
}
