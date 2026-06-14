package kotlinx.serialization.json.internal;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
final class p0 extends AbstractJsonTreeDecoder {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final JsonArray f79606h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f79607i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f79608j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(@NotNull Json json, @NotNull JsonArray value) {
        super(json, value, null, 4, null);
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(value, "value");
        this.f79606h = value;
        this.f79607i = getValue().size();
        this.f79608j = -1;
    }

    @Override // kotlinx.serialization.json.internal.AbstractJsonTreeDecoder, kotlinx.serialization.internal.e1, kotlinx.serialization.internal.g2, kotlinx.serialization.encoding.CompositeDecoder
    public /* bridge */ /* synthetic */ int decodeCollectionSize(@NotNull SerialDescriptor serialDescriptor) {
        return super.decodeCollectionSize(serialDescriptor);
    }

    @Override // kotlinx.serialization.json.internal.AbstractJsonTreeDecoder, kotlinx.serialization.internal.e1, kotlinx.serialization.internal.g2, kotlinx.serialization.encoding.CompositeDecoder
    public int decodeElementIndex(@NotNull SerialDescriptor descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        int i10 = this.f79608j;
        if (i10 >= this.f79607i - 1) {
            return -1;
        }
        int i11 = i10 + 1;
        this.f79608j = i11;
        return i11;
    }

    @Override // kotlinx.serialization.json.internal.AbstractJsonTreeDecoder, kotlinx.serialization.internal.e1, kotlinx.serialization.internal.g2, kotlinx.serialization.encoding.Decoder
    @Nullable
    public /* bridge */ /* synthetic */ Object decodeNullableSerializableValue(@NotNull kotlinx.serialization.d dVar) {
        return super.decodeNullableSerializableValue(dVar);
    }

    @Override // kotlinx.serialization.json.internal.AbstractJsonTreeDecoder, kotlinx.serialization.internal.e1, kotlinx.serialization.internal.g2, kotlinx.serialization.encoding.CompositeDecoder
    public /* bridge */ /* synthetic */ boolean decodeSequentially() {
        return super.decodeSequentially();
    }

    @Override // kotlinx.serialization.json.internal.AbstractJsonTreeDecoder
    @NotNull
    public JsonArray getValue() {
        return this.f79606h;
    }

    @Override // kotlinx.serialization.internal.e1
    protected String l(SerialDescriptor descriptor, int i10) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return String.valueOf(i10);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlinx.serialization.json.internal.AbstractJsonTreeDecoder
    public JsonElement p(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        return getValue().get(Integer.parseInt(tag));
    }
}
