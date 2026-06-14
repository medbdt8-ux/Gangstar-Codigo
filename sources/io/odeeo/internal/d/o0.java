package io.odeeo.internal.d;

import android.os.Bundle;
import io.odeeo.internal.d.g;

/* JADX INFO: loaded from: classes10.dex */
public abstract class o0 implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g.a<o0> f71150a = new g.a() { // from class: za.j0
        @Override // io.odeeo.internal.d.g.a
        public final io.odeeo.internal.d.g fromBundle(Bundle bundle) {
            return io.odeeo.internal.d.o0.a(bundle);
        }
    };

    public static o0 a(Bundle bundle) {
        int i10 = bundle.getInt(a(0), -1);
        if (i10 == 0) {
            return (o0) v.f71328d.fromBundle(bundle);
        }
        if (i10 == 1) {
            return (o0) h0.f70991c.fromBundle(bundle);
        }
        if (i10 == 2) {
            return (o0) v0.f71331d.fromBundle(bundle);
        }
        if (i10 == 3) {
            return (o0) x0.f71346d.fromBundle(bundle);
        }
        throw new IllegalArgumentException("Encountered unknown rating type: " + i10);
    }

    public abstract boolean isRated();

    @Override // io.odeeo.internal.d.g
    public abstract /* synthetic */ Bundle toBundle();

    public static String a(int i10) {
        return Integer.toString(i10, 36);
    }
}
