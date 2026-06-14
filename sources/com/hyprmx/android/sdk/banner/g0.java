package com.hyprmx.android.sdk.banner;

import android.content.Context;
import com.hyprmx.android.sdk.annotation.RetainMethodSignature;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class g0 implements com.hyprmx.android.sdk.overlay.l0, com.hyprmx.android.sdk.overlay.k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.hyprmx.android.sdk.overlay.n0 f31581a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ HyprMXBannerView f31582b;

    public g0(Context context, HyprMXBannerView hyprMXBannerView) {
        this.f31582b = hyprMXBannerView;
        this.f31581a = new com.hyprmx.android.sdk.overlay.n0(context, false, 6);
        a(hyprMXBannerView.get_overlayAdapterListener());
    }

    @Override // com.hyprmx.android.sdk.overlay.k0
    public final Object a(String str, jc.c cVar) {
        return this.f31581a.a(str, cVar);
    }

    @Override // com.hyprmx.android.sdk.overlay.k0, com.hyprmx.android.sdk.core.a
    @RetainMethodSignature
    public void createCalendarEvent(@NotNull String data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.f31581a.createCalendarEvent(data);
    }

    @Override // com.hyprmx.android.sdk.overlay.k0
    public final void d() {
        this.f31581a.f32096d = false;
    }

    @Override // com.hyprmx.android.sdk.overlay.k0
    public final void hyprMXBrowserClosed() {
        this.f31581a.hyprMXBrowserClosed();
    }

    @Override // com.hyprmx.android.sdk.overlay.k0, com.hyprmx.android.sdk.core.a
    @RetainMethodSignature
    public void openOutsideApplication(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.f31581a.openOutsideApplication(url);
    }

    @Override // com.hyprmx.android.sdk.overlay.k0, com.hyprmx.android.sdk.core.a
    @RetainMethodSignature
    public void openShareSheet(@NotNull String data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.f31581a.openShareSheet(data);
    }

    @Override // com.hyprmx.android.sdk.overlay.k0
    public final void showHyprMXBrowser(String viewModelIdentifier) {
        Intrinsics.checkNotNullParameter(viewModelIdentifier, "viewModelIdentifier");
        this.f31581a.showHyprMXBrowser(viewModelIdentifier);
    }

    @Override // com.hyprmx.android.sdk.overlay.k0
    public final void showPlatformBrowser(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.f31581a.showPlatformBrowser(url);
    }

    @Override // com.hyprmx.android.sdk.overlay.k0, com.hyprmx.android.sdk.core.a
    @RetainMethodSignature
    public void showToast(int i10) {
        this.f31581a.showToast(i10);
    }

    @Override // com.hyprmx.android.sdk.overlay.k0, com.hyprmx.android.sdk.core.a
    public final void storePicture(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        BuildersKt__Builders_commonKt.launch$default(this.f31582b, null, null, new f0(this, url, null), 3, null);
    }

    public final void a(com.hyprmx.android.sdk.overlay.l0 l0Var) {
        this.f31581a.f32097e = l0Var;
    }
}
