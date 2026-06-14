package io.ktor.client.plugins.sse;

import io.ktor.client.call.HttpClientCall;
import io.ktor.client.statement.HttpResponse;
import io.ktor.client.statement.HttpResponseContainer;
import io.ktor.client.statement.HttpResponseKt;
import io.ktor.util.logging.LoggerJvmKt;
import kotlin.ResultKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: loaded from: classes10.dex */
@kotlin.coroutines.jvm.internal.c(c = "io.ktor.client.plugins.sse.SSEKt$SSE$2$2", f = "SSE.kt", i = {}, l = {149}, m = "invokeSuspend", n = {}, s = {})
final class SSEKt$SSE$2$2 extends SuspendLambda implements oc.q {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    SSEKt$SSE$2$2(jc.c cVar) {
        super(3, cVar);
    }

    @Override // oc.q
    public final Object invoke(io.ktor.util.pipeline.b bVar, HttpResponseContainer httpResponseContainer, jc.c<? super kotlin.m> cVar) {
        SSEKt$SSE$2$2 sSEKt$SSE$2$2 = new SSEKt$SSE$2$2(cVar);
        sSEKt$SSE$2$2.L$0 = bVar;
        sSEKt$SSE$2$2.L$1 = httpResponseContainer;
        return sSEKt$SSE$2$2.invokeSuspend(kotlin.m.f77947a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        int i10 = this.label;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            io.ktor.util.pipeline.b bVar = (io.ktor.util.pipeline.b) this.L$0;
            HttpResponseContainer httpResponseContainer = (HttpResponseContainer) this.L$1;
            ua.a aVarComponent1 = httpResponseContainer.component1();
            final Object objComponent2 = httpResponseContainer.component2();
            HttpResponse response = ((HttpClientCall) bVar.getContext()).getResponse();
            if (!Intrinsics.areEqual(HttpResponseKt.getRequest(response).getAttributes().getOrNull(BuildersKt.getSseRequestAttr()), Boxing.boxBoolean(true))) {
                vd.c logger = SSEKt.getLOGGER();
                if (LoggerJvmKt.isTraceEnabled(logger)) {
                    logger.trace("Skipping non SSE response from " + HttpResponseKt.getRequest(response).getUrl());
                }
                return kotlin.m.f77947a;
            }
            SSEKt.checkResponse(response);
            if (!(objComponent2 instanceof g0)) {
                throw new SSEClientException(response, null, "Expected " + Reflection.getOrCreateKotlinClass(g0.class).getSimpleName() + " content but was " + objComponent2, 2, null);
            }
            vd.c logger2 = SSEKt.getLOGGER();
            if (LoggerJvmKt.isTraceEnabled(logger2)) {
                logger2.trace("Receive SSE session from " + HttpResponseKt.getRequest(response).getUrl() + ": " + objComponent2);
            }
            final oc.p pVar = (oc.p) HttpResponseKt.getRequest(response).getAttributes().getOrNull(BuildersKt.getDeserializerAttr());
            HttpResponseContainer httpResponseContainer2 = new HttpResponseContainer(aVarComponent1, pVar != null ? new a0((HttpClientCall) bVar.getContext(), new h0(objComponent2, pVar) { // from class: io.ktor.client.plugins.sse.SSEKt$SSE$2$2$clientSSESession$1$1

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                private final kotlinx.coroutines.flow.e f69021a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                private final oc.p f69022b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                private final CoroutineContext f69023c;

                {
                    g0 g0Var = (g0) objComponent2;
                    final kotlinx.coroutines.flow.e incoming = g0Var.getIncoming();
                    this.f69021a = new kotlinx.coroutines.flow.e() { // from class: io.ktor.client.plugins.sse.SSEKt$SSE$2$2$clientSSESession$1$1$special$$inlined$map$1

                        /* JADX INFO: renamed from: io.ktor.client.plugins.sse.SSEKt$SSE$2$2$clientSSESession$1$1$special$$inlined$map$1$2, reason: invalid class name */
                        public static final class AnonymousClass2 implements kotlinx.coroutines.flow.f {

                            /* JADX INFO: renamed from: a, reason: collision with root package name */
                            final /* synthetic */ kotlinx.coroutines.flow.f f69025a;

                            /* JADX INFO: renamed from: io.ktor.client.plugins.sse.SSEKt$SSE$2$2$clientSSESession$1$1$special$$inlined$map$1$2$1, reason: invalid class name */
                            @kotlin.coroutines.jvm.internal.c(c = "io.ktor.client.plugins.sse.SSEKt$SSE$2$2$clientSSESession$1$1$special$$inlined$map$1$2", f = "SSE.kt", i = {}, l = {50}, m = "emit", n = {}, s = {})
                            public static final class AnonymousClass1 extends ContinuationImpl {
                                Object L$0;
                                int label;
                                /* synthetic */ Object result;

                                public AnonymousClass1(jc.c cVar) {
                                    super(cVar);
                                }

                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Object invokeSuspend(Object obj) {
                                    this.result = obj;
                                    this.label |= Integer.MIN_VALUE;
                                    return AnonymousClass2.this.emit(null, this);
                                }
                            }

                            public AnonymousClass2(kotlinx.coroutines.flow.f fVar) {
                                this.f69025a = fVar;
                            }

                            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                            @Override // kotlinx.coroutines.flow.f
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public final java.lang.Object emit(java.lang.Object r11, jc.c r12) {
                                /*
                                    r10 = this;
                                    boolean r0 = r12 instanceof io.ktor.client.plugins.sse.SSEKt$SSE$2$2$clientSSESession$1$1$special$$inlined$map$1.AnonymousClass2.AnonymousClass1
                                    if (r0 == 0) goto L13
                                    r0 = r12
                                    io.ktor.client.plugins.sse.SSEKt$SSE$2$2$clientSSESession$1$1$special$$inlined$map$1$2$1 r0 = (io.ktor.client.plugins.sse.SSEKt$SSE$2$2$clientSSESession$1$1$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                                    int r1 = r0.label
                                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                                    r3 = r1 & r2
                                    if (r3 == 0) goto L13
                                    int r1 = r1 - r2
                                    r0.label = r1
                                    goto L18
                                L13:
                                    io.ktor.client.plugins.sse.SSEKt$SSE$2$2$clientSSESession$1$1$special$$inlined$map$1$2$1 r0 = new io.ktor.client.plugins.sse.SSEKt$SSE$2$2$clientSSESession$1$1$special$$inlined$map$1$2$1
                                    r0.<init>(r12)
                                L18:
                                    java.lang.Object r12 = r0.result
                                    java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
                                    int r2 = r0.label
                                    r3 = 1
                                    if (r2 == 0) goto L31
                                    if (r2 != r3) goto L29
                                    kotlin.ResultKt.throwOnFailure(r12)
                                    goto L5b
                                L29:
                                    java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                                    java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                                    r11.<init>(r12)
                                    throw r11
                                L31:
                                    kotlin.ResultKt.throwOnFailure(r12)
                                    kotlinx.coroutines.flow.f r12 = r10.f69025a
                                    io.ktor.sse.ServerSentEvent r11 = (io.ktor.sse.ServerSentEvent) r11
                                    io.ktor.sse.TypedServerSentEvent r2 = new io.ktor.sse.TypedServerSentEvent
                                    java.lang.String r5 = r11.getData()
                                    java.lang.String r6 = r11.getEvent()
                                    java.lang.String r7 = r11.getId()
                                    java.lang.Long r8 = r11.getRetry()
                                    java.lang.String r9 = r11.getComments()
                                    r4 = r2
                                    r4.<init>(r5, r6, r7, r8, r9)
                                    r0.label = r3
                                    java.lang.Object r11 = r12.emit(r2, r0)
                                    if (r11 != r1) goto L5b
                                    return r1
                                L5b:
                                    kotlin.m r11 = kotlin.m.f77947a
                                    return r11
                                */
                                throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.sse.SSEKt$SSE$2$2$clientSSESession$1$1$special$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, jc.c):java.lang.Object");
                            }
                        }

                        @Override // kotlinx.coroutines.flow.e
                        public Object collect(kotlinx.coroutines.flow.f fVar, jc.c cVar) {
                            Object objCollect = incoming.collect(new AnonymousClass2(fVar), cVar);
                            return objCollect == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objCollect : kotlin.m.f77947a;
                        }
                    };
                    this.f69022b = pVar;
                    this.f69023c = g0Var.getCoroutineContext();
                }

                @Override // io.ktor.client.plugins.sse.h0, kotlinx.coroutines.s
                public CoroutineContext getCoroutineContext() {
                    return this.f69023c;
                }

                @Override // io.ktor.client.plugins.sse.h0
                public oc.p getDeserializer() {
                    return this.f69022b;
                }

                @Override // io.ktor.client.plugins.sse.h0
                public kotlinx.coroutines.flow.e getIncoming() {
                    return this.f69021a;
                }
            }) : new z((HttpClientCall) bVar.getContext(), (g0) objComponent2));
            this.L$0 = null;
            this.label = 1;
            if (bVar.proceedWith(httpResponseContainer2, this) == coroutine_suspended) {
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
