package io.bidmachine.media3.exoplayer;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class l4 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final l4 f59962c = new l4(0, false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f59963a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f59964b;

    public l4(boolean z10) {
        this.f59963a = 0;
        this.f59964b = z10;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || l4.class != obj.getClass()) {
            return false;
        }
        l4 l4Var = (l4) obj;
        return this.f59963a == l4Var.f59963a && this.f59964b == l4Var.f59964b;
    }

    public int hashCode() {
        return (this.f59963a << 1) + (this.f59964b ? 1 : 0);
    }

    public l4(int i10, boolean z10) {
        this.f59963a = i10;
        this.f59964b = z10;
    }
}
