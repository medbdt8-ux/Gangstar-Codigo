package io.ktor.client.plugins.sse;

import io.ktor.client.HttpClient;
import io.ktor.client.request.HttpRequestPipeline;
import io.ktor.http.content.OutgoingContent;
import io.ktor.util.pipeline.InvalidPhaseException;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
final class AfterRender implements io.ktor.client.plugins.api.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AfterRender f68999a = new AfterRender();

    /* JADX INFO: renamed from: io.ktor.client.plugins.sse.AfterRender$install$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "io.ktor.client.plugins.sse.AfterRender$install$1", f = "SSE.kt", i = {}, l = {177, 177}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements oc.q {
        final /* synthetic */ oc.q $handler;
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(oc.q qVar, jc.c cVar) {
            super(3, cVar);
            this.$handler = qVar;
        }

        @Override // oc.q
        public final Object invoke(io.ktor.util.pipeline.b bVar, Object obj, jc.c<? super kotlin.m> cVar) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$handler, cVar);
            anonymousClass1.L$0 = bVar;
            anonymousClass1.L$1 = obj;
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
                Object obj2 = this.L$1;
                if (!(obj2 instanceof OutgoingContent)) {
                    return kotlin.m.f77947a;
                }
                oc.q qVar = this.$handler;
                Object context = bVar.getContext();
                this.L$0 = bVar;
                this.label = 1;
                obj = qVar.invoke(context, obj2, this);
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
            if (bVar.proceedWith(obj, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return kotlin.m.f77947a;
        }
    }

    private AfterRender() {
    }

    @Override // io.ktor.client.plugins.api.a
    public void install(@NotNull HttpClient client, @NotNull oc.q handler) throws InvalidPhaseException {
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(handler, "handler");
        io.ktor.util.pipeline.c cVar = new io.ktor.util.pipeline.c("AfterRender");
        client.getRequestPipeline().insertPhaseAfter(HttpRequestPipeline.f69149h.getRender(), cVar);
        client.getRequestPipeline().intercept(cVar, new AnonymousClass1(handler, null));
    }
}
