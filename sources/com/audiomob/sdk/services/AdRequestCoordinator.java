package com.audiomob.sdk.services;

import android.content.Context;
import com.audiomob.sdk.interfaces.managers.IAdRequestManager;
import com.audiomob.sdk.interfaces.utility.IAMDebug;
import com.audiomob.sdk.interfaces.utility.IAdvertisingIdClientCallback;
import com.audiomob.sdk.interfaces.utility.IAdvertisingIdUtility;
import com.audiomob.sdk.interfaces.utility.IDeviceUtility;
import com.audiomob.sdk.interfaces.utility.IRegulatoryService;
import com.audiomob.sdk.managers.AudiomobSettings;
import com.audiomob.sdk.managers.NetworkModule;
import com.audiomob.sdk.repositories.SessionRepository;
import com.audiomob.sdk.services.exceptionhandler.ErrorHandler;
import com.audiomob.sdk.utility.DeveloperUtility;
import com.audiomob.sdk.utility.InternetCheckService;
import com.fyber.inneractive.sdk.bidder.TokenParametersOuterClass$TokenParameters;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class AdRequestCoordinator implements IAdRequestManager, IAdvertisingIdClientCallback {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @NotNull
    private final AdRequestBuilder adRequestBuilder;

    @NotNull
    private final AdRequestService adRequestService;

    @NotNull
    private final AdResponseProcessor adResponseProcessor;

    @NotNull
    private String advertisingId;

    @NotNull
    private final IAMDebug amDebug;

    @NotNull
    private final AudiomobSettings audiomobSettings;

    @NotNull
    private final InternetCheckService internetCheckService;

    public static final class Companion {
        public /* synthetic */ Companion(l lVar) {
            this();
        }

        @NotNull
        public final AdRequestCoordinatorResult create(@NotNull Context context, @NotNull NetworkModule networkModule, @NotNull SessionRepository sessionRepository, @NotNull AudiomobSettings audiomobSettings, @NotNull String sdkVersion, @Nullable String str, @NotNull IAdvertisingIdUtility advertisingIdUtility, @NotNull IDeviceUtility deviceUtility, @NotNull IRegulatoryService regulatoryService, @NotNull VolumeService volumeService, @NotNull FrequencyCapService frequencyCapService, @NotNull ErrorHandler errorHandler, @NotNull IAMDebug amDebug, @NotNull InternetCheckService internetCheckService) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(networkModule, "networkModule");
            Intrinsics.checkNotNullParameter(sessionRepository, "sessionRepository");
            Intrinsics.checkNotNullParameter(audiomobSettings, "audiomobSettings");
            Intrinsics.checkNotNullParameter(sdkVersion, "sdkVersion");
            Intrinsics.checkNotNullParameter(advertisingIdUtility, "advertisingIdUtility");
            Intrinsics.checkNotNullParameter(deviceUtility, "deviceUtility");
            Intrinsics.checkNotNullParameter(regulatoryService, "regulatoryService");
            Intrinsics.checkNotNullParameter(volumeService, "volumeService");
            Intrinsics.checkNotNullParameter(frequencyCapService, "frequencyCapService");
            Intrinsics.checkNotNullParameter(errorHandler, "errorHandler");
            Intrinsics.checkNotNullParameter(amDebug, "amDebug");
            Intrinsics.checkNotNullParameter(internetCheckService, "internetCheckService");
            AdRequestService adRequestService = new AdRequestService(networkModule, sessionRepository, audiomobSettings, regulatoryService);
            DeveloperUtility developerUtility = new DeveloperUtility(context);
            return new AdRequestCoordinatorResult(new AdRequestCoordinator(adRequestService, new AdRequestBuilder(sdkVersion, str, audiomobSettings, advertisingIdUtility, deviceUtility, regulatoryService, sessionRepository, volumeService, frequencyCapService, developerUtility), new AdResponseProcessor(errorHandler, amDebug), internetCheckService, audiomobSettings, amDebug), developerUtility);
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.audiomob.sdk.services.AdRequestCoordinator$requestAd$1, reason: invalid class name */
    @c(c = "com.audiomob.sdk.services.AdRequestCoordinator", f = "AdRequestCoordinator.kt", i = {0, 0, 1, 1}, l = {64, TokenParametersOuterClass$TokenParameters.APPSETID_FIELD_NUMBER}, m = "requestAd", n = {"this", "isCached", "this", "isCached"}, s = {"L$0", "Z$0", "L$0", "Z$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(jc.c<? super AnonymousClass1> cVar) {
            super(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AdRequestCoordinator.this.requestAd(null, false, false, null, null, this);
        }
    }

    public AdRequestCoordinator(@NotNull AdRequestService adRequestService, @NotNull AdRequestBuilder adRequestBuilder, @NotNull AdResponseProcessor adResponseProcessor, @NotNull InternetCheckService internetCheckService, @NotNull AudiomobSettings audiomobSettings, @NotNull IAMDebug amDebug) {
        Intrinsics.checkNotNullParameter(adRequestService, "adRequestService");
        Intrinsics.checkNotNullParameter(adRequestBuilder, "adRequestBuilder");
        Intrinsics.checkNotNullParameter(adResponseProcessor, "adResponseProcessor");
        Intrinsics.checkNotNullParameter(internetCheckService, "internetCheckService");
        Intrinsics.checkNotNullParameter(audiomobSettings, "audiomobSettings");
        Intrinsics.checkNotNullParameter(amDebug, "amDebug");
        this.adRequestService = adRequestService;
        this.adRequestBuilder = adRequestBuilder;
        this.adResponseProcessor = adResponseProcessor;
        this.internetCheckService = internetCheckService;
        this.audiomobSettings = audiomobSettings;
        this.amDebug = amDebug;
        this.advertisingId = "";
    }

    @Override // com.audiomob.sdk.interfaces.utility.IAdvertisingIdClientCallback
    public void onAdvertisingIdRetrieve(@NotNull String advertisingId) {
        Intrinsics.checkNotNullParameter(advertisingId, "advertisingId");
        this.advertisingId = advertisingId;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    @Override // com.audiomob.sdk.interfaces.managers.IAdRequestManager
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object requestAd(@org.jetbrains.annotations.NotNull android.content.Context r15, boolean r16, boolean r17, @org.jetbrains.annotations.NotNull java.lang.String r18, @org.jetbrains.annotations.Nullable com.audiomob.sdk.data.models.Moment r19, @org.jetbrains.annotations.NotNull jc.c<? super kotlin.Pair<? extends com.audiomob.sdk.data.enums.AdRequestResult, ? extends java.util.List<com.audiomob.sdk.data.models.InternalAudioAd>>> r20) {
        /*
            r14 = this;
            r0 = r14
            r1 = r20
            boolean r2 = r1 instanceof com.audiomob.sdk.services.AdRequestCoordinator.AnonymousClass1
            if (r2 == 0) goto L16
            r2 = r1
            com.audiomob.sdk.services.AdRequestCoordinator$requestAd$1 r2 = (com.audiomob.sdk.services.AdRequestCoordinator.AnonymousClass1) r2
            int r3 = r2.label
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L16
            int r3 = r3 - r4
            r2.label = r3
            goto L1b
        L16:
            com.audiomob.sdk.services.AdRequestCoordinator$requestAd$1 r2 = new com.audiomob.sdk.services.AdRequestCoordinator$requestAd$1
            r2.<init>(r1)
        L1b:
            java.lang.Object r1 = r2.result
            java.lang.Object r11 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r3 = r2.label
            r12 = 2
            r4 = 1
            if (r3 == 0) goto L4b
            if (r3 == r4) goto L3e
            if (r3 != r12) goto L36
            boolean r3 = r2.Z$0
            java.lang.Object r2 = r2.L$0
            com.audiomob.sdk.services.AdRequestCoordinator r2 = (com.audiomob.sdk.services.AdRequestCoordinator) r2
            kotlin.ResultKt.throwOnFailure(r1)
            goto Lb8
        L36:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L3e:
            boolean r3 = r2.Z$0
            java.lang.Object r4 = r2.L$0
            com.audiomob.sdk.services.AdRequestCoordinator r4 = (com.audiomob.sdk.services.AdRequestCoordinator) r4
            kotlin.ResultKt.throwOnFailure(r1)
            r13 = r3
            r3 = r1
            r1 = r13
            goto La2
        L4b:
            kotlin.ResultKt.throwOnFailure(r1)
            com.audiomob.sdk.managers.AudiomobSettings r1 = r0.audiomobSettings
            java.lang.String r1 = r1.getApiKey()
            r3 = 0
            if (r1 != 0) goto L66
            com.audiomob.sdk.interfaces.utility.IAMDebug r1 = r0.amDebug
            java.lang.String r2 = "Can't request and play ad: API key or bundle ID is missing. Please ensure the initialize function is called."
            r1.print(r2)
            kotlin.Pair r1 = new kotlin.Pair
            com.audiomob.sdk.data.enums.AdRequestResult r2 = com.audiomob.sdk.data.enums.AdRequestResult.FAILED
            r1.<init>(r2, r3)
            return r1
        L66:
            com.audiomob.sdk.utility.InternetCheckService r1 = r0.internetCheckService
            boolean r1 = r1.isConnected()
            if (r1 != 0) goto L7d
            com.audiomob.sdk.interfaces.utility.IAMDebug r1 = r0.amDebug
            java.lang.String r2 = "Ad request failed: the internet is not reachable."
            r1.print(r2)
            kotlin.Pair r1 = new kotlin.Pair
            com.audiomob.sdk.data.enums.AdRequestResult r2 = com.audiomob.sdk.data.enums.AdRequestResult.FAILED
            r1.<init>(r2, r3)
            return r1
        L7d:
            com.audiomob.sdk.interfaces.utility.IAMDebug r1 = r0.amDebug
            java.lang.String r3 = "Ad request started."
            r1.log(r3)
            com.audiomob.sdk.services.AdRequestBuilder r3 = r0.adRequestBuilder
            java.lang.String r5 = r0.advertisingId
            r2.L$0 = r0
            r1 = r17
            r2.Z$0 = r1
            r2.label = r4
            r4 = r15
            r6 = r16
            r7 = r17
            r8 = r18
            r9 = r19
            r10 = r2
            java.lang.Object r3 = r3.buildAdRequest(r4, r5, r6, r7, r8, r9, r10)
            if (r3 != r11) goto La1
            return r11
        La1:
            r4 = r0
        La2:
            com.audiomob.sdk.data.requests.AudiomobAdRequest r3 = (com.audiomob.sdk.data.requests.AudiomobAdRequest) r3
            com.audiomob.sdk.services.AdRequestService r5 = r4.adRequestService
            java.lang.String r6 = r4.advertisingId
            r2.L$0 = r4
            r2.Z$0 = r1
            r2.label = r12
            java.lang.Object r2 = r5.fetchAds(r3, r6, r2)
            if (r2 != r11) goto Lb5
            return r11
        Lb5:
            r3 = r1
            r1 = r2
            r2 = r4
        Lb8:
            com.audiomob.sdk.data.network.Resource r1 = (com.audiomob.sdk.data.network.Resource) r1
            com.audiomob.sdk.services.AdResponseProcessor r2 = r2.adResponseProcessor
            kotlin.Pair r1 = r2.processResponse(r1, r3)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.audiomob.sdk.services.AdRequestCoordinator.requestAd(android.content.Context, boolean, boolean, java.lang.String, com.audiomob.sdk.data.models.Moment, jc.c):java.lang.Object");
    }
}
