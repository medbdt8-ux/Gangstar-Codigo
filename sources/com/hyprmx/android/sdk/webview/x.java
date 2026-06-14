package com.hyprmx.android.sdk.webview;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f32341a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f32342b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f32343c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f32344d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f32345e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f32346f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f32347g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f32348h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f32349i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f32350j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f32351k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f32352l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f32353m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f32354n;

    public x(boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18, boolean z19, boolean z20, String backgroundColor, String customUserAgent, boolean z21) {
        Intrinsics.checkNotNullParameter(backgroundColor, "backgroundColor");
        Intrinsics.checkNotNullParameter(customUserAgent, "customUserAgent");
        this.f32341a = z10;
        this.f32342b = z11;
        this.f32343c = z12;
        this.f32344d = z13;
        this.f32345e = z14;
        this.f32346f = z15;
        this.f32347g = z16;
        this.f32348h = z17;
        this.f32349i = z18;
        this.f32350j = z19;
        this.f32351k = z20;
        this.f32352l = backgroundColor;
        this.f32353m = customUserAgent;
        this.f32354n = z21;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x)) {
            return false;
        }
        x xVar = (x) obj;
        return this.f32341a == xVar.f32341a && this.f32342b == xVar.f32342b && this.f32343c == xVar.f32343c && this.f32344d == xVar.f32344d && this.f32345e == xVar.f32345e && this.f32346f == xVar.f32346f && this.f32347g == xVar.f32347g && this.f32348h == xVar.f32348h && this.f32349i == xVar.f32349i && this.f32350j == xVar.f32350j && this.f32351k == xVar.f32351k && Intrinsics.areEqual(this.f32352l, xVar.f32352l) && Intrinsics.areEqual(this.f32353m, xVar.f32353m) && this.f32354n == xVar.f32354n;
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
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v26 */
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
    /* JADX WARN: Type inference failed for: r2v5, types: [int] */
    /* JADX WARN: Type inference failed for: r2v7, types: [int] */
    /* JADX WARN: Type inference failed for: r2v9, types: [int] */
    public final int hashCode() {
        boolean z10 = this.f32341a;
        ?? r02 = z10;
        if (z10) {
            r02 = 1;
        }
        int i10 = r02 * 31;
        boolean z11 = this.f32342b;
        ?? r22 = z11;
        if (z11) {
            r22 = 1;
        }
        int i11 = (i10 + r22) * 31;
        boolean z12 = this.f32343c;
        ?? r23 = z12;
        if (z12) {
            r23 = 1;
        }
        int i12 = (i11 + r23) * 31;
        boolean z13 = this.f32344d;
        ?? r24 = z13;
        if (z13) {
            r24 = 1;
        }
        int i13 = (i12 + r24) * 31;
        boolean z14 = this.f32345e;
        ?? r25 = z14;
        if (z14) {
            r25 = 1;
        }
        int i14 = (i13 + r25) * 31;
        boolean z15 = this.f32346f;
        ?? r26 = z15;
        if (z15) {
            r26 = 1;
        }
        int i15 = (i14 + r26) * 31;
        boolean z16 = this.f32347g;
        ?? r27 = z16;
        if (z16) {
            r27 = 1;
        }
        int i16 = (i15 + r27) * 31;
        boolean z17 = this.f32348h;
        ?? r28 = z17;
        if (z17) {
            r28 = 1;
        }
        int i17 = (i16 + r28) * 31;
        boolean z18 = this.f32349i;
        ?? r29 = z18;
        if (z18) {
            r29 = 1;
        }
        int i18 = (i17 + r29) * 31;
        boolean z19 = this.f32350j;
        ?? r210 = z19;
        if (z19) {
            r210 = 1;
        }
        int i19 = (i18 + r210) * 31;
        boolean z20 = this.f32351k;
        ?? r211 = z20;
        if (z20) {
            r211 = 1;
        }
        int iHashCode = (this.f32353m.hashCode() + ((this.f32352l.hashCode() + ((i19 + r211) * 31)) * 31)) * 31;
        boolean z21 = this.f32354n;
        return iHashCode + (z21 ? 1 : z21);
    }

    public final String toString() {
        return "WebViewConfigUpdate(scrollable=" + this.f32341a + ", bounceEnable=" + this.f32342b + ", allowPinchGesture=" + this.f32343c + ", linkPreview=" + this.f32344d + ", javascriptEnabled=" + this.f32345e + ", domStorageEnabled=" + this.f32346f + ", loadWithOverviewMode=" + this.f32347g + ", useWideViewPort=" + this.f32348h + ", displayZoomControls=" + this.f32349i + ", builtInZoomControls=" + this.f32350j + ", supportMultiWindow=" + this.f32351k + ", backgroundColor=" + this.f32352l + ", customUserAgent=" + this.f32353m + ", playbackRequiresUserAction=" + this.f32354n + ')';
    }
}
