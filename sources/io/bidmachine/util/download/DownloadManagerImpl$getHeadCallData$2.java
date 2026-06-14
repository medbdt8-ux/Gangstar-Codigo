package io.bidmachine.util.download;

import io.bidmachine.util.download.DownloadManager;
import io.bidmachine.util.download.DownloadManagerImpl;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.m;
import kotlin.time.Duration;
import kotlinx.coroutines.s;
import oc.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@c(c = "io.bidmachine.util.download.DownloadManagerImpl$getHeadCallData$2", f = "DownloadManagerImpl.kt", i = {}, l = {77, 78}, m = "invokeSuspend", n = {}, s = {})
final class DownloadManagerImpl$getHeadCallData$2 extends SuspendLambda implements p {
    final /* synthetic */ Duration $timeout;
    final /* synthetic */ String $url;
    int label;
    final /* synthetic */ DownloadManagerImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DownloadManagerImpl$getHeadCallData$2(DownloadManagerImpl downloadManagerImpl, String str, Duration duration, jc.c cVar) {
        super(2, cVar);
        this.this$0 = downloadManagerImpl;
        this.$url = str;
        this.$timeout = duration;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final jc.c<m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
        return new DownloadManagerImpl$getHeadCallData$2(this.this$0, this.$url, this.$timeout, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object objMo8044head2Ivn440;
        Object coroutine_suspended = a.getCOROUTINE_SUSPENDED();
        int i10 = this.label;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            DownloadManagerImpl downloadManagerImpl = this.this$0;
            this.label = 1;
            if (downloadManagerImpl.ensureCleanupCompleted$bidmachine_android_sdk_ca_3_5_0(this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                objMo8044head2Ivn440 = ((Result) obj).m8239unboximpl();
                return Result.m8230boximpl(objMo8044head2Ivn440);
            }
            ResultKt.throwOnFailure(obj);
        }
        DownloadManagerImpl.b bVarC = this.this$0.c();
        String str = this.$url;
        Duration duration = this.$timeout;
        this.label = 2;
        objMo8044head2Ivn440 = bVarC.mo8044head2Ivn440(str, duration, this);
        if (objMo8044head2Ivn440 == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Result.m8230boximpl(objMo8044head2Ivn440);
    }

    @Override // oc.p
    @Nullable
    public final Object invoke(@NotNull s sVar, @Nullable jc.c<? super Result<DownloadManager.CallData>> cVar) {
        return ((DownloadManagerImpl$getHeadCallData$2) create(sVar, cVar)).invokeSuspend(m.f77947a);
    }
}
