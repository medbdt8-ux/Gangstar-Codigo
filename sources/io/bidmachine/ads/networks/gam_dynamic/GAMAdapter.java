package io.bidmachine.ads.networks.gam_dynamic;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.explorestack.protobuf.Struct;
import com.singular.sdk.internal.Constants;
import io.bidmachine.AdsType;
import io.bidmachine.ContextProvider;
import io.bidmachine.ExtraParamsManager;
import io.bidmachine.HeaderBiddingAdRequestParams;
import io.bidmachine.HeaderBiddingAdapter;
import io.bidmachine.HeaderBiddingCollectParamsCallback;
import io.bidmachine.InitializationParams;
import io.bidmachine.NetworkAdUnit;
import io.bidmachine.NetworkConfigParams;
import io.bidmachine.NetworkInitializationCallback;
import io.bidmachine.protobuf.Waterfall;
import io.bidmachine.utils.BMError;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public class GAMAdapter extends HeaderBiddingAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    o f55612a;

    static class a extends s0 {
        public a(@NonNull String str, @NonNull String str2) {
            super(str, str2);
        }

        @Override // io.bidmachine.ads.networks.gam_dynamic.s0, io.bidmachine.ads.networks.gam_dynamic.r0
        @Nullable
        public Struct getExt(@NonNull Context context) {
            return ExtraParamsManager.get().getPrivateStruct(context);
        }
    }

    GAMAdapter(String str) {
        this(str, "null", "3.5.0.0", 16);
    }

    Waterfall.Context a(String str) {
        try {
            return Waterfall.Context.parseFrom(Base64.decode(str, 0));
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // io.bidmachine.NetworkAdapter
    public void clearAuction(@NonNull NetworkAdUnit networkAdUnit) throws Throwable {
        o oVar = this.f55612a;
        if (oVar != null) {
            oVar.unReserveAd(networkAdUnit);
        }
    }

    @Override // io.bidmachine.NetworkAdapter
    public aa.e createBanner() {
        o oVar = this.f55612a;
        if (oVar != null) {
            return new h(oVar);
        }
        throw new IllegalArgumentException("GAMNetwork is null");
    }

    @Override // io.bidmachine.NetworkAdapter
    public aa.h createInterstitial() {
        o oVar = this.f55612a;
        if (oVar != null) {
            return new n(oVar);
        }
        throw new IllegalArgumentException("GAMNetwork is null");
    }

    @Override // io.bidmachine.NetworkAdapter
    public aa.h createRewarded() {
        o oVar = this.f55612a;
        if (oVar != null) {
            return new t(oVar);
        }
        throw new IllegalArgumentException("GAMNetwork is null");
    }

    @NonNull
    public String getNetworkName() {
        return "GAMDynamic";
    }

    @Override // io.bidmachine.NetworkAdapter
    @Nullable
    public String getNetworkSdkVersion() throws Throwable {
        o oVar = this.f55612a;
        if (oVar != null) {
            return oVar.getVersion();
        }
        return null;
    }

    @Override // io.bidmachine.NetworkAdapter
    protected boolean isNetworkInitializationStatusCheckSupported() {
        return true;
    }

    @Override // io.bidmachine.NetworkAdapter
    protected boolean isNetworkInitialized(ContextProvider contextProvider) {
        o oVar = this.f55612a;
        return oVar != null && oVar.isInitialized();
    }

    @Override // io.bidmachine.HeaderBiddingAdapter
    protected void onCollectHeaderBiddingParams(ContextProvider contextProvider, aa.d dVar, NetworkAdUnit networkAdUnit, HeaderBiddingAdRequestParams headerBiddingAdRequestParams, HeaderBiddingCollectParamsCallback headerBiddingCollectParamsCallback) {
        o oVar = this.f55612a;
        if (oVar == null) {
            headerBiddingCollectParamsCallback.onCollectFail(BMError.adapter("GAM network is null"));
            return;
        }
        c0 c0VarReserveMostExpensiveAd = oVar.reserveMostExpensiveAd(networkAdUnit, networkAdUnit.getAdFormat());
        if (c0VarReserveMostExpensiveAd == null) {
            headerBiddingCollectParamsCallback.onCollectFail(BMError.adapter("Can't find idle ad"));
            return;
        }
        HashMap map = new HashMap();
        map.put(Constants.ADMON_AD_UNIT_ID, c0VarReserveMostExpensiveAd.getAdUnitId());
        map.put("price", String.valueOf(c0VarReserveMostExpensiveAd.getPrice()));
        for (Map.Entry<String, Object> entry : c0VarReserveMostExpensiveAd.getCustomParamsMap().entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (!TextUtils.isEmpty(key) && value != null) {
                map.put(key, String.valueOf(value));
            }
        }
        headerBiddingCollectParamsCallback.onCollectFinished(map);
    }

    @Override // io.bidmachine.NetworkAdapter
    public void onLossAuction(@NonNull NetworkAdUnit networkAdUnit) throws Throwable {
        o oVar = this.f55612a;
        if (oVar != null) {
            oVar.unReserveAd(networkAdUnit);
        }
    }

    @Override // io.bidmachine.NetworkAdapter
    protected void onNetworkInitialize(ContextProvider contextProvider, InitializationParams initializationParams, NetworkConfigParams networkConfigParams, NetworkInitializationCallback networkInitializationCallback) {
        String strRemoveFromNetworkParams = networkConfigParams.removeFromNetworkParams("supported_versions_range");
        if (TextUtils.isEmpty(strRemoveFromNetworkParams)) {
            networkInitializationCallback.onFail("supported_versions_range not provided");
            return;
        }
        v6.b bVarC = VersionManager.c(strRemoveFromNetworkParams);
        if (bVarC == null) {
            networkInitializationCallback.onFail("Unsupported GAM version (VersionWrapper not found)");
            return;
        }
        Context applicationContext = contextProvider.getApplicationContext();
        if (!bVarC.isGAMPresent(applicationContext)) {
            networkInitializationCallback.onFail("GAM is absent or used unsupported version");
            return;
        }
        String strRemoveFromNetworkParams2 = networkConfigParams.removeFromNetworkParams("context");
        if (TextUtils.isEmpty(strRemoveFromNetworkParams2)) {
            networkInitializationCallback.onFail("context not provided");
            return;
        }
        Waterfall.Context contextA = a(strRemoveFromNetworkParams2);
        if (contextA == null) {
            networkInitializationCallback.onFail("context can't transform to model");
            return;
        }
        s sVar = new s(applicationContext, new a(getKey(), getNetworkName()), contextA, bVarC);
        this.f55612a = sVar;
        sVar.init(applicationContext);
        this.f55612a.cache();
        networkInitializationCallback.onSuccess();
    }

    protected GAMAdapter(String str, String str2, String str3, int i10) {
        this(str, str2, str3, i10, new AdsType[]{AdsType.Banner, AdsType.Interstitial, AdsType.Rewarded});
    }

    protected GAMAdapter(String str, String str2, String str3, int i10, AdsType[] adsTypeArr) {
        super(str, str2, str3, i10, adsTypeArr);
    }
}
