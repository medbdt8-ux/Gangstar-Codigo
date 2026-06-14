package com.hyprmx.android.sdk.banner;

/* JADX INFO: loaded from: classes7.dex */
public final class k0 implements v0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ HyprMXBannerView f31597a;

    public k0(HyprMXBannerView hyprMXBannerView) {
        this.f31597a = hyprMXBannerView;
    }

    @Override // com.hyprmx.android.sdk.banner.v0
    public final void a(boolean z10, int i10, int i11, int i12, int i13, boolean z11, boolean z12, boolean z13, int i14, int i15, float f10, boolean z14) {
        u presenter$HyprMX_Mobile_Android_SDK_release = this.f31597a.getPresenter$HyprMX_Mobile_Android_SDK_release();
        if (presenter$HyprMX_Mobile_Android_SDK_release != null) {
            ((d0) presenter$HyprMX_Mobile_Android_SDK_release).f31566b.a(z10, i10, i11, i12, i13, z11, z12, z13, i14, i15, f10, z14);
        }
    }
}
