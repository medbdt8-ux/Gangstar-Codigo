package com.google.android.exoplayer2;

import android.os.Bundle;
import androidx.annotation.FloatRange;
import androidx.annotation.IntRange;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.g;
import com.google.android.exoplayer2.util.Assertions;
import com.google.common.base.Objects;

/* JADX INFO: loaded from: classes5.dex */
public final class m3 extends g3 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final g.a f22997e = new g.a() { // from class: com.google.android.exoplayer2.l3
        @Override // com.google.android.exoplayer2.g.a
        public final g fromBundle(Bundle bundle) {
            return m3.e(bundle);
        }
    };

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f22998b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f22999c;

    public m3(@IntRange(from = 1) int i10) {
        Assertions.checkArgument(i10 > 0, "maxStars must be a positive integer");
        this.f22998b = i10;
        this.f22999c = -1.0f;
    }

    private static String c(int i10) {
        return Integer.toString(i10, 36);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static m3 e(Bundle bundle) {
        Assertions.checkArgument(bundle.getInt(c(0), -1) == 2);
        int i10 = bundle.getInt(c(1), 5);
        float f10 = bundle.getFloat(c(2), -1.0f);
        return f10 == -1.0f ? new m3(i10) : new m3(i10, f10);
    }

    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof m3)) {
            return false;
        }
        m3 m3Var = (m3) obj;
        return this.f22998b == m3Var.f22998b && this.f22999c == m3Var.f22999c;
    }

    @IntRange(from = 1)
    public int getMaxStars() {
        return this.f22998b;
    }

    public float getStarRating() {
        return this.f22999c;
    }

    public int hashCode() {
        return Objects.hashCode(Integer.valueOf(this.f22998b), Float.valueOf(this.f22999c));
    }

    @Override // com.google.android.exoplayer2.g3
    public boolean isRated() {
        return this.f22999c != -1.0f;
    }

    @Override // com.google.android.exoplayer2.g3, com.google.android.exoplayer2.g
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putInt(c(0), 2);
        bundle.putInt(c(1), this.f22998b);
        bundle.putFloat(c(2), this.f22999c);
        return bundle;
    }

    public m3(@IntRange(from = 1) int i10, @FloatRange(from = 0.0d) float f10) {
        boolean z10 = false;
        Assertions.checkArgument(i10 > 0, "maxStars must be a positive integer");
        if (f10 >= 0.0f && f10 <= i10) {
            z10 = true;
        }
        Assertions.checkArgument(z10, "starRating is out of range [0, maxStars]");
        this.f22998b = i10;
        this.f22999c = f10;
    }
}
