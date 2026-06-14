package io.ktor.client.engine.android;

import com.vungle.ads.internal.protos.Sdk;
import io.ktor.http.content.OutgoingContent;
import io.ktor.utils.io.ByteWriteChannel;
import io.ktor.utils.io.k;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.m;
import oc.p;

/* JADX INFO: loaded from: classes10.dex */
@kotlin.coroutines.jvm.internal.c(c = "io.ktor.client.engine.android.AndroidClientEngineKt$writeTo$2$channel$1", f = "AndroidClientEngine.kt", i = {}, l = {Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE}, m = "invokeSuspend", n = {}, s = {})
final class AndroidClientEngineKt$writeTo$2$channel$1 extends SuspendLambda implements p {
    final /* synthetic */ OutgoingContent $this_writeTo;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AndroidClientEngineKt$writeTo$2$channel$1(OutgoingContent outgoingContent, jc.c cVar) {
        super(2, cVar);
        this.$this_writeTo = outgoingContent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final jc.c<m> create(Object obj, jc.c<?> cVar) {
        AndroidClientEngineKt$writeTo$2$channel$1 androidClientEngineKt$writeTo$2$channel$1 = new AndroidClientEngineKt$writeTo$2$channel$1(this.$this_writeTo, cVar);
        androidClientEngineKt$writeTo$2$channel$1.L$0 = obj;
        return androidClientEngineKt$writeTo$2$channel$1;
    }

    @Override // oc.p
    public final Object invoke(k kVar, jc.c<? super m> cVar) {
        return ((AndroidClientEngineKt$writeTo$2$channel$1) create(kVar, cVar)).invokeSuspend(m.f77947a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        int i10 = this.label;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            k kVar = (k) this.L$0;
            OutgoingContent.e eVar = (OutgoingContent.e) this.$this_writeTo;
            ByteWriteChannel channel = kVar.getChannel();
            this.label = 1;
            if (eVar.writeTo(channel, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return m.f77947a;
    }
}
