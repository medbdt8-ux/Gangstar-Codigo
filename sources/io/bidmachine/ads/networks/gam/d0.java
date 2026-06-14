package io.bidmachine.ads.networks.gam;

import android.view.View;
import androidx.annotation.NonNull;
import io.bidmachine.AdsFormat;

/* JADX INFO: loaded from: classes9.dex */
public abstract class d0 extends InternalGAMAd {
    public d0(@NonNull j jVar, @NonNull AdsFormat adsFormat, @NonNull s sVar) {
        super(jVar, adsFormat, sVar);
    }

    protected abstract View w();
}
