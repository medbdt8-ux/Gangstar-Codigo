package app.cash.zipline.internal.bridge;

import cd.b;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonDecoder;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class m implements KSerializer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final m f4841a = new m();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final SerialDescriptor f4842b = SerialDescriptorsKt.PrimitiveSerialDescriptor("LongSerializer", b.g.f5277a);

    private m() {
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.o, kotlinx.serialization.d
    @NotNull
    public SerialDescriptor getDescriptor() {
        return f4842b;
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.o
    public /* bridge */ /* synthetic */ void serialize(Encoder encoder, Object obj) {
        serialize(encoder, ((Number) obj).longValue());
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.d
    @NotNull
    public Long deserialize(@NotNull Decoder decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        JsonElement jsonElementDecodeJsonElement = ((JsonDecoder) decoder).decodeJsonElement();
        if ((jsonElementDecodeJsonElement instanceof JsonArray) || (jsonElementDecodeJsonElement instanceof JsonObject) || Intrinsics.areEqual(jsonElementDecodeJsonElement, JsonNull.INSTANCE)) {
            throw new SerializationException("expected a Long");
        }
        if (jsonElementDecodeJsonElement instanceof JsonPrimitive) {
            return Long.valueOf(JsonElementKt.getLong((JsonPrimitive) jsonElementDecodeJsonElement));
        }
        throw new NoWhenBranchMatchedException();
    }

    public void serialize(@NotNull Encoder encoder, long j10) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        if (-9007199254740991L > j10 || j10 >= 9007199254740992L) {
            encoder.encodeString(String.valueOf(j10));
        } else {
            encoder.encodeLong(j10);
        }
    }
}
