package io.odeeo.internal.d;

import android.os.Bundle;
import androidx.annotation.Nullable;
import io.odeeo.internal.d.g;

/* JADX INFO: loaded from: classes10.dex */
public final class v extends o0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final g.a<v> f71328d = new g.a() { // from class: za.o1
        @Override // io.odeeo.internal.d.g.a
        public final io.odeeo.internal.d.g fromBundle(Bundle bundle) {
            return io.odeeo.internal.d.v.b(bundle);
        }
    };

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f71329b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f71330c;

    public v() {
        this.f71329b = false;
        this.f71330c = false;
    }

    public static String a(int i10) {
        return Integer.toString(i10, 36);
    }

    public static v b(Bundle bundle) {
        io.odeeo.internal.s0.a.checkArgument(bundle.getInt(a(0), -1) == 0);
        return bundle.getBoolean(a(1), false) ? new v(bundle.getBoolean(a(2), false)) : new v();
    }

    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        return this.f71330c == vVar.f71330c && this.f71329b == vVar.f71329b;
    }

    public int hashCode() {
        return io.odeeo.internal.v0.p.hashCode(Boolean.valueOf(this.f71329b), Boolean.valueOf(this.f71330c));
    }

    public boolean isHeart() {
        return this.f71330c;
    }

    @Override // io.odeeo.internal.d.o0
    public boolean isRated() {
        return this.f71329b;
    }

    @Override // io.odeeo.internal.d.o0, io.odeeo.internal.d.g
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putInt(a(0), 0);
        bundle.putBoolean(a(1), this.f71329b);
        bundle.putBoolean(a(2), this.f71330c);
        return bundle;
    }

    public v(boolean z10) {
        this.f71329b = true;
        this.f71330c = z10;
    }
}
