package app.cash.zipline.internal.bridge;

import app.cash.zipline.ZiplineService;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.modules.SerializersModule;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public abstract class f0 implements KSerializer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final kotlinx.serialization.c f4818a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SerialDescriptor f4819b;

    public f0() {
        kotlinx.serialization.c cVar = new kotlinx.serialization.c(Reflection.getOrCreateKotlinClass(s.class));
        this.f4818a = cVar;
        this.f4819b = cVar.getDescriptor();
    }

    public boolean equals(@Nullable Object obj) {
        return (obj instanceof f0) && getClass() == obj.getClass() && Intrinsics.areEqual(getSerializers(), ((f0) obj).getSerializers());
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.o, kotlinx.serialization.d
    @NotNull
    public SerialDescriptor getDescriptor() {
        return this.f4819b;
    }

    @NotNull
    public abstract String getSerialName();

    @NotNull
    public abstract List<KSerializer> getSerializers();

    @NotNull
    public abstract String getSimpleName();

    public int hashCode() {
        return Reflection.getOrCreateKotlinClass(getClass()).hashCode();
    }

    @NotNull
    public abstract ZiplineService outboundService(@NotNull OutboundCallHandler outboundCallHandler);

    @NotNull
    public String toString() {
        return getSimpleName();
    }

    @NotNull
    public abstract List<g.e> ziplineFunctions(@NotNull SerializersModule serializersModule);

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.d
    @NotNull
    public ZiplineService deserialize(@NotNull Decoder decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Object objDeserialize = this.f4818a.deserialize(decoder);
        Intrinsics.checkNotNull(objDeserialize, "null cannot be cast to non-null type app.cash.zipline.internal.bridge.ReceiveByReference");
        return ((w) objDeserialize).take(this);
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.o
    public void serialize(@NotNull Encoder encoder, @NotNull ZiplineService value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        this.f4818a.serialize(encoder, new b0(value, this));
    }
}
