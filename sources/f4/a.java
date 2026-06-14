package f4;

import a4.f;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.helpshift.log.HSLogger;
import com.helpshift.user.s;
import com.helpshift.user.t;
import com.helpshift.util.JsonUtils;
import com.helpshift.util.Utils;
import com.helpshift.util.ValuePair;
import com.ironsource.C3411b4;
import com.ironsource.N6;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import r4.c;

/* JADX INFO: loaded from: classes7.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f54727a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f f54728b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final o4.a f54729c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final s f54730d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ArrayList f54731e = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ArrayList f54732f = new ArrayList();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f54733g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f54734h;

    public a(c cVar, f fVar, o4.a aVar, s sVar) {
        this.f54727a = cVar;
        this.f54728b = fVar;
        this.f54729c = aVar;
        this.f54730d = sVar;
    }

    private void a(JSONObject jSONObject) throws JSONException {
        if (Utils.isNotEmpty(this.f54727a.getAnonymousUserIdMap())) {
            String str = (String) JsonUtils.jsonStringToMap(this.f54727a.getAnonymousUserIdMap()).get("userId");
            if (Utils.isNotEmpty(str)) {
                jSONObject.put("anonUserId", str);
            }
        }
    }

    private void b(JSONObject jSONObject) {
        try {
            jSONObject.put("clearAnonymousUserOnLogin", this.f54727a.isClearAnonymousUser());
        } catch (JSONException e10) {
            HSLogger.e("ConfigMangr", "error in setting clear anonymous user flag ", e10);
        }
    }

    private void c(JSONObject jSONObject) {
        String localProactiveConfig = this.f54727a.getLocalProactiveConfig();
        if (Utils.isEmpty(localProactiveConfig)) {
            localProactiveConfig = com.applovin.impl.sdk.utils.JsonUtils.EMPTY_JSON;
        }
        try {
            jSONObject.put("configForSubsequentProactiveIssues", new JSONObject(localProactiveConfig));
        } catch (JSONException e10) {
            HSLogger.e("ConfigMangr", "Error in setting local proactive config ", e10);
        }
    }

    private void d(JSONObject jSONObject) throws JSONException {
        boolean z10 = true;
        JSONArray breadCrumbs = getBreadCrumbs(1);
        JSONArray debugLogs = getDebugLogs(1);
        if (breadCrumbs.length() <= 0 && debugLogs.length() <= 0) {
            z10 = false;
        }
        jSONObject.put("breadcrumbsOrLogsAvailable", z10);
    }

    private void e(JSONObject jSONObject) {
        if (jSONObject.has("language")) {
            return;
        }
        try {
            String language = this.f54727a.getLanguage();
            if (Utils.isEmpty(language)) {
                language = this.f54729c.getLanguage();
            }
            jSONObject.put("language", language);
        } catch (Exception e10) {
            HSLogger.e("ConfigMangr", "Error in setting the language", e10);
        }
    }

    private void f(JSONObject jSONObject, String str) throws JSONException {
        HSLogger.d("ConfigMangr", "Adding sdk open source value to config : " + str);
        if (Utils.isEmpty(str)) {
            return;
        }
        jSONObject.put("source", str);
    }

    private void g(JSONObject jSONObject) throws JSONException {
        if (this.f54730d.getCurrentUser() instanceof t) {
            t tVar = (t) this.f54730d.getCurrentUser();
            jSONObject.put(SDKConstants.PARAM_ACCESS_TOKEN, tVar.getAccessToken());
            jSONObject.put("refreshToken", tVar.getRefreshToken());
        }
    }

    private void h(JSONObject jSONObject) {
        String activeUser = this.f54727a.getActiveUser();
        if (Utils.isNotEmpty(activeUser)) {
            try {
                JSONObject jSONObject2 = new JSONObject(activeUser);
                Iterator<String> itKeys = jSONObject2.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    jSONObject.put(next, jSONObject2.get(next));
                }
            } catch (JSONException e10) {
                HSLogger.e("ConfigMangr", "Error in setting the user config", e10);
            }
        }
    }

    private void i(JSONObject jSONObject) throws JSONException {
        if (Utils.isEmpty(this.f54733g)) {
            return;
        }
        jSONObject.put("webviewVersion", this.f54733g);
    }

    private void j(JSONObject jSONObject) {
        if (jSONObject.has("widgetOptions")) {
            return;
        }
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("showLauncher", false);
            jSONObject2.put("fullScreen", true);
            jSONObject.put("widgetOptions", jSONObject2);
        } catch (JSONException e10) {
            HSLogger.e("ConfigMangr", "Error in setting the widget option config", e10);
        }
    }

    private JSONObject k() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(C3411b4.j.W, this.f54729c.getAppVersion());
            jSONObject.put("appName", this.f54729c.getAppName());
            jSONObject.put("appIdentifier", this.f54729c.getAppIdentifier());
            jSONObject.put(C3411b4.j.Y, this.f54729c.getBatteryLevel());
            jSONObject.put("batteryStatus", this.f54729c.getBatteryStatus());
            jSONObject.put("carrierName", this.f54729c.getCarrierName());
            jSONObject.put("countryCode", this.f54729c.getCountryCode());
            jSONObject.put("networkType", this.f54729c.getNetworkType());
            ValuePair<String, String> diskSpace = this.f54729c.getDiskSpace();
            jSONObject.put("diskSpace", diskSpace.f31284a);
            jSONObject.put("freeSpace", diskSpace.f31285b);
            jSONObject.put("osVersion", this.f54729c.getOSVersion());
            jSONObject.put("deviceModel", this.f54729c.getDeviceModel());
            jSONObject.put("liteSdkVersion", this.f54729c.getSDKVersion());
            jSONObject.put("pluginType", this.f54728b.getCommonAnalyticsMap().get("s"));
            String str = this.f54728b.getCommonAnalyticsMap().get("pv");
            if (!Utils.isEmpty(str)) {
                jSONObject.put("pluginVersion", str);
            }
        } catch (JSONException e10) {
            HSLogger.e("ConfigMangr", "error in generating device metadata", e10);
        }
        return jSONObject;
    }

    private JSONObject l(boolean z10, String str) {
        String platformId = getPlatformId();
        String domain = getDomain();
        String config = this.f54727a.getConfig();
        JSONObject jSONObjectM = m(z10);
        if (Utils.isEmpty(config)) {
            config = com.applovin.impl.sdk.utils.JsonUtils.EMPTY_JSON;
        }
        try {
            JSONObject jSONObject = new JSONObject(config);
            jSONObject.put("platformId", platformId);
            jSONObject.put("domain", domain);
            j(jSONObject);
            e(jSONObject);
            h(jSONObject);
            b(jSONObject);
            f(jSONObject, str);
            i(jSONObject);
            d(jSONObjectM);
            if ("proactive".equals(str)) {
                c(jSONObject);
            }
            a(jSONObjectM);
            if (!this.f54732f.isEmpty()) {
                jSONObject.put("userTrail", new JSONArray((Collection) this.f54732f));
            }
            jSONObject.put("liteSdkConfig", jSONObjectM);
            g(jSONObject);
            return jSONObject;
        } catch (JSONException e10) {
            HSLogger.e("ConfigMangr", "Error in creating the config object", e10);
            return new JSONObject();
        }
    }

    private JSONObject m(boolean z10) {
        JSONObject jSONObject = new JSONObject();
        try {
            String localStorageData = this.f54727a.getLocalStorageData();
            if (Utils.isNotEmpty(localStorageData)) {
                jSONObject.put("localStorageData", new JSONObject(localStorageData));
            }
            jSONObject.put("metaData", k());
            jSONObject.put(N6.F, this.f54729c.getOsType());
            String currentPushToken = this.f54727a.getCurrentPushToken();
            if (Utils.isNotEmpty(currentPushToken) && !this.f54730d.isPushTokenSynced()) {
                jSONObject.put("pushToken", currentPushToken);
            }
            jSONObject.put("analyticsData", new JSONObject(this.f54728b.getAnalyticsDataMap()));
            jSONObject.put("deviceId", this.f54729c.getDeviceId());
            jSONObject.put("launchedFromHelpcenter", z10);
            return jSONObject;
        } catch (JSONException e10) {
            HSLogger.e("ConfigMangr", "error in generating liteSdkConfig", e10);
            return jSONObject;
        }
    }

    private String n(String str) {
        return "webchat".equals(str) ? this.f54727a.getWebchatUiConfigData() : "helpcenter".equals(str) ? this.f54727a.getHelpcenterUiConfigData() : "";
    }

    private JSONObject o(String str, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("a", str);
        jSONObject.put("d", str2);
        return jSONObject;
    }

    private void p(String str, String str2) {
        if (Utils.isEmpty(str2) || !JsonUtils.isValidJsonString(str2)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str2);
            if ("webchat".equals(str)) {
                this.f54727a.setWebchatUiConfigData(jSONObject.toString());
            } else if ("helpcenter".equals(str)) {
                this.f54727a.setHelpcenterUiConfigData(jSONObject.toString());
            }
        } catch (Exception e10) {
            HSLogger.e("ConfigMangr", "error in saving the ui config data for " + str, e10);
        }
    }

    public synchronized void addDebugLog(JSONObject jSONObject) {
        this.f54731e.add(jSONObject);
        if (this.f54731e.size() > 100) {
            try {
                this.f54731e.remove(this.f54731e.size() - 101);
            } catch (Exception e10) {
                HSLogger.e("ConfigMangr", "Error trimming DebugLog Array", e10);
            }
        }
    }

    public void addUserTrail(String str) {
        if (str.length() > 10) {
            str = str.substring(0, 10);
        }
        if (this.f54732f.size() < 10) {
            this.f54732f.add(str);
        } else {
            this.f54732f.add(str);
            this.f54732f.remove(0);
        }
    }

    public synchronized void clearBreadCrumbs() {
        this.f54727a.setBreadCrumbs(new JSONArray().toString());
    }

    public void clearUserTrail() {
        this.f54732f.clear();
    }

    public String getAdditionalInfo() {
        String additionalHelpcenterData = this.f54727a.getAdditionalHelpcenterData();
        return Utils.isEmpty(additionalHelpcenterData) ? com.applovin.impl.sdk.utils.JsonUtils.EMPTY_JSON : additionalHelpcenterData;
    }

    public synchronized JSONArray getBreadCrumbs(int i10) {
        JSONArray jSONArray;
        jSONArray = new JSONArray();
        try {
            JSONArray breadCrumbs = this.f54727a.getBreadCrumbs();
            int length = breadCrumbs.length();
            for (int i11 = i10 < length ? length - i10 : 0; i11 < length; i11++) {
                jSONArray.put(breadCrumbs.get(i11));
            }
        } catch (Exception e10) {
            HSLogger.e("ConfigMangr", "Error getting breadcrumbs", e10);
        }
        return jSONArray;
    }

    public synchronized JSONArray getDebugLogs(int i10) {
        JSONArray jSONArray;
        jSONArray = new JSONArray();
        try {
            int iMin = Math.min(this.f54731e.size(), i10);
            for (int i11 = 0; i11 < iMin; i11++) {
                jSONArray.put(this.f54731e.get(i11));
            }
        } catch (Exception e10) {
            HSLogger.e("ConfigMangr", "Error getting DebugLogs.", e10);
        }
        return jSONArray;
    }

    public String getDomain() {
        return this.f54727a.getDomain();
    }

    public String getHelpcenterConfigJs(String str, String str2, boolean z10, String str3) {
        JSONObject jSONObjectL = l(false, str3);
        JSONObject jSONObject = new JSONObject();
        try {
            if (Utils.isNotEmpty(str)) {
                jSONObject.put("faqId", str);
            }
            if (Utils.isNotEmpty(str2)) {
                jSONObject.put("sectionId", str2);
            }
            if (z10) {
                jSONObject.put("showChatIcon", false);
            } else if (this.f54730d.shouldShowChatIconInHelpcenter()) {
                jSONObject.put("showChatIcon", true);
            }
            String additionalHelpcenterData = this.f54727a.getAdditionalHelpcenterData();
            if (Utils.isNotEmpty(additionalHelpcenterData) && JsonUtils.isValidJsonString(additionalHelpcenterData)) {
                jSONObject.put("additionalInfo", new JSONObject(additionalHelpcenterData));
            }
            if (this.f54734h) {
                jSONObject.put("hcIsSandbox", true);
            }
            jSONObjectL.put("helpcenterConfig", jSONObject);
            return jSONObjectL.toString();
        } catch (Exception e10) {
            HSLogger.e("ConfigMangr", "Error in generating the helpcenter config", e10);
            return jSONObjectL.toString();
        }
    }

    public String getHost() {
        return this.f54727a.getHost();
    }

    public String getLocalStorageData() {
        String localStorageData = this.f54727a.getLocalStorageData();
        return Utils.isEmpty(localStorageData) ? com.applovin.impl.sdk.utils.JsonUtils.EMPTY_JSON : localStorageData;
    }

    public String getPlatformId() {
        return this.f54727a.getPlatformId();
    }

    public String getUiConfigDataOfHelpcenter() {
        return n("helpcenter");
    }

    public String getUiConfigDataOfWebchat() {
        return n("webchat");
    }

    public String getWebchatConfigJs(boolean z10, String str) {
        return l(z10, str).toString();
    }

    public synchronized void pushBreadCrumb(String str) {
        try {
            try {
                String str2 = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.ENGLISH).format(new Date());
                JSONArray breadCrumbs = this.f54727a.getBreadCrumbs();
                if (breadCrumbs == null) {
                    breadCrumbs = new JSONArray();
                }
                if (str.length() > 5000) {
                    str = str.substring(0, 5000);
                }
                breadCrumbs.put(o(str.trim(), str2));
                int length = breadCrumbs.length();
                if (length > 100) {
                    JSONArray jSONArray = new JSONArray();
                    for (int i10 = length - 100; i10 <= 100; i10++) {
                        jSONArray.put(breadCrumbs.getJSONObject(i10));
                    }
                    breadCrumbs = jSONArray;
                }
                this.f54727a.setBreadCrumbs(breadCrumbs.toString());
            } catch (Exception e10) {
                HSLogger.e("ConfigMangr", "Error pushing BreadCrumbs", e10);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public void removeAdditionalHelpcenterData(String str) {
        if (Utils.isEmpty(str) || !JsonUtils.isValidJsonString(str)) {
            return;
        }
        String additionalHelpcenterData = this.f54727a.getAdditionalHelpcenterData();
        if (Utils.isEmpty(additionalHelpcenterData)) {
            return;
        }
        try {
            JSONArray jSONArray = new JSONObject(str).getJSONArray("data");
            JSONObject jSONObject = new JSONObject(additionalHelpcenterData);
            for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                String string = jSONArray.getString(i10);
                if (jSONObject.has(string)) {
                    jSONObject.remove(string);
                }
            }
            this.f54727a.saveAdditionalHelpcenterData(jSONObject.toString());
        } catch (Exception e10) {
            HSLogger.e("ConfigMangr", "error in deleting helpcenter data", e10);
        }
    }

    public void removeLocalStorageData(String str) {
        if (Utils.isEmpty(str) || !JsonUtils.isValidJsonString(str)) {
            return;
        }
        String localStorageData = this.f54727a.getLocalStorageData();
        if (Utils.isEmpty(localStorageData)) {
            return;
        }
        try {
            JSONArray jSONArray = new JSONObject(str).getJSONArray("data");
            JSONObject jSONObject = new JSONObject(localStorageData);
            for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                String string = jSONArray.getString(i10);
                if (jSONObject.has(string)) {
                    jSONObject.remove(string);
                }
            }
            this.f54727a.saveLocalStorageData(jSONObject.toString());
        } catch (JSONException e10) {
            HSLogger.e("ConfigMangr", "error in deleting local storage data", e10);
        }
    }

    public void saveConfig(Map<String, Object> map) {
        this.f54727a.setConfig(JsonUtils.mapToJsonString(map));
    }

    public void saveInstallKeys(String str, String str2) {
        String[] strArrSplit = str2.split("\\.", 2);
        this.f54727a.setDomain(strArrSplit[0].trim());
        this.f54727a.setHost(strArrSplit[1].trim());
        this.f54727a.setPlatformId(str);
    }

    public void saveLanguage(String str) {
        this.f54727a.setLanguage(str);
    }

    public void saveLocalProactiveConfig(Map<String, Object> map) {
        this.f54727a.setLocalProactiveConfig(JsonUtils.mapToJsonString(map));
    }

    public void saveUiConfigDataOfHelpcenter(String str) {
        p("helpcenter", str);
    }

    public void saveUiConfigDataOfWebchat(String str) {
        p("webchat", str);
    }

    public void saveWebViewVersion(String str) {
        this.f54733g = str;
    }

    public void setAdditionalHelpcenterData(String str) {
        if (Utils.isEmpty(str) || !JsonUtils.isValidJsonString(str)) {
            return;
        }
        try {
            String additionalHelpcenterData = this.f54727a.getAdditionalHelpcenterData();
            if (!Utils.isNotEmpty(additionalHelpcenterData)) {
                this.f54727a.saveAdditionalHelpcenterData(str);
                return;
            }
            JSONObject jSONObject = new JSONObject(str);
            JSONObject jSONObject2 = new JSONObject(additionalHelpcenterData);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                jSONObject2.put(next, jSONObject.get(next));
            }
            this.f54727a.saveAdditionalHelpcenterData(jSONObject2.toString());
        } catch (Exception e10) {
            HSLogger.e("ConfigMangr", "error in storing additional Helpcenter data", e10);
        }
    }

    public void setLocalStorageData(String str) {
        if (Utils.isEmpty(str) || !JsonUtils.isValidJsonString(str)) {
            return;
        }
        try {
            String localStorageData = this.f54727a.getLocalStorageData();
            if (!Utils.isNotEmpty(localStorageData)) {
                this.f54727a.saveLocalStorageData(str);
                return;
            }
            JSONObject jSONObject = new JSONObject(str);
            JSONObject jSONObject2 = new JSONObject(localStorageData);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                jSONObject2.put(next, jSONObject.get(next));
            }
            this.f54727a.saveLocalStorageData(jSONObject2.toString());
        } catch (JSONException e10) {
            HSLogger.e("ConfigMangr", "error in storing local storage data", e10);
        }
    }
}
