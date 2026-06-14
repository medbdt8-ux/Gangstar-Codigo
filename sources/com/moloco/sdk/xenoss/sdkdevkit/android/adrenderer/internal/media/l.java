package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media;

import androidx.compose.runtime.internal.StabilityInferred;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 1)
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f50174a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f50175b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final double f50176c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f50177d;

    public l(int i10, boolean z10, double d10, int i11) {
        this.f50174a = i10;
        this.f50175b = z10;
        this.f50176c = d10;
        this.f50177d = i11;
    }

    public final int a() {
        return this.f50174a;
    }

    public final boolean b() {
        return this.f50175b;
    }

    public final double c() {
        return this.f50176c;
    }

    public final int d() {
        return this.f50177d;
    }

    public final int e() {
        return this.f50174a;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return this.f50174a == lVar.f50174a && this.f50175b == lVar.f50175b && Double.compare(this.f50176c, lVar.f50176c) == 0 && this.f50177d == lVar.f50177d;
    }

    public final int f() {
        return this.f50177d;
    }

    public final double g() {
        return this.f50176c;
    }

    public final boolean h() {
        return this.f50175b;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.f50174a) * 31) + Boolean.hashCode(this.f50175b)) * 31) + Double.hashCode(this.f50176c)) * 31) + Integer.hashCode(this.f50177d);
    }

    @NotNull
    public String toString() {
        return "MediaConfig(chunkSize=" + this.f50174a + ", isStreamingEnabled=" + this.f50175b + ", minStreamingPlayableDurationOnTimeoutSecs=" + this.f50176c + ", mediaCacheDiskCleanUpLimit=" + this.f50177d + ')';
    }

    @NotNull
    public final l a(int i10, boolean z10, double d10, int i11) {
        return new l(i10, z10, d10, i11);
    }

    public static /* synthetic */ l a(l lVar, int i10, boolean z10, double d10, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = lVar.f50174a;
        }
        if ((i12 & 2) != 0) {
            z10 = lVar.f50175b;
        }
        boolean z11 = z10;
        if ((i12 & 4) != 0) {
            d10 = lVar.f50176c;
        }
        double d11 = d10;
        if ((i12 & 8) != 0) {
            i11 = lVar.f50177d;
        }
        return lVar.a(i10, z11, d11, i11);
    }
}
