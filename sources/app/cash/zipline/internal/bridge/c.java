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
public final class c extends f0 implements KSerializer {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f4801c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f4802d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List f4803e;

    private static final class a implements CancelCallback, r {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final OutboundCallHandler f4804a;

        public a(@NotNull OutboundCallHandler callHandler) {
            Intrinsics.checkNotNullParameter(callHandler, "callHandler");
            this.f4804a = callHandler;
        }

        @Override // app.cash.zipline.internal.bridge.CancelCallback
        public void cancel() {
            Object objCall = this.f4804a.call(this, 0, new Object[0]);
            Intrinsics.checkNotNull(objCall, "null cannot be cast to non-null type kotlin.Unit");
        }

        @Override // app.cash.zipline.internal.bridge.CancelCallback, app.cash.zipline.ZiplineService, java.lang.AutoCloseable
        public void close() {
            Object objCall = this.f4804a.call(this, 1, new Object[0]);
            Intrinsics.checkNotNull(objCall, "null cannot be cast to non-null type kotlin.Unit");
        }

        @Override // app.cash.zipline.internal.bridge.r
        @NotNull
        public final OutboundCallHandler getCallHandler() {
            return this.f4804a;
        }
    }

    private static final class b extends a0 {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull List<? extends KSerializer> argSerializers, @NotNull KSerializer resultSerializer) {
            super("EhTc1FUm", "fun cancel(): kotlin.Unit", argSerializers, resultSerializer);
            Intrinsics.checkNotNullParameter(argSerializers, "argSerializers");
            Intrinsics.checkNotNullParameter(resultSerializer, "resultSerializer");
        }

        @Override // app.cash.zipline.internal.bridge.a0
        public /* bridge */ /* synthetic */ Object call(ZiplineService ziplineService, List list) {
            return call((CancelCallback) ziplineService, (List<?>) list);
        }

        @Nullable
        public Object call(@NotNull CancelCallback service, @NotNull List<?> args) {
            Intrinsics.checkNotNullParameter(service, "service");
            Intrinsics.checkNotNullParameter(args, "args");
            service.cancel();
            return kotlin.m.f77947a;
        }
    }

    /* JADX INFO: renamed from: app.cash.zipline.internal.bridge.c$c, reason: collision with other inner class name */
    private static final class C0111c extends a0 {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0111c(@NotNull List<? extends KSerializer> argSerializers, @NotNull KSerializer resultSerializer) {
            super("moYx+T3e", "fun close(): kotlin.Unit", argSerializers, resultSerializer);
            Intrinsics.checkNotNullParameter(argSerializers, "argSerializers");
            Intrinsics.checkNotNullParameter(resultSerializer, "resultSerializer");
        }

        @Override // app.cash.zipline.internal.bridge.a0
        public /* bridge */ /* synthetic */ Object call(ZiplineService ziplineService, List list) {
            return call((CancelCallback) ziplineService, (List<?>) list);
        }

        @Nullable
        public Object call(@NotNull CancelCallback service, @NotNull List<?> args) {
            Intrinsics.checkNotNullParameter(service, "service");
            Intrinsics.checkNotNullParameter(args, "args");
            service.close();
            return kotlin.m.f77947a;
        }
    }

    public c(@NotNull List<? extends KSerializer> serializers, @NotNull String serialName) {
        Intrinsics.checkNotNullParameter(serializers, "serializers");
        Intrinsics.checkNotNullParameter(serialName, "serialName");
        this.f4801c = serialName;
        this.f4802d = "CancelCallback";
        this.f4803e = serializers;
    }

    @Override // app.cash.zipline.internal.bridge.f0
    @NotNull
    public final String getSerialName() {
        return this.f4801c;
    }

    @Override // app.cash.zipline.internal.bridge.f0
    @NotNull
    public final List<KSerializer> getSerializers() {
        return this.f4803e;
    }

    @Override // app.cash.zipline.internal.bridge.f0
    @NotNull
    public final String getSimpleName() {
        return this.f4802d;
    }

    @Override // app.cash.zipline.internal.bridge.f0
    @NotNull
    public List<g.e> ziplineFunctions(@NotNull SerializersModule serializersModule) {
        Intrinsics.checkNotNullParameter(serializersModule, "serializersModule");
        w2 w2Var = w2.f79414b;
        return kotlin.collections.b0.listOf((Object[]) new g.e[]{new b(kotlin.collections.b0.listOf((Object[]) new KSerializer[0]), w2Var), new C0111c(kotlin.collections.b0.listOf((Object[]) new KSerializer[0]), w2Var)});
    }

    @Override // app.cash.zipline.internal.bridge.f0
    @NotNull
    public CancelCallback outboundService(@NotNull OutboundCallHandler callHandler) {
        Intrinsics.checkNotNullParameter(callHandler, "callHandler");
        return new a(callHandler);
    }
}
