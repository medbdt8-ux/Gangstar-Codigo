package com.helpshift.proactive;

import com.helpshift.log.HSLogger;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class ProactiveConfigMerge {
    private static JSONArray a(JSONArray jSONArray, JSONArray jSONArray2) {
        HashSet hashSet = new HashSet();
        for (int i10 = 0; i10 < jSONArray2.length(); i10++) {
            hashSet.add(jSONArray2.get(i10));
        }
        for (int i11 = 0; i11 < jSONArray.length(); i11++) {
            hashSet.add(jSONArray.get(i11));
        }
        return new JSONArray((Collection) hashSet);
    }

    private static JSONObject b(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            if (!jSONObject2.has(next)) {
                jSONObject2.put(next, jSONObject.get(next));
            }
        }
        return jSONObject2;
    }

    public static JSONObject mergeProactiveConfig(JSONObject jSONObject, JSONObject jSONObject2) {
        try {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Object obj = jSONObject.get(next);
                if (jSONObject2.has(next)) {
                    Object obj2 = jSONObject2.get(next);
                    if ((obj instanceof JSONArray) && (obj2 instanceof JSONArray)) {
                        jSONObject2.put(next, a((JSONArray) obj, (JSONArray) obj2));
                    } else if ((obj instanceof JSONObject) && (obj2 instanceof JSONObject)) {
                        jSONObject2.put(next, b((JSONObject) obj, (JSONObject) obj2));
                    }
                } else {
                    jSONObject2.put(next, obj);
                }
            }
        } catch (Exception e10) {
            HSLogger.e("ProactivConfigMerge", "Proactive Config merge failed", e10);
        }
        return jSONObject2;
    }
}
