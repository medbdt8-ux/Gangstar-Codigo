package t6;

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
    private final AdSize f82614h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private AdManagerAdView f82615i;

    private static final class b extends AdListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final InternalGAMAd f82616b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final m0 f82617c;

        @Override // com.google.android.gms.ads.AdListener
        public void onAdClicked() {
            c0 adPresentListener = this.f82616b.getAdPresentListener();
            if (adPresentListener != null) {
                adPresentListener.onAdClicked();
            }
        }

        @Override // com.google.android.gms.ads.AdListener
        public void onAdFailedToLoad(LoadAdError loadAdError) {
            this.f82617c.onAdLoadFailed(this.f82616b, new BMError(BMError.f65023q, loadAdError.getCode(), loadAdError.getMessage()));
        }

        @Override // com.google.android.gms.ads.AdListener
        public void onAdImpression() {
            c0 adPresentListener = this.f82616b.getAdPresentListener();
            if (adPresentListener != null) {
                adPresentListener.onAdShown();
            }
        }

        @Override // com.google.android.gms.ads.AdListener
        public void onAdLoaded() {
            this.f82616b.onAdLoaded();
            this.f82617c.onAdLoaded(this.f82616b);
        }

        private b(InternalGAMAd internalGAMAd, m0 m0Var) {
            this.f82616b = internalGAMAd;
            this.f82617c = m0Var;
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
        this.f82614h = adSize;
    }

    @Override // io.bidmachine.ads.networks.gam.InternalGAMAd
    protected void i() {
        AdManagerAdView adManagerAdView = this.f82615i;
        if (adManagerAdView != null) {
            adManagerAdView.destroy();
            this.f82615i = null;
        }
    }

    @Override // io.bidmachine.ads.networks.gam.InternalGAMAd
    public void loadAd(Context context, m0 m0Var) {
        AdManagerAdView adManagerAdView = new AdManagerAdView(context);
        this.f82615i = adManagerAdView;
        adManagerAdView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        this.f82615i.setAdUnitId(getAdUnitId());
        this.f82615i.setAdListener(new b(this, m0Var));
        this.f82615i.setAdSize(this.f82614h);
        this.f82615i.loadAd(t6.b.a(getGamLoader(), getGamUnitData()));
    }

    @Override // io.bidmachine.ads.networks.gam.d0
    protected View w() {
        return this.f82615i;
    }
}
