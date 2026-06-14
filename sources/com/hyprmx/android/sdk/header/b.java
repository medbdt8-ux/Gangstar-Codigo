package com.hyprmx.android.sdk.header;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f31897a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f31898b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f31899c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f31900d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f31901e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f31902f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f31903g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f31904h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f31905i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f31906j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f31907k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f31908l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f31909m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f31910n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final String f31911o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final String f31912p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final String f31913q;

    public b(String bgColor, String titleText, String nextButtonText, String finishButtonText, String countDownText, int i10, int i11, int i12, int i13, String nextButtonColor, String finishButtonColor, String pageIndicatorColor, String pageIndicatorSelectedColor, int i14, String closeButtonColor, String chevronColor, String str) {
        Intrinsics.checkNotNullParameter(bgColor, "bgColor");
        Intrinsics.checkNotNullParameter(titleText, "titleText");
        Intrinsics.checkNotNullParameter(nextButtonText, "nextButtonText");
        Intrinsics.checkNotNullParameter(finishButtonText, "finishButtonText");
        Intrinsics.checkNotNullParameter(countDownText, "countDownText");
        Intrinsics.checkNotNullParameter(nextButtonColor, "nextButtonColor");
        Intrinsics.checkNotNullParameter(finishButtonColor, "finishButtonColor");
        Intrinsics.checkNotNullParameter(pageIndicatorColor, "pageIndicatorColor");
        Intrinsics.checkNotNullParameter(pageIndicatorSelectedColor, "pageIndicatorSelectedColor");
        Intrinsics.checkNotNullParameter(closeButtonColor, "closeButtonColor");
        Intrinsics.checkNotNullParameter(chevronColor, "chevronColor");
        this.f31897a = bgColor;
        this.f31898b = titleText;
        this.f31899c = nextButtonText;
        this.f31900d = finishButtonText;
        this.f31901e = countDownText;
        this.f31902f = i10;
        this.f31903g = i11;
        this.f31904h = i12;
        this.f31905i = i13;
        this.f31906j = nextButtonColor;
        this.f31907k = finishButtonColor;
        this.f31908l = pageIndicatorColor;
        this.f31909m = pageIndicatorSelectedColor;
        this.f31910n = i14;
        this.f31911o = closeButtonColor;
        this.f31912p = chevronColor;
        this.f31913q = str;
    }

    public final String c() {
        return this.f31897a;
    }

    public final String d() {
        return this.f31911o;
    }

    public final int e() {
        return this.f31910n;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.areEqual(this.f31897a, bVar.f31897a) && Intrinsics.areEqual(this.f31898b, bVar.f31898b) && Intrinsics.areEqual(this.f31899c, bVar.f31899c) && Intrinsics.areEqual(this.f31900d, bVar.f31900d) && Intrinsics.areEqual(this.f31901e, bVar.f31901e) && this.f31902f == bVar.f31902f && this.f31903g == bVar.f31903g && this.f31904h == bVar.f31904h && this.f31905i == bVar.f31905i && Intrinsics.areEqual(this.f31906j, bVar.f31906j) && Intrinsics.areEqual(this.f31907k, bVar.f31907k) && Intrinsics.areEqual(this.f31908l, bVar.f31908l) && Intrinsics.areEqual(this.f31909m, bVar.f31909m) && this.f31910n == bVar.f31910n && Intrinsics.areEqual(this.f31911o, bVar.f31911o) && Intrinsics.areEqual(this.f31912p, bVar.f31912p) && Intrinsics.areEqual(this.f31913q, bVar.f31913q);
    }

    public final int hashCode() {
        int iHashCode = (this.f31912p.hashCode() + ((this.f31911o.hashCode() + ((Integer.hashCode(this.f31910n) + ((this.f31909m.hashCode() + ((this.f31908l.hashCode() + ((this.f31907k.hashCode() + ((this.f31906j.hashCode() + ((Integer.hashCode(this.f31905i) + ((Integer.hashCode(this.f31904h) + ((Integer.hashCode(this.f31903g) + ((Integer.hashCode(this.f31902f) + ((this.f31901e.hashCode() + ((this.f31900d.hashCode() + ((this.f31899c.hashCode() + ((this.f31898b.hashCode() + (this.f31897a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31;
        String str = this.f31913q;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return "WebTrafficHeader(bgColor=" + this.f31897a + ", titleText=" + this.f31898b + ", nextButtonText=" + this.f31899c + ", finishButtonText=" + this.f31900d + ", countDownText=" + this.f31901e + ", finishButtonMinWidth=" + this.f31902f + ", finishButtonMinHeight=" + this.f31903g + ", nextButtonMinWidth=" + this.f31904h + ", nextButtonMinHeight=" + this.f31905i + ", nextButtonColor=" + this.f31906j + ", finishButtonColor=" + this.f31907k + ", pageIndicatorColor=" + this.f31908l + ", pageIndicatorSelectedColor=" + this.f31909m + ", minimumHeaderHeight=" + this.f31910n + ", closeButtonColor=" + this.f31911o + ", chevronColor=" + this.f31912p + ", spinnerColor=" + this.f31913q + ')';
    }
}
