package kotlinx.serialization.encoding;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.modules.SerializersModule;
import kotlinx.serialization.o;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public interface CompositeEncoder {

    public static final class DefaultImpls {
        @Deprecated
        public static boolean shouldEncodeElementDefault(@NotNull CompositeEncoder compositeEncoder, @NotNull SerialDescriptor descriptor, int i10) {
            Intrinsics.checkNotNullParameter(descriptor, "descriptor");
            return CompositeEncoder.super.shouldEncodeElementDefault(descriptor, i10);
        }
    }

    void encodeBooleanElement(@NotNull SerialDescriptor serialDescriptor, int i10, boolean z10);

    void encodeByteElement(@NotNull SerialDescriptor serialDescriptor, int i10, byte b10);

    void encodeCharElement(@NotNull SerialDescriptor serialDescriptor, int i10, char c10);

    void encodeDoubleElement(@NotNull SerialDescriptor serialDescriptor, int i10, double d10);

    void encodeFloatElement(@NotNull SerialDescriptor serialDescriptor, int i10, float f10);

    @NotNull
    Encoder encodeInlineElement(@NotNull SerialDescriptor serialDescriptor, int i10);

    void encodeIntElement(@NotNull SerialDescriptor serialDescriptor, int i10, int i11);

    void encodeLongElement(@NotNull SerialDescriptor serialDescriptor, int i10, long j10);

    <T> void encodeNullableSerializableElement(@NotNull SerialDescriptor serialDescriptor, int i10, @NotNull o oVar, @Nullable T t10);

    <T> void encodeSerializableElement(@NotNull SerialDescriptor serialDescriptor, int i10, @NotNull o oVar, T t10);

    void encodeShortElement(@NotNull SerialDescriptor serialDescriptor, int i10, short s10);

    void encodeStringElement(@NotNull SerialDescriptor serialDescriptor, int i10, @NotNull String str);

    void endStructure(@NotNull SerialDescriptor serialDescriptor);

    @NotNull
    SerializersModule getSerializersModule();

    default boolean shouldEncodeElementDefault(@NotNull SerialDescriptor descriptor, int i10) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return true;
    }
}
