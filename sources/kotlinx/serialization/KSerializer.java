package kotlinx.serialization;

import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public interface KSerializer extends o, d {
    /* synthetic */ Object deserialize(@NotNull Decoder decoder);

    @Override // kotlinx.serialization.o, kotlinx.serialization.d
    @NotNull
    SerialDescriptor getDescriptor();

    @Override // kotlinx.serialization.o
    /* synthetic */ void serialize(@NotNull Encoder encoder, Object obj);
}
