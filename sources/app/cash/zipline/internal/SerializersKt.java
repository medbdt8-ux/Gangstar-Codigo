package app.cash.zipline.internal;

import app.cash.zipline.ZiplineManifest;
import kotlin.jvm.internal.Intrinsics;
import kotlin.m;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonKt;
import oc.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class SerializersKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Json f4696a = JsonKt.Json$default(null, new l() { // from class: app.cash.zipline.internal.f
        @Override // oc.l
        public final Object invoke(Object obj) {
            return SerializersKt.b((JsonBuilder) obj);
        }
    }, 1, null);

    /* JADX INFO: Access modifiers changed from: private */
    public static final m b(JsonBuilder Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.setIgnoreUnknownKeys(true);
        Json.setEncodeDefaults(true);
        return m.f77947a;
    }

    @NotNull
    public static final ZiplineManifest decodeToManifest(@NotNull JsonElement jsonElement) {
        Intrinsics.checkNotNullParameter(jsonElement, "<this>");
        Json json = f4696a;
        json.getSerializersModule();
        return (ZiplineManifest) json.decodeFromJsonElement(ZiplineManifest.Companion.serializer(), jsonElement);
    }

    @NotNull
    public static final Json getJsonForManifest() {
        return f4696a;
    }
}
