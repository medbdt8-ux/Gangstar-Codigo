package com.tiktok.appevents;

import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.ironsource.D5;
import com.ironsource.N6;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.Command;
import com.tiktok.TikTokBusinessSdk;
import com.tiktok.appevents.TTIdentifierFactory;
import com.tiktok.util.HttpRequestUtil;
import com.tiktok.util.SystemInfoUtil;
import com.tiktok.util.TTConst$ApiErrorCodes;
import com.tiktok.util.TTUtil;
import com.tiktok.util.TimeUtil;
import com.unity3d.services.core.properties.MadeWithUnityDetector;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
class TTRequest {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f53649a = "com.tiktok.appevents.TTRequest";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final v5.b f53650b = new v5.b(TTRequest.class.getCanonicalName(), TikTokBusinessSdk.getLogLevel());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static int f53651c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static int f53652d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static int f53653e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final TreeSet f53654f = new TreeSet();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final List f53655g = new ArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Map f53656h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Map f53657i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static String f53658j;

    static {
        HashMap map = new HashMap();
        f53656h = map;
        f53657i = new HashMap();
        f53658j = "tiktok-business-android-sdk";
        map.put("Content-Type", D5.L);
        map.put("Connection", "Keep-Alive");
        try {
            Class.forName(MadeWithUnityDetector.UNITY_PLAYER_CLASS_NAME);
            f53658j = "tiktok-business-unity-android-sdk";
        } catch (Throwable unused) {
        }
        String str = String.format("tiktok-business-android-sdk/%s/%s", "1.5.0", TikTokBusinessSdk.getApiAvailableVersion());
        f53656h.put(Command.HTTP_HEADER_USER_AGENT, str);
        Map map2 = f53657i;
        map2.put("Connection", "Keep-Alive");
        map2.put(Command.HTTP_HEADER_USER_AGENT, str);
        map2.put("Content-Type", D5.L);
    }

    private static void a() {
        boolean z10 = TikTokBusinessSdk.f53544c;
    }

    public static <T> List<List<T>> averageAssign(List<T> list, int i10) {
        ArrayList arrayList = new ArrayList();
        int size = list.size();
        int i11 = size % i10 == 0 ? size / i10 : (size / i10) + 1;
        for (int i12 = 0; i12 < i11; i12++) {
            int i13 = i12 * i10;
            arrayList.add(new ArrayList(list.subList(i13, Math.min(size, i13 + i10))));
        }
        return arrayList;
    }

