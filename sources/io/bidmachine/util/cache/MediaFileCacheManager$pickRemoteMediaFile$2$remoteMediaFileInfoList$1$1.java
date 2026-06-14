package io.bidmachine.util.cache;

import io.bidmachine.util.download.DownloadManager;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.m;
import kotlin.time.Duration;
import kotlinx.coroutines.s;
import oc.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@c(c = "io.bidmachine.util.cache.MediaFileCacheManager$pickRemoteMediaFile$2$remoteMediaFileInfoList$1$1", f = "MediaFileCacheManager.kt", i = {}, l = {302}, m = "invokeSuspend", n = {}, s = {})
final class MediaFileCacheManager$pickRemoteMediaFile$2$remoteMediaFileInfoList$1$1 extends SuspendLambda implements p {
    final /* synthetic */ long $headRequestTimeout;
    final /* synthetic */ String $mediaUrl;
    int label;
    final /* synthetic */ MediaFileCacheManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MediaFileCacheManager$pickRemoteMediaFile$2$remoteMediaFileInfoList$1$1(MediaFileCacheManager mediaFileCacheManager, String str, long j10, jc.c cVar) {
        super(2, cVar);
        this.this$0 = mediaFileCacheManager;
        this.$mediaUrl = str;
        this.$headRequestTimeout = j10;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final jc.c<m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
        return new MediaFileCacheManager$pickRemoteMediaFile$2$remoteMediaFileInfoList$1$1(this.this$0, this.$mediaUrl, this.$headRequestTimeout, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object objMo8034getHeadCallData2Ivn440;
        Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        int i10 = this.label;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            DownloadManager downloadManager = this.this$0.f64837b;
            String str = this.$mediaUrl;
            Duration durationM8696boximpl = Duration.m8696boximpl(this.$headRequestTimeout);
            this.label = 1;
            objMo8034getHeadCallData2Ivn440 = downloadManager.mo8034getHeadCallData2Ivn440(str, durationM8696boximpl, this);
            if (objMo8034getHeadCallData2Ivn440 == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objMo8034getHeadCallData2Ivn440 = ((Result) obj).m8239unboximpl();
        }
        return Result.m8230boximpl(objMo8034getHeadCallData2Ivn440);
    }

    @Override // oc.p
    @Nullable
    public final Object invoke(@NotNull s sVar, @Nullable jc.c<? super Result<DownloadManager.CallData>> cVar) {
        return ((MediaFileCacheManager$pickRemoteMediaFile$2$remoteMediaFileInfoList$1$1) create(sVar, cVar)).invokeSuspend(m.f77947a);
    }
}
