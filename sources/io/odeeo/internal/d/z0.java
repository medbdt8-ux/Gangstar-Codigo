package io.odeeo.internal.d;

import android.os.Bundle;
import androidx.annotation.Nullable;
import io.odeeo.internal.d.g;
import io.odeeo.internal.d.z0;
import io.odeeo.internal.w0.h1;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public final class z0 implements g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final z0 f71474b = new z0(h1.of());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final g.a<z0> f71475c = new g.a() { // from class: za.y1
        @Override // io.odeeo.internal.d.g.a
        public final io.odeeo.internal.d.g fromBundle(Bundle bundle) {
            return io.odeeo.internal.d.z0.a(bundle);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h1<a> f71476a;

    public static final class a implements g {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final g.a<a> f71477e = new g.a() { // from class: za.z1
            @Override // io.odeeo.internal.d.g.a
            public final io.odeeo.internal.d.g fromBundle(Bundle bundle) {
                return z0.a.a(bundle);
            }
        };

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final io.odeeo.internal.c0.k0 f71478a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int[] f71479b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f71480c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean[] f71481d;

        public a(io.odeeo.internal.c0.k0 k0Var, int[] iArr, int i10, boolean[] zArr) {
            int i11 = k0Var.f70612a;
            io.odeeo.internal.s0.a.checkArgument(i11 == iArr.length && i11 == zArr.length);
            this.f71478a = k0Var;
            this.f71479b = (int[]) iArr.clone();
            this.f71480c = i10;
            this.f71481d = (boolean[]) zArr.clone();
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || a.class != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            return this.f71480c == aVar.f71480c && this.f71478a.equals(aVar.f71478a) && Arrays.equals(this.f71479b, aVar.f71479b) && Arrays.equals(this.f71481d, aVar.f71481d);
        }

        public io.odeeo.internal.c0.k0 getTrackGroup() {
            return this.f71478a;
        }

        public int getTrackSupport(int i10) {
            return this.f71479b[i10];
        }

        public int getTrackType() {
            return this.f71480c;
        }

        public int hashCode() {
            return (((((this.f71478a.hashCode() * 31) + Arrays.hashCode(this.f71479b)) * 31) + this.f71480c) * 31) + Arrays.hashCode(this.f71481d);
        }

        public boolean isSelected() {
            return io.odeeo.internal.y0.a.contains(this.f71481d, true);
        }

        public boolean isSupported() {
            for (int i10 = 0; i10 < this.f71479b.length; i10++) {
                if (isTrackSupported(i10)) {
                    return true;
                }
            }
            return false;
        }

        public boolean isTrackSelected(int i10) {
            return this.f71481d[i10];
        }

        public boolean isTrackSupported(int i10) {
            return this.f71479b[i10] == 4;
        }

        @Override // io.odeeo.internal.d.g
        public Bundle toBundle() {
            Bundle bundle = new Bundle();
            bundle.putBundle(a(0), this.f71478a.toBundle());
            bundle.putIntArray(a(1), this.f71479b);
            bundle.putInt(a(2), this.f71480c);
            bundle.putBooleanArray(a(3), this.f71481d);
            return bundle;
        }

        public static /* synthetic */ a a(Bundle bundle) {
            io.odeeo.internal.c0.k0 k0Var = (io.odeeo.internal.c0.k0) io.odeeo.internal.s0.c.fromNullableBundle(io.odeeo.internal.c0.k0.f70611d, bundle.getBundle(a(0)));
            io.odeeo.internal.s0.a.checkNotNull(k0Var);
            return new a(k0Var, (int[]) io.odeeo.internal.v0.o.firstNonNull(bundle.getIntArray(a(1)), new int[k0Var.f70612a]), bundle.getInt(a(2), -1), (boolean[]) io.odeeo.internal.v0.o.firstNonNull(bundle.getBooleanArray(a(3)), new boolean[k0Var.f70612a]));
        }

        public static String a(int i10) {
            return Integer.toString(i10, 36);
        }
    }

    public z0(List<a> list) {
        this.f71476a = h1.copyOf((Collection) list);
    }

    public static /* synthetic */ z0 a(Bundle bundle) {
        return new z0(io.odeeo.internal.s0.c.fromBundleNullableList(a.f71477e, bundle.getParcelableArrayList(a(0)), h1.of()));
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || z0.class != obj.getClass()) {
            return false;
        }
        return this.f71476a.equals(((z0) obj).f71476a);
    }

    public h1<a> getTrackGroupInfos() {
        return this.f71476a;
    }

    public int hashCode() {
        return this.f71476a.hashCode();
    }

    public boolean isTypeSelected(int i10) {
        for (int i11 = 0; i11 < this.f71476a.size(); i11++) {
            a aVar = this.f71476a.get(i11);
            if (aVar.isSelected() && aVar.getTrackType() == i10) {
                return true;
            }
        }
        return false;
    }

    public boolean isTypeSupportedOrEmpty(int i10) {
        boolean z10 = true;
        for (int i11 = 0; i11 < this.f71476a.size(); i11++) {
            if (this.f71476a.get(i11).f71480c == i10) {
                if (this.f71476a.get(i11).isSupported()) {
                    return true;
                }
                z10 = false;
            }
        }
        return z10;
    }

    @Override // io.odeeo.internal.d.g
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList(a(0), io.odeeo.internal.s0.c.toBundleArrayList(this.f71476a));
        return bundle;
    }

    public static String a(int i10) {
        return Integer.toString(i10, 36);
    }
}
