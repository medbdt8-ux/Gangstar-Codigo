package s6;

import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.FullScreenContentCallback;
import io.bidmachine.ads.networks.gam.h0;
import io.bidmachine.utils.BMError;

/* JADX INFO: loaded from: classes9.dex */
class c extends FullScreenContentCallback {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final h0 f82432b;

    c(h0 h0Var) {
        this.f82432b = h0Var;
    }

    @Override // com.google.android.gms.ads.FullScreenContentCallback
    public void onAdClicked() {
        this.f82432b.onAdClicked();
    }

    @Override // com.google.android.gms.ads.FullScreenContentCallback
    public void onAdDismissedFullScreenContent() {
        this.f82432b.onAdComplete();
        this.f82432b.onAdClosed();
    }

    @Override // com.google.android.gms.ads.FullScreenContentCallback
    public void onAdFailedToShowFullScreenContent(AdError adError) {
        this.f82432b.onAdShowFailed(new BMError(BMError.f65024r, adError.getCode(), adError.getMessage()));
    }

    @Override // com.google.android.gms.ads.FullScreenContentCallback
    public void onAdImpression() {
        this.f82432b.onAdShown();
    }
}
