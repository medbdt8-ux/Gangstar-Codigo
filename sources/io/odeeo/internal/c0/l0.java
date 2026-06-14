package io.odeeo.internal.c0;

import android.os.Bundle;
import androidx.annotation.Nullable;
import io.odeeo.internal.c0.l0;
import io.odeeo.internal.d.g;
import io.odeeo.internal.w0.h1;
import io.odeeo.internal.w0.z1;
import java.util.Arrays;

/* JADX INFO: loaded from: classes10.dex */
public final class l0 implements io.odeeo.internal.d.g {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final l0 f70616d = new l0(new k0[0]);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final g.a<l0> f70617e = new g.a() { // from class: ya.n
        @Override // io.odeeo.internal.d.g.a
        public final io.odeeo.internal.d.g fromBundle(Bundle bundle) {
            return l0.a(bundle);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f70618a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final k0[] f70619b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f70620c;

    public l0(k0... k0VarArr) {
        this.f70619b = k0VarArr;
        this.f70618a = k0VarArr.length;
    }

    public static /* synthetic */ l0 a(Bundle bundle) {
        return new l0((k0[]) io.odeeo.internal.s0.c.fromBundleNullableList(k0.f70611d, bundle.getParcelableArrayList(a(0)), h1.of()).toArray(new k0[0]));
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || l0.class != obj.getClass()) {
            return false;
        }
        l0 l0Var = (l0) obj;
        return this.f70618a == l0Var.f70618a && Arrays.equals(this.f70619b, l0Var.f70619b);
    }

    public k0 get(int i10) {
        return this.f70619b[i10];
    }

    public int hashCode() {
        if (this.f70620c == 0) {
            this.f70620c = Arrays.hashCode(this.f70619b);
        }
        return this.f70620c;
    }

    public int indexOf(k0 k0Var) {
        for (int i10 = 0; i10 < this.f70618a; i10++) {
            if (this.f70619b[i10] == k0Var) {
                return i10;
            }
        }
        return -1;
    }

    public boolean isEmpty() {
        return this.f70618a == 0;
    }

    @Override // io.odeeo.internal.d.g
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList(a(0), io.odeeo.internal.s0.c.toBundleArrayList(z1.newArrayList(this.f70619b)));
        return bundle;
    }

    public static String a(int i10) {
        return Integer.toString(i10, 36);
    }
}
