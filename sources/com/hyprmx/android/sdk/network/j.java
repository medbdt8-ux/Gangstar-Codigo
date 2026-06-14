package com.hyprmx.android.sdk.network;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public abstract class j {
    public static final void a(JSONObject jSONObject, Map map) throws JSONException {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        Intrinsics.checkNotNullParameter("headers", "key");
        Intrinsics.checkNotNullParameter(map, "map");
        JSONObject jSONObject2 = new JSONObject();
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            if (str == null) {
                str = "";
            }
            jSONObject2.put(str, b0.joinToString$default((Iterable) entry.getValue(), null, null, null, 0, null, null, 63, null));
        }
        jSONObject.put("headers", jSONObject2);
    }

    public static final a a(String str) throws JSONException {
        Intrinsics.checkNotNullParameter(str, "<this>");
        JSONObject jSONObject = new JSONObject(str);
        boolean z10 = jSONObject.getBoolean("followRedirect");
        int i10 = jSONObject.getInt("readTimeout");
        int i11 = jSONObject.getInt("connectionTimeout");
        JSONObject jSONObject2 = jSONObject.getJSONObject("headers");
        HashMap map = new HashMap();
        Iterator<String> itKeys = jSONObject2.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "headers.keys()");
        while (itKeys.hasNext()) {
            String it = itKeys.next();
            Intrinsics.checkNotNullExpressionValue(it, "it");
            String string = jSONObject2.getString(it);
            Intrinsics.checkNotNullExpressionValue(string, "headers.getString(it)");
            map.put(it, string);
        }
        return new a(z10, i10, i11, map);
    }
}
