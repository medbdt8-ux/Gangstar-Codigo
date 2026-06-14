package io.bidmachine.cache;

import com.mbridge.msdk.out.MBSupportMuteAdType;
import io.bidmachine.util.cache.MediaFileCacheManager;
import io.bidmachine.util.cache.MediaFileMetadata;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.m;
import kotlinx.coroutines.s;
import oc.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@c(c = "io.bidmachine.cache.AdaptiveResourcesCacheParamsAdapter$getMetaData$2$1", f = "AdaptiveResourcesCacheParamsAdapter.kt", i = {}, l = {MBSupportMuteAdType.REWARD_VIDEO}, m = "invokeSuspend", n = {}, s = {})
final class AdaptiveResourcesCacheParamsAdapter$getMetaData$2$1 extends SuspendLambda implements p {
    final /* synthetic */ MediaFileCacheManager $cacheManager;
    final /* synthetic */ String $it;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AdaptiveResourcesCacheParamsAdapter$getMetaData$2$1(MediaFileCacheManager mediaFileCacheManager, String str, jc.c cVar) {
        super(2, cVar);
        this.$cacheManager = mediaFileCacheManager;
        this.$it = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final jc.c<m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
        return new AdaptiveResourcesCacheParamsAdapter$getMetaData$2$1(this.$cacheManager, this.$it, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        int i10 = this.label;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            MediaFileCacheManager mediaFileCacheManager = this.$cacheManager;
            String str = this.$it;
            this.label = 1;
            obj = mediaFileCacheManager.getMediaFileMetadata(str, this);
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

    @Override // oc.p
    @Nullable
    public final Object invoke(@NotNull s sVar, @Nullable jc.c<? super MediaFileMetadata> cVar) {
        return ((AdaptiveResourcesCacheParamsAdapter$getMetaData$2$1) create(sVar, cVar)).invokeSuspend(m.f77947a);
    }
}
