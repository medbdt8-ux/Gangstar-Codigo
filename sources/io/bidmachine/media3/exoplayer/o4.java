package io.bidmachine.media3.exoplayer;

import androidx.annotation.Nullable;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Util;

/* JADX INFO: loaded from: classes9.dex */
public final class o4 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final o4 f60159c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final o4 f60160d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final o4 f60161e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final o4 f60162f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final o4 f60163g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f60164a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f60165b;

    static {
        o4 o4Var = new o4(0L, 0L);
        f60159c = o4Var;
        f60160d = new o4(Long.MAX_VALUE, Long.MAX_VALUE);
        f60161e = new o4(Long.MAX_VALUE, 0L);
        f60162f = new o4(0L, Long.MAX_VALUE);
        f60163g = o4Var;
    }

    public o4(long j10, long j11) {
        Assertions.checkArgument(j10 >= 0);
        Assertions.checkArgument(j11 >= 0);
        this.f60164a = j10;
        this.f60165b = j11;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || o4.class != obj.getClass()) {
            return false;
        }
        o4 o4Var = (o4) obj;
        return this.f60164a == o4Var.f60164a && this.f60165b == o4Var.f60165b;
    }

    public int hashCode() {
        return (((int) this.f60164a) * 31) + ((int) this.f60165b);
    }

    public long resolveSeekPositionUs(long j10, long j11, long j12) {
        long j13 = this.f60164a;
        if (j13 == 0 && this.f60165b == 0) {
            return j10;
        }
        long jSubtractWithOverflowDefault = Util.subtractWithOverflowDefault(j10, j13, Long.MIN_VALUE);
        long jAddWithOverflowDefault = Util.addWithOverflowDefault(j10, this.f60165b, Long.MAX_VALUE);
        boolean z10 = false;
        boolean z11 = jSubtractWithOverflowDefault <= j11 && j11 <= jAddWithOverflowDefault;
        if (jSubtractWithOverflowDefault <= j12 && j12 <= jAddWithOverflowDefault) {
            z10 = true;
        }
        return (z11 && z10) ? Math.abs(j11 - j10) <= Math.abs(j12 - j10) ? j11 : j12 : z11 ? j11 : z10 ? j12 : jSubtractWithOverflowDefault;
    }
}
