package com.audiomob.sdk.services.exceptionhandler;

import com.audiomob.sdk.data.network.Resource;
import com.audiomob.sdk.data.requests.ErrorRequestModel;
import com.audiomob.sdk.data.responses.ErrorReportSuccessResponse;
import com.audiomob.sdk.interfaces.utility.IAudiomobApi;
import com.audiomob.sdk.interfaces.utility.ISafeCall;
import com.audiomob.sdk.managers.AudiomobSettings;
import com.audiomob.sdk.managers.NetworkModule;
import com.audiomob.sdk.repositories.SessionRepository;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.ResultKt;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.internal.Intrinsics;
import kotlin.m;
import oc.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
public final class NetworkErrorReporter implements ErrorReporter, ISafeCall {

    @NotNull
    private final AudiomobSettings audiomobSettings;

    @NotNull
    private final NetworkModule networkModule;

    @NotNull
    private final String packageName;

    @NotNull
    private final SessionRepository sessionRepository;

    /* JADX INFO: renamed from: com.audiomob.sdk.services.exceptionhandler.NetworkErrorReporter$reportError$2, reason: invalid class name */
    @c(c = "com.audiomob.sdk.services.exceptionhandler.NetworkErrorReporter$reportError$2", f = "ErrorHandler.kt", i = {}, l = {Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements l {
        final /* synthetic */ String $adId;
        final /* synthetic */ String $adRequestId;
        final /* synthetic */ AudiomobError $error;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(AudiomobError audiomobError, String str, String str2, jc.c<? super AnonymousClass2> cVar) {
            super(1, cVar);
            this.$error = audiomobError;
            this.$adId = str;
            this.$adRequestId = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final jc.c<m> create(@NotNull jc.c<?> cVar) {
            return NetworkErrorReporter.this.new AnonymousClass2(this.$error, this.$adId, this.$adRequestId, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = a.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                IAudiomobApi iAudiomobApiProvideAdsApi = NetworkErrorReporter.this.networkModule.provideAdsApi(NetworkErrorReporter.this.sessionRepository.getErrorURL(), NetworkErrorReporter.this.sessionRepository.getRequestTimeout());
                String sessionId = NetworkErrorReporter.this.sessionRepository.getSessionId();
                ErrorRequestModel.Error error = new ErrorRequestModel.Error(this.$error.getCode(), this.$error.getMessage());
                ErrorRequestModel.ErrorApp errorApp = new ErrorRequestModel.ErrorApp(NetworkErrorReporter.this.packageName, NetworkErrorReporter.this.audiomobSettings.getBundleId());
                ErrorRequestModel.ErrorSession errorSession = !Intrinsics.areEqual(sessionId, "SESSION_ID_NOT_AVAILABLE") ? new ErrorRequestModel.ErrorSession(sessionId) : null;
                String str = this.$adId;
                ErrorRequestModel.ErrorAd errorAd = str != null ? new ErrorRequestModel.ErrorAd(str) : null;
                String str2 = this.$adRequestId;
                ErrorRequestModel errorRequestModel = new ErrorRequestModel(error, errorApp, errorSession, errorAd, str2 != null ? new ErrorRequestModel.ErrorAdRequest(str2) : null);
                String errorURL = NetworkErrorReporter.this.sessionRepository.getErrorURL();
                String apiKey = NetworkErrorReporter.this.audiomobSettings.getApiKey();
                if (apiKey == null) {
                    apiKey = "";
                }
                this.label = 1;
                obj = iAudiomobApiProvideAdsApi.sendErrorEvent(errorURL, errorRequestModel, apiKey, this);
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
        public final Object invoke(@Nullable jc.c<? super Response<ErrorReportSuccessResponse>> cVar) {
            return ((AnonymousClass2) create(cVar)).invokeSuspend(m.f77947a);
        }
    }

    public NetworkErrorReporter(@NotNull AudiomobSettings audiomobSettings, @NotNull NetworkModule networkModule, @NotNull SessionRepository sessionRepository, @NotNull String packageName) {
        Intrinsics.checkNotNullParameter(audiomobSettings, "audiomobSettings");
        Intrinsics.checkNotNullParameter(networkModule, "networkModule");
        Intrinsics.checkNotNullParameter(sessionRepository, "sessionRepository");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        this.audiomobSettings = audiomobSettings;
        this.networkModule = networkModule;
        this.sessionRepository = sessionRepository;
        this.packageName = packageName;
    }

    @Override // com.audiomob.sdk.services.exceptionhandler.ErrorReporter
    @Nullable
    public Object reportError(@NotNull AudiomobError audiomobError, @Nullable String str, @Nullable String str2, @NotNull jc.c<? super Resource<Response<ErrorReportSuccessResponse>>> cVar) {
        return safeApiCall(new AnonymousClass2(audiomobError, str, str2, null), cVar);
    }

    @Override // com.audiomob.sdk.interfaces.utility.ISafeCall
    @Nullable
    public <T> Object safeApiCall(@NotNull l lVar, @NotNull jc.c<? super Resource<? extends T>> cVar) {
        return ISafeCall.DefaultImpls.safeApiCall(this, lVar, cVar);
    }
}
