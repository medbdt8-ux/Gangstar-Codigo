package kotlinx.serialization.json.internal;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
final class q0 extends b {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final ArrayList f79609g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(@NotNull Json json, @NotNull oc.l nodeConsumer) {
        super(json, nodeConsumer, null);
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(nodeConsumer, "nodeConsumer");
        this.f79609g = new ArrayList();
    }

    @Override // kotlinx.serialization.json.internal.b, kotlinx.serialization.internal.f1, kotlinx.serialization.internal.h2, kotlinx.serialization.encoding.Encoder
    @NotNull
    public /* bridge */ /* synthetic */ CompositeEncoder beginCollection(@NotNull SerialDescriptor serialDescriptor, int i10) {
        return super.beginCollection(serialDescriptor, i10);
    }

    @Override // kotlinx.serialization.json.internal.b, kotlinx.serialization.internal.f1, kotlinx.serialization.internal.h2, kotlinx.serialization.encoding.Encoder
    public /* bridge */ /* synthetic */ void encodeNullableSerializableValue(@NotNull kotlinx.serialization.o oVar, @Nullable Object obj) {
        super.encodeNullableSerializableValue(oVar, obj);
    }

    @Override // kotlinx.serialization.json.internal.b
    @NotNull
    public JsonElement getCurrent() {
        return new JsonArray(this.f79609g);
    }

    @Override // kotlinx.serialization.json.internal.b, kotlinx.serialization.internal.f1
    protected String i(SerialDescriptor descriptor, int i10) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return String.valueOf(i10);
    }

    @Override // kotlinx.serialization.json.internal.b
    public void putElement(@NotNull String key, @NotNull JsonElement element) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(element, "element");
        this.f79609g.add(Integer.parseInt(key), element);
    }
}
