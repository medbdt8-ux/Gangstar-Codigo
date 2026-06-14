package app.cash.zipline.internal;

import java.util.Map;
import kotlin.collections.o0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class SignaturePayloadKt {
    @NotNull
    public static final JsonElement signaturePayload(@NotNull JsonElement manifest) {
        Intrinsics.checkNotNullParameter(manifest, "manifest");
        Map mutableMap = o0.toMutableMap(JsonElementKt.getJsonObject(manifest));
        mutableMap.remove("unsigned");
        return new JsonObject(mutableMap);
    }

    @NotNull
    public static final String signaturePayload(@NotNull String manifestJson) {
        Intrinsics.checkNotNullParameter(manifestJson, "manifestJson");
        Json.a aVar = Json.f79449d;
        return aVar.encodeToString(JsonElement.Companion.serializer(), signaturePayload(aVar.parseToJsonElement(manifestJson)));
    }
}
