package com.tiktok.appevents.edp;

import com.tiktok.TikTokBusinessSdk;
import java.util.Random;
import org.json.JSONArray;
import org.json.JSONObject;
import s5.c;

/* JADX INFO: loaded from: classes8.dex */
public class TTEDPEventTrack {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static c f53785a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static long f53786b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static boolean f53787c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static volatile boolean f53788d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static volatile boolean f53789e = false;

    public static boolean checkUpload() {
        return new Random().nextDouble() <= EDPConfig.f53781i;
    }

    public static void trackAppLaunch(String str, String str2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("refer", str);
            jSONObject.put("source_url", str2);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("meta", jSONObject);
            if (TikTokBusinessSdk.isInitialized()) {
                TikTokBusinessSdk.getAppEventLogger().trackEdp("app_launch", jSONObject2, null);
            } else if (f53785a == null && !f53787c) {
                f53785a = new c(jSONObject, System.currentTimeMillis());
            }
        } catch (Throwable unused) {
        }
    }

    public static void trackClick(String str, float f10, float f11, int i10, int i11, String str2, String str3, JSONObject jSONObject, int i12, long j10) {
        try {
            f53786b = System.currentTimeMillis();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("click_position_x", f10);
            jSONObject2.put("click_position_y", f11);
            jSONObject2.put("click_size_w", i10);
            jSONObject2.put("click_size_h", i11);
            jSONObject2.put("click_button_text", str2);
            jSONObject2.put("current_page_name", str3);
            jSONObject2.put("page_components", jSONObject);
            jSONObject2.put("page_deep_count", i12);
            jSONObject2.put("click_duration", j10);
            jSONObject2.put("class_name", str);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("meta", jSONObject2);
            TikTokBusinessSdk.getAppEventLogger().trackEdp("click", jSONObject3, null);
            f53788d = false;
        } catch (Throwable unused) {
        }
    }

    public static void trackFirstAppLaunch() {
        try {
            if (f53785a != null) {
                f53787c = true;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("meta", f53785a.getProp());
                TikTokBusinessSdk.getAppEventLogger().trackEdp("app_launch", jSONObject, null);
                f53785a = null;
            }
        } catch (Exception unused) {
        }
    }

    public static void trackPageShow(String str, int i10, boolean z10, JSONObject jSONObject, int i11) {
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("current_page_name", str);
            jSONObject2.put("index", i10);
            jSONObject2.put("from_background", z10);
            jSONObject2.put("page_components", jSONObject);
            jSONObject2.put("page_deep_count", i11);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("meta", jSONObject2);
            TikTokBusinessSdk.getAppEventLogger().trackEdp("page_show", jSONObject3, null);
            f53789e = false;
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static void trackPayShow(int i10, JSONArray jSONArray) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", i10);
            jSONObject.put("sku_info", jSONArray);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("meta", jSONObject);
            TikTokBusinessSdk.getAppEventLogger().trackEdp("pay_show", jSONObject2, null);
        } catch (Throwable unused) {
        }
    }

    public static void trackUnityEvent(String str, JSONObject jSONObject) {
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("meta", jSONObject);
            jSONObject2.put("api_platform", jSONObject.remove("api_platform"));
            TikTokBusinessSdk.getAppEventLogger().trackEdp(str, jSONObject2, null);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static void trackWebviewRequest(String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("url", str);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("meta", jSONObject);
            TikTokBusinessSdk.getAppEventLogger().trackEdp("webview_request", jSONObject2, null);
        } catch (Throwable unused) {
        }
    }
}
