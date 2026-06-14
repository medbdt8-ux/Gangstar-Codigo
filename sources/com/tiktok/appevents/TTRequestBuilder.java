package com.tiktok.appevents;

import android.os.Build;
import android.os.SystemClock;
import com.ironsource.N6;
import com.mbridge.msdk.MBridgeConstans;
import com.tiktok.TikTokBusinessSdk;
import com.tiktok.appevents.TTIdentifierFactory;
import com.tiktok.util.SystemInfoUtil;
import com.tiktok.util.TTUtil;
import com.tiktok.util.TimeUtil;
import java.util.Date;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
class TTRequestBuilder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f53659a = "com.tiktok.appevents.TTRequestBuilder";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static JSONObject f53660b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static JSONObject f53661c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static boolean f53662d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static JSONObject f53663e;

    private static void a(JSONObject jSONObject) {
        try {
            jSONObject.put("locale", f());
            int[] screenWidthAndHeight = SystemInfoUtil.getScreenWidthAndHeight();
            jSONObject.put("screen_width", screenWidthAndHeight[0]);
            jSONObject.put("screen_height", screenWidthAndHeight[1]);
            jSONObject.put("model", Build.MODEL);
            jSONObject.put("version", Build.VERSION.RELEASE);
            jSONObject.put("scale", TikTokBusinessSdk.getApplicationContext().getResources().getDisplayMetrics().density);
        } catch (Throwable unused) {
        }
    }

    private static JSONObject b(TTIdentifierFactory.c cVar, boolean z10) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (TikTokBusinessSdk.bothIdsProvided()) {
            jSONObject.put("id", TikTokBusinessSdk.getAppId());
        }
        jSONObject.put("name", SystemInfoUtil.getAppName());
        jSONObject.put("namespace", SystemInfoUtil.getPackageName());
        jSONObject.put("version", SystemInfoUtil.getAppVersionName());
        jSONObject.put("build", SystemInfoUtil.getAppVersionCode() + "");
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put(N6.H, "Android");
        jSONObject2.put("os_version", SystemInfoUtil.getAndroidVersion());
        if (cVar != null) {
            jSONObject2.put(N6.V0, cVar.getAdId());
        }
        a(jSONObject2);
        JSONObject jSONObject3 = new JSONObject();
        jSONObject.put("tiktok_app_id", TikTokBusinessSdk.getTTAppId());
        jSONObject.put("app_session_id", SystemInfoUtil.getAppSessionId());
        jSONObject.put("anonymous_id", TTUserInfo.f53671c.anonymousId);
        jSONObject3.put(MBridgeConstans.DYNAMIC_VIEW_WX_APP, jSONObject);
        jSONObject3.put("device", jSONObject2);
        if (SystemInfoUtil.getInstallReferrer() != null) {
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("gp_referrer", SystemInfoUtil.getInstallReferrer().getGoogleInstallReferrer());
            jSONObject3.put("ad", jSONObject4);
        }
        if (z10) {
            return jSONObject3;
        }
        jSONObject3.put("ip", SystemInfoUtil.getLocalIpAddress());
        String userAgent = SystemInfoUtil.getUserAgent();
        if (userAgent != null) {
            jSONObject3.put("user_agent", userAgent);
        }
        return jSONObject3;
    }

    private static JSONObject c(TTIdentifierFactory.c cVar) throws JSONException {
        JSONObject jSONObjectB = b(cVar, false);
        jSONObjectB.put("locale", f());
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("name", "tiktok/" + TTRequest.f53658j);
        jSONObject.put("version", SystemInfoUtil.getSDKVersion());
        jSONObjectB.put("library", jSONObject);
        return jSONObjectB;
    }

    private static JSONObject d(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2 = new JSONObject(jSONObject.toString());
        jSONObject2.put("id", TTUtil.getOrGenAnoId(TikTokBusinessSdk.getApplicationContext(), false));
        jSONObject2.put("user_agent", SystemInfoUtil.getUserAgent());
        jSONObject2.put("ip", SystemInfoUtil.getLocalIpAddress());
        jSONObject2.put("network", SystemInfoUtil.getNetworkClass(TikTokBusinessSdk.getApplicationContext()));
        jSONObject2.put("session", TikTokBusinessSdk.getSessionID());
        jSONObject2.put("locale", f());
        jSONObject2.put("ts", System.currentTimeMillis() - SystemClock.elapsedRealtime());
        a(jSONObject2);
        return jSONObject2;
    }

    public static JSONObject ddlJson() {
        try {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObjectB = b(TikTokBusinessSdk.isGaidCollectionEnabled() ? TTIdentifierFactory.getGoogleAdIdInfo(TikTokBusinessSdk.getApplicationContext()) : null, true);
            jSONObjectB.put("user", TTUserInfo.f53671c.toJsonObject());
            jSONObject.put("tiktok_app_id", TikTokBusinessSdk.getTTAppId());
            jSONObject.put("context", jSONObjectB);
            jSONObject.put("timestamp", TimeUtil.getISO8601Timestamp(new Date(System.currentTimeMillis())));
            jSONObject.put("ip", SystemInfoUtil.getLocalIpAddress());
            String userAgent = SystemInfoUtil.getUserAgent();
            if (userAgent != null) {
                jSONObject.put("user_agent", userAgent);
            }
            return jSONObject;
        } catch (JSONException unused) {
            return null;
        }
    }

    private static void e(JSONObject jSONObject, TTAppEvent tTAppEvent) {
        try {
            JSONObject jSONObject2 = jSONObject.getJSONObject("device");
            if (tTAppEvent == null || jSONObject2 == null) {
                jSONObject2.put("version", SystemInfoUtil.getAndroidVersion());
                jSONObject2.remove("os_version");
            } else {
                jSONObject2.put("os_version", SystemInfoUtil.getAndroidVersion());
                jSONObject2.remove("version");
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    static String f() {
        return g().toLanguageTag();
    }

    private static Locale g() {
        return TikTokBusinessSdk.getApplicationContext().getResources().getConfiguration().getLocales().get(0);
    }

    public static JSONObject getBasePayload() {
        TTUtil.checkThread(f53659a);
        boolean z10 = TikTokBusinessSdk.isInSdkDebugMode().booleanValue() || TikTokBusinessSdk.isEnableDebugMode().booleanValue();
        try {
            JSONObject jSONObject = f53660b;
            if (jSONObject != null) {
                if (z10 != f53662d) {
                    if (z10) {
                        jSONObject.put("test_event_code", String.valueOf(TikTokBusinessSdk.getTTAppId()));
                        f53662d = true;
                    } else {
                        jSONObject.remove("test_event_code");
                        f53662d = false;
                    }
                }
                return f53660b;
            }
            JSONObject jSONObject2 = new JSONObject();
            if (TikTokBusinessSdk.onlyAppIdProvided()) {
                jSONObject2.put("app_id", TikTokBusinessSdk.getAppId());
            } else {
                jSONObject2.put("tiktok_app_id", TikTokBusinessSdk.getFirstTTAppIds());
            }
            if (z10) {
                jSONObject2.put("test_event_code", String.valueOf(TikTokBusinessSdk.getTTAppId()));
                f53662d = true;
            }
            jSONObject2.put("event_source", "APP_EVENTS_SDK");
            f53660b = jSONObject2;
            return jSONObject2;
        } catch (Exception e10) {
            TTCrashHandler.handleCrash(f53659a, e10, 2);
            JSONObject jSONObject3 = new JSONObject();
            f53660b = jSONObject3;
            return jSONObject3;
        }
    }

    public static JSONObject getBasePayloadWithTs() {
        JSONObject basePayload = getBasePayload();
        try {
            basePayload.put("timestamp", TimeUtil.getISO8601Timestamp(new Date()));
        } catch (Exception unused) {
        }
        return basePayload;
    }

    public static JSONObject getContextForApi(TTAppEvent tTAppEvent) throws JSONException {
        JSONObject jSONObject = new JSONObject(h(tTAppEvent).toString());
        jSONObject.put("user", tTAppEvent.getUserInfo().toJsonObject());
        return jSONObject;
    }

    public static JSONObject getHealthMonitorBase() throws JSONException {
        JSONObject jSONObject = f53661c;
        if (jSONObject != null) {
            jSONObject.put("device", d(jSONObject.getJSONObject("device")));
            f53661c.put("timestamp", TimeUtil.getISO8601Timestamp(new Date()));
            return f53661c;
        }
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject(h(null).getJSONObject(MBridgeConstans.DYNAMIC_VIEW_WX_APP).toString());
        jSONObject3.put("app_namespace", SystemInfoUtil.getPackageName());
        jSONObject2.put(MBridgeConstans.DYNAMIC_VIEW_WX_APP, jSONObject3);
        jSONObject2.put("library", h(null).get("library"));
        jSONObject2.put("device", d(h(null).getJSONObject("device")));
        jSONObject2.put("log_extra", (Object) null);
        f53661c = jSONObject2;
        jSONObject2.put("timestamp", TimeUtil.getISO8601Timestamp(new Date()));
        return f53661c;
    }

    private static JSONObject h(TTAppEvent tTAppEvent) throws JSONException {
        TTIdentifierFactory.c googleAdIdInfo;
        JSONObject jSONObject = f53663e;
        if (jSONObject != null) {
            e(jSONObject, tTAppEvent);
            return f53663e;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        TTIdentifierFactory.c cVar = null;
        try {
            TikTokBusinessSdk.getAppEventLogger().monitorMetric("did_start", TTUtil.getMetaWithTS(Long.valueOf(jCurrentTimeMillis)), null);
            googleAdIdInfo = TikTokBusinessSdk.isGaidCollectionEnabled() ? TTIdentifierFactory.getGoogleAdIdInfo(TikTokBusinessSdk.getApplicationContext()) : null;
        } catch (Exception unused) {
        }
        try {
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            TikTokBusinessSdk.getAppEventLogger().monitorMetric("did_end", TTUtil.getMetaWithTS(Long.valueOf(jCurrentTimeMillis2)).put("latency", jCurrentTimeMillis2 - jCurrentTimeMillis).put("success", (googleAdIdInfo.getAdId() == null || googleAdIdInfo.getAdId() == "") ? false : true), null);
        } catch (Exception unused2) {
            cVar = googleAdIdInfo;
            googleAdIdInfo = cVar;
        }
        JSONObject jSONObjectC = c(googleAdIdInfo);
        f53663e = jSONObjectC;
        e(jSONObjectC, tTAppEvent);
        return f53663e;
    }
}
