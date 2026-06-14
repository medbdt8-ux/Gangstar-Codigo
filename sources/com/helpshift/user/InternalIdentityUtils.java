package com.helpshift.user;

import com.helpshift.log.HSLogger;
import com.helpshift.util.JsonUtils;
import com.helpshift.util.Utils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
class InternalIdentityUtils {
    private static boolean a(JSONObject jSONObject) {
        return (jSONObject.opt("identifier") instanceof String) && (jSONObject.opt("value") instanceof String);
    }

    protected static List b(String str) {
        JSONArray jSONArray;
        int i10;
        ArrayList arrayList = new ArrayList();
        try {
            jSONArray = !Utils.isEmpty(str) ? new JSONArray(str) : new JSONArray();
        } catch (Exception e10) {
            HSLogger.e("InternalIdentityUtils", "Error in getting identity from Json Array String", e10);
        }
        for (i10 = 0; i10 < jSONArray.length(); i10++) {
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i10);
            if (!f(jSONObjectOptJSONObject)) {
                HSLogger.d("InternalIdentityUtils", "identity object is invalid");
                return arrayList;
            }
            String str2 = (String) jSONObjectOptJSONObject.remove("identifier");
            String str3 = (String) jSONObjectOptJSONObject.remove("value");
            JSONObject jSONObject = (JSONObject) jSONObjectOptJSONObject.remove("metadata");
            arrayList.add(new e(str2, str3, JsonUtils.jsonStringToStringMap(jSONObject != null ? jSONObject.toString() : "")));
            return arrayList;
        }
        return arrayList;
    }

    private static boolean c(JSONObject jSONObject) {
        return jSONObject.has("identifier") && jSONObject.has("value");
    }

    private static boolean d(JSONObject jSONObject) {
        if (!jSONObject.has("metadata")) {
            return true;
        }
        Object objOpt = jSONObject.opt("metadata");
        if (objOpt instanceof JSONObject) {
            return e((JSONObject) objOpt);
        }
        return false;
    }

    private static boolean e(JSONObject jSONObject) {
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            if (!(jSONObject.opt(itKeys.next()) instanceof String)) {
                return false;
            }
        }
        return true;
    }

    private static boolean f(JSONObject jSONObject) {
        int length;
        if (JsonUtils.isEmpty(jSONObject) || !c(jSONObject) || (length = jSONObject.length()) >= 4) {
            return false;
        }
        if ((length != 3 || jSONObject.has("metadata")) && a(jSONObject)) {
            return d(jSONObject);
        }
        return false;
    }

    public static Map<String, String> getFlattenedIdentity(e eVar) {
        HashMap map = new HashMap();
        map.put(eVar.f31221a, eVar.f31222b);
        map.putAll(eVar.f31223c);
        return map;
    }

    public static JSONArray getHashForIdentities(List<e> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<e> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(String.valueOf(getFlattenedIdentity(it.next()).hashCode()));
        }
        return JsonUtils.jsonArrayFromList(arrayList);
    }

    public static boolean isIdentifierPresent(List<e> list, String str) {
        if (Utils.isEmpty(list)) {
            return false;
        }
        Iterator<e> it = list.iterator();
        while (it.hasNext()) {
            if (str.equals(it.next().f31221a)) {
                return true;
            }
        }
        return false;
    }
}
