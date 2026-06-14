package u6;

import android.app.Activity;
import android.content.Context;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.admanager.AdManagerInterstitialAd;
import com.google.android.gms.ads.admanager.AdManagerInterstitialAdLoadCallback;
import io.bidmachine.AdsFormat;
import io.bidmachine.ads.networks.gam.h0;
import io.bidmachine.ads.networks.gam.i0;
import io.bidmachine.ads.networks.gam.j;
import io.bidmachine.ads.networks.gam.m0;
import io.bidmachine.ads.networks.gam.s;
import io.bidmachine.utils.BMError;

/* JADX INFO: loaded from: classes9.dex */
class e extends i0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private AdManagerInterstitialAd f82741h;

    private static final class a extends AdManagerInterstitialAdLoadCallback {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final e f82742b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final m0 f82743c;

        public a(e eVar, m0 m0Var) {
            this.f82742b = eVar;
            this.f82743c = m0Var;
        }

        @Override // com.google.android.gms.ads.AdLoadCallback
        public void onAdFailedToLoad(LoadAdError loadAdError) {
            this.f82743c.onAdLoadFailed(this.f82742b, new BMError(BMError.f65023q, loadAdError.getCode(), loadAdError.getMessage()));
        }

        @Override // com.google.android.gms.ads.AdLoadCallback
        public void onAdLoaded(AdManagerInterstitialAd adManagerInterstitialAd) {
            this.f82742b.f82741h = adManagerInterstitialAd;
            this.f82742b.onAdLoaded();
            this.f82743c.onAdLoaded(this.f82742b);
        }
    }

    e(j jVar, AdsFormat adsFormat, s sVar) {
        super(jVar, adsFormat, sVar);
    }

    @Override // io.bidmachine.ads.networks.gam.InternalGAMAd
    protected void i() {
        AdManagerInterstitialAd adManagerInterstitialAd = this.f82741h;
        if (adManagerInterstitialAd != null) {
            adManagerInterstitialAd.setFullScreenContentCallback(null);
            this.f82741h = null;
        }
    }

    @Override // io.bidmachine.ads.networks.gam.InternalGAMAd
    protected void loadAd(Context context, m0 m0Var) {
        AdManagerInterstitialAd.load(context, getAdUnitId(), b.a(getGamLoader(), getGamUnitData()), new a(this, m0Var));
    }

    @Override // io.bidmachine.ads.networks.gam.g0
    protected void y(Activity activity, h0 h0Var) {
        AdManagerInterstitialAd adManagerInterstitialAd = this.f82741h;
        if (adManagerInterstitialAd == null) {
            h0Var.onAdShowFailed(BMError.internal("InternalGAM interstitial object is null or not loaded"));
        } else {
            adManagerInterstitialAd.setFullScreenContentCallback(new c(h0Var));
            this.f82741h.show(activity);
        }
    }
}
