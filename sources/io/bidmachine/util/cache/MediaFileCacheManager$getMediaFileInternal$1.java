package io.bidmachine.util.cache;

import kotlin.Result;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@c(c = "io.bidmachine.util.cache.MediaFileCacheManager", f = "MediaFileCacheManager.kt", i = {}, l = {194}, m = "getMediaFileInternal-gIAlu-s", n = {}, s = {})
final class MediaFileCacheManager$getMediaFileInternal$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ MediaFileCacheManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MediaFileCacheManager$getMediaFileInternal$1(MediaFileCacheManager mediaFileCacheManager, jc.c cVar) {
        super(cVar);
        this.this$0 = mediaFileCacheManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objD = this.this$0.d(null, this);
        return objD == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objD : Result.m8230boximpl(objD);
    }
}