    private static JSONObject b(TTAppEvent tTAppEvent) {
        if (tTAppEvent == null) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", tTAppEvent.getType());
            if (tTAppEvent.getEventName() != null) {
                jSONObject.put(NotificationCompat.CATEGORY_EVENT, tTAppEvent.getEventName());
            }
            if (!TextUtils.isEmpty(tTAppEvent.getEventId())) {
                jSONObject.put("event_id", tTAppEvent.getEventId());
            }
            jSONObject.put("timestamp", TimeUtil.getISO8601Timestamp(tTAppEvent.getTimeStamp()));
            if (TikTokBusinessSdk.isInSdkLDUMode().booleanValue()) {
                jSONObject.put("limited_data_use", true);
            }
            JSONObject jSONObject2 = new JSONObject(tTAppEvent.getPropertiesJson());
            if (jSONObject2.length() != 0) {
                jSONObject.put("properties", jSONObject2);
            }
            jSONObject.put("context", TTRequestBuilder.getContextForApi(tTAppEvent));
            if (SystemInfoUtil.getInstallReferrer() != null) {
                jSONObject.put("gp_referrer_install_ts", SystemInfoUtil.getInstallReferrer().getGpReferrerInstallTs());
                jSONObject.put("gp_referrer_click_ts", SystemInfoUtil.getInstallReferrer().getGpReferrerClickTs());
            }
            if (tTAppEvent.getScreenShot() != null) {
                jSONObject.put("screenshot", tTAppEvent.getScreenShot());
            }
            return jSONObject;
        } catch (JSONException e10) {
            TTCrashHandler.handleCrash(f53649a, e10, 2);
            return null;
        }
    }

    public static String fetchDeferredDeeplinkWithCompletion() {
        return HttpRequestUtil.doPost("https://" + TikTokBusinessSdk.getApiTrackDomain() + "/api/v1/app_sdk/ddl", f53656h, TTRequestBuilder.ddlJson().toString(), false);
    }

    public static JSONObject getBusinessSDKConfig() {
        JSONObject jSONObject;
        long jCurrentTimeMillis = System.currentTimeMillis();
        f53650b.info("Try to fetch global configs", new Object[0]);
        JSONObject jSONObject2 = new JSONObject();
        try {
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("id", TikTokBusinessSdk.getAppId());
            jSONObject3.put("tiktok_app_id", TikTokBusinessSdk.getTTAppId());
            jSONObject3.put("version", SystemInfoUtil.getAppVersionName());
            jSONObject2.put(MBridgeConstans.DYNAMIC_VIEW_WX_APP, jSONObject3);
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put(N6.H, "Android");
            TTIdentifierFactory.c googleAdIdInfo = TikTokBusinessSdk.isGaidCollectionEnabled() ? TTIdentifierFactory.getGoogleAdIdInfo(TikTokBusinessSdk.getApplicationContext()) : null;
            if (googleAdIdInfo != null) {
                jSONObject4.put(N6.V0, googleAdIdInfo.getAdId());
            }
            jSONObject4.put("version", SystemInfoUtil.getAndroidVersion());
            jSONObject2.put("device", jSONObject4);
            if (TikTokBusinessSdk.isInSdkDebugMode().booleanValue()) {
                jSONObject2.put("debug", "true");
            }
            JSONObject jSONObject5 = new JSONObject();
            jSONObject5.put("name", "tiktok/" + f53658j);
            jSONObject5.put("version", SystemInfoUtil.getSDKVersion());
            jSONObject5.put("smart_sdk_client_flag", TikTokBusinessSdk.isEdpEnable());
            jSONObject2.put("library", jSONObject5);
        } catch (Exception e10) {
            f53650b.error(e10, e10.getMessage(), new Object[0]);
        }
        v5.b bVar = f53650b;
        bVar.debug("https://analytics.us.tiktok.com/api/v1/app_sdk/config", new Object[0]);
        if (TextUtils.isEmpty(TikTokBusinessSdk.getTTAppId()) || TextUtils.isEmpty(TikTokBusinessSdk.getAppId())) {
            try {
                TikTokBusinessSdk.getAppEventLogger().monitorMetric("config_api", TTUtil.getMetaWithTS(Long.valueOf(jCurrentTimeMillis)).put("latency", System.currentTimeMillis() - jCurrentTimeMillis).put("success", false).put("log_id", ""), null);
            } catch (Exception unused) {
            }
            JSONObject jSONObject6 = new JSONObject();
            jSONObject6.optBoolean("enable_sdk", false);
            return jSONObject6;
        }
        String strDoPost = HttpRequestUtil.doPost("https://analytics.us.tiktok.com/api/v1/app_sdk/config", f53657i, jSONObject2.toString(), false);
        bVar.debug(strDoPost, new Object[0]);
        if (strDoPost != null) {
            try {
                JSONObject jSONObject7 = new JSONObject(strDoPost);
                jSONObject = ((Integer) jSONObject7.get("code")).intValue() == 0 ? (JSONObject) jSONObject7.get("data") : null;
                try {
                    bVar.info("Global config fetched: " + TTUtil.ppStr(jSONObject), new Object[0]);
                } catch (Exception e11) {
                    e = e11;
                    TTCrashHandler.handleCrash(f53649a, e, 2);
                }
            } catch (Exception e12) {
                e = e12;
                jSONObject = null;
            }
        } else {
            jSONObject = null;
        }
        try {
            TikTokBusinessSdk.getAppEventLogger().monitorMetric("config_api", TTUtil.getMetaWithTS(Long.valueOf(jCurrentTimeMillis)).put("latency", System.currentTimeMillis() - jCurrentTimeMillis).put("success", jSONObject != null).put("log_id", HttpRequestUtil.getLogIDFromApi(strDoPost)), null);
        } catch (Exception unused2) {
        }
        return jSONObject;
    }

    public static synchronized List<TTAppEvent> getSuccessfullySentRequests() {
        return f53655g;
    }

    public static synchronized List<TTAppEvent> reportAppEvent(JSONObject jSONObject, List<TTAppEvent> list, boolean z10) {
        String strDoPost;
        try {
            TTUtil.checkThread(f53649a);
            if (list != null && list.size() != 0) {
                f53651c = list.size();
                Iterator<TTAppEvent> it = list.iterator();
                while (it.hasNext()) {
                    f53654f.add(it.next().getUniqueId());
                }
                f53652d = 0;
                f53653e = 0;
                a();
                String str = "https://" + TikTokBusinessSdk.getApiTrackDomain() + "/api/v1/app_sdk/batch";
                ArrayList arrayList = new ArrayList();
                int size = 0;
                for (List list2 : averageAssign(list, 50)) {
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it2 = list2.iterator();
                    while (it2.hasNext()) {
                        JSONObject jSONObjectB = b((TTAppEvent) it2.next());
                        if (jSONObjectB != null) {
                            arrayList2.add(jSONObjectB);
                        }
                    }
                    try {
                        jSONObject.put("batch", new JSONArray((Collection) arrayList2));
                        strDoPost = HttpRequestUtil.doPost(str, f53656h, jSONObject.toString());
                    } catch (Throwable th) {
                        if (!z10) {
                            arrayList.addAll(list2);
                        }
                        TTCrashHandler.handleCrash(f53649a, th, 2);
                    }
                    if (z10) {
                        return null;
                    }
                    if (strDoPost == null) {
                        arrayList.addAll(list2);
                        f53652d += list2.size();
                    } else {
                        try {
                            int i10 = new JSONObject(strDoPost).getInt("code");
                            if (TikTokBusinessSdk.isInSdkDebugMode().booleanValue() || i10 == TTConst$ApiErrorCodes.API_ERROR.code.intValue() || i10 == TTConst$ApiErrorCodes.PARTIAL_SUCCESS.code.intValue()) {
                                size += list2.size();
                                f53652d += list2.size();
                            } else if (i10 != 0) {
                                arrayList.addAll(list2);
                                f53652d += list2.size();
                            } else {
                                f53653e += list2.size();
                                f53655g.addAll(list2);
                            }
                        } catch (JSONException e10) {
                            f53652d += list2.size();
                            arrayList.addAll(list2);
                            TTCrashHandler.handleCrash(f53649a, e10, 2);
                        }
                        f53650b.debug(TTUtil.ppStr(strDoPost), new Object[0]);
                    }
                    a();
                }
                v5.b bVar = f53650b;
                bVar.debug("Flushed %d events successfully", Integer.valueOf(f53653e));
                if (arrayList.size() != 0) {
                    bVar.debug("Failed to flush %d events, will save them to disk", Integer.valueOf(arrayList.size()));
                }
                if (size != 0) {
                    bVar.debug("Failed to flush " + size + " events, will discard them", new Object[0]);
                    TTAppEventLogger.f53596o = TTAppEventLogger.f53596o + size;
                    boolean z11 = TikTokBusinessSdk.f53544c;
                }
                bVar.debug("Failed to flush %d events in total", Integer.valueOf(f53652d));
                f53651c = 0;
                f53652d = 0;
                f53653e = 0;
                a();
                return arrayList;
            }
            return new ArrayList();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public static String reportMonitorEvent(JSONObject jSONObject) {
        return HttpRequestUtil.doPost("https://" + TikTokBusinessSdk.getApiTrackDomain() + "/api/v1/app_sdk/monitor", f53656h, jSONObject.toString());
    }
}
