package com.kpadplayer.sdk.rtb;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.kpadplayer.general.utils.KPLogger;
import com.kpadplayer.sdk.KPError;
import com.kpadplayer.sdk.ads.AdType;
import com.kpadplayer.sdk.rtb.KPBidManager;
import com.kpadplayer.sdk.server.APIManager;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public abstract class KPBidLoader {
    private final String TAG;

    @NotNull
    private final APIManager apiManager;

    @NotNull
    private ConcurrentHashMap<String, KPBid> bidInstances;

    public static final class BidRequestDelegateWrapper implements KPBidManager.BidManagerListener {

        @NotNull
        private final KPBidLoader bidLoader;

        @NotNull
        private final KPBidRequestCallback callback;

        @NotNull
        private final String instanceId;

        public BidRequestDelegateWrapper(@NotNull KPBidLoader bidLoader, @NotNull String instanceId, @NotNull KPBidRequestCallback callback) {
            Intrinsics.checkNotNullParameter(bidLoader, "bidLoader");
            Intrinsics.checkNotNullParameter(instanceId, "instanceId");
            Intrinsics.checkNotNullParameter(callback, "callback");
            this.bidLoader = bidLoader;
            this.instanceId = instanceId;
            this.callback = callback;
        }

        @Override // com.kpadplayer.sdk.rtb.KPBidManager.BidManagerListener
        public void clearBidSession() {
            KPLogger.d("KPBidLoader", "clearBidSession");
            this.bidLoader.clearBidSession(this.instanceId);
        }

        @Override // com.kpadplayer.sdk.rtb.KPBidManager.BidManagerListener
        public void onBidResponse(@NotNull KPBidResponse bidResponse) {
            Intrinsics.checkNotNullParameter(bidResponse, "bidResponse");
            KPBid kPBid = this.bidLoader.getBidInstances().get(this.instanceId);
            if (kPBid != null) {
                kPBid.setBidResponse$kpadplayer_sdk_androidNativeRelease(bidResponse);
                this.callback.onBidResponse(kPBid);
            } else {
                KPLogger.d("KPBidLoader", "onBidResponse No bid found for instanceId: " + this.instanceId);
            }
        }

        @Override // com.kpadplayer.sdk.rtb.KPBidManager.BidManagerListener
        public void onError(@NotNull KPError error) {
            Intrinsics.checkNotNullParameter(error, "error");
            if (this.bidLoader.getBidInstances().get(this.instanceId) != null) {
                this.callback.onError(error);
                return;
            }
            KPLogger.d("KPBidLoader", "onError No bid found for instanceId: " + this.instanceId);
        }
    }

    protected KPBidLoader(@NotNull APIManager apiManager) {
        Intrinsics.checkNotNullParameter(apiManager, "apiManager");
        this.apiManager = apiManager;
        this.TAG = KPBidLoader.class.getSimpleName();
        this.bidInstances = new ConcurrentHashMap<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: requestBid$lambda-0, reason: not valid java name */
    public static final void m7741requestBid$lambda0(KPBidLoader this$0, String instanceId, KPBidRequestCallback delegate, AdType adType, Context context) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(instanceId, "$instanceId");
        Intrinsics.checkNotNullParameter(delegate, "$delegate");
        Intrinsics.checkNotNullParameter(adType, "$adType");
        Intrinsics.checkNotNullParameter(context, "$context");
        KPBid kPBid = this$0.bidInstances.get(instanceId);
        if (kPBid == null || kPBid.isExpired()) {
            KPBid newBidInstance = this$0.getNewBidInstance(new KPBidManager(adType, context, this$0.apiManager, new BidRequestDelegateWrapper(this$0, instanceId, delegate)));
            this$0.bidInstances.put(instanceId, newBidInstance);
            newBidInstance.requestBid$kpadplayer_sdk_androidNativeRelease();
        } else {
            if (kPBid.isLoaded$kpadplayer_sdk_androidNativeRelease() || kPBid.isWon$kpadplayer_sdk_androidNativeRelease()) {
                delegate.onBidResponse(kPBid);
                return;
            }
            delegate.onError(new KPError(10415, "Instance " + instanceId + " bid already requested"));
        }
    }

    public final void clearActivitySession(int i10) {
        Set<String> setKeySet = this.bidInstances.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "bidInstances.keys");
        for (String str : setKeySet) {
            KPBid kPBid = this.bidInstances.get(str);
            if (kPBid != null && kPBid.getContextId$kpadplayer_sdk_androidNativeRelease() == i10) {
                clearBidSession(str);
            }
        }
    }

    public final void clearBidSession(@NotNull String instanceId) {
        Intrinsics.checkNotNullParameter(instanceId, "instanceId");
        this.bidInstances.remove(instanceId);
        KPLogger.d(this.TAG, "Removed bid with instanceId: " + instanceId);
    }

    @NotNull
    public final ConcurrentHashMap<String, KPBid> getBidInstances() {
        return this.bidInstances;
    }

    @NotNull
    protected abstract KPBid getNewBidInstance(@NotNull KPBidManager kPBidManager);

    public final String getTAG() {
        return this.TAG;
    }

    public final void requestBid(@NotNull final Context context, @NotNull final String instanceId, @NotNull final AdType adType, @NotNull final KPBidRequestCallback delegate) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(instanceId, "instanceId");
        Intrinsics.checkNotNullParameter(adType, "adType");
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.kpadplayer.sdk.rtb.a
            @Override // java.lang.Runnable
            public final void run() {
                KPBidLoader.m7741requestBid$lambda0(this.f40068a, instanceId, delegate, adType, context);
            }
        });
    }

    public final void resetSession() {
        this.bidInstances = new ConcurrentHashMap<>();
    }

    public final void setBidInstances(@NotNull ConcurrentHashMap<String, KPBid> concurrentHashMap) {
        Intrinsics.checkNotNullParameter(concurrentHashMap, "<set-?>");
        this.bidInstances = concurrentHashMap;
    }
}
