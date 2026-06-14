package io.odeeo.internal.d;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class t0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final t0 f71289c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final t0 f71290d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final t0 f71291e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final t0 f71292f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final t0 f71293g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f71294a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f71295b;

    static {
        t0 t0Var = new t0(0L, 0L);
        f71289c = t0Var;
        f71290d = new t0(Long.MAX_VALUE, Long.MAX_VALUE);
        f71291e = new t0(Long.MAX_VALUE, 0L);
        f71292f = new t0(0L, Long.MAX_VALUE);
        f71293g = t0Var;
    }

    public t0(long j10, long j11) {
        io.odeeo.internal.s0.a.checkArgument(j10 >= 0);
        io.odeeo.internal.s0.a.checkArgument(j11 >= 0);
        this.f71294a = j10;
        this.f71295b = j11;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || t0.class != obj.getClass()) {
            return false;
        }
        t0 t0Var = (t0) obj;
        return this.f71294a == t0Var.f71294a && this.f71295b == t0Var.f71295b;
    }

    public int hashCode() {
        return (((int) this.f71294a) * 31) + ((int) this.f71295b);
    }

    public long resolveSeekPositionUs(long j10, long j11, long j12) {
        long j13 = this.f71294a;
        if (j13 == 0 && this.f71295b == 0) {
            return j10;
        }
        long jSubtractWithOverflowDefault = io.odeeo.internal.s0.g0.subtractWithOverflowDefault(j10, j13, Long.MIN_VALUE);
        long jAddWithOverflowDefault = io.odeeo.internal.s0.g0.addWithOverflowDefault(j10, this.f71295b, Long.MAX_VALUE);
        boolean z10 = false;
        boolean z11 = jSubtractWithOverflowDefault <= j11 && j11 <= jAddWithOverflowDefault;
        if (jSubtractWithOverflowDefault <= j12 && j12 <= jAddWithOverflowDefault) {
            z10 = true;
        }
        return (z11 && z10) ? Math.abs(j11 - j10) <= Math.abs(j12 - j10) ? j11 : j12 : z11 ? j11 : z10 ? j12 : jSubtractWithOverflowDefault;
    }
}
