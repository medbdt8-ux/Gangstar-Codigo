package io.didomi.sdk;

import io.didomi.sdk.consent.google.gcm.PrivacySignalsMapper;

/* JADX INFO: loaded from: classes10.dex */
public final class xa implements dagger.internal.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final dagger.internal.c f68443a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final dagger.internal.c f68444b;

    private xa(dagger.internal.c cVar, dagger.internal.c cVar2) {
        this.f68443a = cVar;
        this.f68444b = cVar2;
    }

    @Override // dagger.internal.b, dagger.internal.c, gc.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public wa get() {
        return a((n0) this.f68443a.get(), (PrivacySignalsMapper) this.f68444b.get());
    }

    public static xa a(dagger.internal.c cVar, dagger.internal.c cVar2) {
        return new xa(cVar, cVar2);
    }

    public static wa a(n0 n0Var, PrivacySignalsMapper privacySignalsMapper) {
        return new wa(n0Var, privacySignalsMapper);
    }
}
