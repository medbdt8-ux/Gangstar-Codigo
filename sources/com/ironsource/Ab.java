package com.ironsource;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class Ab {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final EnumC3602m9 f34416a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final String f34417b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f34418c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f34419d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f34420e;

    public Ab(@NotNull EnumC3602m9 instanceType, @NotNull String adSourceNameForEvents, long j10, boolean z10, boolean z11) {
        Intrinsics.checkNotNullParameter(instanceType, "instanceType");
        Intrinsics.checkNotNullParameter(adSourceNameForEvents, "adSourceNameForEvents");
        this.f34416a = instanceType;
        this.f34417b = adSourceNameForEvents;
        this.f34418c = j10;
        this.f34419d = z10;
        this.f34420e = z11;
    }

    @NotNull
    public final EnumC3602m9 a() {
        return this.f34416a;
    }

    @NotNull
    public final String b() {
        return this.f34417b;
    }

    public final long c() {
        return this.f34418c;
    }

    public final boolean d() {
        return this.f34419d;
    }

    public final boolean e() {
        return this.f34420e;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Ab)) {
            return false;
        }
        Ab ab2 = (Ab) obj;
        return this.f34416a == ab2.f34416a && Intrinsics.areEqual(this.f34417b, ab2.f34417b) && this.f34418c == ab2.f34418c && this.f34419d == ab2.f34419d && this.f34420e == ab2.f34420e;
    }

    @NotNull
    public final String f() {
        return this.f34417b;
    }

    @NotNull
    public final EnumC3602m9 g() {
        return this.f34416a;
    }

    public final long h() {
        return this.f34418c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v5, types: [int] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v2 */
    public int hashCode() {
        int iHashCode = ((((this.f34416a.hashCode() * 31) + this.f34417b.hashCode()) * 31) + Long.hashCode(this.f34418c)) * 31;
        boolean z10 = this.f34419d;
        ?? r12 = z10;
        if (z10) {
            r12 = 1;
        }
        int i10 = (iHashCode + r12) * 31;
        boolean z11 = this.f34420e;
        return i10 + (z11 ? 1 : z11);
    }

    public final boolean i() {
        return this.f34420e;
    }

    public final boolean j() {
        return this.f34419d;
    }

    @NotNull
    public String toString() {
        return "LoadTaskConfig(instanceType=" + this.f34416a + ", adSourceNameForEvents=" + this.f34417b + ", loadTimeoutInMills=" + this.f34418c + ", isOneFlow=" + this.f34419d + ", isMultipleAdObjects=" + this.f34420e + ")";
    }

    @NotNull
    public final Ab a(@NotNull EnumC3602m9 instanceType, @NotNull String adSourceNameForEvents, long j10, boolean z10, boolean z11) {
        Intrinsics.checkNotNullParameter(instanceType, "instanceType");
        Intrinsics.checkNotNullParameter(adSourceNameForEvents, "adSourceNameForEvents");
        return new Ab(instanceType, adSourceNameForEvents, j10, z10, z11);
    }

    public static /* synthetic */ Ab a(Ab ab2, EnumC3602m9 enumC3602m9, String str, long j10, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            enumC3602m9 = ab2.f34416a;
        }
        if ((i10 & 2) != 0) {
            str = ab2.f34417b;
        }
        String str2 = str;
        if ((i10 & 4) != 0) {
            j10 = ab2.f34418c;
        }
        long j11 = j10;
        if ((i10 & 8) != 0) {
            z10 = ab2.f34419d;
        }
        boolean z12 = z10;
        if ((i10 & 16) != 0) {
            z11 = ab2.f34420e;
        }
        return ab2.a(enumC3602m9, str2, j11, z12, z11);
    }

    public /* synthetic */ Ab(EnumC3602m9 enumC3602m9, String str, long j10, boolean z10, boolean z11, int i10, kotlin.jvm.internal.l lVar) {
        this(enumC3602m9, str, j10, z10, (i10 & 16) != 0 ? true : z11);
    }
}
