package io.ktor.client.plugins;

import io.bidmachine.protobuf.predictor.Predictor;
import io.ktor.client.HttpClient;
import io.ktor.client.call.HttpClientCall;
import io.ktor.client.plugins.HttpSend;
import io.ktor.http.HttpMessagePropertiesKt;
import io.ktor.http.content.OutgoingContent;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;

/* JADX INFO: loaded from: classes10.dex */
@kotlin.coroutines.jvm.internal.c(c = "io.ktor.client.plugins.HttpSend$Plugin$install$1", f = "HttpSend.kt", i = {0}, l = {Predictor.GetBidMachineWinRateRequest.BID_PRICE_FIELD_NUMBER, Predictor.GetBidMachineWinRateRequest.WINRATE_MODEL_NAME_FIELD_NUMBER}, m = "invokeSuspend", n = {"$this$intercept"}, s = {"L$0"})
final class HttpSend$Plugin$install$1 extends SuspendLambda implements oc.q {
    final /* synthetic */ HttpSend $plugin;
    final /* synthetic */ HttpClient $scope;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    HttpSend$Plugin$install$1(HttpSend httpSend, HttpClient httpClient, jc.c cVar) {
        super(3, cVar);
        this.$plugin = httpSend;
        this.$scope = httpClient;
    }

    @Override // oc.q
    public final Object invoke(io.ktor.util.pipeline.b bVar, Object obj, jc.c<? super kotlin.m> cVar) {
        HttpSend$Plugin$install$1 httpSend$Plugin$install$1 = new HttpSend$Plugin$install$1(this.$plugin, this.$scope, cVar);
        httpSend$Plugin$install$1.L$0 = bVar;
        httpSend$Plugin$install$1.L$1 = obj;
        return httpSend$Plugin$install$1.invokeSuspend(kotlin.m.f77947a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        io.ktor.util.pipeline.b bVar;
        KType kTypeTypeOf;
        KType kTypeTypeOf2;
        Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        int i10 = this.label;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            bVar = (io.ktor.util.pipeline.b) this.L$0;
            Object obj2 = this.L$1;
            if (!(obj2 instanceof OutgoingContent)) {
                throw new IllegalStateException(kotlin.text.j.trimMargin$default("\n|Fail to prepare request body for sending. \n|The body type is: " + Reflection.getOrCreateKotlinClass(obj2.getClass()) + ", with Content-Type: " + HttpMessagePropertiesKt.contentType((na.d0) bVar.getContext()) + ".\n|\n|If you expect serialized body, please check that you have installed the corresponding plugin(like `ContentNegotiation`) and set `Content-Type` header.", null, 1, null).toString());
            }
            io.ktor.client.request.a aVar = (io.ktor.client.request.a) bVar.getContext();
            if (obj2 == null) {
                aVar.setBody(io.ktor.http.content.k.f69630a);
                KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(OutgoingContent.class);
                try {
                    kTypeTypeOf2 = Reflection.typeOf(OutgoingContent.class);
                } catch (Throwable unused) {
                    kTypeTypeOf2 = null;
                }
                aVar.setBodyType(new ua.a(orCreateKotlinClass, kTypeTypeOf2));
            } else if (obj2 instanceof OutgoingContent) {
                aVar.setBody(obj2);
                aVar.setBodyType(null);
            } else {
                aVar.setBody(obj2);
                KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(OutgoingContent.class);
                try {
                    kTypeTypeOf = Reflection.typeOf(OutgoingContent.class);
                } catch (Throwable unused2) {
                    kTypeTypeOf = null;
                }
                aVar.setBodyType(new ua.a(orCreateKotlinClass2, kTypeTypeOf));
            }
            o0 defaultSender = new HttpSend.DefaultSender(this.$plugin.f68810a, this.$scope);
            Iterator it = kotlin.collections.b0.reversed(this.$plugin.f68811b).iterator();
            while (it.hasNext()) {
                defaultSender = new HttpSend.b((oc.q) it.next(), defaultSender);
            }
            io.ktor.client.request.a aVar2 = (io.ktor.client.request.a) bVar.getContext();
            this.L$0 = bVar;
            this.label = 1;
            obj = defaultSender.execute(aVar2, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return kotlin.m.f77947a;
            }
            bVar = (io.ktor.util.pipeline.b) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        this.L$0 = null;
        this.label = 2;
        if (bVar.proceedWith((HttpClientCall) obj, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return kotlin.m.f77947a;
    }
}
