package io.bidmachine;

import aa.d;
import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.explorestack.protobuf.Any;
import com.explorestack.protobuf.ListValue;
import com.explorestack.protobuf.Message;
import com.explorestack.protobuf.Struct;
import com.explorestack.protobuf.Value;
import com.explorestack.protobuf.adcom.Placement;
import com.explorestack.protobuf.openrtb.Openrtb;
import com.explorestack.protobuf.openrtb.Request;
import com.explorestack.protobuf.openrtb.Response;
import io.bidmachine.AdRequest;
import io.bidmachine.AdRequestParameters;
import io.bidmachine.ApiRequest;
import io.bidmachine.core.Logger;
import io.bidmachine.core.NetworkRequest;
import io.bidmachine.core.Utils;
import io.bidmachine.measurer.OMSDKSettings;
import io.bidmachine.models.RequestParams;
import io.bidmachine.protobuf.RequestExtension;
import io.bidmachine.protobuf.ResponsePayload;
import io.bidmachine.r0;
import io.bidmachine.utils.BMError;
import io.bidmachine.z4;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes9.dex */
public abstract class AdRequest<SelfType extends AdRequest, AdRequestParametersType extends AdRequestParameters, UnifiedAdRequestParamsType extends aa.d> {

    @Nullable
    @VisibleForTesting
    List<AdRequestListener<SelfType>> adRequestListeners;

    @NonNull
    private final AdRequestParametersType adRequestParameters;

    @Nullable
    t adResponse;

    @NonNull
    private final r0 adResponseLoader;

    @NonNull
    @VisibleForTesting
    final Queue<String> auctionUrlQueue;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private final String f55352id;

    @Nullable
    @VisibleForTesting
    List<e> internalAdRequestListeners;
    private final AtomicBoolean isApiRequestCanceled;
    private final AtomicBoolean isApiRequestCompleted;
    private final AtomicBoolean isDestroyed;
    private final AtomicBoolean isLoading;
    private final AtomicBoolean isRequestExpired;

    @Nullable
    private NetworkAdUnitManager networkAdUnitManager;
    private final ea.b tag = new ea.b("AdRequest");
    private final Runnable timeOutRunnable;

    @NonNull
    private final BidMachineTrackingObject trackingObject;

    @Nullable
    private UnifiedAdRequestParamsType unifiedAdRequestParams;

    /* JADX INFO: Access modifiers changed from: protected */
    public static abstract class AdRequestBuilderImpl<SelfType extends b9.n, ReturnType extends AdRequest<ReturnType, AdRequestParametersType, ?>, AdRequestParametersType extends AdRequestParameters> implements b9.n {

        @NonNull
        protected AdPlacementConfig adPlacementConfig;

        @Nullable
        @VisibleForTesting
        ResponsePayload bidPayload;

        @Nullable
        @VisibleForTesting
        AdRequestListener<ReturnType> listener;

        @Nullable
        @VisibleForTesting
        List<NetworkConfig> networkConfigList;

        @Nullable
        @VisibleForTesting
        PriceFloorParams priceFloorParams;

        @Nullable
        @VisibleForTesting
        TargetingParams targetingParams;

        @Nullable
        @VisibleForTesting
        Integer timeOutMs;

        protected AdRequestBuilderImpl(@NonNull AdPlacementConfig adPlacementConfig) {
            this.adPlacementConfig = adPlacementConfig;
        }

        private void fillAdRequestParameters(@NonNull AdRequestParametersType adrequestparameterstype) {
            adrequestparameterstype.setAdPlacementConfig(this.adPlacementConfig);
            adrequestparameterstype.setPriceFloorParams(this.priceFloorParams);
            adrequestparameterstype.setTargetingParams(this.targetingParams);
            adrequestparameterstype.setNetworkConfigList(this.networkConfigList);
            adrequestparameterstype.setTimeOutMs(this.timeOutMs);
            adrequestparameterstype.setBidPayload(this.bidPayload);
        }

        @Override // b9.n
        @NonNull
        public ReturnType build() {
            ReturnType returntype = (ReturnType) r2.j(this.bidPayload);
            if (returntype == null) {
                returntype = (ReturnType) build(createAdRequestParameters());
            }
            fillAdRequestParameters(returntype.getAdRequestParameters());
            returntype.addListener(this.listener);
            return returntype;
        }

        @NonNull
        protected abstract ReturnType build(@NonNull AdRequestParametersType adrequestparameterstype);

        @NonNull
        protected abstract AdRequestParametersType createAdRequestParameters();

