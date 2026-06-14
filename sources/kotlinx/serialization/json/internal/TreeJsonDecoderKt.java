package kotlinx.serialization.json.internal;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class TreeJsonDecoderKt {
    public static final <T> T readJson(@NotNull Json json, @NotNull JsonElement element, @NotNull kotlinx.serialization.d deserializer) {
        Decoder i0Var;
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(element, "element");
        Intrinsics.checkNotNullParameter(deserializer, "deserializer");
        if (element instanceof JsonObject) {
            i0Var = new n0(json, (JsonObject) element, null, null, 12, null);
        } else if (element instanceof JsonArray) {
            i0Var = new p0(json, (JsonArray) element);
        } else {
            if (!(element instanceof kotlinx.serialization.json.n) && !Intrinsics.areEqual(element, JsonNull.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
            i0Var = new i0(json, (JsonPrimitive) element, null, 4, null);
        }
        return (T) i0Var.decodeSerializableValue(deserializer);
    }

    public static final <T> T readPolymorphicJson(@NotNull Json json, @NotNull String discriminator, @NotNull JsonObject element, @NotNull kotlinx.serialization.d deserializer) {
        Intrinsics.checkNotNullParameter(json, "<this>");
        Intrinsics.checkNotNullParameter(discriminator, "discriminator");
        Intrinsics.checkNotNullParameter(element, "element");
        Intrinsics.checkNotNullParameter(deserializer, "deserializer");
        return (T) new n0(json, element, discriminator, deserializer.getDescriptor()).decodeSerializableValue(deserializer);
    }
}
