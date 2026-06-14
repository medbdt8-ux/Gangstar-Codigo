package com.google.android.exoplayer2;

import android.os.Bundle;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.g;
import com.google.android.exoplayer2.util.Assertions;
import com.google.common.base.Objects;

/* JADX INFO: loaded from: classes5.dex */
public final class f2 extends g3 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final g.a f22911e = new g.a() { // from class: com.google.android.exoplayer2.e2
        @Override // com.google.android.exoplayer2.g.a
        public final g fromBundle(Bundle bundle) {
            return f2.e(bundle);
        }
    };

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f22912b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f22913c;

    public f2() {
        this.f22912b = false;
        this.f22913c = false;
    }

    private static String c(int i10) {
        return Integer.toString(i10, 36);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static f2 e(Bundle bundle) {
        Assertions.checkArgument(bundle.getInt(c(0), -1) == 0);
        return bundle.getBoolean(c(1), false) ? new f2(bundle.getBoolean(c(2), false)) : new f2();
    }

    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof f2)) {
            return false;
        }
        f2 f2Var = (f2) obj;
        return this.f22913c == f2Var.f22913c && this.f22912b == f2Var.f22912b;
    }

    public int hashCode() {
        return Objects.hashCode(Boolean.valueOf(this.f22912b), Boolean.valueOf(this.f22913c));
    }

    public boolean isHeart() {
        return this.f22913c;
    }

    @Override // com.google.android.exoplayer2.g3
    public boolean isRated() {
        return this.f22912b;
    }

    @Override // com.google.android.exoplayer2.g3, com.google.android.exoplayer2.g
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putInt(c(0), 0);
        bundle.putBoolean(c(1), this.f22912b);
        bundle.putBoolean(c(2), this.f22913c);
        return bundle;
    }

    public f2(boolean z10) {
        this.f22912b = true;
        this.f22913c = z10;
    }
}
