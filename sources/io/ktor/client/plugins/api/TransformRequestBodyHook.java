package io.ktor.client.plugins.api;

import io.ktor.client.HttpClient;
import io.ktor.client.request.HttpRequestPipeline;
import io.ktor.http.content.OutgoingContent;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import oc.q;
import oc.s;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class TransformRequestBodyHook implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final TransformRequestBodyHook f68845a = new TransformRequestBodyHook();

    /* JADX INFO: renamed from: io.ktor.client.plugins.api.TransformRequestBodyHook$install$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "io.ktor.client.plugins.api.TransformRequestBodyHook$install$1", f = "KtorCallContexts.kt", i = {0}, l = {87, 88}, m = "invokeSuspend", n = {"$this$intercept"}, s = {"L$0"})
    static final class AnonymousClass1 extends SuspendLambda implements q {
        final /* synthetic */ s $handler;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(s sVar, jc.c cVar) {
            super(3, cVar);
            this.$handler = sVar;
        }

        @Override // oc.q
        public final Object invoke(io.ktor.util.pipeline.b bVar, Object obj, jc.c<? super kotlin.m> cVar) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$handler, cVar);
            anonymousClass1.L$0 = bVar;
            return anonymousClass1.invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            io.ktor.util.pipeline.b bVar;
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                bVar = (io.ktor.util.pipeline.b) this.L$0;
                s sVar = this.$handler;
                l lVar = new l();
                Object context = bVar.getContext();
                Object subject = bVar.getSubject();
                ua.a bodyType = ((io.ktor.client.request.a) bVar.getContext()).getBodyType();
                this.L$0 = bVar;
                this.label = 1;
                obj = sVar.invoke(lVar, context, subject, bodyType, this);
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
            OutgoingContent outgoingContent = (OutgoingContent) obj;
            if (outgoingContent != null) {
                this.L$0 = null;
                this.label = 2;
                if (bVar.proceedWith(outgoingContent, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return kotlin.m.f77947a;
        }
    }

    private TransformRequestBodyHook() {
    }

    @Override // io.ktor.client.plugins.api.a
    public void install(@NotNull HttpClient client, @NotNull s handler) {
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(handler, "handler");
        client.getRequestPipeline().intercept(HttpRequestPipeline.f69149h.getTransform(), new AnonymousClass1(handler, null));
    }
}
