package com.ironsource;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class Pc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f35611a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f35612b;

    /* JADX WARN: Multi-variable type inference failed */
    public Pc() {
        this(false, 0 == true ? 1 : 0, 3, null);
    }

    public final boolean a() {
        return this.f35611a;
    }

    public final int b() {
        return this.f35612b;
    }

    public final int c() {
        return this.f35612b;
    }

    public final boolean d() {
        return this.f35611a;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Pc)) {
            return false;
        }
        Pc pc2 = (Pc) obj;
        return this.f35611a == pc2.f35611a && this.f35612b == pc2.f35612b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    public int hashCode() {
        boolean z10 = this.f35611a;
        ?? r02 = z10;
        if (z10) {
            r02 = 1;
        }
        return (r02 * 31) + Integer.hashCode(this.f35612b);
    }

    @NotNull
    public String toString() {
        return "OpenUrlConfigurations(isImmersive=" + this.f35611a + ", flags=" + this.f35612b + ")";
    }

    public Pc(boolean z10, int i10) {
        this.f35611a = z10;
        this.f35612b = i10;
    }

    @NotNull
    public final Pc a(boolean z10, int i10) {
        return new Pc(z10, i10);
    }

    public static /* synthetic */ Pc a(Pc pc2, boolean z10, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z10 = pc2.f35611a;
        }
        if ((i11 & 2) != 0) {
            i10 = pc2.f35612b;
        }
        return pc2.a(z10, i10);
    }

    public /* synthetic */ Pc(boolean z10, int i10, int i11, kotlin.jvm.internal.l lVar) {
        this((i11 & 1) != 0 ? false : z10, (i11 & 2) != 0 ? 805306368 : i10);
    }
}
