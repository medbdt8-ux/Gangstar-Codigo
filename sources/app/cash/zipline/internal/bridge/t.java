package app.cash.zipline.internal.bridge;

import cd.b;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class t implements KSerializer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Endpoint f4853a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SerialDescriptor f4854b;

    public t(@NotNull Endpoint endpoint) {
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        this.f4853a = endpoint;
        this.f4854b = SerialDescriptorsKt.PrimitiveSerialDescriptor("PassByReference", b.i.f5279a);
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.o, kotlinx.serialization.d
    @NotNull
    public SerialDescriptor getDescriptor() {
        return this.f4854b;
    }

    @NotNull
    public final Endpoint getEndpoint() {
        return this.f4853a;
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.d
    @NotNull
    public s deserialize(@NotNull Decoder decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        String strDecodeString = decoder.decodeString();
        this.f4853a.getCallCodec$zipline_release().getDecodedServiceNames().add(strDecodeString);
        return new w(strDecodeString, this.f4853a);
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.o
    public void serialize(@NotNull Encoder encoder, @NotNull s value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        if (!(value instanceof b0)) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        String strGeneratePassByReferenceName$zipline_release = this.f4853a.generatePassByReferenceName$zipline_release();
        b0 b0Var = (b0) value;
        if (b0Var.getService() instanceof h) {
            ((h) b0Var.getService()).setPassByReferenceName(strGeneratePassByReferenceName$zipline_release);
        }
        this.f4853a.getCallCodec$zipline_release().getEncodedServiceNames().add(strGeneratePassByReferenceName$zipline_release);
        b0Var.bind(this.f4853a, strGeneratePassByReferenceName$zipline_release);
        encoder.encodeString(strGeneratePassByReferenceName$zipline_release);
    }
}
