package io.ktor.client.plugins.api;

import androidx.compose.material.MenuKt;
import com.vungle.ads.internal.protos.Sdk;
import io.ktor.client.HttpClient;
import io.ktor.client.call.HttpClientCall;
import io.ktor.client.statement.HttpResponse;
import io.ktor.client.statement.HttpResponseContainer;
import io.ktor.client.statement.HttpResponsePipeline;
import io.ktor.utils.io.ByteReadChannel;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import oc.q;
import oc.s;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class TransformResponseBodyHook implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final TransformResponseBodyHook f68846a = new TransformResponseBodyHook();

    /* JADX INFO: renamed from: io.ktor.client.plugins.api.TransformResponseBodyHook$install$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "io.ktor.client.plugins.api.TransformResponseBodyHook$install$1", f = "KtorCallContexts.kt", i = {0, 0}, l = {Sdk.SDKError.Reason.ASSET_RESPONSE_DATA_ERROR_VALUE, MenuKt.InTransitionDuration}, m = "invokeSuspend", n = {"$this$intercept", "typeInfo"}, s = {"L$0", "L$1"})
    static final class AnonymousClass1 extends SuspendLambda implements q {
        final /* synthetic */ s $handler;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(s sVar, jc.c cVar) {
            super(3, cVar);
            this.$handler = sVar;
        }

        @Override // oc.q
        public final Object invoke(io.ktor.util.pipeline.b bVar, HttpResponseContainer httpResponseContainer, jc.c<? super kotlin.m> cVar) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$handler, cVar);
            anonymousClass1.L$0 = bVar;
            return anonymousClass1.invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            io.ktor.util.pipeline.b bVar;
            ua.a aVar;
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                io.ktor.util.pipeline.b bVar2 = (io.ktor.util.pipeline.b) this.L$0;
                HttpResponseContainer httpResponseContainer = (HttpResponseContainer) bVar2.getSubject();
                ua.a aVarComponent1 = httpResponseContainer.component1();
                Object objComponent2 = httpResponseContainer.component2();
                if (!(objComponent2 instanceof ByteReadChannel)) {
                    return kotlin.m.f77947a;
                }
                s sVar = this.$handler;
                m mVar = new m();
                HttpResponse response = ((HttpClientCall) bVar2.getContext()).getResponse();
                this.L$0 = bVar2;
                this.L$1 = aVarComponent1;
                this.label = 1;
                Object objInvoke = sVar.invoke(mVar, response, objComponent2, aVarComponent1, this);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                bVar = bVar2;
                obj = objInvoke;
                aVar = aVarComponent1;
            } else {
                if (i10 != 1) {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return kotlin.m.f77947a;
                }
                aVar = (ua.a) this.L$1;
                bVar = (io.ktor.util.pipeline.b) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            if (obj == null) {
                return kotlin.m.f77947a;
            }
            if (!(obj instanceof io.ktor.http.content.k) && !aVar.getType().isInstance(obj)) {
                throw new IllegalStateException("transformResponseBody returned " + obj + " but expected value of type " + aVar);
            }
            HttpResponseContainer httpResponseContainer2 = new HttpResponseContainer(aVar, obj);
            this.L$0 = null;
            this.L$1 = null;
            this.label = 2;
            if (bVar.proceedWith(httpResponseContainer2, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return kotlin.m.f77947a;
        }
    }

    private TransformResponseBodyHook() {
    }

    @Override // io.ktor.client.plugins.api.a
    public void install(@NotNull HttpClient client, @NotNull s handler) {
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(handler, "handler");
        client.getResponsePipeline().intercept(HttpResponsePipeline.f69214h.getTransform(), new AnonymousClass1(handler, null));
    }
}
