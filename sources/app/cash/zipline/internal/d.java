package app.cash.zipline.internal;

import app.cash.zipline.ZiplineService;
import app.cash.zipline.internal.bridge.OutboundCallHandler;
import app.cash.zipline.internal.bridge.SerializableZiplineServiceType;
import app.cash.zipline.internal.bridge.a0;
import app.cash.zipline.internal.bridge.f0;
import app.cash.zipline.internal.bridge.r;
import java.util.List;
import java.util.Set;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.m;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.internal.d2;
import kotlinx.serialization.internal.o0;
import kotlinx.serialization.internal.u0;
import kotlinx.serialization.internal.w2;
import kotlinx.serialization.modules.SerializersModule;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class d extends f0 implements KSerializer {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f4869c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f4870d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List f4871e;

    private static final class a implements HostService, r {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final OutboundCallHandler f4872a;

        public a(@NotNull OutboundCallHandler callHandler) {
            Intrinsics.checkNotNullParameter(callHandler, "callHandler");
            this.f4872a = callHandler;
        }

        @Override // app.cash.zipline.internal.HostService
        public void clearTimeout(int i10) {
            Object objCall = this.f4872a.call(this, 1, Integer.valueOf(i10));
            Intrinsics.checkNotNull(objCall, "null cannot be cast to non-null type kotlin.Unit");
        }

        @Override // app.cash.zipline.internal.HostService, app.cash.zipline.internal.EndpointService, app.cash.zipline.ZiplineService, java.lang.AutoCloseable
        public void close() {
            Object objCall = this.f4872a.call(this, 5, new Object[0]);
            Intrinsics.checkNotNull(objCall, "null cannot be cast to non-null type kotlin.Unit");
        }

        @Override // app.cash.zipline.internal.bridge.r
        @NotNull
        public final OutboundCallHandler getCallHandler() {
            return this.f4872a;
        }

        @Override // app.cash.zipline.internal.HostService, app.cash.zipline.internal.EndpointService
        @NotNull
        public Set<String> getServiceNames() {
            Object objCall = this.f4872a.call(this, 6, new Object[0]);
            Intrinsics.checkNotNull(objCall, "null cannot be cast to non-null type kotlin.collections.Set<kotlin.String>");
            return (Set) objCall;
        }

        @Override // app.cash.zipline.internal.HostService
        public void log(@NotNull String level, @NotNull String message, @Nullable Throwable th) {
            Intrinsics.checkNotNullParameter(level, "level");
            Intrinsics.checkNotNullParameter(message, "message");
            Object objCall = this.f4872a.call(this, 2, level, message, th);
            Intrinsics.checkNotNull(objCall, "null cannot be cast to non-null type kotlin.Unit");
        }

        @Override // app.cash.zipline.internal.HostService
        public void serviceLeaked(@NotNull String name) {
            Intrinsics.checkNotNullParameter(name, "name");
            Object objCall = this.f4872a.call(this, 3, name);
            Intrinsics.checkNotNull(objCall, "null cannot be cast to non-null type kotlin.Unit");
        }

        @Override // app.cash.zipline.internal.HostService, app.cash.zipline.internal.EndpointService
        @Nullable
        public SerializableZiplineServiceType serviceType(@NotNull String name) {
            Intrinsics.checkNotNullParameter(name, "name");
            return (SerializableZiplineServiceType) this.f4872a.call(this, 4, name);
        }

        @Override // app.cash.zipline.internal.HostService
        public void setTimeout(int i10, int i11) {
            Object objCall = this.f4872a.call(this, 0, Integer.valueOf(i10), Integer.valueOf(i11));
            Intrinsics.checkNotNull(objCall, "null cannot be cast to non-null type kotlin.Unit");
        }
    }

    private static final class b extends a0 {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull List<? extends KSerializer> argSerializers, @NotNull KSerializer resultSerializer) {
            super("aj52KUj/", "fun setTimeout(kotlin.Int, kotlin.Int): kotlin.Unit", argSerializers, resultSerializer);
            Intrinsics.checkNotNullParameter(argSerializers, "argSerializers");
            Intrinsics.checkNotNullParameter(resultSerializer, "resultSerializer");
        }

        @Override // app.cash.zipline.internal.bridge.a0
        public /* bridge */ /* synthetic */ Object call(ZiplineService ziplineService, List list) {
            return call((HostService) ziplineService, (List<?>) list);
        }

        @Nullable
        public Object call(@NotNull HostService service, @NotNull List<?> args) {
            Intrinsics.checkNotNullParameter(service, "service");
            Intrinsics.checkNotNullParameter(args, "args");
            Object obj = args.get(0);
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
            int iIntValue = ((Integer) obj).intValue();
            Object obj2 = args.get(1);
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Int");
            service.setTimeout(iIntValue, ((Integer) obj2).intValue());
            return m.f77947a;
        }
    }

    private static final class c extends a0 {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(@NotNull List<? extends KSerializer> argSerializers, @NotNull KSerializer resultSerializer) {
            super("oO0TiwLK", "fun clearTimeout(kotlin.Int): kotlin.Unit", argSerializers, resultSerializer);
            Intrinsics.checkNotNullParameter(argSerializers, "argSerializers");
            Intrinsics.checkNotNullParameter(resultSerializer, "resultSerializer");
        }

        @Override // app.cash.zipline.internal.bridge.a0
        public /* bridge */ /* synthetic */ Object call(ZiplineService ziplineService, List list) {
            return call((HostService) ziplineService, (List<?>) list);
        }

        @Nullable
        public Object call(@NotNull HostService service, @NotNull List<?> args) {
            Intrinsics.checkNotNullParameter(service, "service");
            Intrinsics.checkNotNullParameter(args, "args");
            Object obj = args.get(0);
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
            service.clearTimeout(((Integer) obj).intValue());
            return m.f77947a;
        }
    }

    /* JADX INFO: renamed from: app.cash.zipline.internal.d$d, reason: collision with other inner class name */
    private static final class C0113d extends a0 {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0113d(@NotNull List<? extends KSerializer> argSerializers, @NotNull KSerializer resultSerializer) {
            super("Lu6/DTqp", "fun log(kotlin.String, kotlin.String, kotlin.Throwable?): kotlin.Unit", argSerializers, resultSerializer);
            Intrinsics.checkNotNullParameter(argSerializers, "argSerializers");
            Intrinsics.checkNotNullParameter(resultSerializer, "resultSerializer");
        }

        @Override // app.cash.zipline.internal.bridge.a0
        public /* bridge */ /* synthetic */ Object call(ZiplineService ziplineService, List list) {
            return call((HostService) ziplineService, (List<?>) list);
        }

        @Nullable
        public Object call(@NotNull HostService service, @NotNull List<?> args) {
            Intrinsics.checkNotNullParameter(service, "service");
            Intrinsics.checkNotNullParameter(args, "args");
            Object obj = args.get(0);
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
            Object obj2 = args.get(1);
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.String");
            service.log((String) obj, (String) obj2, (Throwable) args.get(2));
            return m.f77947a;
        }
    }

    private static final class e extends a0 {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(@NotNull List<? extends KSerializer> argSerializers, @NotNull KSerializer resultSerializer) {
            super("Mx/W/Edd", "fun serviceLeaked(kotlin.String): kotlin.Unit", argSerializers, resultSerializer);
            Intrinsics.checkNotNullParameter(argSerializers, "argSerializers");
            Intrinsics.checkNotNullParameter(resultSerializer, "resultSerializer");
        }

        @Override // app.cash.zipline.internal.bridge.a0
        public /* bridge */ /* synthetic */ Object call(ZiplineService ziplineService, List list) {
            return call((HostService) ziplineService, (List<?>) list);
        }

        @Nullable
        public Object call(@NotNull HostService service, @NotNull List<?> args) {
            Intrinsics.checkNotNullParameter(service, "service");
            Intrinsics.checkNotNullParameter(args, "args");
            Object obj = args.get(0);
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
            service.serviceLeaked((String) obj);
            return m.f77947a;
        }
    }

    private static final class f extends a0 {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(@NotNull List<? extends KSerializer> argSerializers, @NotNull KSerializer resultSerializer) {
            super("lT3a9OTc", "fun serviceType(kotlin.String): app.cash.zipline.internal.bridge.SerializableZiplineServiceType?", argSerializers, resultSerializer);
            Intrinsics.checkNotNullParameter(argSerializers, "argSerializers");
            Intrinsics.checkNotNullParameter(resultSerializer, "resultSerializer");
        }

        @Override // app.cash.zipline.internal.bridge.a0
        public /* bridge */ /* synthetic */ Object call(ZiplineService ziplineService, List list) {
            return call((HostService) ziplineService, (List<?>) list);
        }

        @Nullable
        public Object call(@NotNull HostService service, @NotNull List<?> args) {
            Intrinsics.checkNotNullParameter(service, "service");
            Intrinsics.checkNotNullParameter(args, "args");
            Object obj = args.get(0);
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
            return service.serviceType((String) obj);
        }
    }

    private static final class g extends a0 {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(@NotNull List<? extends KSerializer> argSerializers, @NotNull KSerializer resultSerializer) {
            super("moYx+T3e", "fun close(): kotlin.Unit", argSerializers, resultSerializer);
            Intrinsics.checkNotNullParameter(argSerializers, "argSerializers");
            Intrinsics.checkNotNullParameter(resultSerializer, "resultSerializer");
        }

        @Override // app.cash.zipline.internal.bridge.a0
        public /* bridge */ /* synthetic */ Object call(ZiplineService ziplineService, List list) {
            return call((HostService) ziplineService, (List<?>) list);
        }

        @Nullable
        public Object call(@NotNull HostService service, @NotNull List<?> args) {
            Intrinsics.checkNotNullParameter(service, "service");
            Intrinsics.checkNotNullParameter(args, "args");
            service.close();
            return m.f77947a;
        }
    }

    private static final class h extends a0 {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(@NotNull List<? extends KSerializer> argSerializers, @NotNull KSerializer resultSerializer) {
            super("YUpf59K9", "val serviceNames: kotlin.collections.Set<kotlin.String>", argSerializers, resultSerializer);
            Intrinsics.checkNotNullParameter(argSerializers, "argSerializers");
            Intrinsics.checkNotNullParameter(resultSerializer, "resultSerializer");
        }

        @Override // app.cash.zipline.internal.bridge.a0
        public /* bridge */ /* synthetic */ Object call(ZiplineService ziplineService, List list) {
            return call((HostService) ziplineService, (List<?>) list);
        }

        @Nullable
        public Object call(@NotNull HostService service, @NotNull List<?> args) {
            Intrinsics.checkNotNullParameter(service, "service");
            Intrinsics.checkNotNullParameter(args, "args");
            return service.getServiceNames();
        }
    }

    public d(@NotNull List<? extends KSerializer> serializers, @NotNull String serialName) {
        Intrinsics.checkNotNullParameter(serializers, "serializers");
        Intrinsics.checkNotNullParameter(serialName, "serialName");
        this.f4869c = serialName;
        this.f4870d = "HostService";
        this.f4871e = serializers;
    }

    @Override // app.cash.zipline.internal.bridge.f0
    @NotNull
    public final String getSerialName() {
        return this.f4869c;
    }

    @Override // app.cash.zipline.internal.bridge.f0
    @NotNull
    public final List<KSerializer> getSerializers() {
        return this.f4871e;
    }

    @Override // app.cash.zipline.internal.bridge.f0
    @NotNull
    public final String getSimpleName() {
        return this.f4870d;
    }

    @Override // app.cash.zipline.internal.bridge.f0
    @NotNull
    public List<g.e> ziplineFunctions(@NotNull SerializersModule serializersModule) {
        Intrinsics.checkNotNullParameter(serializersModule, "serializersModule");
        o0 o0Var = o0.f79366a;
        w2 w2Var = w2.f79414b;
        d2 d2Var = d2.f79301a;
        return b0.listOf((Object[]) new g.e[]{new b(b0.listOf((Object[]) new KSerializer[]{o0Var, o0Var}), w2Var), new c(b0.listOf((Object[]) new KSerializer[]{o0Var}), w2Var), new C0113d(b0.listOf((Object[]) new KSerializer[]{d2Var, d2Var, BuiltinSerializersKt.getNullable(kotlinx.serialization.SerializersKt.noCompiledSerializer(serializersModule, Reflection.getOrCreateKotlinClass(Throwable.class)))}), w2Var), new e(b0.listOf((Object[]) new KSerializer[]{d2Var}), w2Var), new f(b0.listOf((Object[]) new KSerializer[]{d2Var}), BuiltinSerializersKt.getNullable(SerializableZiplineServiceType.Companion.serializer())), new g(b0.listOf((Object[]) new KSerializer[0]), w2Var), new h(b0.listOf((Object[]) new KSerializer[0]), new u0(d2Var))});
    }

    @Override // app.cash.zipline.internal.bridge.f0
    @NotNull
    public HostService outboundService(@NotNull OutboundCallHandler callHandler) {
        Intrinsics.checkNotNullParameter(callHandler, "callHandler");
        return new a(callHandler);
    }
}
