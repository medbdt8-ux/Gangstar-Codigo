package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 0)
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Integer f50080a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f50081b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Integer f50082c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Integer f50083d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C3853k f50084e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f50085f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f50086g;

    public l(@Nullable Integer num, @Nullable String str, @Nullable Integer num2, @Nullable Integer num3, @Nullable C3853k c3853k, @Nullable String str2, @Nullable String str3) {
        this.f50080a = num;
        this.f50081b = str;
        this.f50082c = num2;
        this.f50083d = num3;
        this.f50084e = c3853k;
        this.f50085f = str2;
        this.f50086g = str3;
    }

    @Nullable
    public final Integer a() {
        return this.f50080a;
    }

    @Nullable
    public final String b() {
        return this.f50081b;
    }

    @Nullable
    public final Integer c() {
        return this.f50082c;
    }

    @Nullable
    public final Integer d() {
        return this.f50083d;
    }

    @Nullable
    public final C3853k e() {
        return this.f50084e;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return Intrinsics.areEqual(this.f50080a, lVar.f50080a) && Intrinsics.areEqual(this.f50081b, lVar.f50081b) && Intrinsics.areEqual(this.f50082c, lVar.f50082c) && Intrinsics.areEqual(this.f50083d, lVar.f50083d) && Intrinsics.areEqual(this.f50084e, lVar.f50084e) && Intrinsics.areEqual(this.f50085f, lVar.f50085f) && Intrinsics.areEqual(this.f50086g, lVar.f50086g);
    }

    @Nullable
    public final String f() {
        return this.f50085f;
    }

    @Nullable
    public final String g() {
        return this.f50086g;
    }

    @Nullable
    public final String h() {
        return this.f50086g;
    }

    public int hashCode() {
        Integer num = this.f50080a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.f50081b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num2 = this.f50082c;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.f50083d;
        int iHashCode4 = (iHashCode3 + (num3 == null ? 0 : num3.hashCode())) * 31;
        C3853k c3853k = this.f50084e;
        int iHashCode5 = (iHashCode4 + (c3853k == null ? 0 : c3853k.hashCode())) * 31;
        String str2 = this.f50085f;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f50086g;
        return iHashCode6 + (str3 != null ? str3.hashCode() : 0);
    }

    @Nullable
    public final C3853k i() {
        return this.f50084e;
    }

    @Nullable
    public final Integer j() {
        return this.f50082c;
    }

    @Nullable
    public final String k() {
        return this.f50081b;
    }

    @Nullable
    public final Integer l() {
        return this.f50083d;
    }

    @Nullable
    public final String m() {
        return this.f50085f;
    }

    @Nullable
    public final Integer n() {
        return this.f50080a;
    }

    @NotNull
    public String toString() {
        return "DECCta(verticalSpacing=" + this.f50080a + ", ctaText=" + this.f50081b + ", buttonWidth=" + this.f50082c + ", fontSize=" + this.f50083d + ", border=" + this.f50084e + ", foregroundColor=" + this.f50085f + ", backgroundColor=" + this.f50086g + ')';
    }

    @NotNull
    public final l a(@Nullable Integer num, @Nullable String str, @Nullable Integer num2, @Nullable Integer num3, @Nullable C3853k c3853k, @Nullable String str2, @Nullable String str3) {
        return new l(num, str, num2, num3, c3853k, str2, str3);
    }

    public static /* synthetic */ l a(l lVar, Integer num, String str, Integer num2, Integer num3, C3853k c3853k, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            num = lVar.f50080a;
        }
        if ((i10 & 2) != 0) {
            str = lVar.f50081b;
        }
        String str4 = str;
        if ((i10 & 4) != 0) {
            num2 = lVar.f50082c;
        }
        Integer num4 = num2;
        if ((i10 & 8) != 0) {
            num3 = lVar.f50083d;
        }
        Integer num5 = num3;
        if ((i10 & 16) != 0) {
            c3853k = lVar.f50084e;
        }
        C3853k c3853k2 = c3853k;
        if ((i10 & 32) != 0) {
            str2 = lVar.f50085f;
        }
        String str5 = str2;
        if ((i10 & 64) != 0) {
            str3 = lVar.f50086g;
        }
        return lVar.a(num, str4, num4, num5, c3853k2, str5, str3);
    }
}
