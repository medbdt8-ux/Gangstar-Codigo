package app.cash.zipline.internal.bridge;

import app.cash.zipline.ZiplineService;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerializersKt;
import kotlinx.serialization.internal.w2;
import kotlinx.serialization.modules.SerializersModule;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class c0 extends f0 implements KSerializer {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f4805c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f4806d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List f4807e;

    private static final class a implements SuspendCallback, r {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final OutboundCallHandler f4808a;

        public a(@NotNull OutboundCallHandler callHandler) {
            Intrinsics.checkNotNullParameter(callHandler, "callHandler");
            this.f4808a = callHandler;
        }

        @Override // app.cash.zipline.internal.bridge.SuspendCallback, app.cash.zipline.ZiplineService, java.lang.AutoCloseable
        public void close() {
            Object objCall = this.f4808a.call(this, 2, new Object[0]);
            Intrinsics.checkNotNull(objCall, "null cannot be cast to non-null type kotlin.Unit");
        }

        @Override // app.cash.zipline.internal.bridge.SuspendCallback
        public void failure(@NotNull Throwable result) {
            Intrinsics.checkNotNullParameter(result, "result");
            Object objCall = this.f4808a.call(this, 1, result);
            Intrinsics.checkNotNull(objCall, "null cannot be cast to non-null type kotlin.Unit");
        }

        @Override // app.cash.zipline.internal.bridge.r
        @NotNull
        public final OutboundCallHandler getCallHandler() {
            return this.f4808a;
        }

        @Override // app.cash.zipline.internal.bridge.SuspendCallback
        public void success(Object obj) {
            Object objCall = this.f4808a.call(this, 0, obj);
            Intrinsics.checkNotNull(objCall, "null cannot be cast to non-null type kotlin.Unit");
        }
    }

    private static final class b extends a0 {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull List<? extends KSerializer> argSerializers, @NotNull KSerializer resultSerializer) {
            super("uCBo/XOg", "fun success(T): kotlin.Unit", argSerializers, resultSerializer);
            Intrinsics.checkNotNullParameter(argSerializers, "argSerializers");
            Intrinsics.checkNotNullParameter(resultSerializer, "resultSerializer");
        }

        @Override // app.cash.zipline.internal.bridge.a0
        public /* bridge */ /* synthetic */ Object call(ZiplineService ziplineService, List list) {
            return call((SuspendCallback) ziplineService, (List<?>) list);
        }

        @Nullable
        public Object call(@NotNull SuspendCallback service, @NotNull List<?> args) {
            Intrinsics.checkNotNullParameter(service, "service");
            Intrinsics.checkNotNullParameter(args, "args");
            service.success(args.get(0));
            return kotlin.m.f77947a;
        }
    }

    private static final class c extends a0 {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(@NotNull List<? extends KSerializer> argSerializers, @NotNull KSerializer resultSerializer) {
            super("tNUxxzEe", "fun failure(kotlin.Throwable): kotlin.Unit", argSerializers, resultSerializer);
            Intrinsics.checkNotNullParameter(argSerializers, "argSerializers");
            Intrinsics.checkNotNullParameter(resultSerializer, "resultSerializer");
        }

        @Override // app.cash.zipline.internal.bridge.a0
        public /* bridge */ /* synthetic */ Object call(ZiplineService ziplineService, List list) {
            return call((SuspendCallback) ziplineService, (List<?>) list);
        }

        @Nullable
        public Object call(@NotNull SuspendCallback service, @NotNull List<?> args) {
            Intrinsics.checkNotNullParameter(service, "service");
            Intrinsics.checkNotNullParameter(args, "args");
            Object obj = args.get(0);
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Throwable");
            service.failure((Throwable) obj);
            return kotlin.m.f77947a;
        }
    }

    private static final class d extends a0 {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(@NotNull List<? extends KSerializer> argSerializers, @NotNull KSerializer resultSerializer) {
            super("moYx+T3e", "fun close(): kotlin.Unit", argSerializers, resultSerializer);
            Intrinsics.checkNotNullParameter(argSerializers, "argSerializers");
            Intrinsics.checkNotNullParameter(resultSerializer, "resultSerializer");
        }

        @Override // app.cash.zipline.internal.bridge.a0
        public /* bridge */ /* synthetic */ Object call(ZiplineService ziplineService, List list) {
            return call((SuspendCallback) ziplineService, (List<?>) list);
        }

        @Nullable
        public Object call(@NotNull SuspendCallback service, @NotNull List<?> args) {
            Intrinsics.checkNotNullParameter(service, "service");
            Intrinsics.checkNotNullParameter(args, "args");
            service.close();
            return kotlin.m.f77947a;
        }
    }

    public c0(@NotNull List<? extends KSerializer> serializers, @NotNull String serialName) {
        Intrinsics.checkNotNullParameter(serializers, "serializers");
        Intrinsics.checkNotNullParameter(serialName, "serialName");
        this.f4805c = serialName;
        this.f4806d = "SuspendCallback";
        this.f4807e = serializers;
    }

    @Override // app.cash.zipline.internal.bridge.f0
    @NotNull
    public final String getSerialName() {
        return this.f4805c;
    }

    @Override // app.cash.zipline.internal.bridge.f0
    @NotNull
    public final List<KSerializer> getSerializers() {
        return this.f4807e;
    }

    @Override // app.cash.zipline.internal.bridge.f0
    @NotNull
    public final String getSimpleName() {
        return this.f4806d;
    }

    @Override // app.cash.zipline.internal.bridge.f0
    @NotNull
    public List<g.e> ziplineFunctions(@NotNull SerializersModule serializersModule) {
        Intrinsics.checkNotNullParameter(serializersModule, "serializersModule");
        KSerializer kSerializer = (KSerializer) this.f4807e.get(0);
        w2 w2Var = w2.f79414b;
        return kotlin.collections.b0.listOf((Object[]) new g.e[]{new b(kotlin.collections.b0.listOf((Object[]) new KSerializer[]{kSerializer}), w2Var), new c(kotlin.collections.b0.listOf((Object[]) new KSerializer[]{SerializersKt.noCompiledSerializer(serializersModule, Reflection.getOrCreateKotlinClass(Throwable.class))}), w2Var), new d(kotlin.collections.b0.listOf((Object[]) new KSerializer[0]), w2Var)});
    }

    @Override // app.cash.zipline.internal.bridge.f0
    @NotNull
    public SuspendCallback outboundService(@NotNull OutboundCallHandler callHandler) {
        Intrinsics.checkNotNullParameter(callHandler, "callHandler");
        return new a(callHandler);
    }
}
