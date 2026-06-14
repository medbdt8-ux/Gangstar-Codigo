package com.helpshift.user;

import androidx.annotation.NonNull;
import com.helpshift.log.HSLogger;
import com.helpshift.util.JsonUtils;
import com.helpshift.util.Utils;
import com.helpshift.util.ValuePair;
import d4.y;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes7.dex */
public class IdentityAttributesUtil {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final List f31219a = new ArrayList(Arrays.asList("app_version", "sdk_version", "os_version", "device_model", "push_token"));

    static void a(Map map) {
        if (Utils.isEmpty(map)) {
            return;
        }
        try {
            for (Map.Entry entry : map.entrySet()) {
                Object value = entry.getValue();
                if (value != null) {
                    if (value instanceof Map) {
                        for (Map.Entry entry2 : ((Map) value).entrySet()) {
                            entry2.setValue(String.valueOf(entry2.getValue()));
                        }
                    } else if (!(value instanceof List)) {
                        entry.setValue(String.valueOf(value));
                    }
                }
            }
        } catch (Exception e10) {
            HSLogger.e("IdentityAttributesManager", "Error transforming map values to a string.", e10);
        }
    }

    private static void b(Map map) {
        map.remove("");
        map.remove(null);
    }

    static List c(JSONArray jSONArray, String str) {
        ArrayList arrayList = new ArrayList();
        if (JsonUtils.isEmpty(jSONArray)) {
            return arrayList;
        }
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            try {
                arrayList.add(ValuePair.from(jSONArray.getString(i10), str));
            } catch (Exception e10) {
                HSLogger.e("IdentityAttributesManager", "Error converting json array to list of valuepairs", e10);
            }
        }
        return arrayList;
    }

    public static void collectAndStoreSDKCollectibleAttributes(c cVar, o4.a aVar, r4.c cVar2, y yVar) {
        if (cVar instanceof t) {
            HashMap map = new HashMap();
            map.put("app_version", aVar.getAppVersion());
            map.put("sdk_version", aVar.getSDKVersion());
            map.put("os_version", aVar.getOSVersion());
            map.put("device_model", aVar.getDeviceModel());
            if (Utils.isNotEmpty(cVar2.getCurrentPushToken())) {
                map.put("push_token", cVar2.getCurrentPushToken());
            }
            updateAppAttributes(cVar, map, yVar);
        }
    }

    private static String d(Object obj) {
        try {
            List list = (List) obj;
            if (list.size() > 100) {
                return "exceededCountLimit";
            }
            list.removeAll(Arrays.asList("", null));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((String) it.next()).length() > 10000) {
                    return "exceededValueLengthLimit";
                }
            }
            return "";
        } catch (Exception e10) {
            HSLogger.e("IdentityAttributesManager", "Incorrect type of List in attributes", e10);
            return "invalidValueType";
        }
    }

    private static String e(Object obj) {
        try {
            Map map = (Map) obj;
            if (map.size() > 100) {
                return "exceededCountLimit";
            }
            map.remove("");
            map.remove(null);
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                Object value = entry.getValue();
                if (str.length() > 1000) {
                    return "exceededKeyLengthLimit";
                }
                if ((value instanceof String) && ((String) value).length() > 100000) {
                    return "exceededValueLengthLimit";
                }
                if (!(value instanceof String) && !(value instanceof Boolean) && !(value instanceof Number)) {
                    return "invalidValueType";
                }
            }
            return "";
        } catch (Exception e10) {
            HSLogger.e("IdentityAttributesManager", "Incorrect type of Map in attributes", e10);
            return "invalidValueType";
        }
    }

    static List f(Map map) {
        b(map);
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            if (str.length() > 1000) {
                arrayList.add(ValuePair.from(str, "exceededKeyLengthLimit"));
            } else {
                String strH = h(value);
                if (Utils.isNotEmpty(strH)) {
                    arrayList.add(ValuePair.from(str, strH));
                }
            }
        }
        return arrayList;
    }

    private static String g(String str) {
        if (str.length() > 10000) {
            return "exceededValueLengthLimit";
        }
        return null;
    }

    private static String h(Object obj) {
        if (obj instanceof String) {
            return g((String) obj);
        }
        if (obj instanceof List) {
            return d(obj);
        }
        if (obj instanceof Map) {
            return e(obj);
        }
        return null;
    }

    public static void sendUserIdentityAttributeFailureEvent(String str, List<ValuePair<String, String>> list, y yVar) {
        if (Utils.isEmpty(str)) {
            return;
        }
        if (Utils.isEmpty(list)) {
            list = new ArrayList<>();
        }
        HashMap map = new HashMap();
        for (ValuePair<String, String> valuePair : list) {
            map.put((String) valuePair.f31284a, valuePair.f31285b);
        }
        yVar.sendEvent(str, map);
    }

    public static void updateAppAttributes(c cVar, @NonNull Map<String, Object> map, y yVar) {
        if (!(cVar instanceof t)) {
            HSLogger.d("IdentityAttributesManager", "Can't update app attributes. Invalid user type");
            return;
        }
        t tVar = (t) cVar;
        HashMap map2 = new HashMap(map);
        map2.remove("");
        map2.remove(null);
        a(map2);
        Utils.removeNullValues(map2);
        if (map2.isEmpty()) {
            HSLogger.d("IdentityAttributesManager", "Can't update app attributes. Received empty data");
            return;
        }
        if (map2.size() > 100) {
            HSLogger.d("IdentityAttributesManager", "Can't update app attributes. Received max entries");
            yVar.sendEvent("appAttributesLimitExceeded", null);
            return;
        }
        List listF = f(map2);
        if (listF.size() > 0) {
            HSLogger.d("IdentityAttributesManager", "Can't update app attributes. Validation failed");
            sendUserIdentityAttributeFailureEvent("appAttributesValidationFailed", listF, yVar);
        } else {
            if (tVar.p().size() > 1000) {
                HSLogger.d("IdentityAttributesManager", "UnSync storage limit for app attributes exceeded");
                return;
            }
            tVar.u(map2, f31219a);
            if (map2.isEmpty()) {
                return;
            }
            tVar.k(map2);
        }
    }

    public static void updateMasterAttributes(c cVar, @NonNull Map<String, Object> map, y yVar) {
        if (!(cVar instanceof t)) {
            HSLogger.d("IdentityAttributesManager", "Can't update master attributes. Invalid user type");
            return;
        }
        t tVar = (t) cVar;
        HashMap map2 = new HashMap(map);
        map2.remove("");
        map2.remove(null);
        a(map2);
        Utils.removeNullValues(map2);
        if (map2.isEmpty()) {
            HSLogger.d("IdentityAttributesManager", "Can't update master attributes. Received empty data");
            return;
        }
        if (map2.size() > 100) {
            HSLogger.d("IdentityAttributesManager", "Can't update master attributes. Received max entries");
            yVar.sendEvent("masterAttributesLimitExceeded", null);
            return;
        }
        List listF = f(map2);
        if (listF.size() > 0) {
            sendUserIdentityAttributeFailureEvent("masterAttributesValidationFailed", listF, yVar);
        } else if (tVar.q().size() > 1000) {
            HSLogger.d("IdentityAttributesManager", "UnSync storage limit for master attributes exceeded");
        } else {
            tVar.l(map2);
        }
    }
}
