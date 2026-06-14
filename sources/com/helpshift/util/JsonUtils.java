package com.helpshift.util;

import com.helpshift.log.HSLogger;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class JsonUtils {
    private static Object a(Object obj) {
        if (obj == JSONObject.NULL) {
            return null;
        }
        return obj instanceof JSONObject ? toMap((JSONObject) obj) : obj instanceof JSONArray ? toList((JSONArray) obj) : obj;
    }

    public static boolean isEmpty(JSONArray jSONArray) {
        return jSONArray == null || jSONArray.length() == 0;
    }

    public static boolean isValidJsonString(String str) {
        try {
            try {
                new JSONObject(str);
                return true;
            } catch (Exception unused) {
                return false;
            }
        } catch (Exception unused2) {
            new JSONArray(str);
            return true;
        }
    }

    public static <T> JSONArray jsonArrayFromList(List<T> list) {
        try {
            return new JSONArray((Collection) list);
        } catch (Exception e10) {
            HSLogger.e("JsonUtils", "Error in getting json array from list", e10);
            return new JSONArray();
        }
    }

    public static Map<String, Object> jsonStringToMap(String str) {
        if (Utils.isEmpty(str) || !isValidJsonString(str)) {
            return new HashMap();
        }
        try {
            return toMap(new JSONObject(str));
        } catch (JSONException e10) {
            HSLogger.e("JsonUtils", "Error in creating map from string json", e10);
            return new HashMap();
        }
    }

    public static Map<String, String> jsonStringToStringMap(String str) {
        if (Utils.isEmpty(str) || !isValidJsonString(str)) {
            return new HashMap();
        }
        try {
            HashMap map = new HashMap();
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                map.put(next, jSONObject.getString(next));
            }
            return map;
        } catch (Exception e10) {
            HSLogger.e("JsonUtils", "Error in creating map from string json", e10);
            return new HashMap();
        }
    }

    public static <T> List<T> listFromJsonArrayString(String str) {
        ArrayList arrayList = new ArrayList();
        try {
            return Utils.isEmpty(str) ? arrayList : (List<T>) toList(new JSONArray(str));
        } catch (Exception e10) {
            HSLogger.e("JsonUtils", "Error in getting list for JsonArray string", e10);
            return arrayList;
        }
    }

    public static JSONArray listOfMapToJSONArray(List<Map<String, String>> list) {
        return (list == null || list.size() == 0) ? new JSONArray() : new JSONArray((Collection) list);
    }

    public static <K, V> String mapToJsonString(Map<K, V> map) {
        return map != null ? new JSONObject(map).toString() : "";
    }

    public static Map<String, Object> parseConfigDictionary(String str) throws JSONException {
        return toMap(new JSONObject(str));
    }

    public static List<Object> toList(JSONArray jSONArray) throws JSONException {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            arrayList.add(a(jSONArray.get(i10)));
        }
        return arrayList;
    }

    public static HashMap<String, Object> toMap(JSONObject jSONObject) throws JSONException {
        HashMap<String, Object> map = new HashMap<>();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            map.put(next, a(jSONObject.get(next)));
        }
        return map;
    }

    public static boolean isEmpty(JSONObject jSONObject) {
        return jSONObject == null || jSONObject.length() == 0;
    }
}
