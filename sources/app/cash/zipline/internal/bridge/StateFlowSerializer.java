package app.cash.zipline.internal.bridge;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class StateFlowSerializer implements KSerializer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final KSerializer f4768a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SerialDescriptor f4769b;

    public StateFlowSerializer(@NotNull KSerializer delegateSerializer) {
        Intrinsics.checkNotNullParameter(delegateSerializer, "delegateSerializer");
        this.f4768a = delegateSerializer;
        this.f4769b = delegateSerializer.getDescriptor();
    }

    private final kotlinx.coroutines.flow.u a(StateFlowZiplineService stateFlowZiplineService) {
        return new StateFlowSerializer$toStateFlow$1(stateFlowZiplineService);
    }

    private final StateFlowZiplineService b(kotlinx.coroutines.flow.u uVar) {
        return new StateFlowSerializer$toZiplineService$1(uVar);
    }

    public boolean equals(@Nullable Object obj) {
        return (obj instanceof StateFlowSerializer) && Intrinsics.areEqual(((StateFlowSerializer) obj).f4768a, this.f4768a);
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.o, kotlinx.serialization.d
    @NotNull
    public SerialDescriptor getDescriptor() {
        return this.f4769b;
    }

    public int hashCode() {
        return this.f4768a.hashCode();
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.d
    @NotNull
    public kotlinx.coroutines.flow.u deserialize(@NotNull Decoder decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        return a((StateFlowZiplineService) decoder.decodeSerializableValue(this.f4768a));
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.o
    public void serialize(@NotNull Encoder encoder, @NotNull kotlinx.coroutines.flow.u value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        encoder.encodeSerializableValue(this.f4768a, b(value));
    }
}
