package com.audiomob.sdk.services;

import com.audiomob.sdk.data.network.Resource;
import com.audiomob.sdk.data.requests.AudiomobAdRequest;
import com.audiomob.sdk.data.responses.AudiomobAds;
import com.audiomob.sdk.interfaces.utility.IAudiomobApi;
import com.audiomob.sdk.interfaces.utility.IRegulatoryService;
import com.audiomob.sdk.interfaces.utility.ISafeCall;
import com.audiomob.sdk.managers.AudiomobSettings;
import com.audiomob.sdk.managers.NetworkModule;
import com.audiomob.sdk.repositories.SessionRepository;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.internal.Intrinsics;
import kotlin.m;
import oc.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
public final class AdRequestService implements ISafeCall {

    @NotNull
    private final AudiomobSettings audiomobSettings;

    @NotNull
    private final NetworkModule networkModule;

    @NotNull
    private final IRegulatoryService regulatoryService;

    @NotNull
    private final SessionRepository sessionRepository;

    /* JADX INFO: renamed from: com.audiomob.sdk.services.AdRequestService$fetchAds$2, reason: invalid class name */
    @c(c = "com.audiomob.sdk.services.AdRequestService$fetchAds$2", f = "AdRequestService.kt", i = {}, l = {43}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements l {
        final /* synthetic */ AudiomobAdRequest $adRequest;
        final /* synthetic */ String $advertisingId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, AudiomobAdRequest audiomobAdRequest, jc.c<? super AnonymousClass2> cVar) {
            super(1, cVar);
            this.$advertisingId = str;
            this.$adRequest = audiomobAdRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final jc.c<m> create(@NotNull jc.c<?> cVar) {
            return AdRequestService.this.new AnonymousClass2(this.$advertisingId, this.$adRequest, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                IAudiomobApi iAudiomobApiProvideAdsApi = AdRequestService.this.networkModule.provideAdsApi(AdRequestService.this.getAdRequestBaseURL(this.$advertisingId), AdRequestService.this.sessionRepository.getRequestTimeout());
                String adRequestPathURL = AdRequestService.this.getAdRequestPathURL(this.$advertisingId);
                AudiomobAdRequest audiomobAdRequest = this.$adRequest;
                String apiKey = AdRequestService.this.audiomobSettings.getApiKey();
                if (apiKey == null) {
                    apiKey = "";
                }
                Map<String, String> headers = AdRequestService.this.sessionRepository.getHeaders();
                this.label = 1;
                obj = iAudiomobApiProvideAdsApi.getAd(adRequestPathURL, audiomobAdRequest, apiKey, headers, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return obj;
        }

        @Override // oc.l
        @Nullable
        public final Object invoke(@Nullable jc.c<? super Response<AudiomobAds>> cVar) {
            return ((AnonymousClass2) create(cVar)).invokeSuspend(m.f77947a);
        }
    }

    public AdRequestService(@NotNull NetworkModule networkModule, @NotNull SessionRepository sessionRepository, @NotNull AudiomobSettings audiomobSettings, @NotNull IRegulatoryService regulatoryService) {
        Intrinsics.checkNotNullParameter(networkModule, "networkModule");
        Intrinsics.checkNotNullParameter(sessionRepository, "sessionRepository");
        Intrinsics.checkNotNullParameter(audiomobSettings, "audiomobSettings");
        Intrinsics.checkNotNullParameter(regulatoryService, "regulatoryService");
        this.networkModule = networkModule;
        this.sessionRepository = sessionRepository;
        this.audiomobSettings = audiomobSettings;
        this.regulatoryService = regulatoryService;
    }

    private final boolean coppaApplies() {
        if (!this.sessionRepository.getCoppaApplies()) {
            Boolean coppaApplies = this.regulatoryService.getCoppaApplies();
            if (!(coppaApplies != null ? coppaApplies.booleanValue() : false)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getAdRequestBaseURL(String str) {
        return (!this.audiomobSettings.isAdvertisingIdValid(str) || this.audiomobSettings.getOnlySendContextualSignals() || coppaApplies()) ? this.sessionRepository.getBaseNonTrackingURL() : this.sessionRepository.getBaseTrackingURL();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getAdRequestPathURL(String str) {
        return (!this.audiomobSettings.isAdvertisingIdValid(str) || this.audiomobSettings.getOnlySendContextualSignals() || coppaApplies()) ? this.sessionRepository.getPathNonTrackingURL() : this.sessionRepository.getPathTrackingURL();
    }

    @Nullable
    public final Object fetchAds(@NotNull AudiomobAdRequest audiomobAdRequest, @NotNull String str, @NotNull jc.c<? super Resource<Response<AudiomobAds>>> cVar) {
        return safeApiCall(new AnonymousClass2(str, audiomobAdRequest, null), cVar);
    }

    @Override // com.audiomob.sdk.interfaces.utility.ISafeCall
    @Nullable
    public <T> Object safeApiCall(@NotNull l lVar, @NotNull jc.c<? super Resource<? extends T>> cVar) {
        return ISafeCall.DefaultImpls.safeApiCall(this, lVar, cVar);
    }
}
