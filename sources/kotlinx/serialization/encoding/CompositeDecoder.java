package kotlinx.serialization.encoding;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.d;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.modules.SerializersModule;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public interface CompositeDecoder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f79245a = a.f79246a;

    public static final class DefaultImpls {
        @Deprecated
        public static int decodeCollectionSize(@NotNull CompositeDecoder compositeDecoder, @NotNull SerialDescriptor descriptor) {
            Intrinsics.checkNotNullParameter(descriptor, "descriptor");
            return CompositeDecoder.super.decodeCollectionSize(descriptor);
        }

        @Deprecated
        public static boolean decodeSequentially(@NotNull CompositeDecoder compositeDecoder) {
            return CompositeDecoder.super.decodeSequentially();
        }
    }

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f79246a = new a();

        private a() {
        }
    }

    static /* synthetic */ Object decodeNullableSerializableElement$default(CompositeDecoder compositeDecoder, SerialDescriptor serialDescriptor, int i10, d dVar, Object obj, int i11, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: decodeNullableSerializableElement");
        }
        if ((i11 & 8) != 0) {
            obj = null;
        }
        return compositeDecoder.decodeNullableSerializableElement(serialDescriptor, i10, dVar, obj);
    }

    static /* synthetic */ Object decodeSerializableElement$default(CompositeDecoder compositeDecoder, SerialDescriptor serialDescriptor, int i10, d dVar, Object obj, int i11, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: decodeSerializableElement");
        }
        if ((i11 & 8) != 0) {
            obj = null;
        }
        return compositeDecoder.decodeSerializableElement(serialDescriptor, i10, dVar, obj);
    }

    boolean decodeBooleanElement(@NotNull SerialDescriptor serialDescriptor, int i10);

    byte decodeByteElement(@NotNull SerialDescriptor serialDescriptor, int i10);

    char decodeCharElement(@NotNull SerialDescriptor serialDescriptor, int i10);

    default int decodeCollectionSize(@NotNull SerialDescriptor descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return -1;
    }

    double decodeDoubleElement(@NotNull SerialDescriptor serialDescriptor, int i10);

    int decodeElementIndex(@NotNull SerialDescriptor serialDescriptor);

    float decodeFloatElement(@NotNull SerialDescriptor serialDescriptor, int i10);

    @NotNull
    Decoder decodeInlineElement(@NotNull SerialDescriptor serialDescriptor, int i10);

    int decodeIntElement(@NotNull SerialDescriptor serialDescriptor, int i10);

    long decodeLongElement(@NotNull SerialDescriptor serialDescriptor, int i10);

    @Nullable
    <T> T decodeNullableSerializableElement(@NotNull SerialDescriptor serialDescriptor, int i10, @NotNull d dVar, @Nullable T t10);

    default boolean decodeSequentially() {
        return false;
    }

    <T> T decodeSerializableElement(@NotNull SerialDescriptor serialDescriptor, int i10, @NotNull d dVar, @Nullable T t10);

    short decodeShortElement(@NotNull SerialDescriptor serialDescriptor, int i10);

    @NotNull
    String decodeStringElement(@NotNull SerialDescriptor serialDescriptor, int i10);

    void endStructure(@NotNull SerialDescriptor serialDescriptor);

    @NotNull
    SerializersModule getSerializersModule();
}
