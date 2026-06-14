package kotlinx.serialization.internal;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class w2 implements KSerializer {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final w2 f79414b = new w2();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final /* synthetic */ m1 f79415a = new m1("kotlin.Unit", kotlin.m.f77947a);

    private w2() {
    }

    /* JADX INFO: renamed from: deserialize, reason: collision with other method in class */
    public void m8906deserialize(@NotNull Decoder decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        this.f79415a.deserialize(decoder);
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.o, kotlinx.serialization.d
    @NotNull
    public SerialDescriptor getDescriptor() {
        return this.f79415a.getDescriptor();
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.o
    public void serialize(@NotNull Encoder encoder, @NotNull kotlin.m value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        this.f79415a.serialize(encoder, value);
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.d
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        m8906deserialize(decoder);
        return kotlin.m.f77947a;
    }
}
