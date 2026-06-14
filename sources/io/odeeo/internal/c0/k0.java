package io.odeeo.internal.c0;

import android.os.Bundle;
import androidx.annotation.Nullable;
import com.ironsource.mediationsdk.logger.IronSourceError;
import io.odeeo.internal.c0.k0;
import io.odeeo.internal.d.g;
import io.odeeo.internal.w0.h1;
import io.odeeo.internal.w0.z1;
import java.util.Arrays;

/* JADX INFO: loaded from: classes10.dex */
public final class k0 implements io.odeeo.internal.d.g {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final g.a<k0> f70611d = new g.a() { // from class: ya.m
        @Override // io.odeeo.internal.d.g.a
        public final io.odeeo.internal.d.g fromBundle(Bundle bundle) {
            return k0.a(bundle);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f70612a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final io.odeeo.internal.d.t[] f70613b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f70614c;

    public k0(io.odeeo.internal.d.t... tVarArr) {
        io.odeeo.internal.s0.a.checkArgument(tVarArr.length > 0);
        this.f70613b = tVarArr;
        this.f70612a = tVarArr.length;
        a();
    }

    public static /* synthetic */ k0 a(Bundle bundle) {
        return new k0((io.odeeo.internal.d.t[]) io.odeeo.internal.s0.c.fromBundleNullableList(io.odeeo.internal.d.t.H, bundle.getParcelableArrayList(a(0)), h1.of()).toArray(new io.odeeo.internal.d.t[0]));
    }

    public static int b(int i10) {
        return i10 | 16384;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || k0.class != obj.getClass()) {
            return false;
        }
        k0 k0Var = (k0) obj;
        return this.f70612a == k0Var.f70612a && Arrays.equals(this.f70613b, k0Var.f70613b);
    }

    public io.odeeo.internal.d.t getFormat(int i10) {
        return this.f70613b[i10];
    }

    public int hashCode() {
        if (this.f70614c == 0) {
            this.f70614c = Arrays.hashCode(this.f70613b) + IronSourceError.ERROR_NON_EXISTENT_INSTANCE;
        }
        return this.f70614c;
    }

    public int indexOf(io.odeeo.internal.d.t tVar) {
        int i10 = 0;
        while (true) {
            io.odeeo.internal.d.t[] tVarArr = this.f70613b;
            if (i10 >= tVarArr.length) {
                return -1;
            }
            if (tVar == tVarArr[i10]) {
                return i10;
            }
            i10++;
        }
    }

    @Override // io.odeeo.internal.d.g
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList(a(0), io.odeeo.internal.s0.c.toBundleArrayList(z1.newArrayList(this.f70613b)));
        return bundle;
    }

    public static String a(int i10) {
        return Integer.toString(i10, 36);
    }

    public final void a() {
        String strA = a(this.f70613b[0].f71239c);
        int iB = b(this.f70613b[0].f71241e);
        int i10 = 1;
        while (true) {
            io.odeeo.internal.d.t[] tVarArr = this.f70613b;
            if (i10 >= tVarArr.length) {
                return;
            }
            if (!strA.equals(a(tVarArr[i10].f71239c))) {
                io.odeeo.internal.d.t[] tVarArr2 = this.f70613b;
                a("languages", tVarArr2[0].f71239c, tVarArr2[i10].f71239c, i10);
                return;
            } else {
                if (iB != b(this.f70613b[i10].f71241e)) {
                    a("role flags", Integer.toBinaryString(this.f70613b[0].f71241e), Integer.toBinaryString(this.f70613b[i10].f71241e), i10);
                    return;
                }
                i10++;
            }
        }
    }

    public static String a(@Nullable String str) {
        return (str == null || str.equals("und")) ? "" : str;
    }

    public static void a(String str, @Nullable String str2, @Nullable String str3, int i10) {
        io.odeeo.internal.s0.p.e("TrackGroup", "", new IllegalStateException("Different " + str + " combined in one TrackGroup: '" + str2 + "' (track 0) and '" + str3 + "' (track " + i10 + ")"));
    }
}
