package io.odeeo.internal.t0;

import android.os.Bundle;
import androidx.annotation.FloatRange;
import androidx.annotation.IntRange;
import androidx.annotation.Nullable;
import com.vungle.ads.internal.protos.Sdk;
import io.odeeo.internal.d.g;

/* JADX INFO: loaded from: classes10.dex */
public final class m implements io.odeeo.internal.d.g {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final m f75232e = new m(0, 0);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final g.a<m> f75233f = new g.a() { // from class: bc.m
        @Override // io.odeeo.internal.d.g.a
        public final io.odeeo.internal.d.g fromBundle(Bundle bundle) {
            return io.odeeo.internal.t0.m.a(bundle);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @IntRange(from = 0)
    public final int f75234a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @IntRange(from = 0)
    public final int f75235b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @IntRange(from = 0, to = 359)
    public final int f75236c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @FloatRange(from = 0.0d, fromInclusive = false)
    public final float f75237d;

    public m(@IntRange(from = 0) int i10, @IntRange(from = 0) int i11) {
        this(i10, i11, 0, 1.0f);
    }

    public static /* synthetic */ m a(Bundle bundle) {
        return new m(bundle.getInt(a(0), 0), bundle.getInt(a(1), 0), bundle.getInt(a(2), 0), bundle.getFloat(a(3), 1.0f));
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return this.f75234a == mVar.f75234a && this.f75235b == mVar.f75235b && this.f75236c == mVar.f75236c && this.f75237d == mVar.f75237d;
    }

    public int hashCode() {
        return ((((((this.f75234a + Sdk.SDKError.Reason.AD_RESPONSE_TIMED_OUT_VALUE) * 31) + this.f75235b) * 31) + this.f75236c) * 31) + Float.floatToRawIntBits(this.f75237d);
    }

    @Override // io.odeeo.internal.d.g
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putInt(a(0), this.f75234a);
        bundle.putInt(a(1), this.f75235b);
        bundle.putInt(a(2), this.f75236c);
        bundle.putFloat(a(3), this.f75237d);
        return bundle;
    }

    public m(@IntRange(from = 0) int i10, @IntRange(from = 0) int i11, @IntRange(from = 0, to = 359) int i12, @FloatRange(from = 0.0d, fromInclusive = false) float f10) {
        this.f75234a = i10;
        this.f75235b = i11;
        this.f75236c = i12;
        this.f75237d = f10;
    }

    public static String a(int i10) {
        return Integer.toString(i10, 36);
    }
}
