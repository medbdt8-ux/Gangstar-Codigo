package io.ktor.client.plugins;

import io.ktor.client.plugins.DefaultRequest;
import io.ktor.http.Headers;
import io.ktor.http.HttpHeaders;
import io.ktor.util.AttributeKey;
import io.ktor.util.Attributes;
import io.ktor.util.StringValuesKt;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@kotlin.coroutines.jvm.internal.c(c = "io.ktor.client.plugins.DefaultRequest$Plugin$install$1", f = "DefaultRequest.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class DefaultRequest$Plugin$install$1 extends SuspendLambda implements oc.q {
    final /* synthetic */ DefaultRequest $plugin;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DefaultRequest$Plugin$install$1(DefaultRequest defaultRequest, jc.c cVar) {
        super(3, cVar);
        this.$plugin = defaultRequest;
    }

    @Override // oc.q
    public final Object invoke(io.ktor.util.pipeline.b bVar, Object obj, jc.c<? super kotlin.m> cVar) {
        DefaultRequest$Plugin$install$1 defaultRequest$Plugin$install$1 = new DefaultRequest$Plugin$install$1(this.$plugin, cVar);
        defaultRequest$Plugin$install$1.L$0 = bVar;
        return defaultRequest$Plugin$install$1.invokeSuspend(kotlin.m.f77947a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        io.ktor.util.pipeline.b bVar = (io.ktor.util.pipeline.b) this.L$0;
        String string = ((io.ktor.client.request.a) bVar.getContext()).getUrl().toString();
        DefaultRequest.DefaultRequestBuilder defaultRequestBuilder = new DefaultRequest.DefaultRequestBuilder();
        DefaultRequest defaultRequest = this.$plugin;
        StringValuesKt.appendAll(defaultRequestBuilder.getHeaders(), ((io.ktor.client.request.a) bVar.getContext()).getHeaders());
        Headers headersBuild = defaultRequestBuilder.getHeaders().build();
        defaultRequest.f68745a.invoke(defaultRequestBuilder);
        for (Map.Entry entry : headersBuild.entries()) {
            String str = (String) entry.getKey();
            List list = (List) entry.getValue();
            List<String> all = defaultRequestBuilder.getHeaders().getAll(str);
            if (all == null) {
                defaultRequestBuilder.getHeaders().appendAll(str, list);
            } else if (!Intrinsics.areEqual(all, list) && !Intrinsics.areEqual(str, HttpHeaders.f69372a.getCookie())) {
                defaultRequestBuilder.getHeaders().remove(str);
                defaultRequestBuilder.getHeaders().appendAll(str, list);
                defaultRequestBuilder.getHeaders().appendMissing(str, all);
            }
        }
        DefaultRequest.f68743b.b(defaultRequestBuilder.getUrl().build(), ((io.ktor.client.request.a) bVar.getContext()).getUrl());
        for (AttributeKey<?> attributeKey : defaultRequestBuilder.getAttributes().getAllKeys()) {
            if (!((io.ktor.client.request.a) bVar.getContext()).getAttributes().contains(attributeKey)) {
                Attributes attributes = ((io.ktor.client.request.a) bVar.getContext()).getAttributes();
                Intrinsics.checkNotNull(attributeKey, "null cannot be cast to non-null type io.ktor.util.AttributeKey<kotlin.Any>");
                attributes.put(attributeKey, defaultRequestBuilder.getAttributes().get(attributeKey));
            }
        }
        ((io.ktor.client.request.a) bVar.getContext()).getHeaders().clear();
        ((io.ktor.client.request.a) bVar.getContext()).getHeaders().appendAll(defaultRequestBuilder.getHeaders().build());
        DefaultRequestKt.f68749a.trace("Applied DefaultRequest to " + string + ". New url: " + ((io.ktor.client.request.a) bVar.getContext()).getUrl());
        return kotlin.m.f77947a;
    }
}
