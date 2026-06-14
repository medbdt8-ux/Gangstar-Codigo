package r4;

import com.helpshift.log.HSLogger;
import com.helpshift.util.JsonUtils;
import com.helpshift.util.Utils;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f82136a;

    public b(c cVar) {
        this.f82136a = cVar;
    }

    private JSONObject a(String str, JSONObject jSONObject) {
        try {
            if (jSONObject.has(str)) {
                return jSONObject.getJSONObject(str);
            }
            return null;
        } catch (JSONException e10) {
            HSLogger.e("genricDataMngr", "Error in reading the json value for key " + str, e10);
            return null;
        }
    }

    private String b(String str, JSONObject jSONObject) {
        try {
            return jSONObject.has(str) ? jSONObject.getString(str) : "";
        } catch (JSONException e10) {
            HSLogger.e("genricDataMngr", "Error in reading the json value for key " + str, e10);
            return "";
        }
    }

    private JSONObject c() {
        String notificationContent = this.f82136a.getNotificationContent();
        if (Utils.isEmpty(notificationContent)) {
            return null;
        }
        try {
            return new JSONObject(notificationContent);
        } catch (Exception e10) {
            HSLogger.e("genricDataMngr", "Error in reading unread count notification content", e10);
            return null;
        }
    }

    private String d(int i10, String str) {
        JSONObject jSONObjectC = c();
        if (jSONObjectC == null) {
            return "You have new messages";
        }
        try {
            return jSONObjectC.getString(str).replace(jSONObjectC.getString("placeholder"), String.valueOf(i10));
        } catch (Exception e10) {
            HSLogger.e("genricDataMngr", "Error in constructing unread count string", e10);
            return "You have new messages";
        }
    }

    private void e(JSONObject jSONObject) throws JSONException {
        if (jSONObject != null) {
            jSONObject.put("startTime", System.currentTimeMillis());
            this.f82136a.g(jSONObject.toString());
        }
    }

    private void f(JSONObject jSONObject) {
        if (jSONObject != null) {
            this.f82136a.storeNetworkHeaders(jSONObject.toString());
        }
    }

    private void g(JSONObject jSONObject) {
        if (jSONObject != null) {
            this.f82136a.storeNotificationContent(jSONObject.toString());
        }
    }

    private void h(String str) {
        if (Utils.isNotEmpty(str)) {
            this.f82136a.storePollingRoute(str);
        }
    }

    private void i(String str) {
        if (Utils.isNotEmpty(str)) {
            this.f82136a.storePushTokenRoute(str);
        }
    }

    private void j(JSONObject jSONObject) {
        if (jSONObject != null) {
            this.f82136a.storeUserDataKeyMapping(jSONObject.toString());
        }
    }

    public Map<String, String> getNetworkHeaders() {
        return JsonUtils.jsonStringToStringMap(this.f82136a.getNetworkHeaders());
    }

    public String getNotificationStringForCount(int i10) {
        return i10 > 1 ? d(i10, "plural_message") : d(i10, "single_message");
    }

    public String getPollingRoute() {
        return this.f82136a.getPollingRoute();
    }

    public String getPushTokenSyncRoute() {
        return this.f82136a.getPushTokenSyncRoute();
    }

    public Map<String, String> getUserDataKeyMapping() {
        return JsonUtils.jsonStringToStringMap(this.f82136a.getUserDataKeyMapping());
    }

    public void saveGenericSdkData(String str) {
        if (Utils.isEmpty(str) || !JsonUtils.isValidJsonString(str)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            h(b("polling_route", jSONObject));
            i(b("push_token_sync_route", jSONObject));
            f(a("network_headers", jSONObject));
            g(a("notification_content", jSONObject));
            j(a("user_data_key_mapping", jSONObject));
            e(a("enableLogging", jSONObject));
        } catch (Exception e10) {
            HSLogger.e("genricDataMngr", "Unable to parse the generic sdk data", e10);
        }
    }
}
