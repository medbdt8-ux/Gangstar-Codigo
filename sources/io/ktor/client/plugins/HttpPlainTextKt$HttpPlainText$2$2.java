package io.ktor.client.plugins;

import com.ironsource.Ee;
import io.ktor.client.statement.HttpResponse;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.ByteReadChannelOperationsKt;
import java.nio.charset.Charset;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.io.Source;

/* JADX INFO: loaded from: classes10.dex */
@kotlin.coroutines.jvm.internal.c(c = "io.ktor.client.plugins.HttpPlainTextKt$HttpPlainText$2$2", f = "HttpPlainText.kt", i = {0}, l = {147}, m = "invokeSuspend", n = {Ee.f34789n}, s = {"L$0"})
final class HttpPlainTextKt$HttpPlainText$2$2 extends SuspendLambda implements oc.s {
    final /* synthetic */ Charset $responseCharsetFallback;
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    /* synthetic */ Object L$2;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    HttpPlainTextKt$HttpPlainText$2$2(Charset charset, jc.c cVar) {
        super(5, cVar);
        this.$responseCharsetFallback = charset;
    }

    @Override // oc.s
    public final Object invoke(io.ktor.client.plugins.api.m mVar, HttpResponse httpResponse, ByteReadChannel byteReadChannel, ua.a aVar, jc.c<Object> cVar) {
        HttpPlainTextKt$HttpPlainText$2$2 httpPlainTextKt$HttpPlainText$2$2 = new HttpPlainTextKt$HttpPlainText$2$2(this.$responseCharsetFallback, cVar);
        httpPlainTextKt$HttpPlainText$2$2.L$0 = httpResponse;
        httpPlainTextKt$HttpPlainText$2$2.L$1 = byteReadChannel;
        httpPlainTextKt$HttpPlainText$2$2.L$2 = aVar;
        return httpPlainTextKt$HttpPlainText$2$2.invokeSuspend(kotlin.m.f77947a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        HttpResponse httpResponse;
        Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        int i10 = this.label;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            HttpResponse httpResponse2 = (HttpResponse) this.L$0;
            ByteReadChannel byteReadChannel = (ByteReadChannel) this.L$1;
            if (!Intrinsics.areEqual(((ua.a) this.L$2).getType(), Reflection.getOrCreateKotlinClass(String.class))) {
                return null;
            }
            this.L$0 = httpResponse2;
            this.L$1 = null;
            this.label = 1;
            Object remaining = ByteReadChannelOperationsKt.readRemaining(byteReadChannel, this);
            if (remaining == coroutine_suspended) {
                return coroutine_suspended;
            }
            httpResponse = httpResponse2;
            obj = remaining;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            httpResponse = (HttpResponse) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        return HttpPlainTextKt.d(this.$responseCharsetFallback, httpResponse.getCall(), (Source) obj);
    }
}
