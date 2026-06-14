package com.hyprmx.android.sdk.webview;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f32355a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f32356b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f32357c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f32358d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f32359e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f32360f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f32361g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f32362h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f32363i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f32364j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f32365k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f32366l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f32367m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f32368n;

    public y(boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18, boolean z19, boolean z20, String backgroundColor, String str, boolean z21) {
        Intrinsics.checkNotNullParameter(backgroundColor, "backgroundColor");
        this.f32355a = z10;
        this.f32356b = z11;
        this.f32357c = z12;
        this.f32358d = z13;
        this.f32359e = z14;
        this.f32360f = z15;
        this.f32361g = z16;
        this.f32362h = z17;
        this.f32363i = z18;
        this.f32364j = z19;
        this.f32365k = z20;
        this.f32366l = backgroundColor;
        this.f32367m = str;
        this.f32368n = z21;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y)) {
            return false;
        }
        y yVar = (y) obj;
        return this.f32355a == yVar.f32355a && this.f32356b == yVar.f32356b && this.f32357c == yVar.f32357c && this.f32358d == yVar.f32358d && this.f32359e == yVar.f32359e && this.f32360f == yVar.f32360f && this.f32361g == yVar.f32361g && this.f32362h == yVar.f32362h && this.f32363i == yVar.f32363i && this.f32364j == yVar.f32364j && this.f32365k == yVar.f32365k && Intrinsics.areEqual(this.f32366l, yVar.f32366l) && Intrinsics.areEqual(this.f32367m, yVar.f32367m) && this.f32368n == yVar.f32368n;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v28 */
    /* JADX WARN: Type inference failed for: r0v29 */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v11, types: [int] */
    /* JADX WARN: Type inference failed for: r2v13, types: [int] */
    /* JADX WARN: Type inference failed for: r2v15, types: [int] */
    /* JADX WARN: Type inference failed for: r2v17, types: [int] */
    /* JADX WARN: Type inference failed for: r2v19, types: [int] */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v28 */
    /* JADX WARN: Type inference failed for: r2v29 */
    /* JADX WARN: Type inference failed for: r2v3, types: [int] */
    /* JADX WARN: Type inference failed for: r2v30 */
    /* JADX WARN: Type inference failed for: r2v31 */
    /* JADX WARN: Type inference failed for: r2v32 */
    /* JADX WARN: Type inference failed for: r2v33 */
    /* JADX WARN: Type inference failed for: r2v34 */
    /* JADX WARN: Type inference failed for: r2v35 */
    /* JADX WARN: Type inference failed for: r2v36 */
    /* JADX WARN: Type inference failed for: r2v37 */
    /* JADX WARN: Type inference failed for: r2v38 */
    /* JADX WARN: Type inference failed for: r2v39 */
    /* JADX WARN: Type inference failed for: r2v40 */
    /* JADX WARN: Type inference failed for: r2v41 */
    /* JADX WARN: Type inference failed for: r2v42 */
    /* JADX WARN: Type inference failed for: r2v43 */
    /* JADX WARN: Type inference failed for: r2v44 */
    /* JADX WARN: Type inference failed for: r2v45 */
    /* JADX WARN: Type inference failed for: r2v46 */
    /* JADX WARN: Type inference failed for: r2v5, types: [int] */
    /* JADX WARN: Type inference failed for: r2v7, types: [int] */
    /* JADX WARN: Type inference failed for: r2v9, types: [int] */
    public final int hashCode() {
        boolean z10 = this.f32355a;
        ?? r02 = z10;
        if (z10) {
            r02 = 1;
        }
        int i10 = r02 * 31;
        boolean z11 = this.f32356b;
        ?? r22 = z11;
        if (z11) {
            r22 = 1;
        }
        int i11 = (i10 + r22) * 31;
        boolean z12 = this.f32357c;
        ?? r23 = z12;
        if (z12) {
            r23 = 1;
        }
        int i12 = (i11 + r23) * 31;
        boolean z13 = this.f32358d;
        ?? r24 = z13;
        if (z13) {
            r24 = 1;
        }
        int i13 = (i12 + r24) * 31;
        boolean z14 = this.f32359e;
        ?? r25 = z14;
        if (z14) {
            r25 = 1;
        }
        int i14 = (i13 + r25) * 31;
        boolean z15 = this.f32360f;
        ?? r26 = z15;
        if (z15) {
            r26 = 1;
        }
        int i15 = (i14 + r26) * 31;
        boolean z16 = this.f32361g;
        ?? r27 = z16;
        if (z16) {
            r27 = 1;
        }
        int i16 = (i15 + r27) * 31;
        boolean z17 = this.f32362h;
        ?? r28 = z17;
        if (z17) {
            r28 = 1;
        }
        int i17 = (i16 + r28) * 31;
        boolean z18 = this.f32363i;
        ?? r29 = z18;
        if (z18) {
            r29 = 1;
        }
        int i18 = (i17 + r29) * 31;
        boolean z19 = this.f32364j;
        ?? r210 = z19;
        if (z19) {
            r210 = 1;
        }
        int i19 = (i18 + r210) * 31;
        boolean z20 = this.f32365k;
        ?? r211 = z20;
        if (z20) {
            r211 = 1;
        }
        int iHashCode = (this.f32366l.hashCode() + ((i19 + r211) * 31)) * 31;
        String str = this.f32367m;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        boolean z21 = this.f32368n;
        return iHashCode2 + (z21 ? 1 : z21);
    }

    public final String toString() {
        return "WebViewConfiguration(scrollable=" + this.f32355a + ", bounceEnable=" + this.f32356b + ", allowPinchGesture=" + this.f32357c + ", linkPreview=" + this.f32358d + ", javascriptEnabled=" + this.f32359e + ", domStorageEnabled=" + this.f32360f + ", loadWithOverviewMode=" + this.f32361g + ", useWideViewPort=" + this.f32362h + ", displayZoomControls=" + this.f32363i + ", builtInZoomControls=" + this.f32364j + ", supportMultiWindow=" + this.f32365k + ", backgroundColor=" + this.f32366l + ", customUserAgent=" + this.f32367m + ", playbackRequiresUserAction=" + this.f32368n + ')';
    }
}
