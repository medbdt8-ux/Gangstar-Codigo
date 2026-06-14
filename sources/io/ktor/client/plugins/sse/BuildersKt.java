package io.ktor.client.plugins.sse;

import io.ktor.client.HttpClient;
import io.ktor.client.HttpClientConfig;
import io.ktor.client.plugins.HttpClientPluginKt;
import io.ktor.client.request.HttpRequestKt;
import io.ktor.client.statement.HttpResponse;
import io.ktor.client.statement.HttpStatement;
import io.ktor.http.URLParserKt;
import io.ktor.util.AttributeKey;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;
import kotlin.reflect.KTypeProjection;
import kotlin.time.Duration;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class BuildersKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final AttributeKey f69000a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final AttributeKey f69001b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final AttributeKey f69002c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final AttributeKey f69003d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final AttributeKey f69004e;

    static {
        KType kTypeTypeOf;
        KType kTypeTypeOf2;
        KType kTypeTypeOf3;
        KType kTypeTypeOf4;
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Boolean.class);
        KType kTypeTypeOf5 = null;
        try {
            kTypeTypeOf = Reflection.typeOf(Boolean.TYPE);
        } catch (Throwable unused) {
            kTypeTypeOf = null;
        }
        f69000a = new AttributeKey("SSERequestFlag", new ua.a(orCreateKotlinClass, kTypeTypeOf));
        KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(Duration.class);
        try {
            kTypeTypeOf2 = Reflection.typeOf(Duration.class);
        } catch (Throwable unused2) {
            kTypeTypeOf2 = null;
        }
        f69001b = new AttributeKey("SSEReconnectionTime", new ua.a(orCreateKotlinClass2, kTypeTypeOf2));
        KClass orCreateKotlinClass3 = Reflection.getOrCreateKotlinClass(Boolean.class);
        try {
            kTypeTypeOf3 = Reflection.typeOf(Boolean.TYPE);
        } catch (Throwable unused3) {
            kTypeTypeOf3 = null;
        }
        f69002c = new AttributeKey("SSEShowCommentEvents", new ua.a(orCreateKotlinClass3, kTypeTypeOf3));
        KClass orCreateKotlinClass4 = Reflection.getOrCreateKotlinClass(Boolean.class);
        try {
            kTypeTypeOf4 = Reflection.typeOf(Boolean.TYPE);
        } catch (Throwable unused4) {
            kTypeTypeOf4 = null;
        }
        f69003d = new AttributeKey("SSEShowRetryEvents", new ua.a(orCreateKotlinClass4, kTypeTypeOf4));
        KClass orCreateKotlinClass5 = Reflection.getOrCreateKotlinClass(oc.p.class);
        try {
            KTypeProjection.Companion companion = KTypeProjection.Companion;
            kTypeTypeOf5 = Reflection.typeOf(oc.p.class, companion.invariant(Reflection.typeOf(ua.a.class)), companion.invariant(Reflection.typeOf(String.class)), companion.invariant(Reflection.nullableTypeOf(Object.class)));
        } catch (Throwable unused5) {
        }
        f69004e = new AttributeKey("SSEDeserializer", new ua.a(orCreateKotlinClass5, kTypeTypeOf5));
    }

    private static final void A(io.ktor.client.request.a aVar, AttributeKey attributeKey, Object obj) {
        if (obj != null) {
            aVar.getAttributes().put(attributeKey, obj);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Throwable B(HttpResponse httpResponse, Throwable th) {
        return (!(th instanceof SSEClientException) || ((SSEClientException) th).getResponse() == null) ? new SSEClientException(httpResponse, th, th.getMessage()) : th;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m C(io.ktor.client.request.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        return kotlin.m.f77947a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m D(String str, oc.l lVar, io.ktor.client.request.a serverSentEventsSession) {
        Intrinsics.checkNotNullParameter(serverSentEventsSession, "$this$serverSentEventsSession");
        URLParserKt.takeFrom(serverSentEventsSession.getUrl(), str);
        lVar.invoke(serverSentEventsSession);
        return kotlin.m.f77947a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m E(io.ktor.client.request.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        return kotlin.m.f77947a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m F(String str, oc.l lVar, io.ktor.client.request.a serverSentEventsSession) {
        Intrinsics.checkNotNullParameter(serverSentEventsSession, "$this$serverSentEventsSession");
        URLParserKt.takeFrom(serverSentEventsSession.getUrl(), str);
        lVar.invoke(serverSentEventsSession);
        return kotlin.m.f77947a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m G(io.ktor.client.request.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        return kotlin.m.f77947a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m H(String str, String str2, Integer num, String str3, oc.l lVar, io.ktor.client.request.a serverSentEventsSession) {
        Intrinsics.checkNotNullParameter(serverSentEventsSession, "$this$serverSentEventsSession");
        HttpRequestKt.url$default(serverSentEventsSession, str, str2, num, str3, null, 16, null);
        lVar.invoke(serverSentEventsSession);
        return kotlin.m.f77947a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m I(io.ktor.client.request.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        return kotlin.m.f77947a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m J(String str, String str2, Integer num, String str3, oc.l lVar, io.ktor.client.request.a serverSentEventsSession) {
        Intrinsics.checkNotNullParameter(serverSentEventsSession, "$this$serverSentEventsSession");
        HttpRequestKt.url$default(serverSentEventsSession, str, str2, num, str3, null, 16, null);
        lVar.invoke(serverSentEventsSession);
        return kotlin.m.f77947a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m K(io.ktor.client.request.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        return kotlin.m.f77947a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m L(String str, String str2, Integer num, String str3, oc.l lVar, io.ktor.client.request.a serverSentEvents) {
        Intrinsics.checkNotNullParameter(serverSentEvents, "$this$serverSentEvents");
        HttpRequestKt.url$default(serverSentEvents, str, str2, num, str3, null, 16, null);
        lVar.invoke(serverSentEvents);
        return kotlin.m.f77947a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m M(io.ktor.client.request.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        return kotlin.m.f77947a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m N(String str, oc.l lVar, io.ktor.client.request.a serverSentEvents) {
        Intrinsics.checkNotNullParameter(serverSentEvents, "$this$serverSentEvents");
        URLParserKt.takeFrom(serverSentEvents.getUrl(), str);
        lVar.invoke(serverSentEvents);
        return kotlin.m.f77947a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m O(io.ktor.client.request.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        return kotlin.m.f77947a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m P(String str, String str2, Integer num, String str3, oc.l lVar, io.ktor.client.request.a serverSentEvents) {
        Intrinsics.checkNotNullParameter(serverSentEvents, "$this$serverSentEvents");
        HttpRequestKt.url$default(serverSentEvents, str, str2, num, str3, null, 16, null);
        lVar.invoke(serverSentEvents);
        return kotlin.m.f77947a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m Q(io.ktor.client.request.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        return kotlin.m.f77947a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m R(String str, oc.l lVar, io.ktor.client.request.a serverSentEvents) {
        Intrinsics.checkNotNullParameter(serverSentEvents, "$this$serverSentEvents");
        URLParserKt.takeFrom(serverSentEvents.getUrl(), str);
        lVar.invoke(serverSentEvents);
        return kotlin.m.f77947a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m S(io.ktor.client.request.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        return kotlin.m.f77947a;
    }

    public static final void SSE(@NotNull HttpClientConfig<?> httpClientConfig, @NotNull final oc.l config) {
        Intrinsics.checkNotNullParameter(httpClientConfig, "<this>");
        Intrinsics.checkNotNullParameter(config, "config");
        httpClientConfig.install(SSEKt.getSSE(), new oc.l() { // from class: io.ktor.client.plugins.sse.f
            @Override // oc.l
            public final Object invoke(Object obj) {
                return BuildersKt.z(config, (e0) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m T(io.ktor.client.request.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        return kotlin.m.f77947a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m U(io.ktor.client.request.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        return kotlin.m.f77947a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m V(io.ktor.client.request.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        return kotlin.m.f77947a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m W(io.ktor.client.request.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        return kotlin.m.f77947a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m X(io.ktor.client.request.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        return kotlin.m.f77947a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m Y(io.ktor.client.request.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        return kotlin.m.f77947a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m Z(io.ktor.client.request.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        return kotlin.m.f77947a;
    }

    @NotNull
    public static final AttributeKey<oc.p> getDeserializerAttr() {
        return f69004e;
    }

    @NotNull
    public static final AttributeKey<Duration> getReconnectionTimeAttr() {
        return f69001b;
    }

    @NotNull
    public static final AttributeKey<Boolean> getShowCommentEventsAttr() {
        return f69002c;
    }

    @NotNull
    public static final AttributeKey<Boolean> getShowRetryEventsAttr() {
        return f69003d;
    }

    @NotNull
    public static final AttributeKey<Boolean> getSseRequestAttr() {
        return f69000a;
    }

    @Nullable
    /* JADX INFO: renamed from: serverSentEvents-1wIb-0I, reason: not valid java name */
    public static final Object m8060serverSentEvents1wIb0I(@NotNull HttpClient httpClient, @Nullable final String str, @Nullable final String str2, @Nullable final Integer num, @Nullable final String str3, @Nullable Duration duration, @Nullable Boolean bool, @Nullable Boolean bool2, @NotNull final oc.l lVar, @NotNull oc.p pVar, @NotNull jc.c<? super kotlin.m> cVar) {
        Object objM8068serverSentEventsmY9Nd3A = m8068serverSentEventsmY9Nd3A(httpClient, new oc.l() { // from class: io.ktor.client.plugins.sse.a
            @Override // oc.l
            public final Object invoke(Object obj) {
                return BuildersKt.L(str, str2, num, str3, lVar, (io.ktor.client.request.a) obj);
            }
        }, duration, bool, bool2, pVar, cVar);
        return objM8068serverSentEventsmY9Nd3A == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objM8068serverSentEventsmY9Nd3A : kotlin.m.f77947a;
    }

    @Nullable
    /* JADX INFO: renamed from: serverSentEvents-3bFjkrY, reason: not valid java name */
    public static final Object m8062serverSentEvents3bFjkrY(@NotNull HttpClient httpClient, @NotNull final String str, @Nullable Duration duration, @Nullable Boolean bool, @Nullable Boolean bool2, @NotNull final oc.l lVar, @NotNull oc.p pVar, @NotNull jc.c<? super kotlin.m> cVar) {
        Object objM8068serverSentEventsmY9Nd3A = m8068serverSentEventsmY9Nd3A(httpClient, new oc.l() { // from class: io.ktor.client.plugins.sse.e
            @Override // oc.l
            public final Object invoke(Object obj) {
                return BuildersKt.N(str, lVar, (io.ktor.client.request.a) obj);
            }
        }, duration, bool, bool2, pVar, cVar);
        return objM8068serverSentEventsmY9Nd3A == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objM8068serverSentEventsmY9Nd3A : kotlin.m.f77947a;
    }

    @Nullable
    /* JADX INFO: renamed from: serverSentEvents-BqdlHlk, reason: not valid java name */
    public static final Object m8064serverSentEventsBqdlHlk(@NotNull HttpClient httpClient, @Nullable final String str, @Nullable final String str2, @Nullable final Integer num, @Nullable final String str3, @NotNull oc.p pVar, @Nullable Duration duration, @Nullable Boolean bool, @Nullable Boolean bool2, @NotNull final oc.l lVar, @NotNull oc.p pVar2, @NotNull jc.c<? super kotlin.m> cVar) {
        Object objM8066serverSentEventsMswn_c = m8066serverSentEventsMswn_c(httpClient, new oc.l() { // from class: io.ktor.client.plugins.sse.r
            @Override // oc.l
            public final Object invoke(Object obj) {
                return BuildersKt.P(str, str2, num, str3, lVar, (io.ktor.client.request.a) obj);
            }
        }, pVar, duration, bool, bool2, pVar2, cVar);
        return objM8066serverSentEventsMswn_c == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objM8066serverSentEventsMswn_c : kotlin.m.f77947a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v4, types: [oc.p] */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v2, types: [io.ktor.client.plugins.sse.BuildersKt$serverSentEvents$8, java.lang.Object, kotlinx.coroutines.s] */
    /* JADX WARN: Type inference failed for: r8v0, types: [jc.c] */
    @org.jetbrains.annotations.Nullable
    /* JADX INFO: renamed from: serverSentEvents-Mswn-_c, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m8066serverSentEventsMswn_c(@org.jetbrains.annotations.NotNull io.ktor.client.HttpClient r14, @org.jetbrains.annotations.NotNull oc.l r15, @org.jetbrains.annotations.NotNull oc.p r16, @org.jetbrains.annotations.Nullable kotlin.time.Duration r17, @org.jetbrains.annotations.Nullable java.lang.Boolean r18, @org.jetbrains.annotations.Nullable java.lang.Boolean r19, @org.jetbrains.annotations.NotNull oc.p r20, @org.jetbrains.annotations.NotNull jc.c<? super kotlin.m> r21) {
        /*
            r0 = r21
            boolean r1 = r0 instanceof io.ktor.client.plugins.sse.BuildersKt$serverSentEvents$8
            if (r1 == 0) goto L15
            r1 = r0
            io.ktor.client.plugins.sse.BuildersKt$serverSentEvents$8 r1 = (io.ktor.client.plugins.sse.BuildersKt$serverSentEvents$8) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.label = r2
            goto L1a
        L15:
            io.ktor.client.plugins.sse.BuildersKt$serverSentEvents$8 r1 = new io.ktor.client.plugins.sse.BuildersKt$serverSentEvents$8
            r1.<init>(r0)
        L1a:
            java.lang.Object r0 = r1.result
            java.lang.Object r9 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r1.label
            r10 = 2
            r11 = 0
            r12 = 1
            if (r2 == 0) goto L4a
            if (r2 == r12) goto L3f
            if (r2 != r10) goto L37
            java.lang.Object r1 = r1.L$0
            io.ktor.client.plugins.sse.a0 r1 = (io.ktor.client.plugins.sse.a0) r1
            kotlin.ResultKt.throwOnFailure(r0)     // Catch: java.lang.Throwable -> L33 java.util.concurrent.CancellationException -> L35
            goto L73
        L33:
            r0 = move-exception
            goto L7f
        L35:
            r0 = move-exception
            goto L8e
        L37:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L3f:
            java.lang.Object r2 = r1.L$0
            oc.p r2 = (oc.p) r2
            kotlin.ResultKt.throwOnFailure(r0)
            r13 = r2
            r2 = r0
            r0 = r13
            goto L65
        L4a:
            kotlin.ResultKt.throwOnFailure(r0)
            r0 = r20
            r1.L$0 = r0
            r1.label = r12
            r2 = r14
            r3 = r16
            r4 = r17
            r5 = r18
            r6 = r19
            r7 = r15
            r8 = r1
            java.lang.Object r2 = m8077serverSentEventsSessionmY9Nd3A(r2, r3, r4, r5, r6, r7, r8)
            if (r2 != r9) goto L65
            return r9
        L65:
            io.ktor.client.plugins.sse.a0 r2 = (io.ktor.client.plugins.sse.a0) r2
            r1.L$0 = r2     // Catch: java.lang.Throwable -> L79 java.util.concurrent.CancellationException -> L7c
            r1.label = r10     // Catch: java.lang.Throwable -> L79 java.util.concurrent.CancellationException -> L7c
            java.lang.Object r0 = r0.invoke(r2, r1)     // Catch: java.lang.Throwable -> L79 java.util.concurrent.CancellationException -> L7c
            if (r0 != r9) goto L72
            return r9
        L72:
            r1 = r2
        L73:
            kotlinx.coroutines.CoroutineScopeKt.cancel$default(r1, r11, r12, r11)
            kotlin.m r0 = kotlin.m.f77947a
            return r0
        L79:
            r0 = move-exception
            r1 = r2
            goto L7f
        L7c:
            r0 = move-exception
            r1 = r2
            goto L8e
        L7f:
            io.ktor.client.call.HttpClientCall r2 = r1.getCall()     // Catch: java.lang.Throwable -> L8c
            io.ktor.client.statement.HttpResponse r2 = r2.getResponse()     // Catch: java.lang.Throwable -> L8c
            java.lang.Throwable r0 = B(r2, r0)     // Catch: java.lang.Throwable -> L8c
            throw r0     // Catch: java.lang.Throwable -> L8c
        L8c:
            r0 = move-exception
            goto L8f
        L8e:
            throw r0     // Catch: java.lang.Throwable -> L8c
        L8f:
            kotlinx.coroutines.CoroutineScopeKt.cancel$default(r1, r11, r12, r11)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.sse.BuildersKt.m8066serverSentEventsMswn_c(io.ktor.client.HttpClient, oc.l, oc.p, kotlin.time.Duration, java.lang.Boolean, java.lang.Boolean, oc.p, jc.c):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v4, types: [oc.p] */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v2, types: [io.ktor.client.plugins.sse.BuildersKt$serverSentEvents$1, java.lang.Object, kotlinx.coroutines.s] */
    /* JADX WARN: Type inference failed for: r7v0, types: [jc.c] */
    @org.jetbrains.annotations.Nullable
    /* JADX INFO: renamed from: serverSentEvents-mY9Nd3A, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m8068serverSentEventsmY9Nd3A(@org.jetbrains.annotations.NotNull io.ktor.client.HttpClient r13, @org.jetbrains.annotations.NotNull oc.l r14, @org.jetbrains.annotations.Nullable kotlin.time.Duration r15, @org.jetbrains.annotations.Nullable java.lang.Boolean r16, @org.jetbrains.annotations.Nullable java.lang.Boolean r17, @org.jetbrains.annotations.NotNull oc.p r18, @org.jetbrains.annotations.NotNull jc.c<? super kotlin.m> r19) {
        /*
            r0 = r19
            boolean r1 = r0 instanceof io.ktor.client.plugins.sse.BuildersKt$serverSentEvents$1
            if (r1 == 0) goto L15
            r1 = r0
            io.ktor.client.plugins.sse.BuildersKt$serverSentEvents$1 r1 = (io.ktor.client.plugins.sse.BuildersKt$serverSentEvents$1) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.label = r2
            goto L1a
        L15:
            io.ktor.client.plugins.sse.BuildersKt$serverSentEvents$1 r1 = new io.ktor.client.plugins.sse.BuildersKt$serverSentEvents$1
            r1.<init>(r0)
        L1a:
            java.lang.Object r0 = r1.result
            java.lang.Object r8 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r1.label
            r9 = 2
            r10 = 0
            r11 = 1
            if (r2 == 0) goto L4a
            if (r2 == r11) goto L3f
            if (r2 != r9) goto L37
            java.lang.Object r1 = r1.L$0
            io.ktor.client.plugins.sse.z r1 = (io.ktor.client.plugins.sse.z) r1
            kotlin.ResultKt.throwOnFailure(r0)     // Catch: java.lang.Throwable -> L33 java.util.concurrent.CancellationException -> L35
            goto L70
        L33:
            r0 = move-exception
            goto L7c
        L35:
            r0 = move-exception
            goto L8b
        L37:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L3f:
            java.lang.Object r2 = r1.L$0
            oc.p r2 = (oc.p) r2
            kotlin.ResultKt.throwOnFailure(r0)
            r12 = r2
            r2 = r0
            r0 = r12
            goto L62
        L4a:
            kotlin.ResultKt.throwOnFailure(r0)
            r0 = r18
            r1.L$0 = r0
            r1.label = r11
            r2 = r13
            r3 = r15
            r4 = r16
            r5 = r17
            r6 = r14
            r7 = r1
            java.lang.Object r2 = m8074serverSentEventsSessioni8z2VEo(r2, r3, r4, r5, r6, r7)
            if (r2 != r8) goto L62
            return r8
        L62:
            io.ktor.client.plugins.sse.z r2 = (io.ktor.client.plugins.sse.z) r2
            r1.L$0 = r2     // Catch: java.lang.Throwable -> L76 java.util.concurrent.CancellationException -> L79
            r1.label = r9     // Catch: java.lang.Throwable -> L76 java.util.concurrent.CancellationException -> L79
            java.lang.Object r0 = r0.invoke(r2, r1)     // Catch: java.lang.Throwable -> L76 java.util.concurrent.CancellationException -> L79
            if (r0 != r8) goto L6f
            return r8
        L6f:
            r1 = r2
        L70:
            kotlinx.coroutines.CoroutineScopeKt.cancel$default(r1, r10, r11, r10)
            kotlin.m r0 = kotlin.m.f77947a
            return r0
        L76:
            r0 = move-exception
            r1 = r2
            goto L7c
        L79:
            r0 = move-exception
            r1 = r2
            goto L8b
        L7c:
            io.ktor.client.call.HttpClientCall r2 = r1.getCall()     // Catch: java.lang.Throwable -> L89
            io.ktor.client.statement.HttpResponse r2 = r2.getResponse()     // Catch: java.lang.Throwable -> L89
            java.lang.Throwable r0 = B(r2, r0)     // Catch: java.lang.Throwable -> L89
            throw r0     // Catch: java.lang.Throwable -> L89
        L89:
            r0 = move-exception
            goto L8c
        L8b:
            throw r0     // Catch: java.lang.Throwable -> L89
        L8c:
            kotlinx.coroutines.CoroutineScopeKt.cancel$default(r1, r10, r11, r10)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.sse.BuildersKt.m8068serverSentEventsmY9Nd3A(io.ktor.client.HttpClient, oc.l, kotlin.time.Duration, java.lang.Boolean, java.lang.Boolean, oc.p, jc.c):java.lang.Object");
    }

    @Nullable
    /* JADX INFO: renamed from: serverSentEvents-pTj2aPc, reason: not valid java name */
    public static final Object m8070serverSentEventspTj2aPc(@NotNull HttpClient httpClient, @NotNull final String str, @NotNull oc.p pVar, @Nullable Duration duration, @Nullable Boolean bool, @Nullable Boolean bool2, @NotNull final oc.l lVar, @NotNull oc.p pVar2, @NotNull jc.c<? super kotlin.m> cVar) {
        Object objM8066serverSentEventsMswn_c = m8066serverSentEventsMswn_c(httpClient, new oc.l() { // from class: io.ktor.client.plugins.sse.l
            @Override // oc.l
            public final Object invoke(Object obj) {
                return BuildersKt.R(str, lVar, (io.ktor.client.request.a) obj);
            }
        }, pVar, duration, bool, bool2, pVar2, cVar);
        return objM8066serverSentEventsMswn_c == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objM8066serverSentEventsMswn_c : kotlin.m.f77947a;
    }

    @Nullable
    /* JADX INFO: renamed from: serverSentEventsSession-Mswn-_c, reason: not valid java name */
    public static final Object m8072serverSentEventsSessionMswn_c(@NotNull HttpClient httpClient, @NotNull final String str, @NotNull oc.p pVar, @Nullable Duration duration, @Nullable Boolean bool, @Nullable Boolean bool2, @NotNull final oc.l lVar, @NotNull jc.c<? super a0> cVar) {
        return m8077serverSentEventsSessionmY9Nd3A(httpClient, pVar, duration, bool, bool2, new oc.l() { // from class: io.ktor.client.plugins.sse.c
            @Override // oc.l
            public final Object invoke(Object obj) {
                return BuildersKt.D(str, lVar, (io.ktor.client.request.a) obj);
            }
        }, cVar);
    }

    @Nullable
    /* JADX INFO: renamed from: serverSentEventsSession-i8z2VEo, reason: not valid java name */
    public static final Object m8074serverSentEventsSessioni8z2VEo(@NotNull HttpClient httpClient, @Nullable Duration duration, @Nullable Boolean bool, @Nullable Boolean bool2, @NotNull oc.l lVar, @NotNull jc.c<? super z> cVar) {
        HttpClientPluginKt.plugin(httpClient, SSEKt.getSSE());
        CompletableDeferred completableDeferredCompletableDeferred$default = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
        io.ktor.client.request.a aVar = new io.ktor.client.request.a();
        lVar.invoke(aVar);
        A(aVar, f69000a, Boxing.boxBoolean(true));
        A(aVar, f69001b, duration);
        A(aVar, f69002c, bool);
        A(aVar, f69003d, bool2);
        BuildersKt__Builders_commonKt.launch$default(httpClient, null, null, new BuildersKt$serverSentEventsSessioni8z2VEo$$inlined$processSessionrp2poPw$1(new HttpStatement(aVar, httpClient), completableDeferredCompletableDeferred$default, null), 3, null);
        return completableDeferredCompletableDeferred$default.await(cVar);
    }

    @Nullable
    /* JADX INFO: renamed from: serverSentEventsSession-mY9Nd3A, reason: not valid java name */
    public static final Object m8076serverSentEventsSessionmY9Nd3A(@NotNull HttpClient httpClient, @NotNull final String str, @Nullable Duration duration, @Nullable Boolean bool, @Nullable Boolean bool2, @NotNull final oc.l lVar, @NotNull jc.c<? super z> cVar) {
        return m8074serverSentEventsSessioni8z2VEo(httpClient, duration, bool, bool2, new oc.l() { // from class: io.ktor.client.plugins.sse.q
            @Override // oc.l
            public final Object invoke(Object obj) {
                return BuildersKt.F(str, lVar, (io.ktor.client.request.a) obj);
            }
        }, cVar);
    }

    @Nullable
    /* JADX INFO: renamed from: serverSentEventsSession-tL6_L-A, reason: not valid java name */
    public static final Object m8080serverSentEventsSessiontL6_LA(@NotNull HttpClient httpClient, @Nullable final String str, @Nullable final String str2, @Nullable final Integer num, @Nullable final String str3, @NotNull oc.p pVar, @Nullable Duration duration, @Nullable Boolean bool, @Nullable Boolean bool2, @NotNull final oc.l lVar, @NotNull jc.c<? super a0> cVar) {
        return m8077serverSentEventsSessionmY9Nd3A(httpClient, pVar, duration, bool, bool2, new oc.l() { // from class: io.ktor.client.plugins.sse.d
            @Override // oc.l
            public final Object invoke(Object obj) {
                return BuildersKt.H(str, str2, num, str3, lVar, (io.ktor.client.request.a) obj);
            }
        }, cVar);
    }

    @Nullable
    /* JADX INFO: renamed from: serverSentEventsSession-xEWcMm4, reason: not valid java name */
    public static final Object m8082serverSentEventsSessionxEWcMm4(@NotNull HttpClient httpClient, @Nullable final String str, @Nullable final String str2, @Nullable final Integer num, @Nullable final String str3, @Nullable Duration duration, @Nullable Boolean bool, @Nullable Boolean bool2, @NotNull final oc.l lVar, @NotNull jc.c<? super z> cVar) {
        return m8074serverSentEventsSessioni8z2VEo(httpClient, duration, bool, bool2, new oc.l() { // from class: io.ktor.client.plugins.sse.b
            @Override // oc.l
            public final Object invoke(Object obj) {
                return BuildersKt.J(str, str2, num, str3, lVar, (io.ktor.client.request.a) obj);
            }
        }, cVar);
    }

    @Nullable
    /* JADX INFO: renamed from: sse-BAHpl2s, reason: not valid java name */
    public static final Object m8084sseBAHpl2s(@NotNull HttpClient httpClient, @Nullable String str, @Nullable String str2, @Nullable Integer num, @Nullable String str3, @NotNull oc.l lVar, @NotNull oc.p pVar, @Nullable Duration duration, @Nullable Boolean bool, @Nullable Boolean bool2, @NotNull oc.p pVar2, @NotNull jc.c<? super kotlin.m> cVar) {
        Object objM8064serverSentEventsBqdlHlk = m8064serverSentEventsBqdlHlk(httpClient, str, str2, num, str3, pVar, duration, bool, bool2, lVar, pVar2, cVar);
        return objM8064serverSentEventsBqdlHlk == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objM8064serverSentEventsBqdlHlk : kotlin.m.f77947a;
    }

    @Nullable
    /* JADX INFO: renamed from: sse-Mswn-_c, reason: not valid java name */
    public static final Object m8086sseMswn_c(@NotNull HttpClient httpClient, @NotNull String str, @NotNull oc.l lVar, @Nullable Duration duration, @Nullable Boolean bool, @Nullable Boolean bool2, @NotNull oc.p pVar, @NotNull jc.c<? super kotlin.m> cVar) {
        Object objM8062serverSentEvents3bFjkrY = m8062serverSentEvents3bFjkrY(httpClient, str, duration, bool, bool2, lVar, pVar, cVar);
        return objM8062serverSentEvents3bFjkrY == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objM8062serverSentEvents3bFjkrY : kotlin.m.f77947a;
    }

    @Nullable
    /* JADX INFO: renamed from: sse-Q9yt8Vw, reason: not valid java name */
    public static final Object m8090sseQ9yt8Vw(@NotNull HttpClient httpClient, @NotNull String str, @NotNull oc.l lVar, @NotNull oc.p pVar, @Nullable Duration duration, @Nullable Boolean bool, @Nullable Boolean bool2, @NotNull oc.p pVar2, @NotNull jc.c<? super kotlin.m> cVar) {
        Object objM8070serverSentEventspTj2aPc = m8070serverSentEventspTj2aPc(httpClient, str, pVar, duration, bool, bool2, lVar, pVar2, cVar);
        return objM8070serverSentEventspTj2aPc == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objM8070serverSentEventspTj2aPc : kotlin.m.f77947a;
    }

    @Nullable
    /* JADX INFO: renamed from: sse-mY9Nd3A, reason: not valid java name */
    public static final Object m8092ssemY9Nd3A(@NotNull HttpClient httpClient, @NotNull oc.l lVar, @Nullable Duration duration, @Nullable Boolean bool, @Nullable Boolean bool2, @NotNull oc.p pVar, @NotNull jc.c<? super kotlin.m> cVar) {
        Object objM8068serverSentEventsmY9Nd3A = m8068serverSentEventsmY9Nd3A(httpClient, lVar, duration, bool, bool2, pVar, cVar);
        return objM8068serverSentEventsmY9Nd3A == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objM8068serverSentEventsmY9Nd3A : kotlin.m.f77947a;
    }

    @Nullable
    /* JADX INFO: renamed from: sse-tL6_L-A, reason: not valid java name */
    public static final Object m8094ssetL6_LA(@NotNull HttpClient httpClient, @Nullable String str, @Nullable String str2, @Nullable Integer num, @Nullable String str3, @NotNull oc.l lVar, @Nullable Duration duration, @Nullable Boolean bool, @Nullable Boolean bool2, @NotNull oc.p pVar, @NotNull jc.c<? super kotlin.m> cVar) {
        Object objM8060serverSentEvents1wIb0I = m8060serverSentEvents1wIb0I(httpClient, str, str2, num, str3, duration, bool, bool2, lVar, pVar, cVar);
        return objM8060serverSentEvents1wIb0I == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objM8060serverSentEvents1wIb0I : kotlin.m.f77947a;
    }

    @Nullable
    /* JADX INFO: renamed from: sseSession-Mswn-_c, reason: not valid java name */
    public static final Object m8096sseSessionMswn_c(@NotNull HttpClient httpClient, @NotNull String str, @NotNull oc.p pVar, @Nullable Duration duration, @Nullable Boolean bool, @Nullable Boolean bool2, @NotNull oc.l lVar, @NotNull jc.c<? super a0> cVar) {
        return m8072serverSentEventsSessionMswn_c(httpClient, str, pVar, duration, bool, bool2, lVar, cVar);
    }

    @Nullable
    /* JADX INFO: renamed from: sseSession-i8z2VEo, reason: not valid java name */
    public static final Object m8098sseSessioni8z2VEo(@NotNull HttpClient httpClient, @Nullable Duration duration, @Nullable Boolean bool, @Nullable Boolean bool2, @NotNull oc.l lVar, @NotNull jc.c<? super z> cVar) {
        return m8074serverSentEventsSessioni8z2VEo(httpClient, duration, bool, bool2, lVar, cVar);
    }

    @Nullable
    /* JADX INFO: renamed from: sseSession-mY9Nd3A, reason: not valid java name */
    public static final Object m8100sseSessionmY9Nd3A(@NotNull HttpClient httpClient, @NotNull String str, @Nullable Duration duration, @Nullable Boolean bool, @Nullable Boolean bool2, @NotNull oc.l lVar, @NotNull jc.c<? super z> cVar) {
        return m8076serverSentEventsSessionmY9Nd3A(httpClient, str, duration, bool, bool2, lVar, cVar);
    }

    @Nullable
    /* JADX INFO: renamed from: sseSession-tL6_L-A, reason: not valid java name */
    public static final Object m8104sseSessiontL6_LA(@NotNull HttpClient httpClient, @Nullable String str, @Nullable String str2, @Nullable Integer num, @Nullable String str3, @NotNull oc.p pVar, @Nullable Duration duration, @Nullable Boolean bool, @Nullable Boolean bool2, @NotNull oc.l lVar, @NotNull jc.c<? super a0> cVar) {
        return m8080serverSentEventsSessiontL6_LA(httpClient, str, str2, num, str3, pVar, duration, bool, bool2, lVar, cVar);
    }

    @Nullable
    /* JADX INFO: renamed from: sseSession-xEWcMm4, reason: not valid java name */
    public static final Object m8106sseSessionxEWcMm4(@NotNull HttpClient httpClient, @Nullable String str, @Nullable String str2, @Nullable Integer num, @Nullable String str3, @Nullable Duration duration, @Nullable Boolean bool, @Nullable Boolean bool2, @NotNull oc.l lVar, @NotNull jc.c<? super z> cVar) {
        return m8082serverSentEventsSessionxEWcMm4(httpClient, str, str2, num, str3, duration, bool, bool2, lVar, cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m z(oc.l lVar, e0 install) {
        Intrinsics.checkNotNullParameter(install, "$this$install");
        lVar.invoke(install);
        return kotlin.m.f77947a;
    }

    @Nullable
    /* JADX INFO: renamed from: serverSentEventsSession-mY9Nd3A, reason: not valid java name */
    public static final Object m8077serverSentEventsSessionmY9Nd3A(@NotNull HttpClient httpClient, @NotNull oc.p pVar, @Nullable Duration duration, @Nullable Boolean bool, @Nullable Boolean bool2, @NotNull oc.l lVar, @NotNull jc.c<? super a0> cVar) {
        HttpClientPluginKt.plugin(httpClient, SSEKt.getSSE());
        CompletableDeferred completableDeferredCompletableDeferred$default = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
        io.ktor.client.request.a aVar = new io.ktor.client.request.a();
        lVar.invoke(aVar);
        A(aVar, f69000a, Boxing.boxBoolean(true));
        A(aVar, f69001b, duration);
        A(aVar, f69002c, bool);
        A(aVar, f69003d, bool2);
        A(aVar, f69004e, pVar);
        BuildersKt__Builders_commonKt.launch$default(httpClient, null, null, new BuildersKt$serverSentEventsSessionmY9Nd3A$$inlined$processSessionrp2poPw$1(new HttpStatement(aVar, httpClient), completableDeferredCompletableDeferred$default, null), 3, null);
        return completableDeferredCompletableDeferred$default.await(cVar);
    }

    @Nullable
    /* JADX INFO: renamed from: sse-Mswn-_c, reason: not valid java name */
    public static final Object m8087sseMswn_c(@NotNull HttpClient httpClient, @NotNull oc.l lVar, @NotNull oc.p pVar, @Nullable Duration duration, @Nullable Boolean bool, @Nullable Boolean bool2, @NotNull oc.p pVar2, @NotNull jc.c<? super kotlin.m> cVar) {
        Object objM8066serverSentEventsMswn_c = m8066serverSentEventsMswn_c(httpClient, lVar, pVar, duration, bool, bool2, pVar2, cVar);
        return objM8066serverSentEventsMswn_c == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objM8066serverSentEventsMswn_c : kotlin.m.f77947a;
    }

    @Nullable
    /* JADX INFO: renamed from: sseSession-mY9Nd3A, reason: not valid java name */
    public static final Object m8101sseSessionmY9Nd3A(@NotNull HttpClient httpClient, @NotNull oc.p pVar, @Nullable Duration duration, @Nullable Boolean bool, @Nullable Boolean bool2, @NotNull oc.l lVar, @NotNull jc.c<? super a0> cVar) {
        return m8077serverSentEventsSessionmY9Nd3A(httpClient, pVar, duration, bool, bool2, lVar, cVar);
    }
}
