package com.helpshift.user;

import com.facebook.AuthenticationTokenClaims;
import com.helpshift.log.HSLogger;
import com.helpshift.util.JsonUtils;
import com.helpshift.util.Utils;
import com.helpshift.util.ValuePair;
import d4.y;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public abstract class d {
    static void a(c cVar, o4.a aVar, String str, y yVar) {
        if ((cVar instanceof b) || !(cVar instanceof t)) {
            HSLogger.d("IdentityValidationUtils", "API call not allowed for user type other than Identity user");
            return;
        }
        if (!Utils.isJWTValid(str, aVar)) {
            HSLogger.d("IdentityValidationUtils", "Bad identity token.Can't add user identities");
            yVar.sendEvent("identityTokenInvalid", null);
            return;
        }
        t tVar = (t) cVar;
        if (Utils.getSignatureFromJwtToken(str).equals(tVar.getSignature())) {
            HSLogger.d("IdentityValidationUtils", "Skipping call since current user has same identities");
            return;
        }
        JSONObject jsonObjectFromJwt = Utils.getJsonObjectFromJwt(aVar, str);
        if (JsonUtils.isEmpty(jsonObjectFromJwt)) {
            HSLogger.d("IdentityValidationUtils", "Empty json object in token");
            yVar.sendEvent("identityTokenInvalid", null);
            return;
        }
        if (jsonObjectFromJwt.optLong(AuthenticationTokenClaims.JSON_KEY_IAT, 0L) == 0) {
            HSLogger.d("IdentityValidationUtils", "iat is mandatory in token");
            yVar.sendEvent("iatIsMandatory", null);
        } else if (tVar.n().size() > 1000) {
            HSLogger.d("IdentityValidationUtils", "UnSync storage limit for identities exceeded");
        } else if (f(jsonObjectFromJwt, yVar)) {
            tVar.j(str);
        } else {
            HSLogger.d("IdentityValidationUtils", "Invalid Data.Failing addUserIdentities call");
        }
    }

    private static Map b(List list) {
        HashMap map = new HashMap();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ValuePair valuePair = (ValuePair) it.next();
            map.put((String) valuePair.f31284a, (String) valuePair.f31285b);
        }
        return map;
    }

    static List c(JSONObject jSONObject) {
        ArrayList arrayList = new ArrayList();
        try {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("identities");
            return JsonUtils.isEmpty(jSONArrayOptJSONArray) ? arrayList : InternalIdentityUtils.b(jSONArrayOptJSONArray.toString());
        } catch (Exception e10) {
            HSLogger.e("IdentityValidationUtils", "Error in getting identities fromm  JWT json object", e10);
            return arrayList;
        }
    }

    static boolean d(Map map, Map map2) {
        Boolean bool = Boolean.FALSE;
        boolean zBooleanValue = ((Boolean) Utils.getOrDefault(map2, "full_privacy_enabled", bool)).booleanValue();
        boolean zBooleanValue2 = ((Boolean) Utils.getOrDefault(map, "full_privacy_enabled", bool)).booleanValue();
        String str = (String) Utils.getOrDefault(map2, "identitiesSignature", "");
        String str2 = (String) Utils.getOrDefault(map, "identitiesSignature", "");
        String str3 = (String) Utils.getOrDefault(map2, "identities_hash_list", "");
        String str4 = (String) Utils.getOrDefault(map, "identities_hash_list", "");
        if (zBooleanValue != zBooleanValue2 || !str.equals(str2)) {
            return false;
        }
        List listListFromJsonArrayString = JsonUtils.listFromJsonArrayString(str3);
        Iterator it = JsonUtils.listFromJsonArrayString(str4).iterator();
        while (it.hasNext()) {
            if (!listListFromJsonArrayString.contains((String) it.next())) {
                return false;
            }
        }
        return true;
    }

    private static boolean e(List list) {
        return list.isEmpty() || InternalIdentityUtils.isIdentifierPresent(list, "uid") || InternalIdentityUtils.isIdentifierPresent(list, "email");
    }

    private static boolean f(JSONObject jSONObject, y yVar) {
        List listC = c(jSONObject);
        if (Utils.isEmpty(listC)) {
            HSLogger.d("IdentityValidationUtils", "Identity data is empty or invalid");
            yVar.sendEvent("identityTokenInvalid", null);
            return false;
        }
        if (listC.size() > 100) {
            HSLogger.d("IdentityValidationUtils", "Identity data exceeds limit");
            yVar.sendEvent("identityDataLimitExceeded", null);
            return false;
        }
        ArrayList arrayList = new ArrayList(i(listC));
        if (arrayList.isEmpty()) {
            return true;
        }
        HSLogger.d("IdentityValidationUtils", "Identity data contains invalid data");
        IdentityAttributesUtil.sendUserIdentityAttributeFailureEvent("identityDataInvalid", arrayList, yVar);
        return false;
    }

    static ValuePair g(List list, boolean z10) {
        if (list == null) {
            HSLogger.d("IdentityValidationUtils", "Identity data is empty or contains null entries");
            return ValuePair.from("identitiesDataInvalid", null);
        }
        if (list.size() > 100) {
            HSLogger.d("IdentityValidationUtils", "Identity data exceeded limit");
            return ValuePair.from("identitiesSizeLimitExceeded", null);
        }
        List listI = i(list);
        if (!listI.isEmpty()) {
            return ValuePair.from("identitiesDataInvalid", b(listI));
        }
        if (list.isEmpty() || z10 || e(list)) {
            return null;
        }
        return ValuePair.from("uidOrEmailIsMandatory", null);
    }

    private static String h(e eVar) {
        return (Utils.isEmpty(eVar.f31221a) || Utils.isEmpty(eVar.f31222b)) ? "emptyData" : eVar.f31221a.length() > 1000 ? "exceededKeyLengthLimit" : eVar.f31222b.length() > 10000 ? "exceededValueLengthLimit" : j(eVar.f31223c);
    }

    private static List i(List list) {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < list.size(); i10++) {
            e eVar = (e) list.get(i10);
            String strH = h(eVar);
            if (!Utils.isEmpty(strH)) {
                arrayList.add(ValuePair.from(eVar.f31221a, strH));
            }
        }
        return arrayList;
    }

    private static String j(Map map) {
        if (map.size() > 100) {
            return "metadataExceededCountLimit";
        }
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getValue();
            String str2 = (String) entry.getKey();
            if (Utils.isEmpty(str2) || str == null) {
                return "metadataEmptyKeyOrValue";
            }
            if (str2.length() > 1000) {
                return "metadataExceededKeyLengthLimit";
            }
            if (str.length() > 10000) {
                return "metadataExceededValueLengthLimit";
            }
        }
        return "";
    }

    static ValuePair k(Map map) {
        ArrayList arrayList = new ArrayList();
        map.remove(null);
        map.remove("");
        if (map.size() > 100) {
            HSLogger.d("IdentityValidationUtils", "Login Config exceeded limit");
            return ValuePair.from("loginConfigSizeLimitExceeded", null);
        }
        for (Map.Entry entry : map.entrySet()) {
            Object value = entry.getValue();
            String str = (String) entry.getKey();
            if (value == null) {
                arrayList.add(ValuePair.from(str, "emptyData"));
            } else if (str.length() > 1000) {
                arrayList.add(ValuePair.from(str, "exceededKeyLengthLimit"));
            } else if (!(value instanceof Number) && !(value instanceof Boolean) && !(value instanceof String)) {
                arrayList.add(ValuePair.from(str, "invalidValueType"));
            } else if ((value instanceof String) && ((String) value).length() > 10000) {
                arrayList.add(ValuePair.from(str, "exceededValueLengthLimit"));
            }
        }
        if (Utils.isEmpty(arrayList)) {
            return null;
        }
        return ValuePair.from("loginConfigInvalid", b(arrayList));
    }
}
