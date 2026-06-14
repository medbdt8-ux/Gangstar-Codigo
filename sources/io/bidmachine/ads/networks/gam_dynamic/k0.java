package io.bidmachine.ads.networks.gam_dynamic;

import android.app.Activity;
import androidx.annotation.NonNull;
import io.bidmachine.AdsFormat;
import io.bidmachine.ads.networks.gam_dynamic.InternalAd;
import io.bidmachine.core.Logger;
import io.bidmachine.core.Utils;
import io.bidmachine.protobuf.Waterfall;
import io.bidmachine.utils.BMError;

/* JADX INFO: loaded from: classes9.dex */
public abstract class k0 extends InternalAd {
    public k0(@NonNull r0 r0Var, @NonNull t0 t0Var, @NonNull AdsFormat adsFormat, @NonNull Waterfall.Configuration.AdUnit adUnit, @NonNull d0 d0Var) {
        super(r0Var, t0Var, adsFormat, adUnit, d0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void A(Activity activity, l0 l0Var) {
        try {
            y(InternalAd.Status.Showing);
            B(activity, l0Var);
        } catch (Throwable th) {
            Logger.w(th);
            l0Var.onAdShowFailed(BMError.throwable("Exception showing InternalAd object", th));
        }
    }

    protected abstract void B(Activity activity, l0 l0Var);

    public final void show(@NonNull final Activity activity, @NonNull final l0 l0Var) {
        Utils.onUiThread(new Runnable() { // from class: io.bidmachine.ads.networks.gam_dynamic.j0
            @Override // java.lang.Runnable
            public final void run() {
                this.f55694a.A(activity, l0Var);
            }
        });
    }
}
