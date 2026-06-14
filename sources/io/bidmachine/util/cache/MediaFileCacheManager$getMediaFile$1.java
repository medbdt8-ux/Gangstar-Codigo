package io.bidmachine.util.cache;

import kotlin.Result;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@c(c = "io.bidmachine.util.cache.MediaFileCacheManager", f = "MediaFileCacheManager.kt", i = {}, l = {163}, m = "getMediaFile-gIAlu-s", n = {}, s = {})
final class MediaFileCacheManager$getMediaFile$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ MediaFileCacheManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MediaFileCacheManager$getMediaFile$1(MediaFileCacheManager mediaFileCacheManager, jc.c cVar) {
        super(cVar);
        this.this$0 = mediaFileCacheManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objM8017getMediaFilegIAlus = this.this$0.m8017getMediaFilegIAlus((String) null, this);
        return objM8017getMediaFilegIAlus == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objM8017getMediaFilegIAlus : Result.m8230boximpl(objM8017getMediaFilegIAlus);
    }
}
