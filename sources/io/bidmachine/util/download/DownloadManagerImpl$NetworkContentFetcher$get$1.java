package io.bidmachine.util.download;

import io.bidmachine.util.download.DownloadManagerImpl;
import kotlin.Result;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@c(c = "io.bidmachine.util.download.DownloadManagerImpl$NetworkContentFetcher", f = "DownloadManagerImpl.kt", i = {0, 0, 0, 0}, l = {258}, m = "get-WS52aQU", n = {"this", "url", "outputFile", "timeout"}, s = {"L$0", "L$1", "L$2", "L$3"})
final class DownloadManagerImpl$NetworkContentFetcher$get$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ DownloadManagerImpl.NetworkContentFetcher this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DownloadManagerImpl$NetworkContentFetcher$get$1(DownloadManagerImpl.NetworkContentFetcher networkContentFetcher, jc.c cVar) {
        super(cVar);
        this.this$0 = networkContentFetcher;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objMo8043getWS52aQU = this.this$0.mo8043getWS52aQU(null, null, null, this);
        return objMo8043getWS52aQU == a.getCOROUTINE_SUSPENDED() ? objMo8043getWS52aQU : Result.m8230boximpl(objMo8043getWS52aQU);
    }
}
