package com.hyprmx.android.sdk.banner;

import com.ironsource.C3500g8;
import com.tapjoy.TJAdUnitConstants;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class q implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.hyprmx.android.sdk.presentation.p f31608a;

    public q(com.hyprmx.android.sdk.presentation.p eventPublisher) {
        Intrinsics.checkNotNullParameter(eventPublisher, "eventPublisher");
        this.f31608a = eventPublisher;
    }

    @Override // com.hyprmx.android.sdk.core.u0
    public final String a() {
        return this.f31608a.a();
    }

    @Override // com.hyprmx.android.sdk.core.u0
    public final void b(Object nativeObject) {
        Intrinsics.checkNotNullParameter(nativeObject, "nativeObject");
        this.f31608a.a((kotlinx.coroutines.s) nativeObject);
    }

    @Override // com.hyprmx.android.sdk.core.u0
    public final void destroy() {
        this.f31608a.destroy();
    }

    @Override // com.hyprmx.android.sdk.banner.r
    public final void a(HyprMXBannerSize definedSize, float f10, float f11, String str) {
        Intrinsics.checkNotNullParameter(definedSize, "definedSize");
        this.f31608a.a("loadAd", kotlin.collections.o0.mapOf(TuplesKt.to("definedSize", definedSize.toMap$HyprMX_Mobile_Android_SDK_release()), TuplesKt.to("actualSize", kotlin.collections.o0.mapOf(TuplesKt.to("width", Float.valueOf(f10)), TuplesKt.to("height", Float.valueOf(f11)))), TuplesKt.to("bidResponse", str)));
    }

    @Override // com.hyprmx.android.sdk.banner.r
    public final void b(float f10, float f11) {
        this.f31608a.a("containerSizeChange", kotlin.collections.o0.mapOf(TuplesKt.to("width", Float.valueOf(f10)), TuplesKt.to("height", Float.valueOf(f11))));
    }

    @Override // com.hyprmx.android.sdk.banner.v0
    public final void a(boolean z10, int i10, int i11, int i12, int i13, boolean z11, boolean z12, boolean z13, int i14, int i15, float f10, boolean z14) {
        this.f31608a.a("onVisibleEvent", kotlin.collections.o0.mapOf(TuplesKt.to(C3500g8.f37207m, Boolean.valueOf(z10)), TuplesKt.to("visibleHeight", Integer.valueOf(i10)), TuplesKt.to("visibleWidth", Integer.valueOf(i11)), TuplesKt.to("actualHeight", Integer.valueOf(i12)), TuplesKt.to("actualWidth", Integer.valueOf(i13)), TuplesKt.to("fullyVisible", Boolean.valueOf(z11)), TuplesKt.to("partiallyVisible", Boolean.valueOf(z12)), TuplesKt.to("fullyOffscreen", Boolean.valueOf(z13)), TuplesKt.to("onScreenX", Integer.valueOf(i14)), TuplesKt.to("onScreenY", Integer.valueOf(i15)), TuplesKt.to("alpha", Float.valueOf(f10)), TuplesKt.to("parentAlphaPassesThreshold", Boolean.valueOf(z14))));
    }

    @Override // com.hyprmx.android.sdk.banner.r
    public final void b(boolean z10) {
        this.f31608a.a("onParentViewChangeEvent", kotlin.collections.o0.mapOf(TuplesKt.to("parentView", Boolean.valueOf(z10))));
    }

    @Override // com.hyprmx.android.sdk.banner.r
    public final void a(int i10) {
        this.f31608a.a("containerVisibleChange", kotlin.collections.o0.mapOf(TuplesKt.to(TJAdUnitConstants.String.VISIBLE, Boolean.valueOf(i10 == 0))));
    }
}
