package io.odeeo.internal.d;

import android.os.Bundle;
import androidx.annotation.CheckResult;
import androidx.annotation.FloatRange;
import androidx.annotation.Nullable;
import com.ironsource.mediationsdk.logger.IronSourceError;
import io.odeeo.internal.d.g;

/* JADX INFO: loaded from: classes10.dex */
public final class k0 implements g {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final k0 f71059d = new k0(1.0f);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final g.a<k0> f71060e = new g.a() { // from class: za.g
        @Override // io.odeeo.internal.d.g.a
        public final io.odeeo.internal.d.g fromBundle(Bundle bundle) {
            return io.odeeo.internal.d.k0.a(bundle);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f71061a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f71062b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f71063c;

    public k0(float f10) {
        this(f10, 1.0f);
    }

    public static /* synthetic */ k0 a(Bundle bundle) {
        return new k0(bundle.getFloat(a(0), 1.0f), bundle.getFloat(a(1), 1.0f));
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || k0.class != obj.getClass()) {
            return false;
        }
        k0 k0Var = (k0) obj;
        return this.f71061a == k0Var.f71061a && this.f71062b == k0Var.f71062b;
    }

    public long getMediaTimeUsForPlayoutTimeMs(long j10) {
        return j10 * ((long) this.f71063c);
    }

    public int hashCode() {
        return ((Float.floatToRawIntBits(this.f71061a) + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31) + Float.floatToRawIntBits(this.f71062b);
    }

    @Override // io.odeeo.internal.d.g
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putFloat(a(0), this.f71061a);
        bundle.putFloat(a(1), this.f71062b);
        return bundle;
    }

    public String toString() {
        return io.odeeo.internal.s0.g0.formatInvariant("PlaybackParameters(speed=%.2f, pitch=%.2f)", Float.valueOf(this.f71061a), Float.valueOf(this.f71062b));
    }

    @CheckResult
    public k0 withSpeed(@FloatRange(from = 0.0d, fromInclusive = false) float f10) {
        return new k0(f10, this.f71062b);
    }

    public k0(@FloatRange(from = 0.0d, fromInclusive = false) float f10, @FloatRange(from = 0.0d, fromInclusive = false) float f11) {
        io.odeeo.internal.s0.a.checkArgument(f10 > 0.0f);
        io.odeeo.internal.s0.a.checkArgument(f11 > 0.0f);
        this.f71061a = f10;
        this.f71062b = f11;
        this.f71063c = Math.round(f10 * 1000.0f);
    }

    public static String a(int i10) {
        return Integer.toString(i10, 36);
    }
}
