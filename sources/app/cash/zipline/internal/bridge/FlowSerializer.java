package app.cash.zipline.internal.bridge;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class FlowSerializer implements KSerializer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final KSerializer f4718a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SerialDescriptor f4719b;

    public FlowSerializer(@NotNull KSerializer delegateSerializer) {
        Intrinsics.checkNotNullParameter(delegateSerializer, "delegateSerializer");
        this.f4718a = delegateSerializer;
        this.f4719b = delegateSerializer.getDescriptor();
    }

    private final kotlinx.coroutines.flow.e a(FlowZiplineService flowZiplineService) {
        return FlowKt.channelFlow(new FlowSerializer$toFlow$1(flowZiplineService, null));
    }

    private final FlowZiplineService b(kotlinx.coroutines.flow.e eVar) {
        return new FlowSerializer$toZiplineService$1(eVar);
    }

    public boolean equals(@Nullable Object obj) {
        return (obj instanceof FlowSerializer) && Intrinsics.areEqual(((FlowSerializer) obj).f4718a, this.f4718a);
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.o, kotlinx.serialization.d
    @NotNull
    public SerialDescriptor getDescriptor() {
        return this.f4719b;
    }

    public int hashCode() {
        return this.f4718a.hashCode();
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.d
    @NotNull
    public kotlinx.coroutines.flow.e deserialize(@NotNull Decoder decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        return a((FlowZiplineService) decoder.decodeSerializableValue(this.f4718a));
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.o
    public void serialize(@NotNull Encoder encoder, @NotNull kotlinx.coroutines.flow.e value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        encoder.encodeSerializableValue(this.f4718a, b(value));
    }
}
