package io.odeeo.internal.x1;

import android.content.SharedPreferences;
import kotlinx.coroutines.s;

/* JADX INFO: loaded from: classes10.dex */
public final class m implements io.odeeo.internal.a1.c<l> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final io.odeeo.internal.n2.a<k> f76319a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final io.odeeo.internal.n2.a<s> f76320b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final io.odeeo.internal.n2.a<SharedPreferences> f76321c;

    public m(io.odeeo.internal.n2.a<k> aVar, io.odeeo.internal.n2.a<s> aVar2, io.odeeo.internal.n2.a<SharedPreferences> aVar3) {
        this.f76319a = aVar;
        this.f76320b = aVar2;
        this.f76321c = aVar3;
    }

    public static m create(io.odeeo.internal.n2.a<k> aVar, io.odeeo.internal.n2.a<s> aVar2, io.odeeo.internal.n2.a<SharedPreferences> aVar3) {
        return new m(aVar, aVar2, aVar3);
    }

    public static l newInstance(k kVar, s sVar, SharedPreferences sharedPreferences) {
        return new l(kVar, sVar, sharedPreferences);
    }

    @Override // io.odeeo.internal.a1.c, io.odeeo.internal.n2.a
    public l get() {
        return newInstance(this.f76319a.get(), this.f76320b.get(), this.f76321c.get());
    }
}
