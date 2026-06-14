package kotlinx.serialization.json;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.modules.SerializersModule;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public interface JsonDecoder extends Decoder, CompositeDecoder {

    public static final class DefaultImpls {
        @Deprecated
        public static int decodeCollectionSize(@NotNull JsonDecoder jsonDecoder, @NotNull SerialDescriptor descriptor) {
            Intrinsics.checkNotNullParameter(descriptor, "descriptor");
            return JsonDecoder.super.decodeCollectionSize(descriptor);
        }

        @Deprecated
        @Nullable
        public static <T> T decodeNullableSerializableValue(@NotNull JsonDecoder jsonDecoder, @NotNull kotlinx.serialization.d deserializer) {
            Intrinsics.checkNotNullParameter(deserializer, "deserializer");
            return (T) JsonDecoder.super.decodeNullableSerializableValue(deserializer);
        }

        @Deprecated
        public static boolean decodeSequentially(@NotNull JsonDecoder jsonDecoder) {
            return JsonDecoder.super.decodeSequentially();
        }

        @Deprecated
        public static <T> T decodeSerializableValue(@NotNull JsonDecoder jsonDecoder, @NotNull kotlinx.serialization.d deserializer) {
            Intrinsics.checkNotNullParameter(deserializer, "deserializer");
            return (T) JsonDecoder.super.decodeSerializableValue(deserializer);
        }
    }

    @Override // kotlinx.serialization.encoding.Decoder
    @NotNull
    /* synthetic */ CompositeDecoder beginStructure(@NotNull SerialDescriptor serialDescriptor);

    @Override // kotlinx.serialization.encoding.Decoder
    /* synthetic */ boolean decodeBoolean();

    @Override // kotlinx.serialization.encoding.CompositeDecoder
    /* synthetic */ boolean decodeBooleanElement(@NotNull SerialDescriptor serialDescriptor, int i10);

    @Override // kotlinx.serialization.encoding.Decoder
    /* synthetic */ byte decodeByte();

    @Override // kotlinx.serialization.encoding.CompositeDecoder
    /* synthetic */ byte decodeByteElement(@NotNull SerialDescriptor serialDescriptor, int i10);

    @Override // kotlinx.serialization.encoding.Decoder
    /* synthetic */ char decodeChar();

    @Override // kotlinx.serialization.encoding.CompositeDecoder
    /* synthetic */ char decodeCharElement(@NotNull SerialDescriptor serialDescriptor, int i10);

    @Override // kotlinx.serialization.encoding.CompositeDecoder
    /* bridge */ /* synthetic */ default int decodeCollectionSize(@NotNull SerialDescriptor serialDescriptor) {
        return super.decodeCollectionSize(serialDescriptor);
    }

    @Override // kotlinx.serialization.encoding.Decoder
    /* synthetic */ double decodeDouble();

    @Override // kotlinx.serialization.encoding.CompositeDecoder
    /* synthetic */ double decodeDoubleElement(@NotNull SerialDescriptor serialDescriptor, int i10);

    @Override // kotlinx.serialization.encoding.CompositeDecoder
    /* synthetic */ int decodeElementIndex(@NotNull SerialDescriptor serialDescriptor);

    @Override // kotlinx.serialization.encoding.Decoder
    /* synthetic */ int decodeEnum(@NotNull SerialDescriptor serialDescriptor);

    @Override // kotlinx.serialization.encoding.Decoder
    /* synthetic */ float decodeFloat();

    @Override // kotlinx.serialization.encoding.CompositeDecoder
    /* synthetic */ float decodeFloatElement(@NotNull SerialDescriptor serialDescriptor, int i10);

    @Override // kotlinx.serialization.encoding.Decoder
    @NotNull
    /* synthetic */ Decoder decodeInline(@NotNull SerialDescriptor serialDescriptor);

    @Override // kotlinx.serialization.encoding.CompositeDecoder
    @NotNull
    /* synthetic */ Decoder decodeInlineElement(@NotNull SerialDescriptor serialDescriptor, int i10);

    @Override // kotlinx.serialization.encoding.Decoder
    /* synthetic */ int decodeInt();

    @Override // kotlinx.serialization.encoding.CompositeDecoder
    /* synthetic */ int decodeIntElement(@NotNull SerialDescriptor serialDescriptor, int i10);

    @NotNull
    JsonElement decodeJsonElement();

    @Override // kotlinx.serialization.encoding.Decoder
    /* synthetic */ long decodeLong();

    @Override // kotlinx.serialization.encoding.CompositeDecoder
    /* synthetic */ long decodeLongElement(@NotNull SerialDescriptor serialDescriptor, int i10);

    @Override // kotlinx.serialization.encoding.Decoder
    /* synthetic */ boolean decodeNotNullMark();

    @Override // kotlinx.serialization.encoding.Decoder
    @Nullable
    /* synthetic */ Void decodeNull();

    @Override // kotlinx.serialization.encoding.CompositeDecoder
    @Nullable
    /* synthetic */ Object decodeNullableSerializableElement(@NotNull SerialDescriptor serialDescriptor, int i10, @NotNull kotlinx.serialization.d dVar, @Nullable Object obj);

    @Override // kotlinx.serialization.encoding.Decoder
    @Nullable
    /* bridge */ /* synthetic */ default Object decodeNullableSerializableValue(@NotNull kotlinx.serialization.d dVar) {
        return super.decodeNullableSerializableValue(dVar);
    }

    @Override // kotlinx.serialization.encoding.CompositeDecoder
    /* bridge */ /* synthetic */ default boolean decodeSequentially() {
        return super.decodeSequentially();
    }

    @Override // kotlinx.serialization.encoding.CompositeDecoder
    /* synthetic */ Object decodeSerializableElement(@NotNull SerialDescriptor serialDescriptor, int i10, @NotNull kotlinx.serialization.d dVar, @Nullable Object obj);

    @Override // kotlinx.serialization.encoding.Decoder
    /* bridge */ /* synthetic */ default Object decodeSerializableValue(@NotNull kotlinx.serialization.d dVar) {
        return super.decodeSerializableValue(dVar);
    }

    @Override // kotlinx.serialization.encoding.Decoder
    /* synthetic */ short decodeShort();

    @Override // kotlinx.serialization.encoding.CompositeDecoder
    /* synthetic */ short decodeShortElement(@NotNull SerialDescriptor serialDescriptor, int i10);

    @Override // kotlinx.serialization.encoding.Decoder
    @NotNull
    /* synthetic */ String decodeString();

    @Override // kotlinx.serialization.encoding.CompositeDecoder
    @NotNull
    /* synthetic */ String decodeStringElement(@NotNull SerialDescriptor serialDescriptor, int i10);

    @Override // kotlinx.serialization.encoding.CompositeDecoder
    /* synthetic */ void endStructure(@NotNull SerialDescriptor serialDescriptor);

    @NotNull
    Json getJson();

    @Override // kotlinx.serialization.encoding.Decoder, kotlinx.serialization.encoding.CompositeDecoder
    @NotNull
    /* synthetic */ SerializersModule getSerializersModule();
}
