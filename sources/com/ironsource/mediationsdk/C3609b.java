package com.ironsource.mediationsdk;

import com.ironsource.mediationsdk.u;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.mediationsdk.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
final class C3609b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final u.d f37825a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f37826b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f37827c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f37828d;

    public C3609b(@NotNull u.d sdkState, boolean z10, boolean z11, boolean z12) {
        Intrinsics.checkNotNullParameter(sdkState, "sdkState");
        this.f37825a = sdkState;
        this.f37826b = z10;
        this.f37827c = z11;
        this.f37828d = z12;
    }

    @NotNull
    public final u.d a() {
        return this.f37825a;
    }

    public final boolean b() {
        return this.f37826b;
    }

    public final boolean c() {
        return this.f37827c;
    }

    public final boolean d() {
        return this.f37828d;
    }

    @NotNull
    public final u.d e() {
        return this.f37825a;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3609b)) {
            return false;
        }
        C3609b c3609b = (C3609b) obj;
        return this.f37825a == c3609b.f37825a && this.f37826b == c3609b.f37826b && this.f37827c == c3609b.f37827c && this.f37828d == c3609b.f37828d;
    }

    public final boolean f() {
        return this.f37828d;
    }

    public final boolean g() {
        return this.f37827c;
    }

    public final boolean h() {
        return this.f37826b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v2 */
    public int hashCode() {
        int iHashCode = this.f37825a.hashCode() * 31;
        boolean z10 = this.f37826b;
        ?? r12 = z10;
        if (z10) {
            r12 = 1;
        }
        int i10 = (iHashCode + r12) * 31;
        boolean z11 = this.f37827c;
        ?? r13 = z11;
        if (z11) {
            r13 = 1;
        }
        int i11 = (i10 + r13) * 31;
        boolean z12 = this.f37828d;
        return i11 + (z12 ? 1 : z12);
    }

    @NotNull
    public String toString() {
        return "AdUnitInitStateInfo(sdkState=" + this.f37825a + ", isRetryForMoreThan15Secs=" + this.f37826b + ", isDemandOnlyInitRequested=" + this.f37827c + ", isAdUnitInitRequested=" + this.f37828d + ")";
    }

    @NotNull
    public final C3609b a(@NotNull u.d sdkState, boolean z10, boolean z11, boolean z12) {
        Intrinsics.checkNotNullParameter(sdkState, "sdkState");
        return new C3609b(sdkState, z10, z11, z12);
    }

    public static /* synthetic */ C3609b a(C3609b c3609b, u.d dVar, boolean z10, boolean z11, boolean z12, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            dVar = c3609b.f37825a;
        }
        if ((i10 & 2) != 0) {
            z10 = c3609b.f37826b;
        }
        if ((i10 & 4) != 0) {
            z11 = c3609b.f37827c;
        }
        if ((i10 & 8) != 0) {
            z12 = c3609b.f37828d;
        }
        return c3609b.a(dVar, z10, z11, z12);
    }
}
