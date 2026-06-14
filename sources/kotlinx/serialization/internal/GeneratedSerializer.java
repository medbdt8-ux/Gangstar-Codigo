package kotlinx.serialization.internal;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public interface GeneratedSerializer<T> extends KSerializer {

    public static final class DefaultImpls {
        @Deprecated
        @NotNull
        public static <T> KSerializer[] typeParametersSerializers(@NotNull GeneratedSerializer<T> generatedSerializer) {
            return GeneratedSerializer.super.typeParametersSerializers();
        }
    }

    @NotNull
    KSerializer[] childSerializers();

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.d
    /* synthetic */ Object deserialize(@NotNull Decoder decoder);

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.o, kotlinx.serialization.d
    @NotNull
    /* synthetic */ SerialDescriptor getDescriptor();

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.o
    /* synthetic */ void serialize(@NotNull Encoder encoder, Object obj);

    @NotNull
    default KSerializer[] typeParametersSerializers() {
        return t1.f79394a;
    }
}
