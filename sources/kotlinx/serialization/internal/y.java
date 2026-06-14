package kotlinx.serialization.internal;

import cd.b;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class y implements KSerializer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final y f79423a = new y();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final SerialDescriptor f79424b = new w1("kotlin.time.Duration", b.i.f5279a);

    private y() {
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.d
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        return Duration.m8696boximpl(m8907deserialize5sfh64U(decoder));
    }

    /* JADX INFO: renamed from: deserialize-5sfh64U, reason: not valid java name */
    public long m8907deserialize5sfh64U(@NotNull Decoder decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        return Duration.f78311b.m8765parseIsoStringUwyO8pc(decoder.decodeString());
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.o, kotlinx.serialization.d
    @NotNull
    public SerialDescriptor getDescriptor() {
        return f79424b;
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.o
    public /* bridge */ /* synthetic */ void serialize(Encoder encoder, Object obj) {
        m8908serializeHG0u8IE(encoder, ((Duration) obj).m8739unboximpl());
    }

    /* JADX INFO: renamed from: serialize-HG0u8IE, reason: not valid java name */
    public void m8908serializeHG0u8IE(@NotNull Encoder encoder, long j10) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        encoder.encodeString(Duration.m8731toIsoStringimpl(j10));
    }
}
