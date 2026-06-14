package kotlinx.serialization.encoding;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.modules.SerializersModule;
import kotlinx.serialization.o;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public interface Encoder {

    public static final class DefaultImpls {
        @Deprecated
        @NotNull
        public static CompositeEncoder beginCollection(@NotNull Encoder encoder, @NotNull SerialDescriptor descriptor, int i10) {
            Intrinsics.checkNotNullParameter(descriptor, "descriptor");
            return Encoder.super.beginCollection(descriptor, i10);
        }

        @Deprecated
        public static void encodeNotNullMark(@NotNull Encoder encoder) {
            Encoder.super.encodeNotNullMark();
        }

        @Deprecated
        public static <T> void encodeNullableSerializableValue(@NotNull Encoder encoder, @NotNull o serializer, @Nullable T t10) {
            Intrinsics.checkNotNullParameter(serializer, "serializer");
            Encoder.super.encodeNullableSerializableValue(serializer, t10);
        }

        @Deprecated
        public static <T> void encodeSerializableValue(@NotNull Encoder encoder, @NotNull o serializer, T t10) {
            Intrinsics.checkNotNullParameter(serializer, "serializer");
            Encoder.super.encodeSerializableValue(serializer, t10);
        }
    }

    @NotNull
    default CompositeEncoder beginCollection(@NotNull SerialDescriptor descriptor, int i10) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return beginStructure(descriptor);
    }

    @NotNull
    CompositeEncoder beginStructure(@NotNull SerialDescriptor serialDescriptor);

    void encodeBoolean(boolean z10);

    void encodeByte(byte b10);

    void encodeChar(char c10);

    void encodeDouble(double d10);

    void encodeEnum(@NotNull SerialDescriptor serialDescriptor, int i10);

    void encodeFloat(float f10);

    @NotNull
    Encoder encodeInline(@NotNull SerialDescriptor serialDescriptor);

    void encodeInt(int i10);

    void encodeLong(long j10);

    default void encodeNotNullMark() {
    }

    void encodeNull();

    default <T> void encodeNullableSerializableValue(@NotNull o serializer, @Nullable T t10) {
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        if (serializer.getDescriptor().isNullable()) {
            encodeSerializableValue(serializer, t10);
        } else if (t10 == null) {
            encodeNull();
        } else {
            encodeNotNullMark();
            encodeSerializableValue(serializer, t10);
        }
    }

    default <T> void encodeSerializableValue(@NotNull o serializer, T t10) {
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        serializer.serialize(this, t10);
    }

    void encodeShort(short s10);

    void encodeString(@NotNull String str);

    @NotNull
    SerializersModule getSerializersModule();
}
