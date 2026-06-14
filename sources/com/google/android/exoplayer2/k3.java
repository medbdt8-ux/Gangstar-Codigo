package com.google.android.exoplayer2;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;

/* JADX INFO: loaded from: classes5.dex */
public final class k3 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final k3 f22979c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final k3 f22980d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final k3 f22981e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final k3 f22982f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final k3 f22983g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f22984a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f22985b;

    static {
        k3 k3Var = new k3(0L, 0L);
        f22979c = k3Var;
        f22980d = new k3(Long.MAX_VALUE, Long.MAX_VALUE);
        f22981e = new k3(Long.MAX_VALUE, 0L);
        f22982f = new k3(0L, Long.MAX_VALUE);
        f22983g = k3Var;
    }

    public k3(long j10, long j11) {
        Assertions.checkArgument(j10 >= 0);
        Assertions.checkArgument(j11 >= 0);
        this.f22984a = j10;
        this.f22985b = j11;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || k3.class != obj.getClass()) {
            return false;
        }
        k3 k3Var = (k3) obj;
        return this.f22984a == k3Var.f22984a && this.f22985b == k3Var.f22985b;
    }

    public int hashCode() {
        return (((int) this.f22984a) * 31) + ((int) this.f22985b);
    }

    public long resolveSeekPositionUs(long j10, long j11, long j12) {
        long j13 = this.f22984a;
        if (j13 == 0 && this.f22985b == 0) {
            return j10;
        }
        long jSubtractWithOverflowDefault = Util.subtractWithOverflowDefault(j10, j13, Long.MIN_VALUE);
        long jAddWithOverflowDefault = Util.addWithOverflowDefault(j10, this.f22985b, Long.MAX_VALUE);
        boolean z10 = false;
        boolean z11 = jSubtractWithOverflowDefault <= j11 && j11 <= jAddWithOverflowDefault;
        if (jSubtractWithOverflowDefault <= j12 && j12 <= jAddWithOverflowDefault) {
            z10 = true;
        }
        return (z11 && z10) ? Math.abs(j11 - j10) <= Math.abs(j12 - j10) ? j11 : j12 : z11 ? j11 : z10 ? j12 : jSubtractWithOverflowDefault;
    }
}
