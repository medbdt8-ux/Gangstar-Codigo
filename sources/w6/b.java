package w6;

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
    private final AdSize f83055k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private AdManagerAdView f83056l;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w6.b$b, reason: collision with other inner class name */
    static final class C1126b extends AdListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final b f83057b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final o0 f83058c;

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void c() {
            e0 e0VarB = o.b(this.f83057b.f83056l);
            this.f83057b.onAdLoaded(e0VarB);
            this.f83058c.onAdLoaded(this.f83057b, e0VarB);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void d(LoadAdError loadAdError) {
            this.f83058c.onAdLoadFailed(this.f83057b, o.g(BMError.f65023q, loadAdError));
        }

        @Override // com.google.android.gms.ads.AdListener
        public void onAdClicked() {
            g0 adPresentListener = this.f83057b.getAdPresentListener();
            if (adPresentListener != null) {
                adPresentListener.onAdClicked();
            }
        }

        @Override // com.google.android.gms.ads.AdListener
        public void onAdFailedToLoad(final LoadAdError loadAdError) {
            this.f83057b.w(new Runnable() { // from class: w6.d
                @Override // java.lang.Runnable
                public final void run() {
                    this.f83061a.d(loadAdError);
                }
            });
        }

        @Override // com.google.android.gms.ads.AdListener
        public void onAdImpression() {
            g0 adPresentListener = this.f83057b.getAdPresentListener();
            if (adPresentListener != null) {
                adPresentListener.onAdShown();
            }
        }

        @Override // com.google.android.gms.ads.AdListener
        public void onAdLoaded() {
            this.f83057b.w(new Runnable() { // from class: w6.c
                @Override // java.lang.Runnable
                public final void run() {
                    this.f83060a.c();
                }
            });
        }

        private C1126b(b bVar, o0 o0Var) {
            this.f83057b = bVar;
            this.f83058c = o0Var;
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
        private final b f83059a;

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b(AdValue adValue) {
            this.f83059a.onPaidEvent(o.e(adValue));
        }

        @Override // com.google.android.gms.ads.OnPaidEventListener
        public void onPaidEvent(final AdValue adValue) {
            this.f83059a.w(new Runnable() { // from class: w6.e
                @Override // java.lang.Runnable
                public final void run() {
                    this.f83063a.b(adValue);
                }
            });
        }

        private c(b bVar) {
            this.f83059a = bVar;
        }
    }

    b(r0 r0Var, t0 t0Var, AdsFormat adsFormat, Waterfall.Configuration.AdUnit adUnit, d0 d0Var, AdSize adSize) {
        super(r0Var, t0Var, adsFormat, adUnit, d0Var);
        this.f83055k = adSize;
    }

    @Override // io.bidmachine.ads.networks.gam_dynamic.InternalAd
    protected void j() {
        AdManagerAdView adManagerAdView = this.f83056l;
        if (adManagerAdView != null) {
            adManagerAdView.setOnPaidEventListener(null);
            this.f83056l.destroy();
            this.f83056l = null;
        }
    }

    @Override // io.bidmachine.ads.networks.gam_dynamic.InternalAd
    public void loadAd(Context context, o0 o0Var) {
        AdManagerAdView adManagerAdView = new AdManagerAdView(context);
        this.f83056l = adManagerAdView;
        adManagerAdView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        this.f83056l.setAdUnitId(getAdUnitId());
        this.f83056l.setAdListener(new C1126b(o0Var));
        this.f83056l.setOnPaidEventListener(new c());
        this.f83056l.setAdSize(this.f83055k);
        this.f83056l.loadAd(o.a(getAdUnit()));
    }

    @Override // io.bidmachine.ads.networks.gam_dynamic.h0
    protected View z() {
        return this.f83056l;
    }
}
