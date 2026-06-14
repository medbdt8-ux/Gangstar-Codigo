package com.ironsource;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class Fa {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f34918a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f34919b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f34920c;

    public Fa(long j10, long j11, boolean z10) {
        this.f34918a = j10;
        this.f34919b = j11;
        this.f34920c = z10;
    }

    public final long a() {
        return this.f34918a;
    }

    public final long b() {
        return this.f34919b;
    }

    public final boolean c() {
        return this.f34920c;
    }

    public final long d() {
        return this.f34918a;
    }

    public final long e() {
        return this.f34919b;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Fa)) {
            return false;
        }
        Fa fa2 = (Fa) obj;
        return this.f34918a == fa2.f34918a && this.f34919b == fa2.f34919b && this.f34920c == fa2.f34920c;
    }

    public final boolean f() {
        return this.f34920c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    public int hashCode() {
        int iHashCode = ((Long.hashCode(this.f34918a) * 31) + Long.hashCode(this.f34919b)) * 31;
        boolean z10 = this.f34920c;
        ?? r12 = z10;
        if (z10) {
            r12 = 1;
        }
        return iHashCode + r12;
    }

    @NotNull
    public String toString() {
        return "LevelPlayBannerReloadAdUnitStrategyConfig(refreshInterval=" + this.f34918a + ", visibilityCheckerInterval=" + this.f34919b + ", isAutoRefreshEnabled=" + this.f34920c + ")";
    }

    @NotNull
    public final Fa a(long j10, long j11, boolean z10) {
        return new Fa(j10, j11, z10);
    }

    public static /* synthetic */ Fa a(Fa fa2, long j10, long j11, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = fa2.f34918a;
        }
        long j12 = j10;
        if ((i10 & 2) != 0) {
            j11 = fa2.f34919b;
        }
        long j13 = j11;
        if ((i10 & 4) != 0) {
            z10 = fa2.f34920c;
        }
        return fa2.a(j12, j13, z10);
    }
}
