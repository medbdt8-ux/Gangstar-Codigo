package com.audiomob.sdk.managers;

import com.audiomob.sdk.data.requests.AudiomobSessionRequest;
import com.audiomob.sdk.data.responses.AudioMobSession;
import com.audiomob.sdk.interfaces.utility.IAudiomobApi;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "com.audiomob.sdk.managers.SessionManager$requestSession$1$response$1", f = "SessionManager.kt", i = {}, l = {48}, m = "invokeSuspend", n = {}, s = {})
final class SessionManager$requestSession$1$response$1 extends SuspendLambda implements oc.l {
    final /* synthetic */ IAudiomobApi $adsApi;
    final /* synthetic */ AudiomobSessionRequest $sessionRequest;
    int label;
    final /* synthetic */ SessionManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SessionManager$requestSession$1$response$1(IAudiomobApi iAudiomobApi, AudiomobSessionRequest audiomobSessionRequest, SessionManager sessionManager, jc.c<? super SessionManager$requestSession$1$response$1> cVar) {
        super(1, cVar);
        this.$adsApi = iAudiomobApi;
        this.$sessionRequest = audiomobSessionRequest;
        this.this$0 = sessionManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final jc.c<kotlin.m> create(@NotNull jc.c<?> cVar) {
        return new SessionManager$requestSession$1$response$1(this.$adsApi, this.$sessionRequest, this.this$0, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        int i10 = this.label;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            IAudiomobApi iAudiomobApi = this.$adsApi;
            AudiomobSessionRequest audiomobSessionRequest = this.$sessionRequest;
            String str = this.this$0.apiKey;
            if (str == null) {
                str = "invalid_api_key";
            }
            this.label = 1;
            obj = iAudiomobApi.getSession(audiomobSessionRequest, str, this);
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
    public final Object invoke(@Nullable jc.c<? super Response<AudioMobSession>> cVar) {
        return ((SessionManager$requestSession$1$response$1) create(cVar)).invokeSuspend(kotlin.m.f77947a);
    }
}
