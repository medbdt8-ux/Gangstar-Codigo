package com.tiktok.util;

import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.tiktok.TikTokBusinessSdk;
import com.tiktok.appevents.TTCrashHandler;
import java.util.Arrays;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;
import v5.a;
import v5.b;

/* JADX INFO: loaded from: classes8.dex */
public class TTUtil {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final b f53846a = new b(TTUtil.class.getName(), TikTokBusinessSdk.getLogLevel());

    public static void checkThread(String str) {
        if (Looper.getMainLooper() == Looper.myLooper()) {
            TTCrashHandler.handleCrash(str, new IllegalStateException("Current method should be called in a non-main thread"), 2);
        }
    }

    public static JSONObject getMetaException(@Nullable Throwable th, @Nullable Long l10, int i10) {
        JSONObject metaWithTS = getMetaWithTS(l10);
        try {
            if (th != null) {
                while (th.getCause() != null && th.getCause() != th) {
                    th = th.getCause();
                }
                metaWithTS.put("ex_class", th.getStackTrace()[0].getClassName());
                metaWithTS.put("ex_method", th.getStackTrace()[0].getMethodName());
                metaWithTS.put("ex_args", th.getStackTrace()[0].getFileName() + " " + th.getStackTrace()[0].getLineNumber());
                metaWithTS.put("ex_msg", th.getMessage());
                metaWithTS.put("ex_type", i10);
                String[] strArr = new String[15];
                for (int i11 = 0; i11 < 15; i11++) {
                    if (th.getStackTrace()[i11] != null) {
                        strArr[i11] = th.getStackTrace()[i11].toString();
                    }
                }
                metaWithTS.put("ex_stack", Arrays.toString(strArr));
                metaWithTS.put("success", false);
            } else {
                metaWithTS.put("success", true);
            }
        } catch (Exception unused) {
        }
        return metaWithTS;
    }

    public static JSONObject getMetaWithTS(@Nullable Long l10) {
        if (l10 == null) {
            l10 = Long.valueOf(System.currentTimeMillis());
        }
        try {
            return new JSONObject().put("ts", l10);
        } catch (Exception unused) {
            return new JSONObject();
        }
    }

    public static JSONObject getMonitorException(@Nullable Throwable th, @Nullable Long l10, int i10) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("type", "exception");
            jSONObject.put("name", "exception");
            jSONObject.put("meta", getMetaException(th, l10, i10));
            jSONObject.put("extra", (Object) null);
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    public static String getOrGenAnoId(Context context, boolean z10) {
        a aVar = new a(context);
        String str = aVar.get("com.tiktok.sdk.anonymousId");
        if (!TextUtils.isEmpty(str) && !z10) {
            return str;
        }
        String string = UUID.randomUUID().toString();
        aVar.set("com.tiktok.sdk.anonymousId", string);
        f53846a.info("AnonymousId reset to " + string, new Object[0]);
        return string;
    }

    public static s5.a getSensigInfo(Context context) {
        a aVar = new a(context);
        int i10 = aVar.getInt("com.tiktok.sdk.anonymousId.version");
        String str = aVar.get("com.tiktok.sdk.anonymousId.list");
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return new s5.a(i10, str);
    }

    public static String ppStr(JSONObject jSONObject) {
        if (jSONObject == null) {
            return "null";
        }
        try {
            return jSONObject.toString(4);
        } catch (JSONException unused) {
            return "";
        }
    }

    public static void setSensigInfo(Context context, s5.a aVar) {
        if (aVar == null) {
            return;
        }
        a aVar2 = new a(context);
        aVar2.set("com.tiktok.sdk.anonymousId.version", Integer.valueOf(aVar.f82416b));
        aVar2.set("com.tiktok.sdk.anonymousId.list", aVar.f82415a);
    }

    public static String ppStr(String str) {
        try {
            return ppStr(new JSONObject(str));
        } catch (JSONException unused) {
            return "";
        }
    }
}
