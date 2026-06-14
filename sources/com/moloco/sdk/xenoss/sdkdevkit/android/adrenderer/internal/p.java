package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 1)
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Float f50420a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f50421b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f50422c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f50423d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f50424e;

    public p(@Nullable Float f10, @NotNull String foregroundColor, @NotNull String backgroundColor, int i10, int i11) {
        Intrinsics.checkNotNullParameter(foregroundColor, "foregroundColor");
        Intrinsics.checkNotNullParameter(backgroundColor, "backgroundColor");
        this.f50420a = f10;
        this.f50421b = foregroundColor;
        this.f50422c = backgroundColor;
        this.f50423d = i10;
        this.f50424e = i11;
    }

    @Nullable
    public final Float a() {
        return this.f50420a;
    }

    @NotNull
    public final String b() {
        return this.f50421b;
    }

    @NotNull
    public final String c() {
        return this.f50422c;
    }

    public final int d() {
        return this.f50423d;
    }

    public final int e() {
        return this.f50424e;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return Intrinsics.areEqual((Object) this.f50420a, (Object) pVar.f50420a) && Intrinsics.areEqual(this.f50421b, pVar.f50421b) && Intrinsics.areEqual(this.f50422c, pVar.f50422c) && this.f50423d == pVar.f50423d && this.f50424e == pVar.f50424e;
    }

    @NotNull
    public final String f() {
        return this.f50422c;
    }

    public final int g() {
        return this.f50424e;
    }

    @NotNull
    public final String h() {
        return this.f50421b;
    }

    public int hashCode() {
        Float f10 = this.f50420a;
        return ((((((((f10 == null ? 0 : f10.hashCode()) * 31) + this.f50421b.hashCode()) * 31) + this.f50422c.hashCode()) * 31) + Integer.hashCode(this.f50423d)) * 31) + Integer.hashCode(this.f50424e);
    }

    public final int i() {
        return this.f50423d;
    }

    @Nullable
    public final Float j() {
        return this.f50420a;
    }

    @NotNull
    public String toString() {
        return "DECRating(value=" + this.f50420a + ", foregroundColor=" + this.f50421b + ", backgroundColor=" + this.f50422c + ", size=" + this.f50423d + ", fontSize=" + this.f50424e + ')';
    }

    @NotNull
    public final p a(@Nullable Float f10, @NotNull String foregroundColor, @NotNull String backgroundColor, int i10, int i11) {
        Intrinsics.checkNotNullParameter(foregroundColor, "foregroundColor");
        Intrinsics.checkNotNullParameter(backgroundColor, "backgroundColor");
        return new p(f10, foregroundColor, backgroundColor, i10, i11);
    }

    public static /* synthetic */ p a(p pVar, Float f10, String str, String str2, int i10, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            f10 = pVar.f50420a;
        }
        if ((i12 & 2) != 0) {
            str = pVar.f50421b;
        }
        String str3 = str;
        if ((i12 & 4) != 0) {
            str2 = pVar.f50422c;
        }
        String str4 = str2;
        if ((i12 & 8) != 0) {
            i10 = pVar.f50423d;
        }
        int i13 = i10;
        if ((i12 & 16) != 0) {
            i11 = pVar.f50424e;
        }
        return pVar.a(f10, str3, str4, i13, i11);
    }
}
