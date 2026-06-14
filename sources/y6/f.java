package y6;

import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.FullScreenContentCallback;
import io.bidmachine.ads.networks.gam_dynamic.l0;
import io.bidmachine.utils.BMError;

/* JADX INFO: loaded from: classes9.dex */
class f extends FullScreenContentCallback {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final l0 f83365b;

    f(l0 l0Var) {
        this.f83365b = l0Var;
    }

    @Override // com.google.android.gms.ads.FullScreenContentCallback
    public void onAdClicked() {
        this.f83365b.onAdClicked();
    }

    @Override // com.google.android.gms.ads.FullScreenContentCallback
    public void onAdDismissedFullScreenContent() {
        this.f83365b.onAdComplete();
        this.f83365b.onAdClosed();
    }

    @Override // com.google.android.gms.ads.FullScreenContentCallback
    public void onAdFailedToShowFullScreenContent(AdError adError) {
        this.f83365b.onAdShowFailed(o.g(BMError.f65024r, adError));
    }

    @Override // com.google.android.gms.ads.FullScreenContentCallback
    public void onAdImpression() {
        this.f83365b.onAdShown();
    }
}
