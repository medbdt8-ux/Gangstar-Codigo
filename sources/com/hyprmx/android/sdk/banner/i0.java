package com.hyprmx.android.sdk.banner;

/* JADX INFO: loaded from: classes7.dex */
public final class i0 implements com.hyprmx.android.sdk.overlay.l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ HyprMXBannerView f31591a;

    public i0(HyprMXBannerView hyprMXBannerView) {
        this.f31591a = hyprMXBannerView;
    }

    @Override // com.hyprmx.android.sdk.overlay.l0
    public final void a() {
        HyprMXBannerListener listener = this.f31591a.getListener();
        if (listener != null) {
            listener.onAdOpened(this.f31591a);
        }
    }

    @Override // com.hyprmx.android.sdk.overlay.l0
    public final void b() {
        HyprMXBannerListener listener = this.f31591a.getListener();
        if (listener != null) {
            listener.onAdLeftApplication(this.f31591a);
        }
    }

    @Override // com.hyprmx.android.sdk.overlay.l0
    public final void c() {
        HyprMXBannerListener listener = this.f31591a.getListener();
        if (listener != null) {
            listener.onAdClosed(this.f31591a);
        }
    }
}
