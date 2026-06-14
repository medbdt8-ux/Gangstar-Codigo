package y6;

import android.app.Activity;
import android.content.Context;
import com.google.android.gms.ads.AdValue;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.OnPaidEventListener;
import com.google.android.gms.ads.admanager.AdManagerInterstitialAd;
import com.google.android.gms.ads.admanager.AdManagerInterstitialAdLoadCallback;
import io.bidmachine.AdsFormat;
import io.bidmachine.ads.networks.gam_dynamic.d0;
import io.bidmachine.ads.networks.gam_dynamic.e0;
import io.bidmachine.ads.networks.gam_dynamic.l0;
import io.bidmachine.ads.networks.gam_dynamic.m0;
import io.bidmachine.ads.networks.gam_dynamic.o0;
import io.bidmachine.ads.networks.gam_dynamic.r0;
import io.bidmachine.ads.networks.gam_dynamic.t0;
import io.bidmachine.protobuf.Waterfall;
import io.bidmachine.utils.BMError;

/* JADX INFO: loaded from: classes9.dex */
class g extends m0 {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private AdManagerInterstitialAd f83366k;

    /* JADX INFO: Access modifiers changed from: private */
    static final class b extends AdManagerInterstitialAdLoadCallback {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final g f83367b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final o0 f83368c;

        public b(g gVar, o0 o0Var) {
            this.f83367b = gVar;
            this.f83368c = o0Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void c(LoadAdError loadAdError) {
            this.f83368c.onAdLoadFailed(this.f83367b, o.g(BMError.f65023q, loadAdError));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void d(AdManagerInterstitialAd adManagerInterstitialAd) {
            e0 e0VarC = o.c(adManagerInterstitialAd);
            this.f83367b.onAdLoaded(e0VarC);
            this.f83368c.onAdLoaded(this.f83367b, e0VarC);
        }

        @Override // com.google.android.gms.ads.AdLoadCallback
        public void onAdFailedToLoad(final LoadAdError loadAdError) {
            this.f83367b.w(new Runnable() { // from class: y6.i
                @Override // java.lang.Runnable
                public final void run() {
                    this.f83372a.c(loadAdError);
                }
            });
        }

        @Override // com.google.android.gms.ads.AdLoadCallback
        public void onAdLoaded(final AdManagerInterstitialAd adManagerInterstitialAd) {
            adManagerInterstitialAd.setOnPaidEventListener(new c());
            this.f83367b.f83366k = adManagerInterstitialAd;
            this.f83367b.w(new Runnable() { // from class: y6.h
                @Override // java.lang.Runnable
                public final void run() {
                    this.f83370a.d(adManagerInterstitialAd);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class c implements OnPaidEventListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final g f83369a;

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b(AdValue adValue) {
            this.f83369a.onPaidEvent(o.e(adValue));
        }

        @Override // com.google.android.gms.ads.OnPaidEventListener
        public void onPaidEvent(final AdValue adValue) {
            this.f83369a.w(new Runnable() { // from class: y6.j
                @Override // java.lang.Runnable
                public final void run() {
                    this.f83374a.b(adValue);
                }
            });
        }

        private c(g gVar) {
            this.f83369a = gVar;
        }
    }

    g(r0 r0Var, t0 t0Var, AdsFormat adsFormat, Waterfall.Configuration.AdUnit adUnit, d0 d0Var) {
        super(r0Var, t0Var, adsFormat, adUnit, d0Var);
    }

    @Override // io.bidmachine.ads.networks.gam_dynamic.k0
    protected void B(Activity activity, l0 l0Var) {
        AdManagerInterstitialAd adManagerInterstitialAd = this.f83366k;
        if (adManagerInterstitialAd == null) {
            l0Var.onAdShowFailed(BMError.internal("Internal GAM interstitial object is null or not loaded"));
        } else {
            adManagerInterstitialAd.setFullScreenContentCallback(new f(l0Var));
            this.f83366k.show(activity);
        }
    }

    @Override // io.bidmachine.ads.networks.gam_dynamic.InternalAd
    protected void j() {
        AdManagerInterstitialAd adManagerInterstitialAd = this.f83366k;
        if (adManagerInterstitialAd != null) {
            adManagerInterstitialAd.setFullScreenContentCallback(null);
            this.f83366k.setOnPaidEventListener(null);
            this.f83366k = null;
        }
    }

    @Override // io.bidmachine.ads.networks.gam_dynamic.InternalAd
    protected void loadAd(Context context, o0 o0Var) {
        AdManagerInterstitialAd.load(context, getAdUnitId(), o.a(getAdUnit()), new b(this, o0Var));
    }
}
