package io.didomi.sdk;

import android.content.Context;
import io.didomi.sdk.consent.GppEncoder;

/* JADX INFO: loaded from: classes10.dex */
public final class o7 implements dagger.internal.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final dagger.internal.c f67023a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final dagger.internal.c f67024b;

    private o7(dagger.internal.c cVar, dagger.internal.c cVar2) {
        this.f67023a = cVar;
        this.f67024b = cVar2;
    }

    @Override // dagger.internal.b, dagger.internal.c, gc.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public GppEncoder get() {
        return a((Context) this.f67023a.get(), (c9) this.f67024b.get());
    }

    public static o7 a(dagger.internal.c cVar, dagger.internal.c cVar2) {
        return new o7(cVar, cVar2);
    }

    public static GppEncoder a(Context context, c9 c9Var) {
        return new GppEncoder(context, c9Var);
    }
}
