package com.helpshift.proactive;

import com.applovin.impl.sdk.utils.JsonUtils;
import com.helpshift.util.Utils;
import com.ironsource.C3411b4;
import com.tapjoy.TJAdUnitConstants;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import q4.a0;
import q4.b0;
import q4.u;
import q4.z;
import r4.c;

/* JADX INFO: loaded from: classes7.dex */
public class ProactiveNotificationParser {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String f31201a = "You have a new notification.";

    public static u extractProactiveActionEntity(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("actionConfig");
        String string = JsonUtils.EMPTY_JSON;
        if (jSONObjectOptJSONObject == null || jSONObjectOptJSONObject.length() == 0) {
            return new u(ProactiveActions.UNKNOWN, JsonUtils.EMPTY_JSON, "", -1);
        }
        String strOptString = jSONObjectOptJSONObject.optString("action", ProactiveActions.UNKNOWN.value);
        JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("config");
        String strOptString2 = jSONObjectOptJSONObject.optString("value");
        if (jSONObjectOptJSONObject2 != null) {
            string = jSONObjectOptJSONObject2.toString();
        }
        return new u(ProactiveActions.fromValue(strOptString), string, strOptString2, jSONObjectOptJSONObject.optInt(HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY, -1));
    }

    public static boolean hasSupportAction(List<a0> list) {
        if (Utils.isEmpty(list)) {
            return false;
        }
        Iterator<a0> it = list.iterator();
        while (it.hasNext()) {
            if (it.next().f81746b.f81801b.isSupportAction) {
                return true;
            }
        }
        return false;
    }

    public static z parseInAppNotification(c cVar, JSONObject jSONObject) throws HSProactiveParsingException {
        try {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("inAppData");
            boolean z10 = jSONObject.getBoolean("defaultNotificationEnabled");
            long jOptLong = jSONObject.optLong("deliveryTime");
            String strOptString = jSONObject.optString("fallbackText", f31201a);
            String strOptString2 = jSONObject.optString("fallbackTitle");
            String strOptString3 = jSONObject.optString("notificationId");
            String strOptString4 = jSONObject.optString("analyticsId");
            String string = jSONObject.getString("encodedNotificationPayload");
            long jOptLong2 = jSONObject.optLong("expiry", 0L);
            try {
                if (jSONObjectOptJSONObject == null) {
                    throw new HSProactiveParsingException("Invalid or missing in-app notification ", strOptString3, strOptString4, jOptLong, null);
                }
                JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("fonts");
                if (jSONObjectOptJSONObject2 == null) {
                    jSONObjectOptJSONObject2 = new JSONObject();
                }
                String strOptString5 = jSONObjectOptJSONObject.optString("type");
                InAppViewConstants$InAppNotificationType inAppViewConstants$InAppNotificationTypeFromString = InAppViewConstants$InAppNotificationType.fromString(strOptString5);
                if (inAppViewConstants$InAppNotificationTypeFromString == null) {
                    throw new HSProactiveParsingException("Invalid or missing in-app notification type: " + strOptString5, strOptString3, strOptString4, jOptLong, null);
                }
                String strOptString6 = jSONObjectOptJSONObject.optString(C3411b4.i.L);
                boolean zOptBoolean = jSONObjectOptJSONObject.optBoolean("rtl", false);
                boolean zOptBoolean2 = jSONObjectOptJSONObject.optBoolean("autoDismiss", true);
                int iOptInt = jSONObjectOptJSONObject.optInt("dismissAfter", 5);
                String strOptString7 = jSONObjectOptJSONObject2.optString("regularUrl");
                String strOptString8 = jSONObjectOptJSONObject2.optString("boldUrl");
                String strOptString9 = jSONObjectOptJSONObject2.optString("italicsUrl");
                String strOptString10 = jSONObjectOptJSONObject2.optString("boldItalicsUrl");
                long jOptLong3 = jSONObjectOptJSONObject.optLong("showAfter", 5L);
                Map<String, Object> mapJsonStringToMap = com.helpshift.util.JsonUtils.jsonStringToMap(cVar.getProactivePushNotificationDefaults());
                return new z(string, strOptString3, strOptString4, inAppViewConstants$InAppNotificationTypeFromString, strOptString6, iOptInt, zOptBoolean2, jSONObjectOptJSONObject, strOptString7, strOptString8, strOptString9, strOptString10, zOptBoolean, jOptLong, jOptLong2, jOptLong3, strOptString, strOptString2, ((Integer) Utils.getOrDefault(mapJsonStringToMap, "notificationIconId", 0)).intValue(), ((Integer) Utils.getOrDefault(mapJsonStringToMap, "soundId", 0)).intValue(), (String) Utils.getOrDefault(mapJsonStringToMap, "proactiveEngageChannelId", ""), z10);
            } catch (Exception e10) {
                e = e10;
            }
        } catch (Exception e11) {
            e = e11;
        }
        if (jSONObject == null) {
            throw new HSProactiveParsingException(e.getMessage(), e);
        }
        throw new HSProactiveParsingException(e.getMessage(), jSONObject.optString("notificationId"), jSONObject.optString("analyticsId"), jSONObject.optLong("deliveryTime"), e);
    }

    public static b0 parsePushNotification(JSONObject jSONObject, o4.a aVar, c cVar, String str, String str2, long j10) throws JSONException {
        String strOptString = jSONObject.optString("title", aVar.getAppName());
        String strOptString2 = jSONObject.optString("text", "");
        String strOptString3 = jSONObject.optString("bigText", "");
        u uVarExtractProactiveActionEntity = extractProactiveActionEntity(jSONObject);
        ArrayList arrayList = new ArrayList();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(TJAdUnitConstants.String.BUTTONS);
        if (jSONArrayOptJSONArray == null) {
            jSONArrayOptJSONArray = new JSONArray();
        }
        for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
            JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i10);
            arrayList.add(new a0(jSONObject2.optString("text", ""), extractProactiveActionEntity(jSONObject2)));
        }
        Map<String, Object> mapJsonStringToMap = com.helpshift.util.JsonUtils.jsonStringToMap(cVar.getProactivePushNotificationDefaults());
        int iIntValue = ((Integer) Utils.getOrDefault(mapJsonStringToMap, "notificationIconId", 0)).intValue();
        int iIntValue2 = ((Integer) Utils.getOrDefault(mapJsonStringToMap, "largeNotificationIconId", 0)).intValue();
        int iIntValue3 = ((Integer) Utils.getOrDefault(mapJsonStringToMap, "soundId", 0)).intValue();
        String strOptString4 = jSONObject.optString("largeImageUrl", "");
        return new b0(str, str2, j10, strOptString, strOptString2, strOptString3, strOptString4, uVarExtractProactiveActionEntity, arrayList, iIntValue, Utils.isEmpty(strOptString4) ? 0 : iIntValue2, iIntValue3, (String) Utils.getOrDefault(mapJsonStringToMap, "proactiveSupportChannelId", ""), (String) Utils.getOrDefault(mapJsonStringToMap, "proactiveEngageChannelId", ""));
    }
}
