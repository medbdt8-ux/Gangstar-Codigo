package x6;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.AdValue;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.OnPaidEventListener;
import com.google.android.gms.ads.admanager.AdManagerAdView;
import io.bidmachine.AdsFormat;
import io.bidmachine.ads.networks.gam_dynamic.d0;
import io.bidmachine.ads.networks.gam_dynamic.e0;
import io.bidmachine.ads.networks.gam_dynamic.g0;
import io.bidmachine.ads.networks.gam_dynamic.h0;
import io.bidmachine.ads.networks.gam_dynamic.o0;
import io.bidmachine.ads.networks.gam_dynamic.r0;
import io.bidmachine.ads.networks.gam_dynamic.t0;
import io.bidmachine.protobuf.Waterfall;
import io.bidmachine.utils.BMError;

/* JADX INFO: loaded from: classes9.dex */
class b extends h0 {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final AdSize f83216k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private AdManagerAdView f83217l;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: x6.b$b, reason: collision with other inner class name */
    static final class C1133b extends AdListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final b f83218b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final o0 f83219c;

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void c() {
            e0 e0VarB = o.b(this.f83218b.f83217l);
            this.f83218b.onAdLoaded(e0VarB);
            this.f83219c.onAdLoaded(this.f83218b, e0VarB);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void d(LoadAdError loadAdError) {
            this.f83219c.onAdLoadFailed(this.f83218b, o.g(BMError.f65023q, loadAdError));
        }

        @Override // com.google.android.gms.ads.AdListener
        public void onAdClicked() {
            g0 adPresentListener = this.f83218b.getAdPresentListener();
            if (adPresentListener != null) {
                adPresentListener.onAdClicked();
            }
        }

        @Override // com.google.android.gms.ads.AdListener
        public void onAdFailedToLoad(final LoadAdError loadAdError) {
            this.f83218b.w(new Runnable() { // from class: x6.c
                @Override // java.lang.Runnable
                public final void run() {
                    this.f83221a.d(loadAdError);
                }
            });
        }

        @Override // com.google.android.gms.ads.AdListener
        public void onAdImpression() {
            g0 adPresentListener = this.f83218b.getAdPresentListener();
            if (adPresentListener != null) {
                adPresentListener.onAdShown();
            }
        }

        @Override // com.google.android.gms.ads.AdListener
        public void onAdLoaded() {
            this.f83218b.w(new Runnable() { // from class: x6.d
                @Override // java.lang.Runnable
                public final void run() {
                    this.f83223a.c();
                }
            });
        }

        private C1133b(b bVar, o0 o0Var) {
            this.f83218b = bVar;
            this.f83219c = o0Var;
        }

        @Override // com.google.android.gms.ads.AdListener
        public void onAdClosed() {
        }

        @Override // com.google.android.gms.ads.AdListener
        public void onAdOpened() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class c implements OnPaidEventListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final b f83220a;

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b(AdValue adValue) {
            this.f83220a.onPaidEvent(o.e(adValue));
        }

        @Override // com.google.android.gms.ads.OnPaidEventListener
        public void onPaidEvent(final AdValue adValue) {
            this.f83220a.w(new Runnable() { // from class: x6.e
                @Override // java.lang.Runnable
                public final void run() {
                    this.f83224a.b(adValue);
                }
            });
        }

        private c(b bVar) {
            this.f83220a = bVar;
        }
    }

    b(r0 r0Var, t0 t0Var, AdsFormat adsFormat, Waterfall.Configuration.AdUnit adUnit, d0 d0Var, AdSize adSize) {
        super(r0Var, t0Var, adsFormat, adUnit, d0Var);
        this.f83216k = adSize;
    }

    @Override // io.bidmachine.ads.networks.gam_dynamic.InternalAd
    protected void j() {
        AdManagerAdView adManagerAdView = this.f83217l;
        if (adManagerAdView != null) {
            adManagerAdView.setOnPaidEventListener(null);
            this.f83217l.destroy();
            this.f83217l = null;
        }
    }

    @Override // io.bidmachine.ads.networks.gam_dynamic.InternalAd
    public void loadAd(Context context, o0 o0Var) {
        AdManagerAdView adManagerAdView = new AdManagerAdView(context);
        this.f83217l = adManagerAdView;
        adManagerAdView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        this.f83217l.setAdUnitId(getAdUnitId());
        this.f83217l.setAdListener(new C1133b(o0Var));
        this.f83217l.setOnPaidEventListener(new c());
        this.f83217l.setAdSize(this.f83216k);
        this.f83217l.loadAd(o.a(getAdUnit()));
    }

    @Override // io.bidmachine.ads.networks.gam_dynamic.h0
    protected View z() {
        return this.f83217l;
    }
}
