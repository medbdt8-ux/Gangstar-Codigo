package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 0)
public final class C3851i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f50065a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f50066b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f50067c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f50068d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f50069e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Integer f50070f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final l f50071g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C3852j f50072h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final p f50073i;

    public C3851i(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable Integer num, @Nullable l lVar, @Nullable C3852j c3852j, @Nullable p pVar) {
        this.f50065a = str;
        this.f50066b = str2;
        this.f50067c = str3;
        this.f50068d = str4;
        this.f50069e = str5;
        this.f50070f = num;
        this.f50071g = lVar;
        this.f50072h = c3852j;
        this.f50073i = pVar;
    }

    @Nullable
    public final String a() {
        return this.f50065a;
    }

    @Nullable
    public final String b() {
        return this.f50066b;
    }

    @Nullable
    public final String c() {
        return this.f50067c;
    }

    @Nullable
    public final String d() {
        return this.f50068d;
    }

    @Nullable
    public final String e() {
        return this.f50069e;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3851i)) {
            return false;
        }
        C3851i c3851i = (C3851i) obj;
        return Intrinsics.areEqual(this.f50065a, c3851i.f50065a) && Intrinsics.areEqual(this.f50066b, c3851i.f50066b) && Intrinsics.areEqual(this.f50067c, c3851i.f50067c) && Intrinsics.areEqual(this.f50068d, c3851i.f50068d) && Intrinsics.areEqual(this.f50069e, c3851i.f50069e) && Intrinsics.areEqual(this.f50070f, c3851i.f50070f) && Intrinsics.areEqual(this.f50071g, c3851i.f50071g) && Intrinsics.areEqual(this.f50072h, c3851i.f50072h) && Intrinsics.areEqual(this.f50073i, c3851i.f50073i);
    }

    @Nullable
    public final Integer f() {
        return this.f50070f;
    }

    @Nullable
    public final l g() {
        return this.f50071g;
    }

    @Nullable
    public final C3852j h() {
        return this.f50072h;
    }

    public int hashCode() {
        String str = this.f50065a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f50066b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f50067c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f50068d;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f50069e;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Integer num = this.f50070f;
        int iHashCode6 = (iHashCode5 + (num == null ? 0 : num.hashCode())) * 31;
        l lVar = this.f50071g;
        int iHashCode7 = (iHashCode6 + (lVar == null ? 0 : lVar.hashCode())) * 31;
        C3852j c3852j = this.f50072h;
        int iHashCode8 = (iHashCode7 + (c3852j == null ? 0 : c3852j.hashCode())) * 31;
        p pVar = this.f50073i;
        return iHashCode8 + (pVar != null ? pVar.hashCode() : 0);
    }

    @Nullable
    public final p i() {
        return this.f50073i;
    }

    @Nullable
    public final String j() {
        return this.f50065a;
    }

    @Nullable
    public final Integer k() {
        return this.f50070f;
    }

    @Nullable
    public final String l() {
        return this.f50067c;
    }

    @Nullable
    public final String m() {
        return this.f50066b;
    }

    @Nullable
    public final C3852j n() {
        return this.f50072h;
    }

    @Nullable
    public final l o() {
        return this.f50071g;
    }

    @Nullable
    public final p p() {
        return this.f50073i;
    }

    @Nullable
    public final String q() {
        return this.f50068d;
    }

    @Nullable
    public final String r() {
        return this.f50069e;
    }

    @NotNull
    public String toString() {
        return "DEC(appName=" + this.f50065a + ", ctaUrl=" + this.f50066b + ", ctaTrackingUrl=" + this.f50067c + ", impressionTrackingUrl=" + this.f50068d + ", skipToDECTrackingUrl=" + this.f50069e + ", appNameFontSize=" + this.f50070f + ", decCta=" + this.f50071g + ", decAppIcon=" + this.f50072h + ", decRating=" + this.f50073i + ')';
    }

    @NotNull
    public final C3851i a(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable Integer num, @Nullable l lVar, @Nullable C3852j c3852j, @Nullable p pVar) {
        return new C3851i(str, str2, str3, str4, str5, num, lVar, c3852j, pVar);
    }
}
