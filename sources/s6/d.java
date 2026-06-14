package s6;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.admanager.AdManagerAdView;
import io.bidmachine.AdsFormat;
import io.bidmachine.ads.networks.gam.InternalGAMAd;
import io.bidmachine.ads.networks.gam.c0;
import io.bidmachine.ads.networks.gam.d0;
import io.bidmachine.ads.networks.gam.j;
import io.bidmachine.ads.networks.gam.m0;
import io.bidmachine.ads.networks.gam.s;
import io.bidmachine.utils.BMError;

/* JADX INFO: loaded from: classes9.dex */
class d extends d0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final AdSize f82433h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private AdManagerAdView f82434i;

    private static final class b extends AdListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final InternalGAMAd f82435b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final m0 f82436c;

        @Override // com.google.android.gms.ads.AdListener
        public void onAdClicked() {
            c0 adPresentListener = this.f82435b.getAdPresentListener();
            if (adPresentListener != null) {
                adPresentListener.onAdClicked();
            }
        }

        @Override // com.google.android.gms.ads.AdListener
        public void onAdFailedToLoad(LoadAdError loadAdError) {
            this.f82436c.onAdLoadFailed(this.f82435b, new BMError(BMError.f65023q, loadAdError.getCode(), loadAdError.getMessage()));
        }

        @Override // com.google.android.gms.ads.AdListener
        public void onAdImpression() {
            c0 adPresentListener = this.f82435b.getAdPresentListener();
            if (adPresentListener != null) {
                adPresentListener.onAdShown();
            }
        }

        @Override // com.google.android.gms.ads.AdListener
        public void onAdLoaded() {
            this.f82435b.onAdLoaded();
            this.f82436c.onAdLoaded(this.f82435b);
        }

        private b(InternalGAMAd internalGAMAd, m0 m0Var) {
            this.f82435b = internalGAMAd;
            this.f82436c = m0Var;
        }

        @Override // com.google.android.gms.ads.AdListener
        public void onAdClosed() {
        }

        @Override // com.google.android.gms.ads.AdListener
        public void onAdOpened() {
        }
    }

    d(j jVar, AdsFormat adsFormat, s sVar, AdSize adSize) {
        super(jVar, adsFormat, sVar);
        this.f82433h = adSize;
    }

    @Override // io.bidmachine.ads.networks.gam.InternalGAMAd
    protected void i() {
        AdManagerAdView adManagerAdView = this.f82434i;
        if (adManagerAdView != null) {
            adManagerAdView.destroy();
            this.f82434i = null;
        }
    }

    @Override // io.bidmachine.ads.networks.gam.InternalGAMAd
    public void loadAd(Context context, m0 m0Var) {
        AdManagerAdView adManagerAdView = new AdManagerAdView(context);
        this.f82434i = adManagerAdView;
        adManagerAdView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        this.f82434i.setAdUnitId(getAdUnitId());
        this.f82434i.setAdListener(new b(this, m0Var));
        this.f82434i.setAdSize(this.f82433h);
        this.f82434i.loadAd(s6.b.a(getGamLoader(), getGamUnitData()));
    }

    @Override // io.bidmachine.ads.networks.gam.d0
    protected View w() {
        return this.f82434i;
    }
}
