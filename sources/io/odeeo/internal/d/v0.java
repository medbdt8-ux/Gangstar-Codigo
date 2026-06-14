package io.odeeo.internal.d;

import android.os.Bundle;
import androidx.annotation.FloatRange;
import androidx.annotation.IntRange;
import androidx.annotation.Nullable;
import io.odeeo.internal.d.g;

/* JADX INFO: loaded from: classes10.dex */
public final class v0 extends o0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final g.a<v0> f71331d = new g.a() { // from class: za.p1
        @Override // io.odeeo.internal.d.g.a
        public final io.odeeo.internal.d.g fromBundle(Bundle bundle) {
            return io.odeeo.internal.d.v0.b(bundle);
        }
    };

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @IntRange(from = 1)
    public final int f71332b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f71333c;

    public v0(@IntRange(from = 1) int i10) {
        io.odeeo.internal.s0.a.checkArgument(i10 > 0, "maxStars must be a positive integer");
        this.f71332b = i10;
        this.f71333c = -1.0f;
    }

    public static String a(int i10) {
        return Integer.toString(i10, 36);
    }

    public static v0 b(Bundle bundle) {
        io.odeeo.internal.s0.a.checkArgument(bundle.getInt(a(0), -1) == 2);
        int i10 = bundle.getInt(a(1), 5);
        float f10 = bundle.getFloat(a(2), -1.0f);
        return f10 == -1.0f ? new v0(i10) : new v0(i10, f10);
    }

    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof v0)) {
            return false;
        }
        v0 v0Var = (v0) obj;
        return this.f71332b == v0Var.f71332b && this.f71333c == v0Var.f71333c;
    }

    @IntRange(from = 1)
    public int getMaxStars() {
        return this.f71332b;
    }

    public float getStarRating() {
        return this.f71333c;
    }

    public int hashCode() {
        return io.odeeo.internal.v0.p.hashCode(Integer.valueOf(this.f71332b), Float.valueOf(this.f71333c));
    }

    @Override // io.odeeo.internal.d.o0
    public boolean isRated() {
        return this.f71333c != -1.0f;
    }

    @Override // io.odeeo.internal.d.o0, io.odeeo.internal.d.g
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putInt(a(0), 2);
        bundle.putInt(a(1), this.f71332b);
        bundle.putFloat(a(2), this.f71333c);
        return bundle;
    }

    public v0(@IntRange(from = 1) int i10, @FloatRange(from = 0.0d) float f10) {
        boolean z10 = false;
        io.odeeo.internal.s0.a.checkArgument(i10 > 0, "maxStars must be a positive integer");
        if (f10 >= 0.0f && f10 <= i10) {
            z10 = true;
        }
        io.odeeo.internal.s0.a.checkArgument(z10, "starRating is out of range [0, maxStars]");
        this.f71332b = i10;
        this.f71333c = f10;
    }
}
