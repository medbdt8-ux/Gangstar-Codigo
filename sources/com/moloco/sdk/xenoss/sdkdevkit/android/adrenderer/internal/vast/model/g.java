package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 1)
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f51657a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Integer f51658b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f51659c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f51660d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final k f51661e;

    public g(@Nullable String str, @Nullable Integer num, @Nullable String str2, @Nullable String str3, @NotNull k child) {
        Intrinsics.checkNotNullParameter(child, "child");
        this.f51657a = str;
        this.f51658b = num;
        this.f51659c = str2;
        this.f51660d = str3;
        this.f51661e = child;
    }

    @Nullable
    public final String a() {
        return this.f51657a;
    }

    @Nullable
    public final Integer b() {
        return this.f51658b;
    }

    @Nullable
    public final String c() {
        return this.f51659c;
    }

    @Nullable
    public final String d() {
        return this.f51660d;
    }

    @NotNull
    public final k e() {
        return this.f51661e;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Intrinsics.areEqual(this.f51657a, gVar.f51657a) && Intrinsics.areEqual(this.f51658b, gVar.f51658b) && Intrinsics.areEqual(this.f51659c, gVar.f51659c) && Intrinsics.areEqual(this.f51660d, gVar.f51660d) && Intrinsics.areEqual(this.f51661e, gVar.f51661e);
    }

    @Nullable
    public final String f() {
        return this.f51659c;
    }

    @Nullable
    public final String g() {
        return this.f51660d;
    }

    @NotNull
    public final k h() {
        return this.f51661e;
    }

    public int hashCode() {
        String str = this.f51657a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.f51658b;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.f51659c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f51660d;
        return ((iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.f51661e.hashCode();
    }

    @Nullable
    public final String i() {
        return this.f51657a;
    }

    @Nullable
    public final Integer j() {
        return this.f51658b;
    }

    @NotNull
    public String toString() {
        return "Creative(id=" + this.f51657a + ", sequence=" + this.f51658b + ", adId=" + this.f51659c + ", apiFramework=" + this.f51660d + ", child=" + this.f51661e + ')';
    }

    @NotNull
    public final g a(@Nullable String str, @Nullable Integer num, @Nullable String str2, @Nullable String str3, @NotNull k child) {
        Intrinsics.checkNotNullParameter(child, "child");
        return new g(str, num, str2, str3, child);
    }

    public static /* synthetic */ g a(g gVar, String str, Integer num, String str2, String str3, k kVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = gVar.f51657a;
        }
        if ((i10 & 2) != 0) {
            num = gVar.f51658b;
        }
        Integer num2 = num;
        if ((i10 & 4) != 0) {
            str2 = gVar.f51659c;
        }
        String str4 = str2;
        if ((i10 & 8) != 0) {
            str3 = gVar.f51660d;
        }
        String str5 = str3;
        if ((i10 & 16) != 0) {
            kVar = gVar.f51661e;
        }
        return gVar.a(str, num2, str4, str5, kVar);
    }
}
