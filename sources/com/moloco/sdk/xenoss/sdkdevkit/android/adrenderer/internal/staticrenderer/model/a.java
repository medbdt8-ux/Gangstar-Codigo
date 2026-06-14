package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.staticrenderer.model;

import androidx.compose.runtime.internal.StabilityInferred;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 1)
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f50485a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f50486b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f50487c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f50488d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f50489e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f50490f;

    public a(int i10, int i11, int i12, int i13, int i14, int i15) {
        this.f50485a = i10;
        this.f50486b = i11;
        this.f50487c = i12;
        this.f50488d = i13;
        this.f50489e = i14;
        this.f50490f = i15;
    }

    public final int a() {
        return this.f50485a;
    }

    public final int b() {
        return this.f50486b;
    }

    public final int c() {
        return this.f50487c;
    }

    public final int d() {
        return this.f50488d;
    }

    public final int e() {
        return this.f50489e;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f50485a == aVar.f50485a && this.f50486b == aVar.f50486b && this.f50487c == aVar.f50487c && this.f50488d == aVar.f50488d && this.f50489e == aVar.f50489e && this.f50490f == aVar.f50490f;
    }

    public final int f() {
        return this.f50490f;
    }

    public final int g() {
        return this.f50489e;
    }

    public final int h() {
        return this.f50490f;
    }

    public int hashCode() {
        return (((((((((Integer.hashCode(this.f50485a) * 31) + Integer.hashCode(this.f50486b)) * 31) + Integer.hashCode(this.f50487c)) * 31) + Integer.hashCode(this.f50488d)) * 31) + Integer.hashCode(this.f50489e)) * 31) + Integer.hashCode(this.f50490f);
    }

    public final int i() {
        return this.f50485a;
    }

    public final int j() {
        return this.f50486b;
    }

    public final int k() {
        return this.f50487c;
    }

    public final int l() {
        return this.f50488d;
    }

    @NotNull
    public String toString() {
        return "AdTouch(viewPositionX=" + this.f50485a + ", viewPositionY=" + this.f50486b + ", viewSizeHeight=" + this.f50487c + ", viewSizeWidth=" + this.f50488d + ", touchX=" + this.f50489e + ", touchY=" + this.f50490f + ')';
    }

    @NotNull
    public final a a(int i10, int i11, int i12, int i13, int i14, int i15) {
        return new a(i10, i11, i12, i13, i14, i15);
    }

    public static /* synthetic */ a a(a aVar, int i10, int i11, int i12, int i13, int i14, int i15, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            i10 = aVar.f50485a;
        }
        if ((i16 & 2) != 0) {
            i11 = aVar.f50486b;
        }
        int i17 = i11;
        if ((i16 & 4) != 0) {
            i12 = aVar.f50487c;
        }
        int i18 = i12;
        if ((i16 & 8) != 0) {
            i13 = aVar.f50488d;
        }
        int i19 = i13;
        if ((i16 & 16) != 0) {
            i14 = aVar.f50489e;
        }
        int i20 = i14;
        if ((i16 & 32) != 0) {
            i15 = aVar.f50490f;
        }
        return aVar.a(i10, i17, i18, i19, i20, i15);
    }
}
