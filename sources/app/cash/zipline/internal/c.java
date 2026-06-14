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
public final class c extends f0 implements KSerializer {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f4865c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f4866d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List f4867e;

    private static final class a implements GuestService, r {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final OutboundCallHandler f4868a;

        public a(@NotNull OutboundCallHandler callHandler) {
            Intrinsics.checkNotNullParameter(callHandler, "callHandler");
            this.f4868a = callHandler;
        }

        @Override // app.cash.zipline.internal.GuestService, app.cash.zipline.internal.EndpointService, app.cash.zipline.ZiplineService, java.lang.AutoCloseable
        public void close() {
            Object objCall = this.f4868a.call(this, 2, new Object[0]);
            Intrinsics.checkNotNull(objCall, "null cannot be cast to non-null type kotlin.Unit");
        }

        @Override // app.cash.zipline.internal.bridge.r
        @NotNull
        public final OutboundCallHandler getCallHandler() {
            return this.f4868a;
        }

        @Override // app.cash.zipline.internal.GuestService, app.cash.zipline.internal.EndpointService
        @NotNull
        public Set<String> getServiceNames() {
            Object objCall = this.f4868a.call(this, 3, new Object[0]);
            Intrinsics.checkNotNull(objCall, "null cannot be cast to non-null type kotlin.collections.Set<kotlin.String>");
            return (Set) objCall;
        }

        @Override // app.cash.zipline.internal.GuestService
        public void runJob(int i10) {
            Object objCall = this.f4868a.call(this, 0, Integer.valueOf(i10));
            Intrinsics.checkNotNull(objCall, "null cannot be cast to non-null type kotlin.Unit");
        }

        @Override // app.cash.zipline.internal.GuestService, app.cash.zipline.internal.EndpointService
        @Nullable
        public SerializableZiplineServiceType serviceType(@NotNull String name) {
            Intrinsics.checkNotNullParameter(name, "name");
            return (SerializableZiplineServiceType) this.f4868a.call(this, 1, name);
        }
    }

    private static final class b extends a0 {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull List<? extends KSerializer> argSerializers, @NotNull KSerializer resultSerializer) {
            super("UdeailsI", "fun runJob(kotlin.Int): kotlin.Unit", argSerializers, resultSerializer);
            Intrinsics.checkNotNullParameter(argSerializers, "argSerializers");
            Intrinsics.checkNotNullParameter(resultSerializer, "resultSerializer");
        }

        @Override // app.cash.zipline.internal.bridge.a0
        public /* bridge */ /* synthetic */ Object call(ZiplineService ziplineService, List list) {
            return call((GuestService) ziplineService, (List<?>) list);
        }

        @Nullable
        public Object call(@NotNull GuestService service, @NotNull List<?> args) {
            Intrinsics.checkNotNullParameter(service, "service");
            Intrinsics.checkNotNullParameter(args, "args");
            Object obj = args.get(0);
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
            service.runJob(((Integer) obj).intValue());
            return m.f77947a;
        }
    }

    /* JADX INFO: renamed from: app.cash.zipline.internal.c$c, reason: collision with other inner class name */
    private static final class C0112c extends a0 {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0112c(@NotNull List<? extends KSerializer> argSerializers, @NotNull KSerializer resultSerializer) {
            super("lT3a9OTc", "fun serviceType(kotlin.String): app.cash.zipline.internal.bridge.SerializableZiplineServiceType?", argSerializers, resultSerializer);
            Intrinsics.checkNotNullParameter(argSerializers, "argSerializers");
            Intrinsics.checkNotNullParameter(resultSerializer, "resultSerializer");
        }

        @Override // app.cash.zipline.internal.bridge.a0
        public /* bridge */ /* synthetic */ Object call(ZiplineService ziplineService, List list) {
            return call((GuestService) ziplineService, (List<?>) list);
        }

        @Nullable
        public Object call(@NotNull GuestService service, @NotNull List<?> args) {
            Intrinsics.checkNotNullParameter(service, "service");
            Intrinsics.checkNotNullParameter(args, "args");
            Object obj = args.get(0);
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
            return service.serviceType((String) obj);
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
            return call((GuestService) ziplineService, (List<?>) list);
        }

        @Nullable
        public Object call(@NotNull GuestService service, @NotNull List<?> args) {
            Intrinsics.checkNotNullParameter(service, "service");
            Intrinsics.checkNotNullParameter(args, "args");
            service.close();
            return m.f77947a;
        }
    }

    private static final class e extends a0 {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(@NotNull List<? extends KSerializer> argSerializers, @NotNull KSerializer resultSerializer) {
            super("YUpf59K9", "val serviceNames: kotlin.collections.Set<kotlin.String>", argSerializers, resultSerializer);
            Intrinsics.checkNotNullParameter(argSerializers, "argSerializers");
            Intrinsics.checkNotNullParameter(resultSerializer, "resultSerializer");
        }

        @Override // app.cash.zipline.internal.bridge.a0
        public /* bridge */ /* synthetic */ Object call(ZiplineService ziplineService, List list) {
            return call((GuestService) ziplineService, (List<?>) list);
        }

        @Nullable
        public Object call(@NotNull GuestService service, @NotNull List<?> args) {
            Intrinsics.checkNotNullParameter(service, "service");
            Intrinsics.checkNotNullParameter(args, "args");
            return service.getServiceNames();
        }
    }

    public c(@NotNull List<? extends KSerializer> serializers, @NotNull String serialName) {
        Intrinsics.checkNotNullParameter(serializers, "serializers");
        Intrinsics.checkNotNullParameter(serialName, "serialName");
        this.f4865c = serialName;
        this.f4866d = "GuestService";
        this.f4867e = serializers;
    }

    @Override // app.cash.zipline.internal.bridge.f0
    @NotNull
    public final String getSerialName() {
        return this.f4865c;
    }

    @Override // app.cash.zipline.internal.bridge.f0
    @NotNull
    public final List<KSerializer> getSerializers() {
        return this.f4867e;
    }

    @Override // app.cash.zipline.internal.bridge.f0
    @NotNull
    public final String getSimpleName() {
        return this.f4866d;
    }

    @Override // app.cash.zipline.internal.bridge.f0
    @NotNull
    public List<g.e> ziplineFunctions(@NotNull SerializersModule serializersModule) {
        Intrinsics.checkNotNullParameter(serializersModule, "serializersModule");
        w2 w2Var = w2.f79414b;
        d2 d2Var = d2.f79301a;
        return b0.listOf((Object[]) new g.e[]{new b(b0.listOf((Object[]) new KSerializer[]{o0.f79366a}), w2Var), new C0112c(b0.listOf((Object[]) new KSerializer[]{d2Var}), BuiltinSerializersKt.getNullable(SerializableZiplineServiceType.Companion.serializer())), new d(b0.listOf((Object[]) new KSerializer[0]), w2Var), new e(b0.listOf((Object[]) new KSerializer[0]), new u0(d2Var))});
    }

    @Override // app.cash.zipline.internal.bridge.f0
    @NotNull
    public GuestService outboundService(@NotNull OutboundCallHandler callHandler) {
        Intrinsics.checkNotNullParameter(callHandler, "callHandler");
        return new a(callHandler);
    }
}
