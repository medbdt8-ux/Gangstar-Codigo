package io.didomi.sdk;

import android.content.Context;
import io.didomi.sdk.consent.google.gcm.PrivacySignalsMapper;

/* JADX INFO: loaded from: classes10.dex */
public final class va implements dagger.internal.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final dagger.internal.c f68213a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final dagger.internal.c f68214b;

    private va(dagger.internal.c cVar, dagger.internal.c cVar2) {
        this.f68213a = cVar;
        this.f68214b = cVar2;
    }

    @Override // dagger.internal.b, dagger.internal.c, gc.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public PrivacySignalsMapper get() {
        return a((Context) this.f68213a.get(), (c9) this.f68214b.get());
    }

    public static va a(dagger.internal.c cVar, dagger.internal.c cVar2) {
        return new va(cVar, cVar2);
    }

    public static PrivacySignalsMapper a(Context context, c9 c9Var) {
        return new PrivacySignalsMapper(context, c9Var);
    }
}
