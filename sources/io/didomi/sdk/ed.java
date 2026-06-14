package io.didomi.sdk;

/* JADX INFO: loaded from: classes10.dex */
public final class ed implements dagger.internal.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final dagger.internal.c f65636a;

    private ed(dagger.internal.c cVar) {
        this.f65636a = cVar;
    }

    @Override // dagger.internal.b, dagger.internal.c, gc.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public dd get() {
        return a((d7) this.f65636a.get());
    }

    public static ed a(dagger.internal.c cVar) {
        return new ed(cVar);
    }

    public static dd a(d7 d7Var) {
        return new dd(d7Var);
    }
}