        @VisibleForTesting
        void fillNetworkConfigs(@Nullable List<NetworkConfig> list) {
            if (list == null) {
                this.networkConfigList = new ArrayList();
            } else {
                this.networkConfigList = list;
            }
        }

        @Override // b9.n
        @NonNull
        public SelfType setBidPayload(@Nullable String str) {
            if (str == null) {
                this.bidPayload = null;
                return this;
            }
            try {
                this.bidPayload = ResponsePayload.parseFrom(Base64.decode(str, 0));
            } catch (Throwable th) {
                Logger.w(th);
            }
            if (this.bidPayload == null) {
                this.bidPayload = ResponsePayload.getDefaultInstance();
            }
            return this;
        }

        @Override // b9.n
        @NonNull
        @Deprecated(since = "3.5.0")
        public SelfType setCustomParams(@Nullable CustomParams customParams) {
            this.adPlacementConfig = this.adPlacementConfig.newBuilder().withCustomParams(customParams).build();
            return this;
        }

        @Override // b9.n
        @NonNull
        public SelfType setListener(@Nullable AdRequestListener<ReturnType> adRequestListener) {
            this.listener = adRequestListener;
            return this;
        }

        @Override // b9.n
        @NonNull
        public SelfType setLoadingTimeOut(@Nullable Integer num) {
            this.timeOutMs = num;
            return this;
        }

        @Override // b9.n
        @NonNull
        public SelfType setNetworks(@Nullable List<NetworkConfig> list) {
            fillNetworkConfigs(list);
            return this;
        }

        @Override // b9.n
        @NonNull
        @Deprecated(since = "3.5.0")
        public SelfType setPlacementId(@Nullable String str) {
            this.adPlacementConfig = this.adPlacementConfig.newBuilder().withPlacementId(str).build();
            return this;
        }

        @Override // b9.n
        @NonNull
        public SelfType setPriceFloorParams(@Nullable PriceFloorParams priceFloorParams) {
            this.priceFloorParams = priceFloorParams;
            return this;
        }

        @Override // b9.n
        @NonNull
        public SelfType setTargetingParams(@Nullable TargetingParams targetingParams) {
            this.targetingParams = targetingParams;
            return this;
        }

        @Override // b9.n
        @NonNull
        public SelfType setNetworks(@Nullable String str) {
            ArrayList arrayList = null;
            if (!TextUtils.isEmpty(str)) {
                try {
                    ArrayList arrayList2 = new ArrayList();
                    try {
                        JSONArray jSONArray = new JSONArray(str);
                        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                            NetworkConfig networkConfigH = r4.h(g2.e().g(), jSONArray.getJSONObject(i10));
                            if (networkConfigH != null) {
                                arrayList2.add(networkConfigH);
                            }
                        }
                        arrayList = arrayList2;
                    } catch (Exception e10) {
                        e = e10;
                        arrayList = arrayList2;
                        Logger.w(e);
                    }
                } catch (Exception e11) {
                    e = e11;
                }
            }
            fillNetworkConfigs(arrayList);
            return this;
        }

