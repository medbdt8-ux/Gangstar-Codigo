package com.ironsource;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.ld, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public final class C3589ld {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final a f37598b = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final String f37599c = "placements";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static final String f37600d = "placementName";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private final JSONArray f37601a;

    /* JADX INFO: renamed from: com.ironsource.ld$a */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        private a() {
        }
    }

    public C3589ld(@NotNull JSONObject configuration) {
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        this.f37601a = configuration.optJSONArray(f37599c);
    }

    @NotNull
    public final <T> Map<String, T> a(@NotNull oc.l valueExtractor) throws JSONException {
        Intrinsics.checkNotNullParameter(valueExtractor, "valueExtractor");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        JSONArray jSONArray = this.f37601a;
        if (jSONArray != null) {
            int length = jSONArray.length();
            for (int i10 = 0; i10 < length; i10++) {
                JSONObject jsonObject = jSONArray.getJSONObject(i10);
                String key = jsonObject.optString("placementName");
                Intrinsics.checkNotNullExpressionValue(jsonObject, "jsonObject");
                Object objInvoke = valueExtractor.invoke(jsonObject);
                Intrinsics.checkNotNullExpressionValue(key, "key");
                linkedHashMap.put(key, objInvoke);
            }
        }
        return linkedHashMap;
    }
}
