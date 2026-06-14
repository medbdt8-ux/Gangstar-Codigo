package io.didomi.sdk;

import android.content.Context;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes10.dex */
public final class j1 implements dagger.internal.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i1 f66219a;

    private j1(i1 i1Var) {
        this.f66219a = i1Var;
    }

    public static Context b(i1 i1Var) {
        return (Context) Preconditions.checkNotNullFromProvides(i1Var.a());
    }

    @Override // dagger.internal.b, dagger.internal.c, gc.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Context get() {
        return b(this.f66219a);
    }

    public static j1 a(i1 i1Var) {
        return new j1(i1Var);
    }
}
