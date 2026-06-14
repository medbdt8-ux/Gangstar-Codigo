package io.ktor.client.plugins;

import io.ktor.client.HttpClient;
import io.ktor.client.call.HttpClientCall;
import io.ktor.client.request.HttpRequest;
import io.ktor.client.statement.HttpResponseContainer;
import io.ktor.client.statement.HttpResponsePipeline;
import io.ktor.util.pipeline.InvalidPhaseException;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class ReceiveError implements io.ktor.client.plugins.api.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ReceiveError f68827a = new ReceiveError();

    /* JADX INFO: renamed from: io.ktor.client.plugins.ReceiveError$install$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "io.ktor.client.plugins.ReceiveError$install$1", f = "HttpCallValidator.kt", i = {0}, l = {165, 167}, m = "invokeSuspend", n = {"$this$intercept"}, s = {"L$0"})
    static final class AnonymousClass1 extends SuspendLambda implements oc.q {
        final /* synthetic */ oc.q $handler;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(oc.q qVar, jc.c cVar) {
            super(3, cVar);
            this.$handler = qVar;
        }

        @Override // oc.q
        public final Object invoke(io.ktor.util.pipeline.b bVar, HttpResponseContainer httpResponseContainer, jc.c<? super kotlin.m> cVar) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$handler, cVar);
            anonymousClass1.L$0 = bVar;
            return anonymousClass1.invokeSuspend(kotlin.m.f77947a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v0, types: [int] */
        /* JADX WARN: Type inference failed for: r1v1, types: [io.ktor.util.pipeline.b] */
        /* JADX WARN: Type inference failed for: r1v10 */
        /* JADX WARN: Type inference failed for: r1v11 */
        /* JADX WARN: Type inference failed for: r1v7 */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            ?? r12 = this.label;
            try {
            } catch (Throwable th) {
                oc.q qVar = this.$handler;
                HttpRequest request = ((HttpClientCall) r12.getContext()).getRequest();
                this.L$0 = null;
                this.label = 2;
                obj = qVar.invoke(request, th, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            if (r12 == 0) {
                ResultKt.throwOnFailure(obj);
                io.ktor.util.pipeline.b bVar = (io.ktor.util.pipeline.b) this.L$0;
                this.L$0 = bVar;
                this.label = 1;
                Object objProceed = bVar.proceed(this);
                r12 = bVar;
                if (objProceed == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (r12 != 1) {
                    if (r12 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    Throwable th2 = (Throwable) obj;
                    if (th2 != null) {
                        throw th2;
                    }
                    return kotlin.m.f77947a;
                }
                io.ktor.util.pipeline.b bVar2 = (io.ktor.util.pipeline.b) this.L$0;
                ResultKt.throwOnFailure(obj);
                r12 = bVar2;
            }
            return kotlin.m.f77947a;
        }
    }

    private ReceiveError() {
    }

    @Override // io.ktor.client.plugins.api.a
    public void install(@NotNull HttpClient client, @NotNull oc.q handler) throws InvalidPhaseException {
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(handler, "handler");
        io.ktor.util.pipeline.c cVar = new io.ktor.util.pipeline.c("BeforeReceive");
        client.getResponsePipeline().insertPhaseBefore(HttpResponsePipeline.f69214h.getReceive(), cVar);
        client.getResponsePipeline().intercept(cVar, new AnonymousClass1(handler, null));
    }
}
