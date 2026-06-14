package com.google.android.exoplayer2;

import android.os.Bundle;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.g;
import com.google.android.exoplayer2.util.Assertions;
import com.google.common.base.Objects;

/* JADX INFO: loaded from: classes5.dex */
public final class q3 extends g3 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final g.a f23522e = new g.a() { // from class: com.google.android.exoplayer2.p3
        @Override // com.google.android.exoplayer2.g.a
        public final g fromBundle(Bundle bundle) {
            return q3.e(bundle);
        }
    };

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f23523b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f23524c;

    public q3() {
        this.f23523b = false;
        this.f23524c = false;
    }

    private static String c(int i10) {
        return Integer.toString(i10, 36);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static q3 e(Bundle bundle) {
        Assertions.checkArgument(bundle.getInt(c(0), -1) == 3);
        return bundle.getBoolean(c(1), false) ? new q3(bundle.getBoolean(c(2), false)) : new q3();
    }

    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof q3)) {
            return false;
        }
        q3 q3Var = (q3) obj;
        return this.f23524c == q3Var.f23524c && this.f23523b == q3Var.f23523b;
    }

    public int hashCode() {
        return Objects.hashCode(Boolean.valueOf(this.f23523b), Boolean.valueOf(this.f23524c));
    }

    @Override // com.google.android.exoplayer2.g3
    public boolean isRated() {
        return this.f23523b;
    }

    public boolean isThumbsUp() {
        return this.f23524c;
    }

    @Override // com.google.android.exoplayer2.g3, com.google.android.exoplayer2.g
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putInt(c(0), 3);
        bundle.putBoolean(c(1), this.f23523b);
        bundle.putBoolean(c(2), this.f23524c);
        return bundle;
    }

    public q3(boolean z10) {
        this.f23523b = true;
        this.f23524c = z10;
    }
}
