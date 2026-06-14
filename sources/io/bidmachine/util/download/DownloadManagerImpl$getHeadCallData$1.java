package io.bidmachine.util.download;

import com.fyber.inneractive.sdk.bidder.TokenParametersOuterClass$TokenParameters;
import kotlin.Result;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@c(c = "io.bidmachine.util.download.DownloadManagerImpl", f = "DownloadManagerImpl.kt", i = {}, l = {TokenParametersOuterClass$TokenParameters.ADSERVICESVERSION_FIELD_NUMBER}, m = "getHeadCallData-2Ivn440", n = {}, s = {})
final class DownloadManagerImpl$getHeadCallData$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ DownloadManagerImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DownloadManagerImpl$getHeadCallData$1(DownloadManagerImpl downloadManagerImpl, jc.c cVar) {
        super(cVar);
        this.this$0 = downloadManagerImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objMo8034getHeadCallData2Ivn440 = this.this$0.mo8034getHeadCallData2Ivn440(null, null, this);
        return objMo8034getHeadCallData2Ivn440 == a.getCOROUTINE_SUSPENDED() ? objMo8034getHeadCallData2Ivn440 : Result.m8230boximpl(objMo8034getHeadCallData2Ivn440);
    }
}
