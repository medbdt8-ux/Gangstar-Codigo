package com.moloco.sdk.internal.services;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 1)
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f49480a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f49481b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f49482c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f49483d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f49484e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f49485f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f49486g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f49487h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f49488i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f49489j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long f49490k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f49491l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f49492m;

    public x(@NotNull String manufacturer, @NotNull String model, @NotNull String hwVersion, boolean z10, @NotNull String os, @NotNull String osVersion, int i10, @NotNull String language, @NotNull String mobileCarrier, float f10, long j10, @NotNull String hardware, @NotNull String brand) {
        Intrinsics.checkNotNullParameter(manufacturer, "manufacturer");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(hwVersion, "hwVersion");
        Intrinsics.checkNotNullParameter(os, "os");
        Intrinsics.checkNotNullParameter(osVersion, "osVersion");
        Intrinsics.checkNotNullParameter(language, "language");
        Intrinsics.checkNotNullParameter(mobileCarrier, "mobileCarrier");
        Intrinsics.checkNotNullParameter(hardware, "hardware");
        Intrinsics.checkNotNullParameter(brand, "brand");
        this.f49480a = manufacturer;
        this.f49481b = model;
        this.f49482c = hwVersion;
        this.f49483d = z10;
        this.f49484e = os;
        this.f49485f = osVersion;
        this.f49486g = i10;
        this.f49487h = language;
        this.f49488i = mobileCarrier;
        this.f49489j = f10;
        this.f49490k = j10;
        this.f49491l = hardware;
        this.f49492m = brand;
    }

    @NotNull
    public final String a() {
        return this.f49480a;
    }

    public final float b() {
        return this.f49489j;
    }

    public final long c() {
        return this.f49490k;
    }

    @NotNull
    public final String d() {
        return this.f49491l;
    }

    @NotNull
    public final String e() {
        return this.f49492m;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x)) {
            return false;
        }
        x xVar = (x) obj;
        return Intrinsics.areEqual(this.f49480a, xVar.f49480a) && Intrinsics.areEqual(this.f49481b, xVar.f49481b) && Intrinsics.areEqual(this.f49482c, xVar.f49482c) && this.f49483d == xVar.f49483d && Intrinsics.areEqual(this.f49484e, xVar.f49484e) && Intrinsics.areEqual(this.f49485f, xVar.f49485f) && this.f49486g == xVar.f49486g && Intrinsics.areEqual(this.f49487h, xVar.f49487h) && Intrinsics.areEqual(this.f49488i, xVar.f49488i) && Float.compare(this.f49489j, xVar.f49489j) == 0 && this.f49490k == xVar.f49490k && Intrinsics.areEqual(this.f49491l, xVar.f49491l) && Intrinsics.areEqual(this.f49492m, xVar.f49492m);
    }

    @NotNull
    public final String f() {
        return this.f49481b;
    }

    @NotNull
    public final String g() {
        return this.f49482c;
    }

    public final boolean h() {
        return this.f49483d;
    }

    public int hashCode() {
        return (((((((((((((((((((((((this.f49480a.hashCode() * 31) + this.f49481b.hashCode()) * 31) + this.f49482c.hashCode()) * 31) + Boolean.hashCode(this.f49483d)) * 31) + this.f49484e.hashCode()) * 31) + this.f49485f.hashCode()) * 31) + Integer.hashCode(this.f49486g)) * 31) + this.f49487h.hashCode()) * 31) + this.f49488i.hashCode()) * 31) + Float.hashCode(this.f49489j)) * 31) + Long.hashCode(this.f49490k)) * 31) + this.f49491l.hashCode()) * 31) + this.f49492m.hashCode();
    }

    @NotNull
    public final String i() {
        return this.f49484e;
    }

    @NotNull
    public final String j() {
        return this.f49485f;
    }

    public final int k() {
        return this.f49486g;
    }

    @NotNull
    public final String l() {
        return this.f49487h;
    }

    @NotNull
    public final String m() {
        return this.f49488i;
    }

    public final int n() {
        return this.f49486g;
    }

    @NotNull
    public final String o() {
        return this.f49492m;
    }

    public final long p() {
        return this.f49490k;
    }

    @NotNull
    public final String q() {
        return this.f49491l;
    }

    @NotNull
    public final String r() {
        return this.f49482c;
    }

    @NotNull
    public final String s() {
        return this.f49487h;
    }

    @NotNull
    public final String t() {
        return this.f49480a;
    }

    @NotNull
    public String toString() {
        return "DeviceInfo(manufacturer=" + this.f49480a + ", model=" + this.f49481b + ", hwVersion=" + this.f49482c + ", isTablet=" + this.f49483d + ", os=" + this.f49484e + ", osVersion=" + this.f49485f + ", apiLevel=" + this.f49486g + ", language=" + this.f49487h + ", mobileCarrier=" + this.f49488i + ", screenDensity=" + this.f49489j + ", dbtMs=" + this.f49490k + ", hardware=" + this.f49491l + ", brand=" + this.f49492m + ')';
    }

    @NotNull
    public final String u() {
        return this.f49488i;
    }

    @NotNull
    public final String v() {
        return this.f49481b;
    }

    @NotNull
    public final String w() {
        return this.f49484e;
    }

    @NotNull
    public final String x() {
        return this.f49485f;
    }

    public final float y() {
        return this.f49489j;
    }

    public final boolean z() {
        return this.f49483d;
    }

    @NotNull
    public final x a(@NotNull String manufacturer, @NotNull String model, @NotNull String hwVersion, boolean z10, @NotNull String os, @NotNull String osVersion, int i10, @NotNull String language, @NotNull String mobileCarrier, float f10, long j10, @NotNull String hardware, @NotNull String brand) {
        Intrinsics.checkNotNullParameter(manufacturer, "manufacturer");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(hwVersion, "hwVersion");
        Intrinsics.checkNotNullParameter(os, "os");
        Intrinsics.checkNotNullParameter(osVersion, "osVersion");
        Intrinsics.checkNotNullParameter(language, "language");
        Intrinsics.checkNotNullParameter(mobileCarrier, "mobileCarrier");
        Intrinsics.checkNotNullParameter(hardware, "hardware");
        Intrinsics.checkNotNullParameter(brand, "brand");
        return new x(manufacturer, model, hwVersion, z10, os, osVersion, i10, language, mobileCarrier, f10, j10, hardware, brand);
    }
}
