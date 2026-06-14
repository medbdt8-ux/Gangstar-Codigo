package io.bidmachine.util.cache;

import java.util.List;
import kotlin.Result;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@c(c = "io.bidmachine.util.cache.MediaFileCacheManager", f = "MediaFileCacheManager.kt", i = {}, l = {180}, m = "getMediaFile-gIAlu-s", n = {}, s = {})
final class MediaFileCacheManager$getMediaFile$3 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ MediaFileCacheManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MediaFileCacheManager$getMediaFile$3(MediaFileCacheManager mediaFileCacheManager, jc.c cVar) {
        super(cVar);
        this.this$0 = mediaFileCacheManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objM8018getMediaFilegIAlus = this.this$0.m8018getMediaFilegIAlus((List<String>) null, this);
        return objM8018getMediaFilegIAlus == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objM8018getMediaFilegIAlus : Result.m8230boximpl(objM8018getMediaFilegIAlus);
    }
}
