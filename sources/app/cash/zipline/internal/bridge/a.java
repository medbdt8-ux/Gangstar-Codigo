package app.cash.zipline.internal.bridge;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements KSerializer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f4787a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SerialDescriptor f4788b;

    public a(@NotNull List<? extends KSerializer> serializers) {
        Intrinsics.checkNotNullParameter(serializers, "serializers");
        this.f4787a = serializers;
        this.f4788b = CallsKt.f4701a;
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.o, kotlinx.serialization.d
    @NotNull
    public SerialDescriptor getDescriptor() {
        return this.f4788b;
    }

    @NotNull
    public final List<KSerializer> getSerializers$zipline_release() {
        return this.f4787a;
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.d
    @NotNull
    public List<?> deserialize(@NotNull Decoder decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor descriptor = getDescriptor();
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(descriptor);
        ArrayList arrayList = new ArrayList();
        int size = getSerializers$zipline_release().size();
        for (int i10 = 0; i10 < size; i10++) {
            if (compositeDecoderBeginStructure.decodeElementIndex(getDescriptor()) != i10) {
                throw new IllegalStateException("Check failed.");
            }
            arrayList.add(CompositeDecoder.decodeSerializableElement$default(compositeDecoderBeginStructure, getDescriptor(), i10, getSerializers$zipline_release().get(i10), null, 8, null));
        }
        if (compositeDecoderBeginStructure.decodeElementIndex(getDescriptor()) != -1) {
            throw new IllegalStateException("Check failed.");
        }
        compositeDecoderBeginStructure.endStructure(descriptor);
        return arrayList;
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.o
    public void serialize(@NotNull Encoder encoder, @NotNull List<?> value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        if (value.size() != this.f4787a.size()) {
            throw new IllegalStateException("Check failed.");
        }
        SerialDescriptor descriptor = getDescriptor();
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(descriptor);
        int size = getSerializers$zipline_release().size();
        for (int i10 = 0; i10 < size; i10++) {
            SerialDescriptor descriptor2 = getDescriptor();
            KSerializer kSerializer = getSerializers$zipline_release().get(i10);
            Intrinsics.checkNotNull(kSerializer, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<kotlin.Any?>");
            compositeEncoderBeginStructure.encodeSerializableElement(descriptor2, i10, kSerializer, value.get(i10));
        }
        compositeEncoderBeginStructure.endStructure(descriptor);
    }
}
