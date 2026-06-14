package io.ktor.client.plugins.api;

import io.ktor.client.HttpClient;
import io.ktor.client.call.HttpClientCall;
import io.ktor.client.plugins.HttpClientPluginKt;
import io.ktor.client.plugins.HttpSend;
import io.ktor.client.plugins.o0;
import kotlin.ResultKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.s;
import oc.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class Send implements io.ktor.client.plugins.api.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Send f68841a = new Send();

    public static final class a implements s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final o0 f68842a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final CoroutineContext f68843b;

        public a(@NotNull o0 httpSendSender, @NotNull CoroutineContext coroutineContext) {
            Intrinsics.checkNotNullParameter(httpSendSender, "httpSendSender");
            Intrinsics.checkNotNullParameter(coroutineContext, "coroutineContext");
            this.f68842a = httpSendSender;
            this.f68843b = coroutineContext;
        }

        @Override // kotlinx.coroutines.s
        @NotNull
        public CoroutineContext getCoroutineContext() {
            return this.f68843b;
        }

        @Nullable
        public final Object proceed(@NotNull io.ktor.client.request.a aVar, @NotNull jc.c<? super HttpClientCall> cVar) {
            return this.f68842a.execute(aVar, cVar);
        }
    }

    /* JADX INFO: renamed from: io.ktor.client.plugins.api.Send$install$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "io.ktor.client.plugins.api.Send$install$1", f = "CommonHooks.kt", i = {}, l = {52}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements q {
        final /* synthetic */ HttpClient $client;
        final /* synthetic */ q $handler;
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(q qVar, HttpClient httpClient, jc.c cVar) {
            super(3, cVar);
            this.$handler = qVar;
            this.$client = httpClient;
        }

        @Override // oc.q
        public final Object invoke(o0 o0Var, io.ktor.client.request.a aVar, jc.c<? super HttpClientCall> cVar) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$handler, this.$client, cVar);
            anonymousClass1.L$0 = o0Var;
            anonymousClass1.L$1 = aVar;
            return anonymousClass1.invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                o0 o0Var = (o0) this.L$0;
                io.ktor.client.request.a aVar = (io.ktor.client.request.a) this.L$1;
                q qVar = this.$handler;
                a aVar2 = new a(o0Var, this.$client.getCoroutineContext());
                this.L$0 = null;
                this.label = 1;
                obj = qVar.invoke(aVar2, aVar, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return obj;
        }
    }

    private Send() {
    }

    @Override // io.ktor.client.plugins.api.a
    public void install(@NotNull HttpClient client, @NotNull q handler) {
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(handler, "handler");
        ((HttpSend) HttpClientPluginKt.plugin(client, HttpSend.f68808c)).intercept(new AnonymousClass1(handler, client, null));
    }
}
