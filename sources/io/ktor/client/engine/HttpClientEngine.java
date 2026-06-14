package io.ktor.client.engine;

import io.ktor.client.HttpClient;
import io.ktor.client.call.HttpClientCall;
import io.ktor.client.engine.HttpClientEngine;
import io.ktor.client.request.HttpSendPipeline;
import io.ktor.client.statement.HttpResponse;
import io.ktor.client.utils.ClientEventsKt;
import io.ktor.http.content.OutgoingContent;
import java.io.Closeable;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.collections.s0;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.m;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.s;
import la.u;
import la.x;
import oc.l;
import oc.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public interface HttpClientEngine extends s, Closeable {

    public static final class DefaultImpls {
        /* JADX INFO: Access modifiers changed from: private */
        public static void a(HttpClientEngine httpClientEngine, u uVar) {
            for (e eVar : uVar.getRequiredCapabilities$ktor_client_core()) {
                if (!httpClientEngine.getSupportedCapabilities().contains(eVar)) {
                    throw new IllegalArgumentException(("Engine doesn't support " + eVar).toString());
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static java.lang.Object b(io.ktor.client.engine.HttpClientEngine r10, la.u r11, jc.c r12) {
            /*
                boolean r0 = r12 instanceof io.ktor.client.engine.HttpClientEngine$executeWithinCallContext$1
                if (r0 == 0) goto L13
                r0 = r12
                io.ktor.client.engine.HttpClientEngine$executeWithinCallContext$1 r0 = (io.ktor.client.engine.HttpClientEngine$executeWithinCallContext$1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                io.ktor.client.engine.HttpClientEngine$executeWithinCallContext$1 r0 = new io.ktor.client.engine.HttpClientEngine$executeWithinCallContext$1
                r0.<init>(r12)
            L18:
                java.lang.Object r12 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
                int r2 = r0.label
                r3 = 2
                r4 = 1
                if (r2 == 0) goto L42
                if (r2 == r4) goto L34
                if (r2 != r3) goto L2c
                kotlin.ResultKt.throwOnFailure(r12)
                goto L7b
            L2c:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r11)
                throw r10
            L34:
                java.lang.Object r10 = r0.L$1
                r11 = r10
                la.u r11 = (la.u) r11
                java.lang.Object r10 = r0.L$0
                io.ktor.client.engine.HttpClientEngine r10 = (io.ktor.client.engine.HttpClientEngine) r10
                kotlin.ResultKt.throwOnFailure(r12)
            L40:
                r4 = r10
                goto L56
            L42:
                kotlin.ResultKt.throwOnFailure(r12)
                kotlinx.coroutines.Job r12 = r11.getExecutionContext()
                r0.L$0 = r10
                r0.L$1 = r11
                r0.label = r4
                java.lang.Object r12 = io.ktor.client.engine.HttpClientEngineKt.createCallContext(r10, r12, r0)
                if (r12 != r1) goto L40
                return r1
            L56:
                kotlin.coroutines.CoroutineContext r12 = (kotlin.coroutines.CoroutineContext) r12
                io.ktor.client.engine.h r10 = new io.ktor.client.engine.h
                r10.<init>(r12)
                kotlin.coroutines.CoroutineContext r5 = r12.plus(r10)
                io.ktor.client.engine.HttpClientEngine$executeWithinCallContext$2 r7 = new io.ktor.client.engine.HttpClientEngine$executeWithinCallContext$2
                r10 = 0
                r7.<init>(r4, r11, r10)
                r8 = 2
                r9 = 0
                r6 = 0
                kotlinx.coroutines.Deferred r11 = kotlinx.coroutines.BuildersKt.async$default(r4, r5, r6, r7, r8, r9)
                r0.L$0 = r10
                r0.L$1 = r10
                r0.label = r3
                java.lang.Object r12 = r11.await(r0)
                if (r12 != r1) goto L7b
                return r1
            L7b:
                return r12
            */
            throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.engine.HttpClientEngine.DefaultImpls.b(io.ktor.client.engine.HttpClientEngine, la.u, jc.c):java.lang.Object");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static boolean c(HttpClientEngine httpClientEngine) {
            return !(((Job) httpClientEngine.getCoroutineContext().get(Job.Q8)) != null ? r1.isActive() : false);
        }

        @NotNull
        public static Set<e> getSupportedCapabilities(@NotNull HttpClientEngine httpClientEngine) {
            return s0.emptySet();
        }

        public static void install(@NotNull HttpClientEngine httpClientEngine, @NotNull HttpClient client) {
            Intrinsics.checkNotNullParameter(client, "client");
            client.getSendPipeline().intercept(HttpSendPipeline.f69156h.getEngine(), new AnonymousClass1(client, httpClientEngine, null));
        }
    }

    /* JADX INFO: renamed from: io.ktor.client.engine.HttpClientEngine$install$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "io.ktor.client.engine.HttpClientEngine$install$1", f = "HttpClientEngine.kt", i = {0, 0}, l = {154, 166}, m = "invokeSuspend", n = {"$this$intercept", "requestData"}, s = {"L$0", "L$1"})
    static final class AnonymousClass1 extends SuspendLambda implements q {
        final /* synthetic */ HttpClient $client;
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;
        final /* synthetic */ HttpClientEngine this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(HttpClient httpClient, HttpClientEngine httpClientEngine, jc.c cVar) {
            super(3, cVar);
            this.$client = httpClient;
            this.this$0 = httpClientEngine;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final m b(HttpClient httpClient, HttpResponse httpResponse, Throwable th) {
            if (th != null) {
                httpClient.getMonitor().raise(ClientEventsKt.getHttpResponseCancelled(), httpResponse);
            }
            return m.f77947a;
        }

        @Override // oc.q
        public final Object invoke(io.ktor.util.pipeline.b bVar, Object obj, jc.c<? super m> cVar) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$client, this.this$0, cVar);
            anonymousClass1.L$0 = bVar;
            anonymousClass1.L$1 = obj;
            return anonymousClass1.invokeSuspend(m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            KType kTypeTypeOf;
            u uVarBuild;
            io.ktor.util.pipeline.b bVar;
            KType kTypeTypeOf2;
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                io.ktor.util.pipeline.b bVar2 = (io.ktor.util.pipeline.b) this.L$0;
                Object obj2 = this.L$1;
                io.ktor.client.request.a aVar = new io.ktor.client.request.a();
                aVar.takeFromWithExecutionContext((io.ktor.client.request.a) bVar2.getContext());
                if (obj2 == null) {
                    aVar.setBody(io.ktor.http.content.k.f69630a);
                    KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Object.class);
                    try {
                        kTypeTypeOf2 = Reflection.typeOf(Object.class);
                    } catch (Throwable unused) {
                        kTypeTypeOf2 = null;
                    }
                    aVar.setBodyType(new ua.a(orCreateKotlinClass, kTypeTypeOf2));
                } else if (obj2 instanceof OutgoingContent) {
                    aVar.setBody(obj2);
                    aVar.setBodyType(null);
                } else {
                    aVar.setBody(obj2);
                    KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(Object.class);
                    try {
                        kTypeTypeOf = Reflection.typeOf(Object.class);
                    } catch (Throwable unused2) {
                        kTypeTypeOf = null;
                    }
                    aVar.setBodyType(new ua.a(orCreateKotlinClass2, kTypeTypeOf));
                }
                this.$client.getMonitor().raise(ClientEventsKt.getHttpRequestIsReadyForSending(), aVar);
                uVarBuild = aVar.build();
                uVarBuild.getAttributes().put(HttpClientEngineKt.getCLIENT_CONFIG(), this.$client.getConfig$ktor_client_core());
                HttpClientEngineKt.a(uVarBuild);
                DefaultImpls.a(this.this$0, uVarBuild);
                HttpClientEngine httpClientEngine = this.this$0;
                this.L$0 = bVar2;
                this.L$1 = uVarBuild;
                this.label = 1;
                Object objB = DefaultImpls.b(httpClientEngine, uVarBuild, this);
                if (objB == coroutine_suspended) {
                    return coroutine_suspended;
                }
                bVar = bVar2;
                obj = objB;
            } else {
                if (i10 != 1) {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return m.f77947a;
                }
                uVarBuild = (u) this.L$1;
                bVar = (io.ktor.util.pipeline.b) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            HttpClientCall httpClientCall = new HttpClientCall(this.$client, uVarBuild, (x) obj);
            final HttpResponse response = httpClientCall.getResponse();
            this.$client.getMonitor().raise(ClientEventsKt.getHttpResponseReceived(), response);
            Job job = JobKt.getJob(response.getCoroutineContext());
            final HttpClient httpClient = this.$client;
            job.invokeOnCompletion(new l() { // from class: io.ktor.client.engine.a
                @Override // oc.l
                public final Object invoke(Object obj3) {
                    return HttpClientEngine.AnonymousClass1.b(httpClient, response, (Throwable) obj3);
                }
            });
            this.L$0 = null;
            this.L$1 = null;
            this.label = 2;
            if (bVar.proceedWith(httpClientCall, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return m.f77947a;
        }
    }

    @Nullable
    Object execute(@NotNull u uVar, @NotNull jc.c<? super x> cVar);

    @NotNull
    HttpClientEngineConfig getConfig();

    @Override // kotlinx.coroutines.s
    @NotNull
    /* synthetic */ CoroutineContext getCoroutineContext();

    @NotNull
    CoroutineDispatcher getDispatcher();

    @NotNull
    Set<e> getSupportedCapabilities();

    void install(@NotNull HttpClient httpClient);
}
