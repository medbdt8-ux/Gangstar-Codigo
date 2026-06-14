package kotlinx.serialization.internal;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public abstract class q0 implements KSerializer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final KSerializer f79380a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final KSerializer f79381b;

    public /* synthetic */ q0(KSerializer kSerializer, KSerializer kSerializer2, kotlin.jvm.internal.l lVar) {
        this(kSerializer, kSerializer2);
    }

    protected final KSerializer a() {
        return this.f79380a;
    }

    protected final KSerializer b() {
        return this.f79381b;
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.d
    public Object deserialize(@NotNull Decoder decoder) {
        Object result;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor descriptor = getDescriptor();
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(descriptor);
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            result = toResult(CompositeDecoder.decodeSerializableElement$default(compositeDecoderBeginStructure, getDescriptor(), 0, a(), null, 8, null), CompositeDecoder.decodeSerializableElement$default(compositeDecoderBeginStructure, getDescriptor(), 1, b(), null, 8, null));
        } else {
            Object objDecodeSerializableElement$default = TuplesKt.f79276a;
            Object objDecodeSerializableElement$default2 = TuplesKt.f79276a;
            while (true) {
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(getDescriptor());
                if (iDecodeElementIndex != -1) {
                    if (iDecodeElementIndex == 0) {
                        objDecodeSerializableElement$default = CompositeDecoder.decodeSerializableElement$default(compositeDecoderBeginStructure, getDescriptor(), 0, a(), null, 8, null);
                    } else {
                        if (iDecodeElementIndex != 1) {
                            throw new SerializationException("Invalid index: " + iDecodeElementIndex);
                        }
                        objDecodeSerializableElement$default2 = CompositeDecoder.decodeSerializableElement$default(compositeDecoderBeginStructure, getDescriptor(), 1, b(), null, 8, null);
                    }
                } else {
                    if (objDecodeSerializableElement$default == TuplesKt.f79276a) {
                        throw new SerializationException("Element 'key' is missing");
                    }
                    if (objDecodeSerializableElement$default2 == TuplesKt.f79276a) {
                        throw new SerializationException("Element 'value' is missing");
                    }
                    result = toResult(objDecodeSerializableElement$default, objDecodeSerializableElement$default2);
                }
            }
        }
        compositeDecoderBeginStructure.endStructure(descriptor);
        return result;
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.o, kotlinx.serialization.d
    @NotNull
    public abstract /* synthetic */ SerialDescriptor getDescriptor();

    protected abstract Object getKey(Object obj);

    protected abstract Object getValue(Object obj);

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.o
    public void serialize(@NotNull Encoder encoder, Object obj) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(getDescriptor());
        compositeEncoderBeginStructure.encodeSerializableElement(getDescriptor(), 0, this.f79380a, getKey(obj));
        compositeEncoderBeginStructure.encodeSerializableElement(getDescriptor(), 1, this.f79381b, getValue(obj));
        compositeEncoderBeginStructure.endStructure(getDescriptor());
    }

    protected abstract Object toResult(Object obj, Object obj2);

    private q0(KSerializer kSerializer, KSerializer kSerializer2) {
        this.f79380a = kSerializer;
        this.f79381b = kSerializer2;
    }
}
