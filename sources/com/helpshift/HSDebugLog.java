package com.helpshift;

import android.util.Log;
import androidx.media3.exoplayer.upstream.CmcdHeadersFactory;
import com.helpshift.HSDebugLog;
import com.helpshift.core.HSContext;
import com.helpshift.log.HSLogger;
import com.helpshift.util.Utils;
import com.singular.sdk.internal.Constants;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class HSDebugLog {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ExecutorService f30889a = Executors.newSingleThreadExecutor(new e4.a("debugLogThread"));

    private static void b(final Integer num, final String str, final String str2, final Throwable th) {
        if (Utils.isEmpty(str2)) {
            str2 = "";
        }
        if (str2.length() > 10000) {
            str2 = str2.substring(0, 10000);
        }
        if (Utils.isEmpty(str)) {
            str = "";
        }
        if (str.length() > 100) {
            str = str.substring(0, 100);
        }
        try {
            f30889a.submit(new Runnable() { // from class: y3.b
                @Override // java.lang.Runnable
                public final void run() {
                    HSDebugLog.f(num, str, str2, th);
                }
            });
        } catch (Exception e10) {
            HSLogger.e("DebugLog", "Error executing Debug logs update", e10);
        }
    }

    private static JSONObject c(Integer num, String str, String str2, Throwable th) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(CmcdHeadersFactory.STREAM_TYPE_LIVE, num);
            jSONObject.put("t", str);
            jSONObject.put("m", str2);
            if (th != null) {
                jSONObject.put(Constants.RequestBody.EXTRA_ATTRIBUTES_KEY, getStackTraceString(th));
            }
            return jSONObject;
        } catch (JSONException e10) {
            HSLogger.e("DebugLog", "Failed to create JSONObject debugLog", e10);
            return new JSONObject();
        }
    }

    public static int d(String str, String str2) {
        return d(str, str2, null);
    }

    public static int e(String str, String str2) {
        return e(str, str2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void f(Integer num, String str, String str2, Throwable th) {
        try {
            JSONObject jSONObjectC = c(num, str, str2, th);
            if (jSONObjectC.length() != 0) {
                HSContext.getInstance().getConfigManager().addDebugLog(jSONObjectC);
            }
        } catch (Exception e10) {
            HSLogger.e("DebugLog", "Failed to update DebugLog", e10);
        }
    }

    public static String getStackTraceString(Throwable th) {
        String stackTraceString = Log.getStackTraceString(th);
        return !Utils.isEmpty(stackTraceString) ? stackTraceString.length() > 5000 ? stackTraceString.substring(0, 5000) : stackTraceString : "";
    }

    public static int i(String str, String str2) {
        return i(str, str2, null);
    }

    public static boolean isLoggable(String str, int i10) {
        return Log.isLoggable(str, i10);
    }

    public static int v(String str, String str2) {
        return v(str, str2, null);
    }

    public static int w(String str, String str2) {
        return w(str, str2, null);
    }

    public static int wtf(String str, String str2) {
        return wtf(str, str2, null);
    }

    public static int d(String str, String str2, Throwable th) {
        int iD = Log.d(str, str2, th);
        b(3, str, str2, th);
        return iD;
    }

    public static int e(String str, String str2, Throwable th) {
        int iE = Log.e(str, str2, th);
        b(6, str, str2, th);
        return iE;
    }

    public static int i(String str, String str2, Throwable th) {
        int i10 = Log.i(str, str2, th);
        b(4, str, str2, th);
        return i10;
    }

    public static int v(String str, String str2, Throwable th) {
        int iV = Log.v(str, str2, th);
        b(2, str, str2, th);
        return iV;
    }

    public static int w(String str, String str2, Throwable th) {
        int iE = Log.e(str, str2, th);
        b(5, str, str2, th);
        return iE;
    }

    public static int wtf(String str, Throwable th) {
        return wtf(str, "", th);
    }

    public static int wtf(String str, String str2, Throwable th) {
        int iWtf = Log.wtf(str, str2, th);
        b(-1, str, str2, th);
        return iWtf;
    }

    public static int w(String str, Throwable th) {
        return w(str, "", th);
    }
}
