package com.bytedance.sdk.openadsdk.mml;

import android.app.ActivityManager;
import android.os.Build;
import com.bytedance.sdk.component.utils.aaj;
import java.lang.reflect.Method;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class jpc {
    private static Method lnr = null;
    private static Method mml = null;
    private static boolean mzz = false;
    private static Method qdl;

    /* JADX INFO: renamed from: ud, reason: collision with root package name */
    private static Class<?> f13264ud;

    static {
        ud();
    }

    private static boolean lnr() {
        return com.bytedance.sdk.openadsdk.jyq.qdl.qdl("s_i_e", 0) == 1;
    }

    public static JSONObject qdl() {
        JSONObject jSONObject;
        Method method;
        List list;
        Method method2;
        Method method3;
        int i10 = Build.VERSION.SDK_INT;
        JSONObject jSONObject2 = null;
        if (i10 < 35 || !lnr()) {
            return null;
        }
        ud();
        try {
            jSONObject = new JSONObject();
        } catch (Throwable th) {
            th = th;
        }
        try {
            ActivityManager activityManager = (ActivityManager) com.bytedance.sdk.openadsdk.core.yt.qdl().getSystemService(ActivityManager.class);
            if (activityManager != null && (method = qdl) != null && (list = (List) method.invoke(activityManager, 1)) != null && !list.isEmpty()) {
                Object obj = list.get(0);
                if (i10 >= 36 && obj != null && (method3 = lnr) != null) {
                    jSONObject.put("start_component", ((Integer) method3.invoke(obj, null)).intValue());
                }
                if (obj != null && (method2 = mml) != null) {
                    jSONObject.put("start_reason", ((Integer) method2.invoke(obj, null)).intValue());
                }
            }
            return jSONObject;
        } catch (Throwable th2) {
            th = th2;
            jSONObject2 = jSONObject;
            aaj.lnr(th.getMessage(), new Object[0]);
            return jSONObject2;
        }
    }

    private static void ud() {
        int i10;
        if (mzz || (i10 = Build.VERSION.SDK_INT) < 35) {
            return;
        }
        try {
            if (lnr()) {
                qdl = ActivityManager.class.getMethod("getHistoricalProcessStartReasons", Integer.TYPE);
                Class<?> cls = Class.forName("android.app.ApplicationStartInfo");
                f13264ud = cls;
                mml = cls.getMethod("getReason", null);
                if (i10 >= 36) {
                    lnr = f13264ud.getMethod("getStartComponent", null);
                }
                mzz = true;
            }
        } catch (Throwable th) {
            aaj.lnr(th.getMessage(), new Object[0]);
        }
    }
}