        @Override // b9.n
        @NonNull
        @Deprecated
        public SelfType setSessionAdParams(@Nullable SessionAdParams sessionAdParams) {
            return this;
        }
    }

    public interface AdRequestListener<AdRequestType extends AdRequest> {
        void onRequestExpired(@NonNull AdRequestType adrequesttype);

        void onRequestFailed(@NonNull AdRequestType adrequesttype, @NonNull BMError bMError);

        void onRequestSuccess(@NonNull AdRequestType adrequesttype, @NonNull b9.c cVar);
    }

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            t tVarL = AdResponseManager.get().l(AdRequest.this.adRequestParameters);
            if (tVarL != null) {
                AdRequest.this.processApiRequestSuccess(tVarL);
            } else {
                AdRequest.this.processApiRequestFail(BMError.f65012f, false);
                AdRequest.this.cancel();
            }
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f55354a;

        b(Context context) {
            this.f55354a = context;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ String b() {
            return "Request start";
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                AdRequest.this.cancel();
                AdRequest.this.unsubscribeTimeOut();
                AdRequest<?, ?, ?> adRequest = AdRequest.this;
                t tVar = adRequest.adResponse;
                if (tVar != null) {
                    tVar.detachAdRequest(adRequest);
                    AdRequest.this.adResponse = null;
                }
                AdRequest.this.isApiRequestCanceled.set(false);
                AdRequest.this.isApiRequestCompleted.set(false);
                AdRequest.this.subscribeTimeOut();
                AdRequest.this.log(new ga.b() { // from class: io.bidmachine.k
                    @Override // ga.b
                    public final Object get() {
                        return AdRequest.b.b();
                    }
                });
                AdRequest.this.trackingObject.eventStart(TrackEventType.AuctionRequest);
                ResponsePayload bidPayload = AdRequest.this.adRequestParameters.getBidPayload();
                if (bidPayload != null) {
                    AdRequest.this.processBidPayload(bidPayload);
                } else {
                    AdRequest.this.processRequestObject(this.f55354a);
                }
            } catch (Throwable th) {
                Logger.w(th);
                AdRequest.this.processRequestFail(BMError.throwable("Exception loading ad request", th));
            }
        }
    }

    class c implements z4.a {
        c() {
        }

        @Override // io.bidmachine.z4.a
        public void onFail(@NonNull BMError bMError) {
            AdRequest.this.processApiRequestFail(bMError);
        }

        @Override // io.bidmachine.z4.a
        public void onSuccess(@NonNull t tVar) {
            AdRequest.this.processApiRequestSuccess(tVar);
        }
    }

    class d implements r0.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f55357a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ApiRequest.Builder f55358b;

        d(String str, ApiRequest.Builder builder) {
            this.f55357a = str;
            this.f55358b = builder;
        }

        @Override // io.bidmachine.r0.a
        public void onCancel() {
            AdRequest.this.processApiRequestCancel();
        }

        @Override // io.bidmachine.r0.a
        public void onFail(@Nullable BMError bMError) {
            AdRequest.this.processApiRequestLoadedFail(this.f55358b, bMError);
        }

        @Override // io.bidmachine.r0.a
        public void onSuccess(@NonNull t tVar) {
            AdRequest.this.setAuctionUrl(this.f55357a);
            AdRequest.this.processApiRequestSuccess(tVar);
        }
    }

    interface e {
        void onRequestDestroyed(@NonNull AdRequest adRequest);
    }

    protected AdRequest(@NonNull AdRequestParametersType adrequestparameterstype) {
        String string = UUID.randomUUID().toString();
        this.f55352id = string;
        this.isLoading = new AtomicBoolean(false);
        this.isApiRequestCanceled = new AtomicBoolean(false);
        this.isApiRequestCompleted = new AtomicBoolean(false);
        this.isRequestExpired = new AtomicBoolean(false);
        this.isDestroyed = new AtomicBoolean(false);
        this.timeOutRunnable = new a();
        this.trackingObject = new BidMachineTrackingObject(string);
        this.adRequestParameters = adrequestparameterstype;
        this.adResponseLoader = new r0(string);
        this.auctionUrlQueue = new LinkedList();
    }

    private boolean canProcessApiRequestResult() {
        return (isCompleted() || isCanceled() || isDestroyed()) ? false : true;
    }

    private boolean canSendApiRequest() {
        return !isDestroyed();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String lambda$collectNetworkConfig$0(NetworkConfig networkConfig, String str) {
        return String.format("%s was removed from AdRequest: %s", networkConfig.getNetworkKey(), str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String lambda$destroy$3() {
        return "destroy";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String lambda$log$7(ga.b bVar) {
        return String.format("%s - %s", this.adRequestParameters.getAdsType(), bVar.get());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String lambda$logError$8(ga.b bVar) {
        return String.format("%s - %s", this.adRequestParameters.getAdsType(), bVar.get());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String lambda$notifyMediationLoss$2(String str, Double d10) {
        return String.format("notifyMediationLoss (winnerNetworkName - %s, winnerNetworkPrice - %s)", str, d10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String lambda$notifyMediationWin$1() {
        return "notifyMediationWin";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String lambda$processApiRequestSuccess$5(t tVar) {
        return String.format("Request success - %s", tVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String lambda$processExpired$4() {
        return "Request expired";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String lambda$processRequestFail$6(BMError bMError) {
        return String.format("Request fail - %s", bMError);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void log(@NonNull final ga.b bVar) {
        Logger.d(this.tag, new ga.b() { // from class: io.bidmachine.d
            @Override // ga.b
            public final Object get() {
                return this.f56446a.lambda$log$7(bVar);
            }
        });
    }

    private void logError(@NonNull final ga.b bVar) {
        Logger.e(this.tag, new ga.b() { // from class: io.bidmachine.h
            @Override // ga.b
            public final Object get() {
                return this.f56503a.lambda$logError$8(bVar);
            }
        });
    }

    @NonNull
    private NetworkAdUnitManager obtainNetworkAdUnitManager() {
        if (this.networkAdUnitManager == null) {
            this.networkAdUnitManager = new NetworkAdUnitManager();
        }
        return this.networkAdUnitManager;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void processApiRequestCancel() {
        if (canProcessApiRequestResult()) {
            setLoading(false);
            this.isApiRequestCanceled.set(true);
            unsubscribeTimeOut();
            this.trackingObject.eventFinish(TrackEventType.AuctionRequestCancel, getAdsType(), (z9.a) null, (BMError) null);
            this.trackingObject.clearEvent(TrackEventType.AuctionRequest);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void processRequestObject(@NonNull Context context) {
        prepareUrls();
        Object objBuild = build(context);
        if (objBuild instanceof Request) {
            processRequestBuilder(new ApiRequest.Builder().setRequestData((Request) objBuild).setDataBinder(getAdsType().getBinder()), pollUrl());
        } else {
            processRequestFail(objBuild instanceof BMError ? (BMError) objBuild : BMError.internal("Failed to create ad request"));
        }
    }

    private void setLoading(boolean z10) {
        this.isLoading.set(z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void subscribeTimeOut() {
        int iObtainTimeOutMs = obtainTimeOutMs();
        if (iObtainTimeOutMs > 0) {
            Utils.onBackgroundThread(this.timeOutRunnable, iObtainTimeOutMs);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void unsubscribeTimeOut() {
        Utils.cancelBackgroundThreadTask(this.timeOutRunnable);
    }

    void addInternalListener(@Nullable e eVar) {
        if (eVar != null) {
            if (this.internalAdRequestListeners == null) {
                this.internalAdRequestListeners = new CopyOnWriteArrayList();
            }
            this.internalAdRequestListeners.add(eVar);
        }
    }

    public void addListener(@Nullable AdRequestListener<SelfType> adRequestListener) {
        if (adRequestListener != null) {
            if (this.adRequestListeners == null) {
                this.adRequestListeners = new CopyOnWriteArrayList();
            }
            this.adRequestListeners.add(adRequestListener);
        }
    }

    @Nullable
    @VisibleForTesting
    Object build(@NonNull Context context) {
        try {
            String strR = g2.e().r();
            if (TextUtils.isEmpty(strR)) {
                return BMError.notFound("SellerId");
            }
            g2 g2VarE = g2.e();
            SessionManager sessionManager = SessionManager.get();
            AdvertisingDataManager.d(context);
            TargetingParams targetingParams = (TargetingParams) RequestParams.resolveParams(this.adRequestParameters.getTargetingParams(), g2VarE.t());
            y5 y5VarV = g2VarE.v();
            PriceFloorParams priceFloorParams = this.adRequestParameters.getPriceFloorParams();
            Map<String, Double> priceFloors = (priceFloorParams == null || priceFloorParams.getPriceFloors().isEmpty()) ? g2VarE.n().getPriceFloors() : priceFloorParams.getPriceFloors();
            if (priceFloors.isEmpty()) {
                return BMError.notFound("PriceFloors");
            }
            Request.Builder builderNewBuilder = Request.newBuilder();
            Request.Item.Builder builderNewBuilder2 = Request.Item.newBuilder();
            builderNewBuilder2.setId(UUID.randomUUID().toString());
            builderNewBuilder2.setQty(1);
            for (Map.Entry<String, Double> entry : priceFloors.entrySet()) {
                Request.Item.Deal.Builder builderNewBuilder3 = Request.Item.Deal.newBuilder();
                builderNewBuilder3.setId(entry.getKey());
                builderNewBuilder3.setFlr(entry.getValue().doubleValue());
                builderNewBuilder3.setFlrcur("USD");
                builderNewBuilder2.addDeal(builderNewBuilder3);
            }
            builderNewBuilder.setContext(Any.pack(RequestDataRetriever.collectContext(context, g2VarE, y5VarV, targetingParams, null, getAdsType())));
            builderNewBuilder.setTest(g2VarE.D());
            builderNewBuilder.addCur("USD");
            builderNewBuilder.setAt(2);
            builderNewBuilder.setTmax(10000);
            Placement.Builder builderNewBuilder4 = Placement.newBuilder();
            builderNewBuilder4.setSsai(0);
            builderNewBuilder4.setSdk(BidMachine.NAME);
            builderNewBuilder4.setSdkver("3.5.0");
            builderNewBuilder4.setSecure(!Utils.canUseCleartextTraffic());
            for (Message.Builder builder : collectPlacementFormats(context, null, this.adRequestParameters.getAdPlacementConfig())) {
                if (builder instanceof Placement.DisplayPlacement.Builder) {
                    Placement.DisplayPlacement.Builder builder2 = (Placement.DisplayPlacement.Builder) builder;
                    onBeforeSetDisplayPlacementBuilder(builder2);
                    builderNewBuilder4.setDisplay(builder2);
                } else {
                    if (!(builder instanceof Placement.VideoPlacement.Builder)) {
                        throw new IllegalArgumentException("Unsupported display type: " + builder);
                    }
                    Placement.VideoPlacement.Builder builder3 = (Placement.VideoPlacement.Builder) builder;
                    onBeforeSetVideoPlacementBuilder(builder3);
                    builderNewBuilder4.setVideo(builder3);
                }
            }
            Struct.Builder builderNewBuilder5 = Struct.newBuilder();
            OMSDKSettings.fillExtension(builderNewBuilder5);
            ListValue.Builder builderNewBuilder6 = ListValue.newBuilder();
            Iterator it = AdResponseManager.get().k(this.adRequestParameters).iterator();
            while (it.hasNext()) {
                builderNewBuilder6.addValues(((t) it.next()).m());
            }
            if (builderNewBuilder6.getValuesCount() > 0) {
                builderNewBuilder5.putFields("bid_cache", Value.newBuilder().setListValue(builderNewBuilder6).build());
            }
            if (builderNewBuilder5.getFieldsCount() > 0) {
                builderNewBuilder4.setExt(builderNewBuilder5);
            }
            onBuildPlacement(builderNewBuilder4);
            builderNewBuilder2.setSpec(Any.pack(builderNewBuilder4.build()));
            builderNewBuilder.addItem(builderNewBuilder2.build());
            Struct.Builder builderNewBuilder7 = Struct.newBuilder();
            Struct privateStruct = ExtraParamsManager.get().getPrivateStruct(context);
            if (privateStruct != null) {
                builderNewBuilder7.putAllFields(privateStruct.getFieldsMap());
            }
            if (builderNewBuilder7.getFieldsCount() > 0) {
                builderNewBuilder.setExt(builderNewBuilder7.build());
            }
            RequestExtension.Builder builderNewBuilder8 = RequestExtension.newBuilder();
            builderNewBuilder8.setSellerId(strR);
            String strJ = g2VarE.j();
            if (!TextUtils.isEmpty(strJ)) {
                builderNewBuilder8.setIfv(strJ);
            }
            builderNewBuilder8.setBmIfv(g2VarE.J(context));
            builderNewBuilder8.setSessionId(sessionManager.getSessionId());
            builderNewBuilder.addExtProto(Any.pack(builderNewBuilder8.build()));
            return builderNewBuilder.build();
        } catch (Throwable th) {
            Logger.w(th);
            return BMError.throwable("Exception creating ad request", th);
        }
    }

    void cancel() {
        this.adResponseLoader.cancel();
    }

    void clearNetworkAdUnits() {
        obtainNetworkAdUnitManager().notifyNetworkClearAuction();
    }

    @NonNull
    @VisibleForTesting
    List<NetworkConfig> collectNetworkConfig(@NonNull Context context, @NonNull AdsType adsType, @Nullable List<String> list) {
        HashMap map = new HashMap();
        List<NetworkConfig> networkConfigList = this.adRequestParameters.getNetworkConfigList();
        if (networkConfigList == null) {
            Utils.putAll(map, NetworkRegistry.copyOrNullInitializedNetworkConfigs(adsType));
        } else {
            map.putAll(NetworkRegistry.createInitNetworkConfigMap());
            for (final NetworkConfig networkConfig : networkConfigList) {
                final String strCheckAndPutNetwork = NetworkRegistry.checkAndPutNetwork(context, adsType, networkConfig, map);
                if (strCheckAndPutNetwork != null) {
                    logError(new ga.b() { // from class: io.bidmachine.j
                        @Override // ga.b
                        public final Object get() {
                            return AdRequest.lambda$collectNetworkConfig$0(networkConfig, strCheckAndPutNetwork);
                        }
                    });
                }
            }
        }
        if (list != null) {
            Iterator it = map.entrySet().iterator();
            while (it.hasNext()) {
                if (!list.contains((String) ((Map.Entry) it.next()).getKey())) {
                    it.remove();
                }
            }
        }
        Utils.putAll(map, NetworkRegistry.copyOrNullInitializedCoreNetworkConfigs(adsType));
        return new ArrayList(map.values());
    }

    @NonNull
    List<Message.Builder> collectPlacementFormats(@NonNull Context context, @Nullable List<String> list, @Nullable AdPlacementConfig adPlacementConfig) throws IllegalStateException {
        ArrayList arrayList = new ArrayList();
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        AdsType adsType = getAdsType();
        adsType.collectPlacements(new SimpleContextProvider(context), this, obtainUnifiedRequestParams(), collectNetworkConfig(context, adsType, list), arrayList, copyOnWriteArrayList, adPlacementConfig, g2.e().m());
        this.networkAdUnitManager = new NetworkAdUnitManager(copyOnWriteArrayList);
        return arrayList;
    }

    @NonNull
    protected abstract UnifiedAdRequestParamsType createUnifiedAdRequestParams(@NonNull AdRequestParametersType adrequestparameterstype, @NonNull TargetingParams targetingParams, @NonNull b9.d dVar);

    public void destroy() {
        if (this.isDestroyed.compareAndSet(false, true)) {
            log(new ga.b() { // from class: io.bidmachine.g
                @Override // ga.b
                public final Object get() {
                    return AdRequest.lambda$destroy$3();
                }
            });
            this.trackingObject.eventFinish(TrackEventType.AuctionRequestDestroy, getAdsType(), this.adResponse, (BMError) null);
            cancel();
            unsubscribeTimeOut();
            this.trackingObject.clear();
            BidMachineFetcher.release(this);
            notifyRequestDestroyed();
            this.unifiedAdRequestParams = null;
            t tVar = this.adResponse;
            if (tVar != null) {
                tVar.detachAdRequest(this);
                this.adResponse = null;
            }
        }
    }

    @NonNull
    public AdRequestParametersType getAdRequestParameters() {
        return this.adRequestParameters;
    }

    @Nullable
    t getAdResponse() {
        return this.adResponse;
    }

    @NonNull
    protected final AdsType getAdsType() {
        return this.adRequestParameters.getAdsType();
    }

    @Nullable
    public b9.c getAuctionResult() {
        t tVar = this.adResponse;
        if (tVar != null) {
            return tVar.getAuctionResult();
        }
        return null;
    }

    boolean isAdResponseExpired() {
        t tVar = this.adResponse;
        return tVar != null && tVar.isExpired();
    }

    @VisibleForTesting
    boolean isBidPayloadValid(@NonNull ResponsePayload responsePayload) {
        Placement requestItemSpec = responsePayload.getRequestItemSpec();
        try {
            if (requestItemSpec != Placement.getDefaultInstance()) {
                if (!this.adRequestParameters.isPlacementObjectValid(requestItemSpec)) {
                    return false;
                }
            }
            return true;
        } catch (Throwable th) {
            Logger.w(th);
            return false;
        }
    }

    boolean isCanceled() {
        return this.isApiRequestCanceled.get();
    }

    boolean isCompleted() {
        return this.isApiRequestCompleted.get();
    }

    public boolean isDestroyed() {
        return this.isDestroyed.get();
    }

    public boolean isExpired() {
        return isAdResponseExpired() || this.isRequestExpired.get();
    }

    boolean isLoading() {
        return this.isLoading.get();
    }

    boolean isPlacementBuilderMatch(@NonNull b7.o oVar) {
        return true;
    }

    public void notifyMediationLoss() {
        notifyMediationLoss(null, null);
    }

    public void notifyMediationWin() {
        if (isCompleted()) {
            log(new ga.b() { // from class: io.bidmachine.b
                @Override // ga.b
                public final Object get() {
                    return AdRequest.lambda$notifyMediationWin$1();
                }
            });
            this.trackingObject.eventFinish(TrackEventType.MediationWin, getAdsType(), this.adResponse, isDestroyed() ? BMError.f65016j : isExpired() ? BMError.f65015i : null);
        }
    }

    void notifyRequestDestroyed() {
        List<e> list = this.internalAdRequestListeners;
        if (list != null) {
            Iterator<e> it = list.iterator();
            while (it.hasNext()) {
                it.next().onRequestDestroyed(this);
            }
        }
    }

    @VisibleForTesting
    int obtainTimeOutMs() {
        Integer timeOutMs;
        int iP = g2.e().p();
        return (iP > 0 || (timeOutMs = this.adRequestParameters.getTimeOutMs()) == null || timeOutMs.intValue() <= 0) ? iP : timeOutMs.intValue();
    }

    @NonNull
    final UnifiedAdRequestParamsType obtainUnifiedRequestParams() {
        if (this.unifiedAdRequestParams == null) {
            g2 g2VarE = g2.e();
            this.unifiedAdRequestParams = (UnifiedAdRequestParamsType) createUnifiedAdRequestParams(this.adRequestParameters, (TargetingParams) RequestParams.resolveParams(this.adRequestParameters.getTargetingParams(), g2VarE.t()), g2VarE.v());
        }
        return this.unifiedAdRequestParams;
    }

    protected void onBeforeSetDisplayPlacementBuilder(@NonNull Placement.DisplayPlacement.Builder builder) {
    }

    protected void onBeforeSetVideoPlacementBuilder(@NonNull Placement.VideoPlacement.Builder builder) {
    }

    protected void onBuildPlacement(@NonNull Placement.Builder builder) {
    }

    @VisibleForTesting
    String pollUrl() {
        if (this.auctionUrlQueue.isEmpty()) {
            this.auctionUrlQueue.addAll(UrlProvider.getAuctionUrlQueue());
        }
        return this.auctionUrlQueue.poll();
    }

    @VisibleForTesting
    void prepareUrls() {
        this.auctionUrlQueue.clear();
        this.auctionUrlQueue.addAll(UrlProvider.getAuctionUrlQueue());
    }

    @VisibleForTesting
    void processApiRequestFail(@Nullable BMError bMError) {
        processApiRequestFail(bMError, true);
    }

    @VisibleForTesting
    void processApiRequestLoadedFail(@NonNull ApiRequest.Builder<Request, Response> builder, @Nullable BMError bMError) {
        String strPoll;
        if (canProcessApiRequestResult()) {
            if (bMError == BMError.f65025s || (strPoll = this.auctionUrlQueue.poll()) == null) {
                processApiRequestFail(bMError);
            } else {
                processRequestBuilder(builder, strPoll);
            }
        }
    }

    @VisibleForTesting
    void processApiRequestSuccess(@NonNull final t tVar) {
        if (!canProcessApiRequestResult()) {
            tVar.detachAdRequest(this);
            return;
        }
        setLoading(false);
        this.isApiRequestCompleted.set(true);
        unsubscribeTimeOut();
        log(new ga.b() { // from class: io.bidmachine.i
            @Override // ga.b
            public final Object get() {
                return AdRequest.lambda$processApiRequestSuccess$5(tVar);
            }
        });
        setAdResponse(tVar);
        tVar.attachAdRequest(this);
        List<AdRequestListener<SelfType>> list = this.adRequestListeners;
        if (list != null) {
            Iterator<AdRequestListener<SelfType>> it = list.iterator();
            while (it.hasNext()) {
                it.next().onRequestSuccess(this, tVar.getAuctionResult());
            }
        }
        Iterator it2 = g2.e().f().iterator();
        while (it2.hasNext()) {
            ((AdRequestListener) it2.next()).onRequestSuccess(this, tVar.getAuctionResult());
        }
        this.trackingObject.eventFinish(TrackEventType.AuctionRequest, getAdsType(), tVar, (BMError) null);
    }

    protected void processBidPayload(@NonNull ResponsePayload responsePayload) {
        if (responsePayload == ResponsePayload.getDefaultInstance()) {
            processRequestFail(BMError.incorrectContent("BidPayload has invalid content"));
            return;
        }
        if (!isBidPayloadValid(responsePayload)) {
            processRequestFail(BMError.incorrectContent("BidPayload does not match with AdRequest"));
            return;
        }
        Openrtb responseCache = responsePayload.getResponseCache();
        if (responseCache != null && responseCache != Openrtb.getDefaultInstance()) {
            z4.a(this.adRequestParameters, obtainNetworkAdUnitManager(), responseCache.getResponse(), new c());
            return;
        }
        String responseCacheUrl = responsePayload.getResponseCacheUrl();
        if (TextUtils.isEmpty(responseCacheUrl) || !Utils.isHttpUrl(responseCacheUrl)) {
            processRequestFail(BMError.incorrectContent("BidPayload does not contain Response or URL"));
        } else {
            retrieveBody(responseCacheUrl);
        }
    }

    void processExpired() {
        log(new ga.b() { // from class: io.bidmachine.e
            @Override // ga.b
            public final Object get() {
                return AdRequest.lambda$processExpired$4();
            }
        });
        this.isRequestExpired.set(true);
        List<AdRequestListener<SelfType>> list = this.adRequestListeners;
        if (list != null) {
            Iterator<AdRequestListener<SelfType>> it = list.iterator();
            while (it.hasNext()) {
                it.next().onRequestExpired(this);
            }
        }
        Iterator it2 = g2.e().f().iterator();
        while (it2.hasNext()) {
            ((AdRequestListener) it2.next()).onRequestExpired(this);
        }
        this.trackingObject.eventFinish(TrackEventType.AuctionRequestExpired, getAdsType(), this.adResponse, (BMError) null);
    }

    @VisibleForTesting
    void processRequestBuilder(@NonNull ApiRequest.Builder<Request, Response> builder, @NonNull String str) {
        if (canSendApiRequest()) {
            builder.url(str);
            this.adResponseLoader.load(this.adRequestParameters, obtainNetworkAdUnitManager(), builder, new d(str, builder));
        }
    }

    @VisibleForTesting
    void processRequestFail(@NonNull BMError bMError) {
        processRequestFail(bMError, true);
    }

    void removeInternalListener(@Nullable e eVar) {
        List<e> list = this.internalAdRequestListeners;
        if (list == null || eVar == null) {
            return;
        }
        list.remove(eVar);
    }

    public void removeListener(@Nullable AdRequestListener<SelfType> adRequestListener) {
        List<AdRequestListener<SelfType>> list = this.adRequestListeners;
        if (list == null || adRequestListener == null) {
            return;
        }
        list.remove(adRequestListener);
    }

    public void request(@NonNull Context context) {
        if (!g2.e().B()) {
            processRequestFail(BMError.internal("BidMachine not initialized"));
            return;
        }
        if (isDestroyed()) {
            processRequestFail(BMError.f65016j);
            return;
        }
        BMError bMErrorVerifyRequest = verifyRequest();
        if (bMErrorVerifyRequest != null) {
            processRequestFail(bMErrorVerifyRequest);
        } else {
            if (isLoading()) {
                return;
            }
            setLoading(true);
            AdRequestExecutor.get().execute(new b(context.getApplicationContext()));
        }
    }

    @VisibleForTesting
    void retrieveBody(@NonNull String str) {
        processRequestBuilder(new ApiRequest.Builder().setMethod(NetworkRequest.Method.Get).setDataBinder(new ApiRequest.ApiResponseAuctionDataBinder()), str);
    }

    void setAdResponse(@Nullable t tVar) {
        this.adResponse = tVar;
        this.trackingObject.setAdResponse(tVar);
    }

    void setAuctionUrl(@NonNull String str) {
        this.auctionUrlQueue.clear();
        this.auctionUrlQueue.add(str);
    }

    @NonNull
    public String toString() {
        return this.tag.toString();
    }

    protected BMError verifyRequest() {
        return null;
    }

    public void notifyMediationLoss(@Nullable final String str, @Nullable final Double d10) {
        if (isCompleted()) {
            log(new ga.b() { // from class: io.bidmachine.c
                @Override // ga.b
                public final Object get() {
                    return AdRequest.lambda$notifyMediationLoss$2(str, d10);
                }
            });
            this.trackingObject.eventFinish(TrackEventType.MediationLoss, getAdsType(), new z9.a().setNetworkName(str).setPrice(d10), isDestroyed() ? BMError.f65016j : isExpired() ? BMError.f65015i : null);
        }
    }

    @VisibleForTesting
    void processApiRequestFail(@Nullable BMError bMError, boolean z10) {
        if (canProcessApiRequestResult()) {
            setLoading(false);
            this.isApiRequestCompleted.set(true);
            if (bMError == null) {
                bMError = BMError.f65025s;
            }
            processRequestFail(bMError, z10);
        }
    }

    @VisibleForTesting
    void processRequestFail(@NonNull final BMError bMError, boolean z10) {
        log(new ga.b() { // from class: io.bidmachine.f
            @Override // ga.b
            public final Object get() {
                return AdRequest.lambda$processRequestFail$6(bMError);
            }
        });
        unsubscribeTimeOut();
        if (z10) {
            clearNetworkAdUnits();
        }
        List<AdRequestListener<SelfType>> list = this.adRequestListeners;
        if (list != null) {
            Iterator<AdRequestListener<SelfType>> it = list.iterator();
            while (it.hasNext()) {
                it.next().onRequestFailed(this, bMError);
            }
        }
        Iterator it2 = g2.e().f().iterator();
        while (it2.hasNext()) {
            ((AdRequestListener) it2.next()).onRequestFailed(this, bMError);
        }
        this.trackingObject.eventFinish(TrackEventType.AuctionRequest, getAdsType(), (z9.a) null, bMError);
    }
}
