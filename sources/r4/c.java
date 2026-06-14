package r4;

import com.helpshift.log.HSLogger;
import com.helpshift.util.JsonUtils;
import com.helpshift.util.Utils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f82137a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f82138b;

    public c(d dVar) {
        this.f82137a = dVar;
    }

    private boolean a(String str) {
        return this.f82137a.getBoolean(str);
    }

    private int b(String str) {
        return this.f82137a.getInt(str);
    }

    private long c(String str) {
        return this.f82137a.getLong(str);
    }

    private void d(String str, boolean z10) {
        this.f82137a.putBoolean(str, z10);
    }

    private void e(String str, int i10) {
        this.f82137a.putInt(str, i10);
    }

    private void f(String str, long j10) {
        this.f82137a.putLong(str, j10);
    }

    public void clearStoredEvents() {
        this.f82137a.remove("app_launch_events");
    }

    void g(String str) {
        putString("enableLoggingViaWebchat", str);
    }

    public String getActiveUser() {
        return getString("active_user");
    }

    public String getAdditionalHelpcenterData() {
        return getString("additional_hc_data");
    }

    public String getAnonymousUserIdMap() {
        return getString("anon_user_id_map");
    }

    public JSONArray getBreadCrumbs() throws JSONException {
        try {
            String string = getString("breadcrumbs");
            if (!Utils.isEmpty(string)) {
                return new JSONArray(string);
            }
        } catch (Exception e10) {
            HSLogger.e("hsPerStore", "Error Getting BreadCrumbs", e10);
        }
        return new JSONArray();
    }

    public String getConfig() {
        return getString("config");
    }

    public String getCurrentPushToken() {
        return getString("current_push_token");
    }

    public String getDomain() {
        return getString("domain");
    }

    public boolean getEnableInAppNotification() {
        return a("enable_inapp_notificaiton");
    }

    public boolean getEnableLoggingViaWebchat() {
        String string;
        try {
            string = this.f82137a.getString("enableLoggingViaWebchat");
        } catch (Exception e10) {
            HSLogger.e("hsPerStore", "Error evaluating enableLogging json from webchat", e10);
        }
        if (!Utils.isEmpty(string) && JsonUtils.isValidJsonString(string)) {
            JSONObject jSONObject = new JSONObject(string);
            boolean zOptBoolean = jSONObject.optBoolean(com.ironsource.mediationsdk.metadata.a.f38148j, false);
            long jOptLong = jSONObject.optLong("startTime", 0L);
            if (System.currentTimeMillis() - jOptLong < jSONObject.optLong("ttl", 0L)) {
                return zOptBoolean;
            }
            this.f82137a.remove("enableLoggingViaWebchat");
            return false;
        }
        return false;
    }

    public JSONArray getFailedAnalyticsEvents() {
        try {
            String string = getString("failed_analytics_events");
            return Utils.isEmpty(string) ? new JSONArray() : new JSONArray(string);
        } catch (Exception e10) {
            HSLogger.e("hsPerStore", "Error getting failed events", e10);
            return new JSONArray();
        }
    }

    public String getHelpcenterUiConfigData() {
        return getString("helpcenter_ui_config_data");
    }

    public String getHost() {
        return getString("host");
    }

    public String getHsDeviceId() {
        return getString("hs_did");
    }

    public String getInAppNotificationData() {
        return getString("in_app_notification_data");
    }

    public String getLanguage() {
        return getString("language");
    }

    public long getLastHCCacheEvictedTime() {
        return c("last_helpcenter_cache_eviction_time");
    }

    public String getLastLoggedOutUser() {
        return getString("last_logged_out_user");
    }

    public String getLastProactiveNotificationData() {
        return getString("last_proactive_notification_data");
    }

    public long getLastRequestUnreadCountApiAccess() {
        return c("last_unread_count_api_access");
    }

    public long getLastSuccessfulAppLaunchEventSyncTime() {
        return c("app_launch_last_sync_timestamp");
    }

    public String getLocalProactiveConfig() {
        return getString("localProactiveConfig");
    }

    public String getLocalStorageData() {
        return getString("local_storage_data");
    }

    public String getNetworkHeaders() {
        return getString("network_headers");
    }

    public String getNotificationChannelId() {
        return getString("notificationChannelId");
    }

    public String getNotificationContent() {
        return getString("notification_content");
    }

    public int getNotificationIcon() {
        return b("notificationIcon");
    }

    public int getNotificationLargeIcon() {
        return b("notificationLargeIcon");
    }

    public int getNotificationSoundId() {
        return b("notificationSoundId");
    }

    public String getPlatformId() {
        return this.f82138b;
    }

    public String getPollingRoute() {
        return getString("polling_route");
    }

    public String getProactivePushNotificationDefaults() {
        return getString("proactive_pushnotification_defaults");
    }

    public String getPushTokenSyncRoute() {
        return getString("push_token_sync_route");
    }

    public int getRequestedScreenOrientation() {
        return b("screenOrientation");
    }

    public String getRetainedAnonUidForIdentityUser() {
        return getString("retained_anon_uid_for_identity_user");
    }

    public String getSDKDataSyncStatus() {
        return getString("sdkDataSyncStatus");
    }

    public String getSdkVersion() {
        return getString("sdkVersion");
    }

    public String getStoredEvents() {
        return getString("app_launch_events");
    }

    public String getString(String str) {
        return this.f82137a.getString(str);
    }

    public String getUserDataKeyMapping() {
        return getString("user_data_key_mapping");
    }

    public String getWebchatUiConfigData() {
        return getString("ui_config_data");
    }

    public boolean isClearAnonymousUser() {
        return a("clear_anonymous_user");
    }

    public boolean isUserSessionExpiryAlertsAllowed() {
        return a("user_session_expiry_alerts_allowed");
    }

    public void putString(String str, String str2) {
        this.f82137a.putString(str, str2);
    }

    public void removeActiveUser() {
        this.f82137a.remove("active_user");
    }

    public void removeAnonymousUserIdMap() {
        this.f82137a.remove("anon_user_id_map");
    }

    public void retainAnonUidForIdentityUser(String str) {
        putString("retained_anon_uid_for_identity_user", str);
    }

    public void saveAdditionalHelpcenterData(String str) {
        putString("additional_hc_data", str);
    }

    public void saveLocalStorageData(String str) {
        putString("local_storage_data", str);
    }

    public void saveLoggedOutUser(String str) {
        putString("last_logged_out_user", str);
    }

    public void setActiveUser(String str) {
        putString("active_user", str);
    }

    public void setBreadCrumbs(String str) {
        if (Utils.isEmpty(str)) {
            str = new JSONArray().toString();
        }
        putString("breadcrumbs", str);
    }

    public void setClearAnonymousUser(boolean z10) {
        d("clear_anonymous_user", z10);
    }

    public void setConfig(String str) {
        putString("config", str);
    }

    public void setCurrentPushToken(String str) {
        putString("current_push_token", str);
    }

    public void setDomain(String str) {
        putString("domain", str);
    }

    public void setEnableInAppNotification(boolean z10) {
        d("enable_inapp_notificaiton", z10);
    }

    public void setFailedAnalyticsEvents(JSONArray jSONArray) {
        if (jSONArray == null) {
            jSONArray = new JSONArray();
        }
        putString("failed_analytics_events", jSONArray.toString());
    }

    public void setHelpcenterUiConfigData(String str) {
        putString("helpcenter_ui_config_data", str);
    }

    public void setHost(String str) {
        putString("host", str);
    }

    public void setHsDeviceId(String str) {
        putString("hs_did", str);
    }

    public void setLanguage(String str) {
        putString("language", str);
    }

    public void setLastAppLaunchEventSyncTime(long j10) {
        f("app_launch_last_sync_timestamp", j10);
    }

    public void setLastHCCacheEvictedTime(long j10) {
        f("last_helpcenter_cache_eviction_time", j10);
    }

    public void setLastRequestUnreadCountApiAccess(long j10) {
        f("last_unread_count_api_access", j10);
    }

    public void setLocalProactiveConfig(String str) {
        putString("localProactiveConfig", str);
    }

    public void setNotificationChannelId(String str) {
        putString("notificationChannelId", str);
    }

    public void setNotificationIcon(int i10) {
        e("notificationIcon", i10);
    }

    public void setNotificationLargeIcon(int i10) {
        e("notificationLargeIcon", i10);
    }

    public void setNotificationSoundId(int i10) {
        e("notificationSoundId", i10);
    }

    public void setPlatformId(String str) {
        this.f82138b = str;
    }

    public void setProactivePushNotificationDefaults(String str) {
        putString("proactive_pushnotification_defaults", str);
    }

    public void setRequestedScreenOrientation(int i10) {
        e("screenOrientation", i10);
    }

    public void setSDKDataSyncStatus(String str) {
        putString("sdkDataSyncStatus", str);
    }

    public void setSdkVersion(String str) {
        putString("sdkVersion", str);
    }

    public void setWebchatUiConfigData(String str) {
        putString("ui_config_data", str);
    }

    public void shouldAllowUserSessionExpiryAlerts(boolean z10) {
        d("user_session_expiry_alerts_allowed", z10);
    }

    public void storeAnonymousUserIdMap(String str) {
        putString("anon_user_id_map", str);
    }

    public void storeEvents(String str) {
        putString("app_launch_events", str);
    }

    public void storeInAppNotificationData(String str) {
        putString("in_app_notification_data", str);
    }

    public void storeLastProactiveNotificationData(String str) {
        putString("last_proactive_notification_data", str);
    }

    public void storeNetworkHeaders(String str) {
        putString("network_headers", str);
    }

    public void storeNotificationContent(String str) {
        putString("notification_content", str);
    }

    public void storePollingRoute(String str) {
        putString("polling_route", str);
    }

    public void storePushTokenRoute(String str) {
        putString("push_token_sync_route", str);
    }

    public void storeUserDataKeyMapping(String str) {
        putString("user_data_key_mapping", str);
    }
}
