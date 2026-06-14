package t6;

import android.app.Activity;
import android.content.Context;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.OnUserEarnedRewardListener;
import com.google.android.gms.ads.rewarded.RewardItem;
import com.google.android.gms.ads.rewarded.RewardedAd;
import com.google.android.gms.ads.rewarded.RewardedAdLoadCallback;
import io.bidmachine.AdsFormat;
import io.bidmachine.ads.networks.gam.h0;
import io.bidmachine.ads.networks.gam.j;
import io.bidmachine.ads.networks.gam.k0;
import io.bidmachine.ads.networks.gam.m0;
import io.bidmachine.ads.networks.gam.s;
import io.bidmachine.utils.BMError;

/* JADX INFO: loaded from: classes9.dex */
class f extends k0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private RewardedAd f82621h;

    private static final class b extends RewardedAdLoadCallback {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final f f82622b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final m0 f82623c;

        public b(f fVar, m0 m0Var) {
            this.f82622b = fVar;
            this.f82623c = m0Var;
        }

        @Override // com.google.android.gms.ads.AdLoadCallback
        public void onAdFailedToLoad(LoadAdError loadAdError) {
            this.f82623c.onAdLoadFailed(this.f82622b, new BMError(BMError.f65023q, loadAdError.getCode(), loadAdError.getMessage()));
        }

        @Override // com.google.android.gms.ads.AdLoadCallback
        public void onAdLoaded(RewardedAd rewardedAd) {
            this.f82622b.f82621h = rewardedAd;
            this.f82622b.onAdLoaded();
            this.f82623c.onAdLoaded(this.f82622b);
        }
    }

    f(j jVar, AdsFormat adsFormat, s sVar) {
        super(jVar, adsFormat, sVar);
    }

    @Override // io.bidmachine.ads.networks.gam.InternalGAMAd
    protected void i() {
        RewardedAd rewardedAd = this.f82621h;
        if (rewardedAd != null) {
            rewardedAd.setFullScreenContentCallback(null);
            this.f82621h = null;
        }
    }

    @Override // io.bidmachine.ads.networks.gam.InternalGAMAd
    protected void loadAd(Context context, m0 m0Var) {
        RewardedAd.load(context, getAdUnitId(), t6.b.a(getGamLoader(), getGamUnitData()), (RewardedAdLoadCallback) new b(this, m0Var));
    }

    @Override // io.bidmachine.ads.networks.gam.g0
    protected void y(Activity activity, h0 h0Var) {
        RewardedAd rewardedAd = this.f82621h;
        if (rewardedAd == null) {
            h0Var.onAdShowFailed(BMError.internal("InternalGAM rewarded object is null or not loaded"));
        } else {
            rewardedAd.setFullScreenContentCallback(new t6.c(h0Var));
            this.f82621h.show(activity, new c());
        }
    }

    private static final class c implements OnUserEarnedRewardListener {
        private c() {
        }

        @Override // com.google.android.gms.ads.OnUserEarnedRewardListener
        public void onUserEarnedReward(RewardItem rewardItem) {
        }
    }
}
