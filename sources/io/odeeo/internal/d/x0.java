package io.odeeo.internal.d;

import android.os.Bundle;
import androidx.annotation.Nullable;
import io.odeeo.internal.d.g;

/* JADX INFO: loaded from: classes10.dex */
public final class x0 extends o0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final g.a<x0> f71346d = new g.a() { // from class: za.r1
        @Override // io.odeeo.internal.d.g.a
        public final io.odeeo.internal.d.g fromBundle(Bundle bundle) {
            return io.odeeo.internal.d.x0.b(bundle);
        }
    };

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f71347b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f71348c;

    public x0() {
        this.f71347b = false;
        this.f71348c = false;
    }

    public static String a(int i10) {
        return Integer.toString(i10, 36);
    }

    public static x0 b(Bundle bundle) {
        io.odeeo.internal.s0.a.checkArgument(bundle.getInt(a(0), -1) == 3);
        return bundle.getBoolean(a(1), false) ? new x0(bundle.getBoolean(a(2), false)) : new x0();
    }

    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof x0)) {
            return false;
        }
        x0 x0Var = (x0) obj;
        return this.f71348c == x0Var.f71348c && this.f71347b == x0Var.f71347b;
    }

    public int hashCode() {
        return io.odeeo.internal.v0.p.hashCode(Boolean.valueOf(this.f71347b), Boolean.valueOf(this.f71348c));
    }

    @Override // io.odeeo.internal.d.o0
    public boolean isRated() {
        return this.f71347b;
    }

    public boolean isThumbsUp() {
        return this.f71348c;
    }

    @Override // io.odeeo.internal.d.o0, io.odeeo.internal.d.g
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putInt(a(0), 3);
        bundle.putBoolean(a(1), this.f71347b);
        bundle.putBoolean(a(2), this.f71348c);
        return bundle;
    }

    public x0(boolean z10) {
        this.f71347b = true;
        this.f71348c = z10;
    }
}
