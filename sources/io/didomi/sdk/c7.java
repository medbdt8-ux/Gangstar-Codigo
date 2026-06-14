package io.didomi.sdk;

import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes10.dex */
public final class c7 implements dagger.internal.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b7 f65427a;

    private c7(b7 b7Var) {
        this.f65427a = b7Var;
    }

    public static d7 b(b7 b7Var) {
        return (d7) Preconditions.checkNotNullFromProvides(b7Var.a());
    }

    @Override // dagger.internal.b, dagger.internal.c, gc.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public d7 get() {
        return b(this.f65427a);
    }

    public static c7 a(b7 b7Var) {
        return new c7(b7Var);
    }
}
