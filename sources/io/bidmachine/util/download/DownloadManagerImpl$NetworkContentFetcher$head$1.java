package io.bidmachine.util.download;

import io.bidmachine.util.download.DownloadManagerImpl;
import kotlin.Result;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@c(c = "io.bidmachine.util.download.DownloadManagerImpl$NetworkContentFetcher", f = "DownloadManagerImpl.kt", i = {0, 0}, l = {258}, m = "head-2Ivn440", n = {"url", "timeout"}, s = {"L$0", "L$1"})
final class DownloadManagerImpl$NetworkContentFetcher$head$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ DownloadManagerImpl.NetworkContentFetcher this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DownloadManagerImpl$NetworkContentFetcher$head$1(DownloadManagerImpl.NetworkContentFetcher networkContentFetcher, jc.c cVar) {
        super(cVar);
        this.this$0 = networkContentFetcher;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objMo8044head2Ivn440 = this.this$0.mo8044head2Ivn440(null, null, this);
        return objMo8044head2Ivn440 == a.getCOROUTINE_SUSPENDED() ? objMo8044head2Ivn440 : Result.m8230boximpl(objMo8044head2Ivn440);
    }
}
