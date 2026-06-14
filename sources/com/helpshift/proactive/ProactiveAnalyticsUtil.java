package com.helpshift.proactive;

import a4.e;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.helpshift.util.JsonUtils;
import com.helpshift.util.Utils;
import com.ironsource.N6;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import q4.z;
import r4.c;

/* JADX INFO: loaded from: classes7.dex */
public class ProactiveAnalyticsUtil {

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f31192a;

        static {
            int[] iArr = new int[ProactiveInAppDismissType.values().length];
            f31192a = iArr;
            try {
                iArr[ProactiveInAppDismissType.AUTO_DISMISS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f31192a[ProactiveInAppDismissType.SWIPE_DISMISS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f31192a[ProactiveInAppDismissType.CROSS_BUTTON.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f31192a[ProactiveInAppDismissType.OUTSIDE_CLICK.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f31192a[ProactiveInAppDismissType.NAVIGATE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public static void addActionType(String str, Map<String, Object> map) {
        map.put(DownloadCommon.DOWNLOAD_REPORT_CANCEL, str);
    }

    public static void addDismissType(ProactiveInAppDismissType proactiveInAppDismissType, Map<String, Object> map) {
        int i10 = a.f31192a[proactiveInAppDismissType.ordinal()];
        map.put(N6.f35446w0, i10 != 1 ? i10 != 2 ? i10 != 3 ? i10 != 4 ? i10 != 5 ? "unknown" : "navigate" : "outsideTap" : "close" : "slide" : TtmlNode.TEXT_EMPHASIS_AUTO);
    }

    public static void addIsForegroundEventType(Map<String, Object> map, boolean z10) {
        map.put("if", Boolean.valueOf(z10));
    }

    public static void addPriority(int i10, Map<String, Object> map) {
        if (i10 == -1) {
            return;
        }
        map.put("p", Integer.valueOf(i10));
    }

    public static void addViewTime(long j10, Map<String, Object> map) {
        if (j10 == 0) {
            return;
        }
        map.put("tv", Long.valueOf(j10));
    }

    public static Map<String, Object> getBackgroundEventData(c cVar, long j10) {
        String lastProactiveNotificationData = cVar.getLastProactiveNotificationData();
        HashMap map = new HashMap();
        map.put(CampaignEx.JSON_KEY_AD_AL, Long.valueOf(j10));
        if (Utils.isNotEmpty(lastProactiveNotificationData) && JsonUtils.isValidJsonString(lastProactiveNotificationData)) {
            JSONObject jSONObject = new JSONObject(lastProactiveNotificationData);
            if (System.currentTimeMillis() > jSONObject.optLong("expiry")) {
                cVar.storeLastProactiveNotificationData("");
                return map;
            }
            String strOptString = jSONObject.optString("notificationId");
            String strOptString2 = jSONObject.optString("analyticsId");
            long jOptLong = jSONObject.optLong("deliveryTime");
            map.put("p_nId", strOptString);
            map.put("p_aId", strOptString2);
            map.put("p_td", Long.valueOf(jOptLong));
        }
        return map;
    }

    public static Map<String, Object> getCommonEventData(String str, String str2, long j10) {
        HashMap map = new HashMap();
        if (!Utils.isEmpty(str)) {
            map.put("nId", str);
        }
        if (!Utils.isEmpty(str2)) {
            map.put("aId", str2);
        }
        if (j10 != 0) {
            map.put("td", Long.valueOf(j10));
        }
        return map;
    }

    public static void sendInAppEventToAnalytics(e eVar, String str, long j10, Map<String, Object> map) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("t", str);
        jSONObject.put("ts", j10);
        jSONObject.put("d", new JSONObject(map));
        eVar.sendInAppEventToServer(jSONObject);
    }

    public static Map<String, Object> getCommonEventData(z zVar) {
        if (zVar == null) {
            return new HashMap();
        }
        return getCommonEventData(zVar.f81817a, zVar.f81818b, zVar.f81830n);
    }
}
