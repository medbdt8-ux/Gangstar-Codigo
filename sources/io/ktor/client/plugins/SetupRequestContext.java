package io.ktor.client.plugins;

import io.ktor.client.HttpClient;
import io.ktor.client.request.HttpRequestPipeline;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class SetupRequestContext implements io.ktor.client.plugins.api.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SetupRequestContext f68832a = new SetupRequestContext();

    /* JADX INFO: renamed from: io.ktor.client.plugins.SetupRequestContext$install$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "io.ktor.client.plugins.SetupRequestContext$install$1", f = "HttpRequestLifecycle.kt", i = {}, l = {42}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements oc.q {
        final /* synthetic */ oc.q $handler;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: io.ktor.client.plugins.SetupRequestContext$install$1$1, reason: invalid class name and collision with other inner class name */
        /* synthetic */ class C09321 extends AdaptedFunctionReference implements oc.l {
            C09321(Object obj) {
                super(1, obj, io.ktor.util.pipeline.b.class, "proceed", "proceed(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 8);
            }

            @Override // oc.l
            public final Object invoke(jc.c<? super kotlin.m> cVar) {
                return AnonymousClass1.a((io.ktor.util.pipeline.b) this.receiver, cVar);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(oc.q qVar, jc.c cVar) {
            super(3, cVar);
            this.$handler = qVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ Object a(io.ktor.util.pipeline.b bVar, jc.c cVar) {
            Object objProceed = bVar.proceed(cVar);
            return objProceed == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objProceed : kotlin.m.f77947a;
        }

        @Override // oc.q
        public final Object invoke(io.ktor.util.pipeline.b bVar, Object obj, jc.c<? super kotlin.m> cVar) {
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
                oc.q qVar = this.$handler;
                Object context = bVar.getContext();
                C09321 c09321 = new C09321(bVar);
                this.label = 1;
                if (qVar.invoke(context, c09321, this) == coroutine_suspended) {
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

    private SetupRequestContext() {
    }

    @Override // io.ktor.client.plugins.api.a
    public void install(@NotNull HttpClient client, @NotNull oc.q handler) {
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(handler, "handler");
        client.getRequestPipeline().intercept(HttpRequestPipeline.f69149h.getBefore(), new AnonymousClass1(handler, null));
    }
}
