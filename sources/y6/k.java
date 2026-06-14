package y6;

import android.app.Activity;
import android.content.Context;
import com.google.android.gms.ads.AdValue;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.OnPaidEventListener;
import com.google.android.gms.ads.OnUserEarnedRewardListener;
import com.google.android.gms.ads.rewarded.RewardItem;
import com.google.android.gms.ads.rewarded.RewardedAd;
import com.google.android.gms.ads.rewarded.RewardedAdLoadCallback;
import io.bidmachine.AdsFormat;
import io.bidmachine.ads.networks.gam_dynamic.d0;
import io.bidmachine.ads.networks.gam_dynamic.e0;
import io.bidmachine.ads.networks.gam_dynamic.l0;
import io.bidmachine.ads.networks.gam_dynamic.o0;
import io.bidmachine.ads.networks.gam_dynamic.p0;
import io.bidmachine.ads.networks.gam_dynamic.r0;
import io.bidmachine.ads.networks.gam_dynamic.t0;
import io.bidmachine.protobuf.Waterfall;
import io.bidmachine.utils.BMError;

/* JADX INFO: loaded from: classes9.dex */
class k extends p0 {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private RewardedAd f83376k;

    /* JADX INFO: Access modifiers changed from: private */
    static final class b extends RewardedAdLoadCallback {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final k f83377b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final o0 f83378c;

        public b(k kVar, o0 o0Var) {
            this.f83377b = kVar;
            this.f83378c = o0Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void c(LoadAdError loadAdError) {
            this.f83378c.onAdLoadFailed(this.f83377b, o.g(BMError.f65023q, loadAdError));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void d(RewardedAd rewardedAd) {
            e0 e0VarD = o.d(rewardedAd);
            this.f83377b.onAdLoaded(e0VarD);
            this.f83378c.onAdLoaded(this.f83377b, e0VarD);
        }

        @Override // com.google.android.gms.ads.AdLoadCallback
        public void onAdFailedToLoad(final LoadAdError loadAdError) {
            this.f83377b.w(new Runnable() { // from class: y6.l
                @Override // java.lang.Runnable
                public final void run() {
                    this.f83380a.c(loadAdError);
                }
            });
        }

        @Override // com.google.android.gms.ads.AdLoadCallback
        public void onAdLoaded(final RewardedAd rewardedAd) {
            rewardedAd.setOnPaidEventListener(new c());
            this.f83377b.f83376k = rewardedAd;
            this.f83377b.w(new Runnable() { // from class: y6.m
                @Override // java.lang.Runnable
                public final void run() {
                    this.f83382a.d(rewardedAd);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class c implements OnPaidEventListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final k f83379a;

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b(AdValue adValue) {
            this.f83379a.onPaidEvent(o.e(adValue));
        }

        @Override // com.google.android.gms.ads.OnPaidEventListener
        public void onPaidEvent(final AdValue adValue) {
            this.f83379a.w(new Runnable() { // from class: y6.n
                @Override // java.lang.Runnable
                public final void run() {
                    this.f83384a.b(adValue);
                }
            });
        }

        private c(k kVar) {
            this.f83379a = kVar;
        }
    }

    k(r0 r0Var, t0 t0Var, AdsFormat adsFormat, Waterfall.Configuration.AdUnit adUnit, d0 d0Var) {
        super(r0Var, t0Var, adsFormat, adUnit, d0Var);
    }

    @Override // io.bidmachine.ads.networks.gam_dynamic.k0
    protected void B(Activity activity, l0 l0Var) {
        RewardedAd rewardedAd = this.f83376k;
        if (rewardedAd == null) {
            l0Var.onAdShowFailed(BMError.internal("Internal GAM rewarded object is null or not loaded"));
        } else {
            rewardedAd.setFullScreenContentCallback(new f(l0Var));
            this.f83376k.show(activity, new d());
        }
    }

    @Override // io.bidmachine.ads.networks.gam_dynamic.InternalAd
    protected void j() {
        RewardedAd rewardedAd = this.f83376k;
        if (rewardedAd != null) {
            rewardedAd.setFullScreenContentCallback(null);
            this.f83376k.setOnPaidEventListener(null);
            this.f83376k = null;
        }
    }

    @Override // io.bidmachine.ads.networks.gam_dynamic.InternalAd
    protected void loadAd(Context context, o0 o0Var) {
        RewardedAd.load(context, getAdUnitId(), o.a(getAdUnit()), (RewardedAdLoadCallback) new b(this, o0Var));
    }

    private static final class d implements OnUserEarnedRewardListener {
        private d() {
        }

        @Override // com.google.android.gms.ads.OnUserEarnedRewardListener
        public void onUserEarnedReward(RewardItem rewardItem) {
        }
    }
}
