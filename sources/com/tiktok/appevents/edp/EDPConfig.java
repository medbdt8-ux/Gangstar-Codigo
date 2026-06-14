package com.tiktok.appevents.edp;

import android.text.TextUtils;
import com.tiktok.TikTokBusinessSdk;
import com.tiktok.util.TTUtil;
import java.util.HashSet;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;
import s5.a;

/* JADX INFO: loaded from: classes8.dex */
public class EDPConfig {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f53773a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f53774b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static boolean f53775c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static boolean f53776d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static boolean f53777e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static boolean f53778f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static int f53779g = 12;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static double f53780h = 0.0d;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static double f53781i = 1.0d;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static Set f53782j = new HashSet();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static String f53783k = "([a-zA-Z0-9._-]+@[a-zA-Z0-9._-]+\\.[a-zA-Z0-9._-]+)|(\\+?0?86-?)?1[3-9]\\d{9}|(\\+\\d{1,2}\\s?)?\\(?\\d{3}\\)?[\\s.-]?\\d{3}[\\s.-]?\\d{4}";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static int f53784l = 0;

    public static void optConfig(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            boolean zOptBoolean = jSONObject.optBoolean("enable_sdk", false);
            f53773a = zOptBoolean;
            boolean z10 = true;
            f53774b = zOptBoolean && jSONObject.optBoolean("enable_app_launch_track", false);
            f53775c = f53773a && jSONObject.optBoolean("enable_page_show_track", false);
            f53776d = f53773a && jSONObject.optBoolean("enable_click_track", false);
            f53777e = f53773a && jSONObject.optBoolean("enable_webview_request_track", false);
            if (!f53773a || !jSONObject.optBoolean("enable_pay_show_track", false)) {
                z10 = false;
            }
            f53778f = z10;
            f53779g = jSONObject.optInt("page_detail_upload_deep_count", 0);
            f53780h = jSONObject.optDouble("time_diff_frequency_control", 0.0d);
            f53781i = jSONObject.optDouble("report_frequency_control", 0.0d);
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("button_black_list");
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("sensig_filtering_regex_list");
            f53782j.clear();
            for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
                if (!TextUtils.isEmpty(jSONArrayOptJSONArray.getString(i10))) {
                    f53782j.add(jSONArrayOptJSONArray.getString(i10));
                }
            }
            if (TextUtils.isEmpty(jSONArrayOptJSONArray2.getString(0))) {
                return;
            }
            f53783k = jSONArrayOptJSONArray2.getString(0);
            f53784l = jSONObject.optInt("sensig_filtering_regex_version");
            TTUtil.setSensigInfo(TikTokBusinessSdk.getApplicationContext(), new a(f53784l, f53783k));
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
