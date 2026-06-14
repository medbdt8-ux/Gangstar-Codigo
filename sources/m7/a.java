package m7;

import aa.h;
import android.content.Context;
import androidx.annotation.NonNull;
import io.bidmachine.AdProcessCallback;
import io.bidmachine.AdsType;
import io.bidmachine.ContextProvider;
import io.bidmachine.FullScreenAd;
import io.bidmachine.FullScreenAdObject;
import io.bidmachine.NetworkAdapter;

/* JADX INFO: loaded from: classes9.dex */
public final class a extends FullScreenAd {
    public a(@NonNull Context context) {
        super(context, AdsType.Interstitial);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // io.bidmachine.BidMachineAd
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FullScreenAdObject createAdObject(ContextProvider contextProvider, d dVar, NetworkAdapter networkAdapter, b9.b bVar, AdProcessCallback adProcessCallback) {
        h hVarCreateInterstitial = networkAdapter.createInterstitial();
        if (hVarCreateInterstitial == null) {
            return null;
        }
        return new FullScreenAdObject(contextProvider, adProcessCallback, dVar, bVar, hVarCreateInterstitial);
    }
}
