package io.bidmachine.ads.networks.gam;

import android.app.Activity;
import androidx.annotation.NonNull;
import io.bidmachine.AdsFormat;
import io.bidmachine.ads.networks.gam.InternalGAMAd;
import io.bidmachine.core.Logger;
import io.bidmachine.core.Utils;
import io.bidmachine.utils.BMError;

/* JADX INFO: loaded from: classes9.dex */
public abstract class g0 extends InternalGAMAd {
    public g0(@NonNull j jVar, @NonNull AdsFormat adsFormat, @NonNull s sVar) {
        super(jVar, adsFormat, sVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void x(Activity activity, h0 h0Var) {
        try {
            v(InternalGAMAd.Status.Showing);
            y(activity, h0Var);
        } catch (Throwable th) {
            Logger.w(th);
            h0Var.onAdShowFailed(BMError.throwable("Exception showing InternalGAM object", th));
        }
    }

    public final void show(@NonNull final Activity activity, @NonNull final h0 h0Var) {
        Utils.onUiThread(new Runnable() { // from class: io.bidmachine.ads.networks.gam.f0
            @Override // java.lang.Runnable
            public final void run() {
                this.f55551a.x(activity, h0Var);
            }
        });
    }

    protected abstract void y(Activity activity, h0 h0Var);
}
