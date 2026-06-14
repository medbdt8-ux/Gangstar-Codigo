package app.cash.zipline.internal;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.json.Json;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class JsonEngineKt {
    public static final <T> T decodeFromStringFast(@NotNull Json json, @NotNull KSerializer deserializer, @NotNull String string) {
        Intrinsics.checkNotNullParameter(json, "<this>");
        Intrinsics.checkNotNullParameter(deserializer, "deserializer");
        Intrinsics.checkNotNullParameter(string, "string");
        return (T) json.decodeFromString(deserializer, string);
    }

    @NotNull
    public static final <T> String encodeToStringFast(@NotNull Json json, @NotNull KSerializer serializer, T t10) {
        Intrinsics.checkNotNullParameter(json, "<this>");
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        return json.encodeToString(serializer, t10);
    }
}
