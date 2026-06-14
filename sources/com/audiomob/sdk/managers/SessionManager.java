package com.audiomob.sdk.managers;

import android.content.Context;
import com.audiomob.sdk.data.network.Resource;
import com.audiomob.sdk.data.requests.AudiomobSessionRequest;
import com.audiomob.sdk.data.responses.AudioMobSession;
import com.audiomob.sdk.interfaces.managers.ISessionManager;
import com.audiomob.sdk.interfaces.utility.IAMDebug;
import com.audiomob.sdk.interfaces.utility.IAudiomobApi;
import com.audiomob.sdk.interfaces.utility.ISafeCall;
import com.audiomob.sdk.repositories.SessionRepository;
import com.audiomob.sdk.services.exceptionhandler.BaseAudiomobError;
import com.audiomob.sdk.services.exceptionhandler.ErrorHandler;
import com.audiomob.sdk.services.exceptionhandler.UnknownError;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.s;
import oc.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
public final class SessionManager implements ISessionManager, ISafeCall {

    @NotNull
    private final IAMDebug amDebug;

    @Nullable
    private final String apiKey;

    @NotNull
    private final s coroutineScope;

    @NotNull
    private final ErrorHandler errorHandler;

    @NotNull
    private final NetworkModule networkModule;

    @NotNull
    private List<oc.a> onSessionUpdateSuccess;

    @NotNull
    private final SessionRepository sessionRepository;

    @NotNull
    private final ISessionRequestBuilder sessionRequestBuilder;

