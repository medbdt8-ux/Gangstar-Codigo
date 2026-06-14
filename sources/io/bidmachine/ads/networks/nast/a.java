package io.bidmachine.ads.networks.nast;

import aa.k;
import aa.l;
import aa.m;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import io.bidmachine.ContextProvider;
import io.bidmachine.ImageDataImpl;
import io.bidmachine.NetworkAdUnit;
import io.bidmachine.core.VisibilitySource;
import io.bidmachine.nativead.n;

/* JADX INFO: loaded from: classes9.dex */
class a extends l {

    private static final class b extends n {
        private b() {
        }

        @Override // io.bidmachine.nativead.n, io.bidmachine.nativead.i, io.bidmachine.nativead.o
        public boolean hasVideo() {
            return (TextUtils.isEmpty(getVideoAdm()) && TextUtils.isEmpty(getVideoUrl())) ? false : true;
        }
    }

    a() {
    }

    @Override // aa.b
    public void load(@NonNull ContextProvider contextProvider, @NonNull m mVar, @NonNull aa.n nVar, @NonNull k kVar, @NonNull NetworkAdUnit networkAdUnit) throws Throwable {
        io.bidmachine.ads.networks.nast.b bVar = new io.bidmachine.ads.networks.nast.b(kVar);
        if (bVar.c(nVar, mVar)) {
            mVar.setVisibilitySource(VisibilitySource.BidMachine);
            n privacySheetData = new b().setTitle(bVar.f55794b).setDescription(bVar.f55795c).setCallToAction(bVar.f55796d).setIcon(new ImageDataImpl(bVar.f55798f)).setMainImage(new ImageDataImpl(bVar.f55799g)).setVideoUrl(bVar.f55800h).setVideoAdm(bVar.f55801i).setClickUrl(bVar.f55802j).setNetworkControlLoadingAssets(false).setAdLabelData(bVar.f55803k).setPrivacySheetData(bVar.f55804l);
            Float f10 = bVar.f55797e;
            if (f10 != null) {
                privacySheetData.setRating(f10.floatValue());
            }
            mVar.onAdLoaded(privacySheetData);
        }
    }
}
