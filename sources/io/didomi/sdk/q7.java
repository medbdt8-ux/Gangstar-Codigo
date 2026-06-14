package io.didomi.sdk;

import android.content.SharedPreferences;
import io.didomi.sdk.consent.GppEncoder;

/* JADX INFO: loaded from: classes10.dex */
public final class q7 implements dagger.internal.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final dagger.internal.c f67348a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final dagger.internal.c f67349b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final dagger.internal.c f67350c;

    private q7(dagger.internal.c cVar, dagger.internal.c cVar2, dagger.internal.c cVar3) {
        this.f67348a = cVar;
        this.f67349b = cVar2;
        this.f67350c = cVar3;
    }

    @Override // dagger.internal.b, dagger.internal.c, gc.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public p7 get() {
        return a((n0) this.f67348a.get(), (SharedPreferences) this.f67349b.get(), (GppEncoder) this.f67350c.get());
    }

    public static q7 a(dagger.internal.c cVar, dagger.internal.c cVar2, dagger.internal.c cVar3) {
        return new q7(cVar, cVar2, cVar3);
    }

    public static p7 a(n0 n0Var, SharedPreferences sharedPreferences, GppEncoder gppEncoder) {
        return new p7(n0Var, sharedPreferences, gppEncoder);
    }
}
