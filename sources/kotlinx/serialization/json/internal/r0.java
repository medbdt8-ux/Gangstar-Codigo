package kotlinx.serialization.json.internal;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
final class r0 extends n0 {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final JsonObject f79610l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final List f79611m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final int f79612n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f79613o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(@NotNull Json json, @NotNull JsonObject value) {
        super(json, value, null, null, 12, null);
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(value, "value");
        this.f79610l = value;
        List list = kotlin.collections.b0.toList(getValue().keySet());
        this.f79611m = list;
        this.f79612n = list.size() * 2;
        this.f79613o = -1;
    }

    @Override // kotlinx.serialization.json.internal.n0, kotlinx.serialization.json.internal.AbstractJsonTreeDecoder, kotlinx.serialization.internal.e1, kotlinx.serialization.internal.g2, kotlinx.serialization.encoding.CompositeDecoder
    public /* bridge */ /* synthetic */ int decodeCollectionSize(@NotNull SerialDescriptor serialDescriptor) {
        return super.decodeCollectionSize(serialDescriptor);
    }

    @Override // kotlinx.serialization.json.internal.n0, kotlinx.serialization.json.internal.AbstractJsonTreeDecoder, kotlinx.serialization.internal.e1, kotlinx.serialization.internal.g2, kotlinx.serialization.encoding.CompositeDecoder
    public int decodeElementIndex(@NotNull SerialDescriptor descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        int i10 = this.f79613o;
        if (i10 >= this.f79612n - 1) {
            return -1;
        }
        int i11 = i10 + 1;
        this.f79613o = i11;
        return i11;
    }

    @Override // kotlinx.serialization.json.internal.n0, kotlinx.serialization.json.internal.AbstractJsonTreeDecoder, kotlinx.serialization.internal.e1, kotlinx.serialization.internal.g2, kotlinx.serialization.encoding.Decoder
    @Nullable
    public /* bridge */ /* synthetic */ Object decodeNullableSerializableValue(@NotNull kotlinx.serialization.d dVar) {
        return super.decodeNullableSerializableValue(dVar);
    }

    @Override // kotlinx.serialization.json.internal.n0, kotlinx.serialization.json.internal.AbstractJsonTreeDecoder, kotlinx.serialization.internal.e1, kotlinx.serialization.internal.g2, kotlinx.serialization.encoding.CompositeDecoder
    public /* bridge */ /* synthetic */ boolean decodeSequentially() {
        return super.decodeSequentially();
    }

    @Override // kotlinx.serialization.json.internal.n0, kotlinx.serialization.json.internal.AbstractJsonTreeDecoder, kotlinx.serialization.internal.g2, kotlinx.serialization.encoding.CompositeDecoder
    public void endStructure(@NotNull SerialDescriptor descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
    }

    @Override // kotlinx.serialization.json.internal.n0, kotlinx.serialization.internal.e1
    protected String l(SerialDescriptor descriptor, int i10) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return (String) this.f79611m.get(i10 / 2);
    }

    @Override // kotlinx.serialization.json.internal.n0, kotlinx.serialization.json.internal.AbstractJsonTreeDecoder
    protected JsonElement p(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        return this.f79613o % 2 == 0 ? JsonElementKt.JsonPrimitive(tag) : (JsonElement) kotlin.collections.o0.getValue(getValue(), tag);
    }

    @Override // kotlinx.serialization.json.internal.n0, kotlinx.serialization.json.internal.AbstractJsonTreeDecoder
    @NotNull
    public JsonObject getValue() {
        return this.f79610l;
    }
}