    /* JADX INFO: renamed from: com.audiomob.sdk.managers.SessionManager$requestSession$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "com.audiomob.sdk.managers.SessionManager$requestSession$1", f = "SessionManager.kt", i = {0}, l = {46, 47}, m = "invokeSuspend", n = {"adsApi"}, s = {"L$0"})
    static final class AnonymousClass1 extends SuspendLambda implements p {
        final /* synthetic */ Context $context;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Context context, jc.c<? super AnonymousClass1> cVar) {
            super(2, cVar);
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final jc.c<kotlin.m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
            return SessionManager.this.new AnonymousClass1(this.$context, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IAudiomobApi iAudiomobApiProvideAdsApi;
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            try {
            } catch (Exception e10) {
                SessionManager.this.handleSessionError(new UnknownError(0, "Session request failed: " + e10.getMessage(), 1, null));
            }
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                iAudiomobApiProvideAdsApi = SessionManager.this.networkModule.provideAdsApi(SessionManager.this.networkModule.getSessionBaseUrl(), SessionManager.this.sessionRepository.getRequestTimeout());
                ISessionRequestBuilder iSessionRequestBuilder = SessionManager.this.sessionRequestBuilder;
                Context context = this.$context;
                this.L$0 = iAudiomobApiProvideAdsApi;
                this.label = 1;
                obj = iSessionRequestBuilder.createSessionRequest(context, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    SessionManager.this.handleSessionResponse((Resource) obj);
                    return kotlin.m.f77947a;
                }
                iAudiomobApiProvideAdsApi = (IAudiomobApi) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            SessionManager sessionManager = SessionManager.this;
            SessionManager$requestSession$1$response$1 sessionManager$requestSession$1$response$1 = new SessionManager$requestSession$1$response$1(iAudiomobApiProvideAdsApi, (AudiomobSessionRequest) obj, sessionManager, null);
            this.L$0 = null;
            this.label = 2;
            obj = sessionManager.safeApiCall(sessionManager$requestSession$1$response$1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            SessionManager.this.handleSessionResponse((Resource) obj);
            return kotlin.m.f77947a;
        }

        @Override // oc.p
        @Nullable
        public final Object invoke(@NotNull s sVar, @Nullable jc.c<? super kotlin.m> cVar) {
            return ((AnonymousClass1) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }
    }

    public SessionManager(@NotNull IAMDebug amDebug, @NotNull NetworkModule networkModule, @NotNull ISessionRequestBuilder sessionRequestBuilder, @Nullable String str, @NotNull SessionRepository sessionRepository, @NotNull ErrorHandler errorHandler, @NotNull s coroutineScope) {
        Intrinsics.checkNotNullParameter(amDebug, "amDebug");
        Intrinsics.checkNotNullParameter(networkModule, "networkModule");
        Intrinsics.checkNotNullParameter(sessionRequestBuilder, "sessionRequestBuilder");
        Intrinsics.checkNotNullParameter(sessionRepository, "sessionRepository");
        Intrinsics.checkNotNullParameter(errorHandler, "errorHandler");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        this.amDebug = amDebug;
        this.networkModule = networkModule;
        this.sessionRequestBuilder = sessionRequestBuilder;
        this.apiKey = str;
        this.sessionRepository = sessionRepository;
        this.errorHandler = errorHandler;
        this.coroutineScope = coroutineScope;
        this.onSessionUpdateSuccess = new ArrayList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleSessionError(BaseAudiomobError baseAudiomobError) {
        this.sessionRepository.revertToDefaultConfigurationForCriticalValues();
        String message = baseAudiomobError.getMessage();
        if (message == null) {
            message = "Unknown error.";
        }
        this.amDebug.log("Session request failed: " + message);
        int code = baseAudiomobError.getCode();
        if (400 > code || code >= 600) {
            return;
        }
        ErrorHandler.DefaultImpls.recordError$default(this.errorHandler, baseAudiomobError, null, null, 6, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleSessionResponse(Resource<Response<AudioMobSession>> resource) {
        if (resource instanceof Resource.Success) {
            processSuccessfulResponse((Response) ((Resource.Success) resource).getValue());
        } else if (resource instanceof Resource.Failed) {
            processFailedResponse((Resource.Failed) resource);
        } else {
            handleSessionError(new UnknownError(0, "Session request failed", 1, null));
        }
    }

    private final void processFailedResponse(Resource.Failed failed) {
        handleSessionError(new UnknownError(failed.getErrorType(), "Session request failed: " + failed.getMessage()));
    }

    private final void processSuccessfulResponse(Response<AudioMobSession> response) {
        if (!response.isSuccessful() || response.body() == null) {
            handleSessionError(new UnknownError(response.code(), "Session request failed: " + response.message()));
            return;
        }
        AudioMobSession audioMobSessionBody = response.body();
        if (audioMobSessionBody != null) {
            this.amDebug.log("Initialisation succeeded.");
            saveSessionID(audioMobSessionBody.getId());
            this.sessionRepository.updateConfiguration(audioMobSessionBody.getConfiguration());
            Iterator<T> it = this.onSessionUpdateSuccess.iterator();
            while (it.hasNext()) {
                ((oc.a) it.next()).invoke();
            }
        }
    }

    private final void saveSessionID(String str) {
        this.sessionRepository.setSessionId(str);
    }

    public final void close() {
        CoroutineScopeKt.cancel$default(this.coroutineScope, null, 1, null);
    }

    @NotNull
    public final List<oc.a> getOnSessionUpdateSuccess() {
        return this.onSessionUpdateSuccess;
    }

    @Override // com.audiomob.sdk.interfaces.managers.ISessionManager
    public void requestSession(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        BuildersKt__Builders_commonKt.launch$default(this.coroutineScope, null, null, new AnonymousClass1(context, null), 3, null);
    }

    @Override // com.audiomob.sdk.interfaces.utility.ISafeCall
    @Nullable
    public <T> Object safeApiCall(@NotNull oc.l lVar, @NotNull jc.c<? super Resource<? extends T>> cVar) {
        return ISafeCall.DefaultImpls.safeApiCall(this, lVar, cVar);
    }

    public final void setOnSessionUpdateSuccess(@NotNull List<oc.a> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.onSessionUpdateSuccess = list;
    }

    public /* synthetic */ SessionManager(IAMDebug iAMDebug, NetworkModule networkModule, ISessionRequestBuilder iSessionRequestBuilder, String str, SessionRepository sessionRepository, ErrorHandler errorHandler, s sVar, int i10, kotlin.jvm.internal.l lVar) {
        this(iAMDebug, networkModule, iSessionRequestBuilder, str, sessionRepository, errorHandler, (i10 & 64) != 0 ? CoroutineScopeKt.CoroutineScope(Dispatchers.getIO().plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null))) : sVar);
    }
}
