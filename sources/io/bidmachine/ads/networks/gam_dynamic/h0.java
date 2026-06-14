package io.bidmachine.ads.networks.gam_dynamic;

import android.view.View;
import androidx.annotation.NonNull;
import io.bidmachine.AdsFormat;
import io.bidmachine.protobuf.Waterfall;

/* JADX INFO: loaded from: classes9.dex */
public abstract class h0 extends InternalAd {
    public h0(@NonNull r0 r0Var, @NonNull t0 t0Var, @NonNull AdsFormat adsFormat, @NonNull Waterfall.Configuration.AdUnit adUnit, @NonNull d0 d0Var) {
        super(r0Var, t0Var, adsFormat, adUnit, d0Var);
    }

    protected abstract View z();
}
