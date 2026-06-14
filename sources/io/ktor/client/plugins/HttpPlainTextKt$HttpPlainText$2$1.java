package io.ktor.client.plugins;

import io.ktor.http.ContentType;
import io.ktor.http.HttpMessagePropertiesKt;
import io.ktor.http.content.OutgoingContent;
import java.nio.charset.Charset;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@kotlin.coroutines.jvm.internal.c(c = "io.ktor.client.plugins.HttpPlainTextKt$HttpPlainText$2$1", f = "HttpPlainText.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class HttpPlainTextKt$HttpPlainText$2$1 extends SuspendLambda implements oc.q {
    final /* synthetic */ String $acceptCharsetHeader;
    final /* synthetic */ Charset $requestCharset;
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    HttpPlainTextKt$HttpPlainText$2$1(String str, Charset charset, jc.c cVar) {
        super(3, cVar);
        this.$acceptCharsetHeader = str;
        this.$requestCharset = charset;
    }

    @Override // oc.q
    public final Object invoke(io.ktor.client.request.a aVar, Object obj, jc.c<? super OutgoingContent> cVar) {
        HttpPlainTextKt$HttpPlainText$2$1 httpPlainTextKt$HttpPlainText$2$1 = new HttpPlainTextKt$HttpPlainText$2$1(this.$acceptCharsetHeader, this.$requestCharset, cVar);
        httpPlainTextKt$HttpPlainText$2$1.L$0 = aVar;
        httpPlainTextKt$HttpPlainText$2$1.L$1 = obj;
        return httpPlainTextKt$HttpPlainText$2$1.invokeSuspend(kotlin.m.f77947a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        io.ktor.client.request.a aVar = (io.ktor.client.request.a) this.L$0;
        Object obj2 = this.L$1;
        HttpPlainTextKt.c(this.$acceptCharsetHeader, aVar);
        if (!(obj2 instanceof String)) {
            return null;
        }
        ContentType contentType = HttpMessagePropertiesKt.contentType(aVar);
        if (contentType == null || Intrinsics.areEqual(contentType.getContentType(), ContentType.e.f69317a.getPlain().getContentType())) {
            return HttpPlainTextKt.e(this.$requestCharset, aVar, (String) obj2, contentType);
        }
        return null;
    }
}
