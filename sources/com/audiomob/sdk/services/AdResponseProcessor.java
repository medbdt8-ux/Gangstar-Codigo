package com.audiomob.sdk.services;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.audiomob.sdk.data.enums.AdRequestResult;
import com.audiomob.sdk.data.models.InternalAudioAd;
import com.audiomob.sdk.data.network.Resource;
import com.audiomob.sdk.data.responses.AdResponse;
import com.audiomob.sdk.data.responses.AdResponseAdUnit;
import com.audiomob.sdk.data.responses.AudiomobAds;
import com.audiomob.sdk.interfaces.utility.IAMDebug;
import com.audiomob.sdk.services.exceptionhandler.ErrorHandler;
import com.audiomob.sdk.services.exceptionhandler.UnknownError;
import com.audiomob.sdk.utility.ApiStatusCodes;
import com.unity3d.ads.gatewayclient.CommonGatewayClient;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
public final class AdResponseProcessor {

    @NotNull
    private final IAMDebug amDebug;

    @NotNull
    private final ErrorHandler errorHandler;

    public AdResponseProcessor(@NotNull ErrorHandler errorHandler, @NotNull IAMDebug amDebug) {
        Intrinsics.checkNotNullParameter(errorHandler, "errorHandler");
        Intrinsics.checkNotNullParameter(amDebug, "amDebug");
        this.errorHandler = errorHandler;
        this.amDebug = amDebug;
    }

    private final InternalAudioAd createAudioAd(AdResponseAdUnit adResponseAdUnit, AdResponse adResponse, boolean z10) {
        return new InternalAudioAd(adResponse.getId(), adResponse.getEcpm(), adResponse.getCreative(), adResponse.getVerification(), adResponse.getTrackingEvents(), adResponse.getFeatures(), adResponseAdUnit.getId(), adResponseAdUnit.getPlacement(), adResponseAdUnit.getBannerSize(), z10);
    }

    private final Pair<AdRequestResult, List<InternalAudioAd>> handleAdRequestFailure(Integer num, String str, boolean z10, String str2) {
        AdRequestResult adRequestResult;
        if (num != null && num.intValue() == 204) {
            logAdResult(z10, "Ad request ended: no ad available.");
            adRequestResult = AdRequestResult.NO_AD_AVAILABLE;
        } else if (num != null && num.intValue() == 401) {
            logAdResult(z10, "Ad request failed: authentication error, please check that you have added your asset to the dashboard and your API key is correct.");
            adRequestResult = AdRequestResult.FAILED;
        } else if (num != null && num.intValue() == 422) {
            logAdResult(z10, "Ad request failed: invalid ad unit.");
            adRequestResult = AdRequestResult.INVALID_AD_UNIT;
        } else if (num != null && num.intValue() == 410) {
            logAdResult(z10, "Ad request failed: ad unit not found.");
            adRequestResult = AdRequestResult.AD_UNIT_NOT_FOUND;
        } else if (num != null && num.intValue() == 412) {
            logAdResult(z10, "Ad request failed: device not audible, ad request not made.");
            adRequestResult = AdRequestResult.DEVICE_NOT_AUDIBLE;
        } else if (num != null && num.intValue() == 429) {
            logAdResult(z10, "Ad request failed: frequency cap reached for this session.");
            adRequestResult = AdRequestResult.FREQUENCY_CAP_REACHED;
        } else {
            logAdResult(true, "Ad request failed. Error: " + str);
            if (num != null) {
                ErrorHandler.DefaultImpls.recordError$default(this.errorHandler, new UnknownError(num.intValue(), str), null, null, 6, null);
            }
            adRequestResult = AdRequestResult.FAILED;
        }
        if (num != null && num.intValue() >= 400 && num.intValue() < 600 && !b0.listOf((Object[]) new Integer[]{410, 412, Integer.valueOf(TypedValues.CycleType.TYPE_CUSTOM_WAVE_SHAPE), Integer.valueOf(CommonGatewayClient.CODE_TOO_MANY_REQUESTS)}).contains(num)) {
            ErrorHandler.DefaultImpls.recordError$default(this.errorHandler, new UnknownError(num.intValue(), str), null, str2, 2, null);
        }
        return new Pair<>(adRequestResult, null);
    }

    static /* synthetic */ Pair handleAdRequestFailure$default(AdResponseProcessor adResponseProcessor, Integer num, String str, boolean z10, String str2, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            str2 = null;
        }
        return adResponseProcessor.handleAdRequestFailure(num, str, z10, str2);
    }

    private final Pair<AdRequestResult, List<InternalAudioAd>> handleAdRequestSuccess(Response<AudiomobAds> response, boolean z10) {
        if (response.code() != ApiStatusCodes.INSTANCE.getSUCCESS_CODE()) {
            return handleAdRequestFailure$default(this, Integer.valueOf(response.code()), response.message(), z10, null, 8, null);
        }
        AudiomobAds audiomobAdsBody = response.body();
        if (audiomobAdsBody == null || audiomobAdsBody.getAds().isEmpty()) {
            return handleAdRequestFailure(Integer.valueOf(response.code()), "response.body()?.ads is null or empty", z10, audiomobAdsBody != null ? audiomobAdsBody.getId() : null);
        }
        ArrayList arrayList = new ArrayList();
        Iterator<AdResponse> it = audiomobAdsBody.getAds().iterator();
        while (it.hasNext()) {
            arrayList.add(createAudioAd(audiomobAdsBody.getAdUnit(), it.next(), z10));
        }
        this.amDebug.log("Ad request completed.");
        return new Pair<>(AdRequestResult.FINISHED, arrayList);
    }

    private final void logAdResult(boolean z10, String str) {
        if (z10) {
            this.amDebug.log(str);
        } else {
            this.amDebug.print(str);
        }
    }

    @NotNull
    public final Pair<AdRequestResult, List<InternalAudioAd>> processResponse(@NotNull Resource<Response<AudiomobAds>> resource, boolean z10) {
        Intrinsics.checkNotNullParameter(resource, "resource");
        try {
            if (resource instanceof Resource.Success) {
                return handleAdRequestSuccess((Response) ((Resource.Success) resource).getValue(), z10);
            }
            if (resource instanceof Resource.Failed) {
                return handleAdRequestFailure$default(this, Integer.valueOf(((Resource.Failed) resource).getErrorType()), ((Resource.Failed) resource).getMessage(), z10, null, 8, null);
            }
            if (resource instanceof Resource.Loading) {
                return new Pair<>(AdRequestResult.FAILED, null);
            }
            throw new NoWhenBranchMatchedException();
        } catch (Exception e10) {
            return handleAdRequestFailure$default(this, null, e10.getMessage(), z10, null, 8, null);
        }
    }
}
