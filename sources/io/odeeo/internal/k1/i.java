package io.odeeo.internal.k1;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes10.dex */
public final class i implements io.odeeo.internal.a1.c<SharedPreferences> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f72790a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final io.odeeo.internal.n2.a<Context> f72791b;

    public i(d dVar, io.odeeo.internal.n2.a<Context> aVar) {
        this.f72790a = dVar;
        this.f72791b = aVar;
    }

    public static i create(d dVar, io.odeeo.internal.n2.a<Context> aVar) {
        return new i(dVar, aVar);
    }

    public static SharedPreferences providePopUpImageControllerSharedPreferences(d dVar, Context context) {
        return (SharedPreferences) io.odeeo.internal.a1.e.checkNotNullFromProvides(dVar.providePopUpImageControllerSharedPreferences(context));
    }

    @Override // io.odeeo.internal.a1.c, io.odeeo.internal.n2.a
    public SharedPreferences get() {
        return providePopUpImageControllerSharedPreferences(this.f72790a, this.f72791b.get());
    }
}
