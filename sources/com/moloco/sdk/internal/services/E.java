package com.moloco.sdk.internal.services;

import androidx.compose.runtime.internal.StabilityInferred;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 1)
public final class E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f49031a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f49032b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f49033c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f49034d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f49035e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f49036f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f49037g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f49038h;

    public E(int i10, float f10, int i11, float f11, float f12, int i12, float f13, float f14) {
        this.f49031a = i10;
        this.f49032b = f10;
        this.f49033c = i11;
        this.f49034d = f11;
        this.f49035e = f12;
        this.f49036f = i12;
        this.f49037g = f13;
        this.f49038h = f14;
    }

    public final int a() {
        return this.f49031a;
    }

    public final float b() {
        return this.f49032b;
    }

    public final int c() {
        return this.f49033c;
    }

    public final float d() {
        return this.f49034d;
    }

    public final float e() {
        return this.f49035e;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof E)) {
            return false;
        }
        E e10 = (E) obj;
        return this.f49031a == e10.f49031a && Float.compare(this.f49032b, e10.f49032b) == 0 && this.f49033c == e10.f49033c && Float.compare(this.f49034d, e10.f49034d) == 0 && Float.compare(this.f49035e, e10.f49035e) == 0 && this.f49036f == e10.f49036f && Float.compare(this.f49037g, e10.f49037g) == 0 && Float.compare(this.f49038h, e10.f49038h) == 0;
    }

    public final int f() {
        return this.f49036f;
    }

    public final float g() {
        return this.f49037g;
    }

    public final float h() {
        return this.f49038h;
    }

    public int hashCode() {
        return (((((((((((((Integer.hashCode(this.f49031a) * 31) + Float.hashCode(this.f49032b)) * 31) + Integer.hashCode(this.f49033c)) * 31) + Float.hashCode(this.f49034d)) * 31) + Float.hashCode(this.f49035e)) * 31) + Integer.hashCode(this.f49036f)) * 31) + Float.hashCode(this.f49037g)) * 31) + Float.hashCode(this.f49038h);
    }

    public final float i() {
        return this.f49035e;
    }

    public final int j() {
        return this.f49036f;
    }

    public final float k() {
        return this.f49034d;
    }

    public final int l() {
        return this.f49033c;
    }

    public final float m() {
        return this.f49032b;
    }

    public final int n() {
        return this.f49031a;
    }

    public final float o() {
        return this.f49037g;
    }

    public final float p() {
        return this.f49038h;
    }

    @NotNull
    public String toString() {
        return "ScreenInfo(screenWidthPx=" + this.f49031a + ", screenWidthDp=" + this.f49032b + ", screenHeightPx=" + this.f49033c + ", screenHeightDp=" + this.f49034d + ", density=" + this.f49035e + ", dpi=" + this.f49036f + ", xdpi=" + this.f49037g + ", ydpi=" + this.f49038h + ')';
    }

    @NotNull
    public final E a(int i10, float f10, int i11, float f11, float f12, int i12, float f13, float f14) {
        return new E(i10, f10, i11, f11, f12, i12, f13, f14);
    }
}
