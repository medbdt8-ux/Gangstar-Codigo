package com.moloco.sdk.internal.services.bidtoken.providers;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 1)
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f49187a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f49188b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f49189c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f49190d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f49191e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f49192f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f49193g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f49194h;

    public p(@NotNull String sessionId, long j10, long j11, int i10, int i11, int i12, int i13, int i14) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        this.f49187a = sessionId;
        this.f49188b = j10;
        this.f49189c = j11;
        this.f49190d = i10;
        this.f49191e = i11;
        this.f49192f = i12;
        this.f49193g = i13;
        this.f49194h = i14;
    }

    @NotNull
    public final String a() {
        return this.f49187a;
    }

    public final long b() {
        return this.f49188b;
    }

    public final long c() {
        return this.f49189c;
    }

    public final int d() {
        return this.f49190d;
    }

    public final int e() {
        return this.f49191e;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return Intrinsics.areEqual(this.f49187a, pVar.f49187a) && this.f49188b == pVar.f49188b && this.f49189c == pVar.f49189c && this.f49190d == pVar.f49190d && this.f49191e == pVar.f49191e && this.f49192f == pVar.f49192f && this.f49193g == pVar.f49193g && this.f49194h == pVar.f49194h;
    }

    public final int f() {
        return this.f49192f;
    }

    public final int g() {
        return this.f49193g;
    }

    public final int h() {
        return this.f49194h;
    }

    public int hashCode() {
        return (((((((((((((this.f49187a.hashCode() * 31) + Long.hashCode(this.f49188b)) * 31) + Long.hashCode(this.f49189c)) * 31) + Integer.hashCode(this.f49190d)) * 31) + Integer.hashCode(this.f49191e)) * 31) + Integer.hashCode(this.f49192f)) * 31) + Integer.hashCode(this.f49193g)) * 31) + Integer.hashCode(this.f49194h);
    }

    public final int i() {
        return this.f49190d;
    }

    public final int j() {
        return this.f49193g;
    }

    public final long k() {
        return this.f49189c;
    }

    public final int l() {
        return this.f49191e;
    }

    public final int m() {
        return this.f49192f;
    }

    public final int n() {
        return this.f49194h;
    }

    @NotNull
    public final String o() {
        return this.f49187a;
    }

    public final long p() {
        return this.f49188b;
    }

    public final boolean q() {
        return this.f49187a.length() > 0;
    }

    @NotNull
    public String toString() {
        return "IlrdSignal(sessionId=" + this.f49187a + ", sessionStartTs=" + this.f49188b + ", lastImpressionTs=" + this.f49189c + ", bannerImpressionCount=" + this.f49190d + ", mrecImpressionCount=" + this.f49191e + ", nativeImpressionCount=" + this.f49192f + ", interstitialImpressionCount=" + this.f49193g + ", rewardedImpressionCount=" + this.f49194h + ')';
    }

    @NotNull
    public final p a(@NotNull String sessionId, long j10, long j11, int i10, int i11, int i12, int i13, int i14) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        return new p(sessionId, j10, j11, i10, i11, i12, i13, i14);
    }
}
