package io.ktor.client.plugins.api;

import io.ktor.client.HttpClient;
import io.ktor.client.statement.HttpReceivePipeline;
import io.ktor.client.statement.HttpResponse;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import oc.q;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class ResponseHook implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ResponseHook f68840a = new ResponseHook();

    /* JADX INFO: renamed from: io.ktor.client.plugins.api.ResponseHook$install$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "io.ktor.client.plugins.api.ResponseHook$install$1", f = "KtorCallContexts.kt", i = {}, l = {65}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements q {
        final /* synthetic */ q $handler;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(q qVar, jc.c cVar) {
            super(3, cVar);
            this.$handler = qVar;
        }

        @Override // oc.q
        public final Object invoke(io.ktor.util.pipeline.b bVar, HttpResponse httpResponse, jc.c<? super kotlin.m> cVar) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$handler, cVar);
            anonymousClass1.L$0 = bVar;
            return anonymousClass1.invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                io.ktor.util.pipeline.b bVar = (io.ktor.util.pipeline.b) this.L$0;
                q qVar = this.$handler;
                k kVar = new k();
                Object subject = bVar.getSubject();
                this.label = 1;
                if (qVar.invoke(kVar, subject, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return kotlin.m.f77947a;
        }
    }

    private ResponseHook() {
    }

    @Override // io.ktor.client.plugins.api.a
    public void install(@NotNull HttpClient client, @NotNull q handler) {
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(handler, "handler");
        client.getReceivePipeline().intercept(HttpReceivePipeline.f69207h.getState(), new AnonymousClass1(handler, null));
    }
}
