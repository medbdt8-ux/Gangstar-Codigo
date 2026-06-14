package kotlinx.serialization.json.internal;

import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonArraySerializer;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectSerializer;
import kotlinx.serialization.json.JsonPrimitive;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
final class s0 extends o0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f79614h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f79615i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0(@NotNull Json json, @NotNull oc.l nodeConsumer) {
        super(json, nodeConsumer);
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(nodeConsumer, "nodeConsumer");
        this.f79615i = true;
    }

    @Override // kotlinx.serialization.json.internal.o0, kotlinx.serialization.json.internal.b, kotlinx.serialization.internal.f1, kotlinx.serialization.internal.h2, kotlinx.serialization.encoding.Encoder
    @NotNull
    public /* bridge */ /* synthetic */ CompositeEncoder beginCollection(@NotNull SerialDescriptor serialDescriptor, int i10) {
        return super.beginCollection(serialDescriptor, i10);
    }

    @Override // kotlinx.serialization.json.internal.o0, kotlinx.serialization.json.internal.b, kotlinx.serialization.internal.f1, kotlinx.serialization.internal.h2, kotlinx.serialization.encoding.Encoder
    public /* bridge */ /* synthetic */ void encodeNullableSerializableValue(@NotNull kotlinx.serialization.o oVar, @Nullable Object obj) {
        super.encodeNullableSerializableValue(oVar, obj);
    }

    @Override // kotlinx.serialization.json.internal.o0, kotlinx.serialization.json.internal.b
    @NotNull
    public JsonElement getCurrent() {
        return new JsonObject(D());
    }

    @Override // kotlinx.serialization.json.internal.o0, kotlinx.serialization.json.internal.b
    public void putElement(@NotNull String key, @NotNull JsonElement element) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(element, "element");
        if (!this.f79615i) {
            Map mapD = D();
            String str = this.f79614h;
            if (str == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tag");
                str = null;
            }
            mapD.put(str, element);
            this.f79615i = true;
            return;
        }
        if (element instanceof JsonPrimitive) {
            this.f79614h = ((JsonPrimitive) element).getContent();
            this.f79615i = false;
        } else {
            if (element instanceof JsonObject) {
                throw JsonExceptionsKt.InvalidKeyKindException(JsonObjectSerializer.f79501a.getDescriptor());
            }
            if (!(element instanceof JsonArray)) {
                throw new NoWhenBranchMatchedException();
            }
            throw JsonExceptionsKt.InvalidKeyKindException(JsonArraySerializer.f79454a.getDescriptor());
        }
    }
}
