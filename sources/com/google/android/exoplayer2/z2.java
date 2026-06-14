package com.google.android.exoplayer2;

import android.os.Bundle;
import androidx.annotation.CheckResult;
import androidx.annotation.FloatRange;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.g;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import com.ironsource.mediationsdk.logger.IronSourceError;

/* JADX INFO: loaded from: classes5.dex */
public final class z2 implements g {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final z2 f25654e = new z2(1.0f);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final g.a f25655f = new g.a() { // from class: com.google.android.exoplayer2.y2
        @Override // com.google.android.exoplayer2.g.a
        public final g fromBundle(Bundle bundle) {
            return z2.c(bundle);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f25656a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f25657b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f25658c;

    public z2(float f10) {
        this(f10, 1.0f);
    }

    private static String b(int i10) {
        return Integer.toString(i10, 36);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ z2 c(Bundle bundle) {
        return new z2(bundle.getFloat(b(0), 1.0f), bundle.getFloat(b(1), 1.0f));
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || z2.class != obj.getClass()) {
            return false;
        }
        z2 z2Var = (z2) obj;
        return this.f25656a == z2Var.f25656a && this.f25657b == z2Var.f25657b;
    }

    public long getMediaTimeUsForPlayoutTimeMs(long j10) {
        return j10 * ((long) this.f25658c);
    }

    public int hashCode() {
        return ((IronSourceError.ERROR_NON_EXISTENT_INSTANCE + Float.floatToRawIntBits(this.f25656a)) * 31) + Float.floatToRawIntBits(this.f25657b);
    }

    @Override // com.google.android.exoplayer2.g
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putFloat(b(0), this.f25656a);
        bundle.putFloat(b(1), this.f25657b);
        return bundle;
    }

    public String toString() {
        return Util.formatInvariant("PlaybackParameters(speed=%.2f, pitch=%.2f)", Float.valueOf(this.f25656a), Float.valueOf(this.f25657b));
    }

    @CheckResult
    public z2 withSpeed(@FloatRange(from = 0.0d, fromInclusive = false) float f10) {
        return new z2(f10, this.f25657b);
    }

    public z2(@FloatRange(from = 0.0d, fromInclusive = false) float f10, @FloatRange(from = 0.0d, fromInclusive = false) float f11) {
        Assertions.checkArgument(f10 > 0.0f);
        Assertions.checkArgument(f11 > 0.0f);
        this.f25656a = f10;
        this.f25657b = f11;
        this.f25658c = Math.round(f10 * 1000.0f);
    }
}
