package kotlinx.serialization.json;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.modules.SerializersModule;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public interface JsonEncoder extends Encoder, CompositeEncoder {

    public static final class DefaultImpls {
        @Deprecated
        @NotNull
        public static CompositeEncoder beginCollection(@NotNull JsonEncoder jsonEncoder, @NotNull SerialDescriptor descriptor, int i10) {
            Intrinsics.checkNotNullParameter(descriptor, "descriptor");
            return JsonEncoder.super.beginCollection(descriptor, i10);
        }

        @Deprecated
        public static void encodeNotNullMark(@NotNull JsonEncoder jsonEncoder) {
            JsonEncoder.super.encodeNotNullMark();
        }

        @Deprecated
        public static <T> void encodeNullableSerializableValue(@NotNull JsonEncoder jsonEncoder, @NotNull kotlinx.serialization.o serializer, @Nullable T t10) {
            Intrinsics.checkNotNullParameter(serializer, "serializer");
            JsonEncoder.super.encodeNullableSerializableValue(serializer, t10);
        }

        @Deprecated
        public static <T> void encodeSerializableValue(@NotNull JsonEncoder jsonEncoder, @NotNull kotlinx.serialization.o serializer, T t10) {
            Intrinsics.checkNotNullParameter(serializer, "serializer");
            JsonEncoder.super.encodeSerializableValue(serializer, t10);
        }

        @Deprecated
        public static boolean shouldEncodeElementDefault(@NotNull JsonEncoder jsonEncoder, @NotNull SerialDescriptor descriptor, int i10) {
            Intrinsics.checkNotNullParameter(descriptor, "descriptor");
            return JsonEncoder.super.shouldEncodeElementDefault(descriptor, i10);
        }
    }

    @Override // kotlinx.serialization.encoding.Encoder
    @NotNull
    /* bridge */ /* synthetic */ default CompositeEncoder beginCollection(@NotNull SerialDescriptor serialDescriptor, int i10) {
        return super.beginCollection(serialDescriptor, i10);
    }

    @Override // kotlinx.serialization.encoding.Encoder
    @NotNull
    /* synthetic */ CompositeEncoder beginStructure(@NotNull SerialDescriptor serialDescriptor);

    @Override // kotlinx.serialization.encoding.Encoder
    /* synthetic */ void encodeBoolean(boolean z10);

    @Override // kotlinx.serialization.encoding.CompositeEncoder
    /* synthetic */ void encodeBooleanElement(@NotNull SerialDescriptor serialDescriptor, int i10, boolean z10);

    @Override // kotlinx.serialization.encoding.Encoder
    /* synthetic */ void encodeByte(byte b10);

    @Override // kotlinx.serialization.encoding.CompositeEncoder
    /* synthetic */ void encodeByteElement(@NotNull SerialDescriptor serialDescriptor, int i10, byte b10);

    @Override // kotlinx.serialization.encoding.Encoder
    /* synthetic */ void encodeChar(char c10);

    @Override // kotlinx.serialization.encoding.CompositeEncoder
    /* synthetic */ void encodeCharElement(@NotNull SerialDescriptor serialDescriptor, int i10, char c10);

    @Override // kotlinx.serialization.encoding.Encoder
    /* synthetic */ void encodeDouble(double d10);

    @Override // kotlinx.serialization.encoding.CompositeEncoder
    /* synthetic */ void encodeDoubleElement(@NotNull SerialDescriptor serialDescriptor, int i10, double d10);

    @Override // kotlinx.serialization.encoding.Encoder
    /* synthetic */ void encodeEnum(@NotNull SerialDescriptor serialDescriptor, int i10);

    @Override // kotlinx.serialization.encoding.Encoder
    /* synthetic */ void encodeFloat(float f10);

    @Override // kotlinx.serialization.encoding.CompositeEncoder
    /* synthetic */ void encodeFloatElement(@NotNull SerialDescriptor serialDescriptor, int i10, float f10);

    @Override // kotlinx.serialization.encoding.Encoder
    @NotNull
    /* synthetic */ Encoder encodeInline(@NotNull SerialDescriptor serialDescriptor);

    @Override // kotlinx.serialization.encoding.CompositeEncoder
    @NotNull
    /* synthetic */ Encoder encodeInlineElement(@NotNull SerialDescriptor serialDescriptor, int i10);

    @Override // kotlinx.serialization.encoding.Encoder
    /* synthetic */ void encodeInt(int i10);

    @Override // kotlinx.serialization.encoding.CompositeEncoder
    /* synthetic */ void encodeIntElement(@NotNull SerialDescriptor serialDescriptor, int i10, int i11);

    void encodeJsonElement(@NotNull JsonElement jsonElement);

    @Override // kotlinx.serialization.encoding.Encoder
    /* synthetic */ void encodeLong(long j10);

    @Override // kotlinx.serialization.encoding.CompositeEncoder
    /* synthetic */ void encodeLongElement(@NotNull SerialDescriptor serialDescriptor, int i10, long j10);

    @Override // kotlinx.serialization.encoding.Encoder
    /* bridge */ /* synthetic */ default void encodeNotNullMark() {
        super.encodeNotNullMark();
    }

    @Override // kotlinx.serialization.encoding.Encoder
    /* synthetic */ void encodeNull();

    @Override // kotlinx.serialization.encoding.CompositeEncoder
    /* synthetic */ void encodeNullableSerializableElement(@NotNull SerialDescriptor serialDescriptor, int i10, @NotNull kotlinx.serialization.o oVar, @Nullable Object obj);

    @Override // kotlinx.serialization.encoding.Encoder
    /* bridge */ /* synthetic */ default void encodeNullableSerializableValue(@NotNull kotlinx.serialization.o oVar, @Nullable Object obj) {
        super.encodeNullableSerializableValue(oVar, obj);
    }

    @Override // kotlinx.serialization.encoding.CompositeEncoder
    /* synthetic */ void encodeSerializableElement(@NotNull SerialDescriptor serialDescriptor, int i10, @NotNull kotlinx.serialization.o oVar, Object obj);

    @Override // kotlinx.serialization.encoding.Encoder
    /* bridge */ /* synthetic */ default void encodeSerializableValue(@NotNull kotlinx.serialization.o oVar, Object obj) {
        super.encodeSerializableValue(oVar, obj);
    }

    @Override // kotlinx.serialization.encoding.Encoder
    /* synthetic */ void encodeShort(short s10);

    @Override // kotlinx.serialization.encoding.CompositeEncoder
    /* synthetic */ void encodeShortElement(@NotNull SerialDescriptor serialDescriptor, int i10, short s10);

    @Override // kotlinx.serialization.encoding.Encoder
    /* synthetic */ void encodeString(@NotNull String str);

    @Override // kotlinx.serialization.encoding.CompositeEncoder
    /* synthetic */ void encodeStringElement(@NotNull SerialDescriptor serialDescriptor, int i10, @NotNull String str);

    @Override // kotlinx.serialization.encoding.CompositeEncoder
    /* synthetic */ void endStructure(@NotNull SerialDescriptor serialDescriptor);

    @NotNull
    Json getJson();

    @Override // kotlinx.serialization.encoding.Encoder, kotlinx.serialization.encoding.CompositeEncoder
    @NotNull
    /* synthetic */ SerializersModule getSerializersModule();

    @Override // kotlinx.serialization.encoding.CompositeEncoder
    /* bridge */ /* synthetic */ default boolean shouldEncodeElementDefault(@NotNull SerialDescriptor serialDescriptor, int i10) {
        return super.shouldEncodeElementDefault(serialDescriptor, i10);
    }
}
