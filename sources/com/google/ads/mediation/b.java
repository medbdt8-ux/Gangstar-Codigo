package com.google.ads.mediation;

import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.admanager.AppEventListener;
import com.google.android.gms.ads.internal.client.zza;
import com.google.android.gms.ads.mediation.MediationBannerListener;

/* JADX INFO: loaded from: classes5.dex */
final class b extends AdListener implements AppEventListener, zza {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final AbstractAdViewAdapter f20487b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final MediationBannerListener f20488c;

    public b(AbstractAdViewAdapter abstractAdViewAdapter, MediationBannerListener mediationBannerListener) {
        this.f20487b = abstractAdViewAdapter;
        this.f20488c = mediationBannerListener;
    }

    @Override // com.google.android.gms.ads.AdListener
    public final void onAdClicked() {
        this.f20488c.onAdClicked(this.f20487b);
    }

    @Override // com.google.android.gms.ads.AdListener
    public final void onAdClosed() {
        this.f20488c.onAdClosed(this.f20487b);
    }

    @Override // com.google.android.gms.ads.AdListener
    public final void onAdFailedToLoad(LoadAdError loadAdError) {
        this.f20488c.onAdFailedToLoad(this.f20487b, loadAdError);
    }

    @Override // com.google.android.gms.ads.AdListener
    public final void onAdLoaded() {
        this.f20488c.onAdLoaded(this.f20487b);
    }

    @Override // com.google.android.gms.ads.AdListener
    public final void onAdOpened() {
        this.f20488c.onAdOpened(this.f20487b);
    }

    @Override // com.google.android.gms.ads.admanager.AppEventListener
    public final void onAppEvent(String str, String str2) {
        this.f20488c.zza(this.f20487b, str, str2);
    }
}
