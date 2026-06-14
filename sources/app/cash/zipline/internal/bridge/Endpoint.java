package app.cash.zipline.internal.bridge;

import app.cash.zipline.ZiplineService;
import app.cash.zipline.internal.EndpointService;
import app.cash.zipline.internal.PlatformEngineKt;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.internal.w2;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonKt;
import kotlinx.serialization.modules.SerializersModule;
import kotlinx.serialization.modules.SerializersModuleBuilder;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class Endpoint implements EndpointService {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final kotlinx.coroutines.s f4704a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SerializersModule f4705b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f4706c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final CallChannel f4707e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final oc.a f4708f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Map f4709g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f4710h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Set f4711i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private g.i f4712j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Json f4713k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final app.cash.zipline.internal.bridge.b f4714l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final CallChannel f4715m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Map f4716n;

    public static class a {
        public void bindService(@NotNull String name, @NotNull ZiplineService service) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(service, "service");
        }

        public void callEnd(@NotNull g.a call, @NotNull g.b result, @Nullable Object obj) {
            Intrinsics.checkNotNullParameter(call, "call");
            Intrinsics.checkNotNullParameter(result, "result");
        }

        @Nullable
        public Object callStart(@NotNull g.a call) {
            Intrinsics.checkNotNullParameter(call, "call");
            return null;
        }

        public void serviceLeaked(@NotNull String name) {
            Intrinsics.checkNotNullParameter(name, "name");
        }

        public void takeService(@NotNull String name, @NotNull ZiplineService service) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(service, "service");
        }
    }

    public static final class b implements CallChannel {
        b() {
        }

        @Override // app.cash.zipline.internal.bridge.CallChannel
        public String call(String callJson) {
            Intrinsics.checkNotNullParameter(callJson, "callJson");
            k kVarDecodeCall$zipline_release = Endpoint.this.getCallCodec$zipline_release().decodeCall$zipline_release(callJson);
            InboundService inboundService = kVarDecodeCall$zipline_release.getInboundService();
            Intrinsics.checkNotNull(inboundService);
            g.a lastInboundCall = Endpoint.this.getCallCodec$zipline_release().getLastInboundCall();
            Intrinsics.checkNotNull(lastInboundCall);
            return kVarDecodeCall$zipline_release.getSuspendCallback() != null ? inboundService.callSuspending(kVarDecodeCall$zipline_release, lastInboundCall, kVarDecodeCall$zipline_release.getSuspendCallback()) : inboundService.call(kVarDecodeCall$zipline_release, lastInboundCall);
        }

        @Override // app.cash.zipline.internal.bridge.CallChannel
        public boolean disconnect(String instanceName) {
            Intrinsics.checkNotNullParameter(instanceName, "instanceName");
            return Endpoint.this.remove(instanceName) != null;
        }
    }

    public Endpoint(@NotNull kotlinx.coroutines.s scope, @NotNull SerializersModule userSerializersModule, @NotNull a eventListener, @NotNull CallChannel outboundChannel, @NotNull oc.a oppositeProvider) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(userSerializersModule, "userSerializersModule");
        Intrinsics.checkNotNullParameter(eventListener, "eventListener");
        Intrinsics.checkNotNullParameter(outboundChannel, "outboundChannel");
        Intrinsics.checkNotNullParameter(oppositeProvider, "oppositeProvider");
        this.f4704a = scope;
        this.f4705b = userSerializersModule;
        this.f4706c = eventListener;
        this.f4707e = outboundChannel;
        this.f4708f = oppositeProvider;
        this.f4709g = new LinkedHashMap();
        this.f4710h = 1;
        this.f4711i = new LinkedHashSet();
        this.f4713k = JsonKt.Json$default(null, new oc.l() { // from class: app.cash.zipline.internal.bridge.e
            @Override // oc.l
            public final Object invoke(Object obj) {
                return Endpoint.d(this.f4817a, (JsonBuilder) obj);
            }
        }, 1, null);
        this.f4714l = new app.cash.zipline.internal.bridge.b(this);
        this.f4715m = new b();
        this.f4716n = new LinkedHashMap();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m d(Endpoint endpoint, JsonBuilder Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.setUseArrayPolymorphism(true);
        Json.setIgnoreUnknownKeys(true);
        Json.setEncodeDefaults(true);
        Json.setAllowStructuredMapKeys(true);
        SerializersModuleBuilder serializersModuleBuilder = new SerializersModuleBuilder();
        serializersModuleBuilder.contextual(Reflection.getOrCreateKotlinClass(s.class), new t(endpoint));
        serializersModuleBuilder.contextual(Reflection.getOrCreateKotlinClass(Throwable.class), ThrowableSerializer.f4778a);
        serializersModuleBuilder.contextual(Reflection.getOrCreateKotlinClass(Long.TYPE), m.f4841a);
        serializersModuleBuilder.contextual(Reflection.getOrCreateKotlinClass(kotlinx.coroutines.flow.e.class), new oc.l() { // from class: app.cash.zipline.internal.bridge.f
            @Override // oc.l
            public final Object invoke(Object obj) {
                return Endpoint.e((List) obj);
            }
        });
        serializersModuleBuilder.contextual(Reflection.getOrCreateKotlinClass(kotlinx.coroutines.flow.u.class), new oc.l() { // from class: app.cash.zipline.internal.bridge.g
            @Override // oc.l
            public final Object invoke(Object obj) {
                return Endpoint.f((List) obj);
            }
        });
        serializersModuleBuilder.include(endpoint.f4705b);
        Json.setSerializersModule(serializersModuleBuilder.build());
        return kotlin.m.f77947a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final KSerializer e(final List serializers) {
        Intrinsics.checkNotNullParameter(serializers, "serializers");
        final String strSerialName = ZiplineServiceAdapterKt.serialName("app.cash.zipline.internal.bridge.FlowZiplineService", serializers);
        return new FlowSerializer(new f0(serializers, strSerialName) { // from class: app.cash.zipline.internal.bridge.FlowZiplineService$Companion$Adapter

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private final String f4727c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private final String f4728d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private final List f4729e;

            /* JADX INFO: Access modifiers changed from: private */
            static final class GeneratedOutboundService implements FlowZiplineService, r {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                private final OutboundCallHandler f4730a;

                public GeneratedOutboundService(@NotNull OutboundCallHandler callHandler) {
                    Intrinsics.checkNotNullParameter(callHandler, "callHandler");
                    this.f4730a = callHandler;
                }

                @Override // app.cash.zipline.internal.bridge.FlowZiplineService, app.cash.zipline.ZiplineService, java.lang.AutoCloseable
                public void close() {
                    Object objCall = this.f4730a.call(this, 1, new Object[0]);
                    Intrinsics.checkNotNull(objCall, "null cannot be cast to non-null type kotlin.Unit");
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // app.cash.zipline.internal.bridge.FlowZiplineService
                @org.jetbrains.annotations.Nullable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public java.lang.Object collect(@org.jetbrains.annotations.NotNull app.cash.zipline.internal.bridge.FlowZiplineCollector r5, @org.jetbrains.annotations.NotNull jc.c<? super kotlin.m> r6) {
                    /*
                        r4 = this;
                        boolean r0 = r6 instanceof app.cash.zipline.internal.bridge.FlowZiplineService$Companion$Adapter$GeneratedOutboundService$collect$1
                        if (r0 == 0) goto L13
                        r0 = r6
                        app.cash.zipline.internal.bridge.FlowZiplineService$Companion$Adapter$GeneratedOutboundService$collect$1 r0 = (app.cash.zipline.internal.bridge.FlowZiplineService$Companion$Adapter$GeneratedOutboundService$collect$1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        app.cash.zipline.internal.bridge.FlowZiplineService$Companion$Adapter$GeneratedOutboundService$collect$1 r0 = new app.cash.zipline.internal.bridge.FlowZiplineService$Companion$Adapter$GeneratedOutboundService$collect$1
                        r0.<init>(r4, r6)
                    L18:
                        java.lang.Object r6 = r0.result
                        java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.throwOnFailure(r6)
                        goto L44
                    L29:
                        java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                        java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                        r5.<init>(r6)
                        throw r5
                    L31:
                        kotlin.ResultKt.throwOnFailure(r6)
                        app.cash.zipline.internal.bridge.OutboundCallHandler r6 = r4.f4730a
                        java.lang.Object[] r5 = new java.lang.Object[]{r5}
                        r0.label = r3
                        r2 = 0
                        java.lang.Object r6 = r6.callSuspending(r4, r2, r5, r0)
                        if (r6 != r1) goto L44
                        return r1
                    L44:
                        java.lang.String r5 = "null cannot be cast to non-null type kotlin.Unit"
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r6, r5)
                        kotlin.m r6 = (kotlin.m) r6
                        return r6
                    */
                    throw new UnsupportedOperationException("Method not decompiled: app.cash.zipline.internal.bridge.FlowZiplineService$Companion$Adapter.GeneratedOutboundService.collect(app.cash.zipline.internal.bridge.FlowZiplineCollector, jc.c):java.lang.Object");
                }

                @Override // app.cash.zipline.internal.bridge.r
                @NotNull
                public final OutboundCallHandler getCallHandler() {
                    return this.f4730a;
                }
            }

            private static final class a extends d0 {
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(@NotNull List<? extends KSerializer> argSerializers, @NotNull KSerializer resultSerializer, @NotNull KSerializer suspendCallbackSerializer) {
                    super("cdZduhGd", "suspend fun collect(app.cash.zipline.internal.bridge.FlowZiplineCollector<T>): kotlin.Unit", argSerializers, resultSerializer, suspendCallbackSerializer);
                    Intrinsics.checkNotNullParameter(argSerializers, "argSerializers");
                    Intrinsics.checkNotNullParameter(resultSerializer, "resultSerializer");
                    Intrinsics.checkNotNullParameter(suspendCallbackSerializer, "suspendCallbackSerializer");
                }

                @Override // app.cash.zipline.internal.bridge.d0
                public /* bridge */ /* synthetic */ Object callSuspending(ZiplineService ziplineService, List list, jc.c cVar) {
                    return callSuspending((FlowZiplineService) ziplineService, (List<?>) list, (jc.c<Object>) cVar);
                }

                @Nullable
                public Object callSuspending(@NotNull FlowZiplineService flowZiplineService, @NotNull List<?> list, @NotNull jc.c<Object> cVar) {
                    Object obj = list.get(0);
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type app.cash.zipline.internal.bridge.FlowZiplineCollector<TF of app.cash.zipline.internal.bridge.FlowZiplineService.Companion.Adapter.ZiplineFunction0>");
                    Object objCollect = flowZiplineService.collect((FlowZiplineCollector) obj, cVar);
                    return objCollect == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objCollect : kotlin.m.f77947a;
                }
            }

            private static final class b extends a0 {
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(@NotNull List<? extends KSerializer> argSerializers, @NotNull KSerializer resultSerializer) {
                    super("moYx+T3e", "fun close(): kotlin.Unit", argSerializers, resultSerializer);
                    Intrinsics.checkNotNullParameter(argSerializers, "argSerializers");
                    Intrinsics.checkNotNullParameter(resultSerializer, "resultSerializer");
                }

                @Override // app.cash.zipline.internal.bridge.a0
                public /* bridge */ /* synthetic */ Object call(ZiplineService ziplineService, List list) {
                    return call((FlowZiplineService) ziplineService, (List<?>) list);
                }

                @Nullable
                public Object call(@NotNull FlowZiplineService service, @NotNull List<?> args) {
                    Intrinsics.checkNotNullParameter(service, "service");
                    Intrinsics.checkNotNullParameter(args, "args");
                    service.close();
                    return kotlin.m.f77947a;
                }
            }

            {
                Intrinsics.checkNotNullParameter(serializers, "serializers");
                Intrinsics.checkNotNullParameter(strSerialName, "serialName");
                this.f4727c = strSerialName;
                this.f4728d = "FlowZiplineService";
                this.f4729e = serializers;
            }

            @Override // app.cash.zipline.internal.bridge.f0
            @NotNull
            public final String getSerialName() {
                return this.f4727c;
            }

            @Override // app.cash.zipline.internal.bridge.f0
            @NotNull
            public final List<KSerializer> getSerializers() {
                return this.f4729e;
            }

            @Override // app.cash.zipline.internal.bridge.f0
            @NotNull
            public final String getSimpleName() {
                return this.f4728d;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // app.cash.zipline.internal.bridge.f0
            @NotNull
            public List<g.e> ziplineFunctions(@NotNull SerializersModule serializersModule) {
                Intrinsics.checkNotNullParameter(serializersModule, "serializersModule");
                List listListOf = kotlin.collections.b0.listOf((Object[]) new KSerializer[]{this.f4729e.get(0)});
                FlowZiplineCollector$Companion$Adapter flowZiplineCollector$Companion$Adapter = new FlowZiplineCollector$Companion$Adapter(listListOf, ZiplineServiceAdapterKt.serialName("app.cash.zipline.internal.bridge.FlowZiplineCollector", listListOf));
                w2 w2Var = w2.f79414b;
                List listListOf2 = kotlin.collections.b0.listOf((Object[]) new KSerializer[]{w2Var});
                return kotlin.collections.b0.listOf((Object[]) new g.e[]{new a(kotlin.collections.b0.listOf((Object[]) new KSerializer[]{flowZiplineCollector$Companion$Adapter}), w2Var, new c0(listListOf2, ZiplineServiceAdapterKt.serialName("app.cash.zipline.internal.bridge.SuspendCallback", listListOf2))), new b(kotlin.collections.b0.listOf((Object[]) new KSerializer[0]), w2Var)});
            }

            @Override // app.cash.zipline.internal.bridge.f0
            @NotNull
            public FlowZiplineService outboundService(@NotNull OutboundCallHandler callHandler) {
                Intrinsics.checkNotNullParameter(callHandler, "callHandler");
                return new GeneratedOutboundService(callHandler);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final KSerializer f(List serializers) {
        Intrinsics.checkNotNullParameter(serializers, "serializers");
        return new StateFlowSerializer(new f0(serializers, ZiplineServiceAdapterKt.serialName("app.cash.zipline.internal.bridge.StateFlowZiplineService", serializers)) { // from class: app.cash.zipline.internal.bridge.StateFlowZiplineService$Companion$Adapter

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private final String f4774c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private final String f4775d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private final List f4776e;

            /* JADX INFO: Access modifiers changed from: private */
            static final class GeneratedOutboundService implements StateFlowZiplineService, r {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                private final OutboundCallHandler f4777a;

                public GeneratedOutboundService(@NotNull OutboundCallHandler callHandler) {
                    Intrinsics.checkNotNullParameter(callHandler, "callHandler");
                    this.f4777a = callHandler;
                }

                @Override // app.cash.zipline.internal.bridge.StateFlowZiplineService, app.cash.zipline.internal.bridge.FlowZiplineService, app.cash.zipline.ZiplineService, java.lang.AutoCloseable
                public void close() {
                    Object objCall = this.f4777a.call(this, 1, new Object[0]);
                    Intrinsics.checkNotNull(objCall, "null cannot be cast to non-null type kotlin.Unit");
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // app.cash.zipline.internal.bridge.StateFlowZiplineService, app.cash.zipline.internal.bridge.FlowZiplineService
                @org.jetbrains.annotations.Nullable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public java.lang.Object collect(@org.jetbrains.annotations.NotNull app.cash.zipline.internal.bridge.FlowZiplineCollector r5, @org.jetbrains.annotations.NotNull jc.c<? super kotlin.m> r6) {
                    /*
                        r4 = this;
                        boolean r0 = r6 instanceof app.cash.zipline.internal.bridge.StateFlowZiplineService$Companion$Adapter$GeneratedOutboundService$collect$1
                        if (r0 == 0) goto L13
                        r0 = r6
                        app.cash.zipline.internal.bridge.StateFlowZiplineService$Companion$Adapter$GeneratedOutboundService$collect$1 r0 = (app.cash.zipline.internal.bridge.StateFlowZiplineService$Companion$Adapter$GeneratedOutboundService$collect$1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        app.cash.zipline.internal.bridge.StateFlowZiplineService$Companion$Adapter$GeneratedOutboundService$collect$1 r0 = new app.cash.zipline.internal.bridge.StateFlowZiplineService$Companion$Adapter$GeneratedOutboundService$collect$1
                        r0.<init>(r4, r6)
                    L18:
                        java.lang.Object r6 = r0.result
                        java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.throwOnFailure(r6)
                        goto L44
                    L29:
                        java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                        java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                        r5.<init>(r6)
                        throw r5
                    L31:
                        kotlin.ResultKt.throwOnFailure(r6)
                        app.cash.zipline.internal.bridge.OutboundCallHandler r6 = r4.f4777a
                        java.lang.Object[] r5 = new java.lang.Object[]{r5}
                        r0.label = r3
                        r2 = 0
                        java.lang.Object r6 = r6.callSuspending(r4, r2, r5, r0)
                        if (r6 != r1) goto L44
                        return r1
                    L44:
                        java.lang.String r5 = "null cannot be cast to non-null type kotlin.Unit"
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r6, r5)
                        kotlin.m r6 = (kotlin.m) r6
                        return r6
                    */
                    throw new UnsupportedOperationException("Method not decompiled: app.cash.zipline.internal.bridge.StateFlowZiplineService$Companion$Adapter.GeneratedOutboundService.collect(app.cash.zipline.internal.bridge.FlowZiplineCollector, jc.c):java.lang.Object");
                }

                @Override // app.cash.zipline.internal.bridge.r
                @NotNull
                public final OutboundCallHandler getCallHandler() {
                    return this.f4777a;
                }

                @Override // app.cash.zipline.internal.bridge.StateFlowZiplineService
                public Object getValue() {
                    return this.f4777a.call(this, 2, new Object[0]);
                }
            }

            private static final class a extends d0 {
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(@NotNull List<? extends KSerializer> argSerializers, @NotNull KSerializer resultSerializer, @NotNull KSerializer suspendCallbackSerializer) {
                    super("cdZduhGd", "suspend fun collect(app.cash.zipline.internal.bridge.FlowZiplineCollector<T>): kotlin.Unit", argSerializers, resultSerializer, suspendCallbackSerializer);
                    Intrinsics.checkNotNullParameter(argSerializers, "argSerializers");
                    Intrinsics.checkNotNullParameter(resultSerializer, "resultSerializer");
                    Intrinsics.checkNotNullParameter(suspendCallbackSerializer, "suspendCallbackSerializer");
                }

                @Override // app.cash.zipline.internal.bridge.d0
                public /* bridge */ /* synthetic */ Object callSuspending(ZiplineService ziplineService, List list, jc.c cVar) {
                    return callSuspending((StateFlowZiplineService) ziplineService, (List<?>) list, (jc.c<Object>) cVar);
                }

                @Nullable
                public Object callSuspending(@NotNull StateFlowZiplineService stateFlowZiplineService, @NotNull List<?> list, @NotNull jc.c<Object> cVar) {
                    Object obj = list.get(0);
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type app.cash.zipline.internal.bridge.FlowZiplineCollector<TF of app.cash.zipline.internal.bridge.StateFlowZiplineService.Companion.Adapter.ZiplineFunction0>");
                    Object objCollect = stateFlowZiplineService.collect((FlowZiplineCollector) obj, cVar);
                    return objCollect == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objCollect : kotlin.m.f77947a;
                }
            }

            private static final class b extends a0 {
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(@NotNull List<? extends KSerializer> argSerializers, @NotNull KSerializer resultSerializer) {
                    super("moYx+T3e", "fun close(): kotlin.Unit", argSerializers, resultSerializer);
                    Intrinsics.checkNotNullParameter(argSerializers, "argSerializers");
                    Intrinsics.checkNotNullParameter(resultSerializer, "resultSerializer");
                }

                @Override // app.cash.zipline.internal.bridge.a0
                public /* bridge */ /* synthetic */ Object call(ZiplineService ziplineService, List list) {
                    return call((StateFlowZiplineService) ziplineService, (List<?>) list);
                }

                @Nullable
                public Object call(@NotNull StateFlowZiplineService service, @NotNull List<?> args) {
                    Intrinsics.checkNotNullParameter(service, "service");
                    Intrinsics.checkNotNullParameter(args, "args");
                    service.close();
                    return kotlin.m.f77947a;
                }
            }

            private static final class c extends a0 {
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public c(@NotNull List<? extends KSerializer> argSerializers, @NotNull KSerializer resultSerializer) {
                    super("+2qMKzhx", "val value: T", argSerializers, resultSerializer);
                    Intrinsics.checkNotNullParameter(argSerializers, "argSerializers");
                    Intrinsics.checkNotNullParameter(resultSerializer, "resultSerializer");
                }

                @Override // app.cash.zipline.internal.bridge.a0
                public /* bridge */ /* synthetic */ Object call(ZiplineService ziplineService, List list) {
                    return call((StateFlowZiplineService) ziplineService, (List<?>) list);
                }

                @Nullable
                public Object call(@NotNull StateFlowZiplineService service, @NotNull List<?> args) {
                    Intrinsics.checkNotNullParameter(service, "service");
                    Intrinsics.checkNotNullParameter(args, "args");
                    return service.getValue();
                }
            }

            {
                Intrinsics.checkNotNullParameter(serializers, "serializers");
                Intrinsics.checkNotNullParameter(serialName, "serialName");
                this.f4774c = serialName;
                this.f4775d = "StateFlowZiplineService";
                this.f4776e = serializers;
            }

            @Override // app.cash.zipline.internal.bridge.f0
            @NotNull
            public final String getSerialName() {
                return this.f4774c;
            }

            @Override // app.cash.zipline.internal.bridge.f0
            @NotNull
            public final List<KSerializer> getSerializers() {
                return this.f4776e;
            }

            @Override // app.cash.zipline.internal.bridge.f0
            @NotNull
            public final String getSimpleName() {
                return this.f4775d;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // app.cash.zipline.internal.bridge.f0
            @NotNull
            public List<g.e> ziplineFunctions(@NotNull SerializersModule serializersModule) {
                Intrinsics.checkNotNullParameter(serializersModule, "serializersModule");
                List list = this.f4776e;
                List listListOf = kotlin.collections.b0.listOf((Object[]) new KSerializer[]{list.get(0)});
                FlowZiplineCollector$Companion$Adapter flowZiplineCollector$Companion$Adapter = new FlowZiplineCollector$Companion$Adapter(listListOf, ZiplineServiceAdapterKt.serialName("app.cash.zipline.internal.bridge.FlowZiplineCollector", listListOf));
                w2 w2Var = w2.f79414b;
                List listListOf2 = kotlin.collections.b0.listOf((Object[]) new KSerializer[]{w2Var});
                return kotlin.collections.b0.listOf((Object[]) new g.e[]{new a(kotlin.collections.b0.listOf((Object[]) new KSerializer[]{flowZiplineCollector$Companion$Adapter}), w2Var, new c0(listListOf2, ZiplineServiceAdapterKt.serialName("app.cash.zipline.internal.bridge.SuspendCallback", listListOf2))), new b(kotlin.collections.b0.listOf((Object[]) new KSerializer[0]), w2Var), new c(kotlin.collections.b0.listOf((Object[]) new KSerializer[0]), (KSerializer) list.get(0))});
            }

            @Override // app.cash.zipline.internal.bridge.f0
            @NotNull
            public StateFlowZiplineService outboundService(@NotNull OutboundCallHandler callHandler) {
                Intrinsics.checkNotNullParameter(callHandler, "callHandler");
                return new GeneratedOutboundService(callHandler);
            }
        });
    }

    private final v g(f0 f0Var) {
        Map map = this.f4716n;
        String serialName = f0Var.getSerialName();
        Object vVar = map.get(serialName);
        if (vVar == null) {
            vVar = new v(f0Var.getSerialName(), f0Var.ziplineFunctions(this.f4713k.getSerializersModule()));
            map.put(serialName, vVar);
        }
        return (v) vVar;
    }

    private final boolean h(ZiplineService ziplineService) {
        return ((ziplineService instanceof SuspendCallback) || (ziplineService instanceof CancelCallback)) ? false : true;
    }

    public static /* synthetic */ ZiplineService take$default(Endpoint endpoint, String str, g.i iVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            iVar = new g.i();
        }
        return endpoint.take(str, iVar);
    }

    public final <T extends ZiplineService> void bind(@NotNull String name, @NotNull T instance) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(instance, "instance");
        throw new IllegalStateException("unexpected call to Endpoint.bind: is the Zipline plugin configured?");
    }

    @Override // app.cash.zipline.internal.EndpointService, app.cash.zipline.ZiplineService, java.lang.AutoCloseable
    public void close() {
        EndpointService.DefaultImpls.close(this);
    }

    @NotNull
    public final String generatePassByReferenceName$zipline_release() {
        String passByReferencePrefix = PlatformEngineKt.getPassByReferencePrefix();
        int i10 = this.f4710h;
        this.f4710h = i10 + 1;
        return passByReferencePrefix + i10;
    }

    @NotNull
    public final app.cash.zipline.internal.bridge.b getCallCodec$zipline_release() {
        return this.f4714l;
    }

    @NotNull
    public final a getEventListener$zipline_release() {
        return this.f4706c;
    }

    @NotNull
    public final CallChannel getInboundChannel() {
        return this.f4715m;
    }

    @NotNull
    public final Map<String, InboundService> getInboundServices$zipline_release() {
        return this.f4709g;
    }

    @NotNull
    public final Set<jc.c<?>> getIncompleteContinuations$zipline_release() {
        return this.f4711i;
    }

    @NotNull
    public final Json getJson$zipline_release() {
        return this.f4713k;
    }

    @NotNull
    public final EndpointService getOpposite$zipline_release() {
        return (EndpointService) this.f4708f.invoke();
    }

    @NotNull
    public final oc.a getOppositeProvider$zipline_release() {
        return this.f4708f;
    }

    @NotNull
    public final CallChannel getOutboundChannel$zipline_release() {
        return this.f4707e;
    }

    @NotNull
    public final kotlinx.coroutines.s getScope$zipline_release() {
        return this.f4704a;
    }

    @Override // app.cash.zipline.internal.EndpointService
    @NotNull
    public Set<String> getServiceNames() {
        return kotlin.collections.b0.toSet(this.f4709g.keySet());
    }

    @Nullable
    public final g.i getTakeScope$zipline_release() {
        return this.f4712j;
    }

    @NotNull
    public final SerializersModule getUserSerializersModule$zipline_release() {
        return this.f4705b;
    }

    @Nullable
    public final InboundService remove(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return (InboundService) this.f4709g.remove(name);
    }

    @Override // app.cash.zipline.internal.EndpointService
    @Nullable
    public SerializableZiplineServiceType serviceType(@NotNull String name) {
        v type$zipline_release;
        Intrinsics.checkNotNullParameter(name, "name");
        InboundService inboundService = (InboundService) this.f4709g.get(name);
        if (inboundService == null || (type$zipline_release = inboundService.getType$zipline_release()) == null) {
            return null;
        }
        return new SerializableZiplineServiceType(type$zipline_release);
    }

    public final void setTakeScope$zipline_release(@Nullable g.i iVar) {
        this.f4712j = iVar;
    }

    @NotNull
    public final <T extends ZiplineService> T take(@NotNull String name, @NotNull g.i scope) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(scope, "scope");
        throw new IllegalStateException("unexpected call to Endpoint.take: is the Zipline plugin configured?");
    }

    public final <T> T withTakeScope$zipline_release(@NotNull g.i scope, @NotNull oc.a block) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(block, "block");
        g.i iVar = this.f4712j;
        this.f4712j = scope;
        try {
            return (T) block.invoke();
        } finally {
            this.f4712j = iVar;
        }
    }

    public final <T extends ZiplineService> void bind(@NotNull String name, @NotNull T service, @NotNull f0 adapter) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        this.f4706c.bindService(name, service);
        this.f4709g.put(name, new InboundService(g(adapter), service, this));
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @NotNull
    public final <T extends ZiplineService> T take(@NotNull String name, @NotNull g.i scope, @NotNull f0 adapter) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        LeakCanaryJniKt.detectLeaks();
        OutboundCallHandler outboundCallHandler = new OutboundCallHandler(g(adapter), name, this, adapter, scope, null, 32, null);
        T t10 = (T) outboundCallHandler.outboundService();
        if (h(t10)) {
            scope.add$zipline_release(outboundCallHandler);
        }
        this.f4706c.takeService(name, t10);
        LeakCanaryJniKt.trackLeaks(this, name, outboundCallHandler, t10);
        return t10;
    }

    public static /* synthetic */ ZiplineService take$default(Endpoint endpoint, String str, g.i iVar, f0 f0Var, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            iVar = new g.i();
        }
        return endpoint.take(str, iVar, f0Var);
    }
}
