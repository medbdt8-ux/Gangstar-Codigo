package io.odeeo.internal.z1;

import com.google.gson.JsonArray;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.j;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class e implements JsonDeserializer<d> {
    public final String a(JsonObject jsonObject, String str, String str2) {
        JsonElement jsonElementA = a(jsonObject, str);
        if (jsonElementA == null) {
            return str2;
        }
        String asString = (jsonElementA.isJsonPrimitive() && jsonElementA.getAsJsonPrimitive().isString()) ? jsonElementA.getAsString() : (jsonElementA.isJsonPrimitive() && jsonElementA.getAsJsonPrimitive().isNumber()) ? jsonElementA.getAsNumber().toString() : str2;
        return asString == null ? str2 : asString;
    }

    public final String b(JsonObject jsonObject, String str, String str2) {
        JsonElement jsonElementA = a(jsonObject, str);
        if (jsonElementA == null) {
            return str2;
        }
        String asString = (jsonElementA.isJsonPrimitive() && jsonElementA.getAsJsonPrimitive().isString()) ? jsonElementA.getAsString() : (jsonElementA.isJsonPrimitive() && jsonElementA.getAsJsonPrimitive().isNumber()) ? jsonElementA.getAsNumber().toString() : str2;
        return asString == null ? str2 : asString;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.gson.JsonDeserializer
    @NotNull
    public d deserialize(@Nullable JsonElement jsonElement, @Nullable Type type, @NotNull JsonDeserializationContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (jsonElement == null || !jsonElement.isJsonObject()) {
            return new d(null, 0.0d, null, null, null, null, null, null, null, null, null, null, null, 0.0f, 16383, null);
        }
        JsonObject obj = jsonElement.getAsJsonObject();
        d dVar = new d(null, 0.0d, null, null, null, null, null, null, null, null, null, null, null, 0.0f, 16383, null);
        Intrinsics.checkNotNullExpressionValue(obj, "obj");
        return new d(b(obj, "payload", dVar.getPayload()), a(obj, "cpm", dVar.getCpm()), b(obj, "adm", dVar.getAdm()), b(obj, "media_file", dVar.getMediaFile()), b(obj, "companion_html_resource", dVar.getCompanionHtmlResource()), b(obj, "companion_static_resource", dVar.getCompanionStaticResource()), a(obj, "impression_tracking", c.class, context, dVar.getImpressionTracking()), a(obj, "click_tracking", c.class, context, dVar.getClickTracking()), a(obj, "tracking_events", c.class, context, dVar.getTrackingEvents()), a(obj, "ad_verifications", a.class, context, dVar.getAdVerifications()), b(obj, "click_through", dVar.getClickThrough()), a(obj, "reward_granted_callback_url", dVar.getRewardGrantedCallbackUrl()), a(obj, "reward_rejected_callback_url", dVar.getRewardRejectedCallbackUrl()), a(obj, "media_file_speed", dVar.getMediaFileSpeed()));
    }

    public final double a(JsonObject jsonObject, String str, double d10) {
        JsonElement jsonElementA = a(jsonObject, str);
        if (jsonElementA == null) {
            return d10;
        }
        if (jsonElementA.isJsonPrimitive() && jsonElementA.getAsJsonPrimitive().isNumber()) {
            return jsonElementA.getAsDouble();
        }
        if (!jsonElementA.isJsonPrimitive() || !jsonElementA.getAsJsonPrimitive().isString()) {
            return d10;
        }
        String asString = jsonElementA.getAsString();
        Intrinsics.checkNotNullExpressionValue(asString, "el.asString");
        Double doubleOrNull = j.toDoubleOrNull(asString);
        return doubleOrNull == null ? d10 : doubleOrNull.doubleValue();
    }

    public final float a(JsonObject jsonObject, String str, float f10) {
        JsonElement jsonElementA = a(jsonObject, str);
        if (jsonElementA == null) {
            return f10;
        }
        if (jsonElementA.isJsonPrimitive() && jsonElementA.getAsJsonPrimitive().isNumber()) {
            return jsonElementA.getAsFloat();
        }
        if (!jsonElementA.isJsonPrimitive() || !jsonElementA.getAsJsonPrimitive().isString()) {
            return f10;
        }
        String asString = jsonElementA.getAsString();
        Intrinsics.checkNotNullExpressionValue(asString, "el.asString");
        Float floatOrNull = j.toFloatOrNull(asString);
        return floatOrNull == null ? f10 : floatOrNull.floatValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <T> List<T> a(JsonObject jsonObject, String str, Class<T> cls, JsonDeserializationContext jsonDeserializationContext, List<? extends T> list) {
        Object objDeserialize;
        JsonElement jsonElementA = a(jsonObject, str);
        if (jsonElementA == null || !jsonElementA.isJsonArray()) {
            return list;
        }
        JsonArray asJsonArray = jsonElementA.getAsJsonArray();
        Intrinsics.checkNotNullExpressionValue(asJsonArray, "el.asJsonArray");
        ArrayList arrayList = new ArrayList();
        Iterator<JsonElement> it = asJsonArray.iterator();
        while (it.hasNext()) {
            try {
                objDeserialize = jsonDeserializationContext.deserialize(it.next(), cls);
            } catch (Exception unused) {
                objDeserialize = null;
            }
            if (objDeserialize != null) {
                arrayList.add(objDeserialize);
            }
        }
        return arrayList;
    }

    public final JsonElement a(JsonObject jsonObject, String str) {
        JsonElement jsonElement = jsonObject.get(str);
        if (jsonElement == null || jsonElement.isJsonNull()) {
            return null;
        }
        return jsonElement;
    }
}
