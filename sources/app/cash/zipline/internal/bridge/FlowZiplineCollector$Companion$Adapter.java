package app.cash.zipline.internal.bridge;

import app.cash.zipline.ZiplineService;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.internal.w2;
import kotlinx.serialization.modules.SerializersModule;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class FlowZiplineCollector$Companion$Adapter extends f0 implements KSerializer {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f4723c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f4724d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List f4725e;

    /* JADX INFO: Access modifiers changed from: private */
    static final class GeneratedOutboundService implements FlowZiplineCollector, r {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final OutboundCallHandler f4726a;

        public GeneratedOutboundService(@NotNull OutboundCallHandler callHandler) {
            Intrinsics.checkNotNullParameter(callHandler, "callHandler");
            this.f4726a = callHandler;
        }

        @Override // app.cash.zipline.internal.bridge.FlowZiplineCollector, app.cash.zipline.ZiplineService, java.lang.AutoCloseable
        public void close() {
            Object objCall = this.f4726a.call(this, 1, new Object[0]);
            Intrinsics.checkNotNull(objCall, "null cannot be cast to non-null type kotlin.Unit");
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // app.cash.zipline.internal.bridge.FlowZiplineCollector
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public java.lang.Object emit(java.lang.Object r5, @org.jetbrains.annotations.NotNull jc.c<? super kotlin.m> r6) {
            /*
                r4 = this;
                boolean r0 = r6 instanceof app.cash.zipline.internal.bridge.FlowZiplineCollector$Companion$Adapter$GeneratedOutboundService$emit$1
                if (r0 == 0) goto L13
                r0 = r6
                app.cash.zipline.internal.bridge.FlowZiplineCollector$Companion$Adapter$GeneratedOutboundService$emit$1 r0 = (app.cash.zipline.internal.bridge.FlowZiplineCollector$Companion$Adapter$GeneratedOutboundService$emit$1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                app.cash.zipline.internal.bridge.FlowZiplineCollector$Companion$Adapter$GeneratedOutboundService$emit$1 r0 = new app.cash.zipline.internal.bridge.FlowZiplineCollector$Companion$Adapter$GeneratedOutboundService$emit$1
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
                app.cash.zipline.internal.bridge.OutboundCallHandler r6 = r4.f4726a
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
            throw new UnsupportedOperationException("Method not decompiled: app.cash.zipline.internal.bridge.FlowZiplineCollector$Companion$Adapter.GeneratedOutboundService.emit(java.lang.Object, jc.c):java.lang.Object");
        }

        @Override // app.cash.zipline.internal.bridge.r
        @NotNull
        public final OutboundCallHandler getCallHandler() {
            return this.f4726a;
        }
    }

    private static final class a extends d0 {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull List<? extends KSerializer> argSerializers, @NotNull KSerializer resultSerializer, @NotNull KSerializer suspendCallbackSerializer) {
            super("onkYO9kU", "suspend fun emit(T): kotlin.Unit", argSerializers, resultSerializer, suspendCallbackSerializer);
            Intrinsics.checkNotNullParameter(argSerializers, "argSerializers");
            Intrinsics.checkNotNullParameter(resultSerializer, "resultSerializer");
            Intrinsics.checkNotNullParameter(suspendCallbackSerializer, "suspendCallbackSerializer");
        }

        @Override // app.cash.zipline.internal.bridge.d0
        public /* bridge */ /* synthetic */ Object callSuspending(ZiplineService ziplineService, List list, jc.c cVar) {
            return callSuspending((FlowZiplineCollector) ziplineService, (List<?>) list, (jc.c<Object>) cVar);
        }

        @Nullable
        public Object callSuspending(@NotNull FlowZiplineCollector flowZiplineCollector, @NotNull List<?> list, @NotNull jc.c<Object> cVar) {
            Object objEmit = flowZiplineCollector.emit(list.get(0), cVar);
            return objEmit == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objEmit : kotlin.m.f77947a;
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
            return call((FlowZiplineCollector) ziplineService, (List<?>) list);
        }

        @Nullable
        public Object call(@NotNull FlowZiplineCollector service, @NotNull List<?> args) {
            Intrinsics.checkNotNullParameter(service, "service");
            Intrinsics.checkNotNullParameter(args, "args");
            service.close();
            return kotlin.m.f77947a;
        }
    }

    public FlowZiplineCollector$Companion$Adapter(@NotNull List<? extends KSerializer> serializers, @NotNull String serialName) {
        Intrinsics.checkNotNullParameter(serializers, "serializers");
        Intrinsics.checkNotNullParameter(serialName, "serialName");
        this.f4723c = serialName;
        this.f4724d = "FlowZiplineCollector";
        this.f4725e = serializers;
    }

    @Override // app.cash.zipline.internal.bridge.f0
    @NotNull
    public final String getSerialName() {
        return this.f4723c;
    }

    @Override // app.cash.zipline.internal.bridge.f0
    @NotNull
    public final List<KSerializer> getSerializers() {
        return this.f4725e;
    }

    @Override // app.cash.zipline.internal.bridge.f0
    @NotNull
    public final String getSimpleName() {
        return this.f4724d;
    }

    @Override // app.cash.zipline.internal.bridge.f0
    @NotNull
    public List<g.e> ziplineFunctions(@NotNull SerializersModule serializersModule) {
        Intrinsics.checkNotNullParameter(serializersModule, "serializersModule");
        KSerializer kSerializer = (KSerializer) this.f4725e.get(0);
        w2 w2Var = w2.f79414b;
        List listListOf = kotlin.collections.b0.listOf((Object[]) new KSerializer[]{w2Var});
        return kotlin.collections.b0.listOf((Object[]) new g.e[]{new a(kotlin.collections.b0.listOf((Object[]) new KSerializer[]{kSerializer}), w2Var, new c0(listListOf, ZiplineServiceAdapterKt.serialName("app.cash.zipline.internal.bridge.SuspendCallback", listListOf))), new b(kotlin.collections.b0.listOf((Object[]) new KSerializer[0]), w2Var)});
    }

    @Override // app.cash.zipline.internal.bridge.f0
    @NotNull
    public FlowZiplineCollector outboundService(@NotNull OutboundCallHandler callHandler) {
        Intrinsics.checkNotNullParameter(callHandler, "callHandler");
        return new GeneratedOutboundService(callHandler);
    }
}
