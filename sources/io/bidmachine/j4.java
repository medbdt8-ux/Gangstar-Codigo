package io.bidmachine;

import android.content.Context;
import android.content.res.AssetManager;
import android.text.TextUtils;
import io.bidmachine.core.Logger;
import io.bidmachine.core.Utils;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
abstract class j4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final Map f57105a = new ConcurrentHashMap();

    private static k4 a(AssetManager assetManager, String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            String strF = f(assetManager, str);
            if (TextUtils.isEmpty(strF)) {
                return null;
            }
            JSONObject jSONObject = new JSONObject(strF);
            String strOptString = jSONObject.optString("name");
            String strOptString2 = jSONObject.optString("version");
            String strOptString3 = jSONObject.optString("classpath");
            String strOptString4 = jSONObject.optString("sdk_version");
            if (!TextUtils.isEmpty(strOptString) && !TextUtils.isEmpty(strOptString2) && !TextUtils.isEmpty(strOptString3) && !TextUtils.isEmpty(strOptString4)) {
                return new k4(strOptString, strOptString2, strOptString3, strOptString4);
            }
        } catch (Exception unused) {
        }
        return null;
    }

    private static k4 b(AssetManager assetManager, String str) {
        k4 k4VarA = a(assetManager, str);
        if (k4VarA != null) {
            f57105a.put(k4VarA.getName(), k4VarA);
        }
        return k4VarA;
    }

    static void c(Context context) {
        String[] list;
        if (f57105a.isEmpty()) {
            try {
                AssetManager assets = context.getAssets();
                if (assets == null || (list = assets.list("bm_networks")) == null) {
                    return;
                }
                for (String str : list) {
                    b(assets, str);
                }
            } catch (Exception unused) {
            }
        }
    }

    static k4 d(Context context, String str) {
        Map map = f57105a;
        if (map.containsKey(str)) {
            return (k4) map.get(str);
        }
        try {
            AssetManager assets = context.getAssets();
            if (assets == null) {
                return null;
            }
            return b(assets, str + ".bmnetwork");
        } catch (Exception unused) {
            return null;
        }
    }

    static Map e(Context context) {
        Map map = f57105a;
        if (!map.isEmpty()) {
            return map;
        }
        c(context);
        return map;
    }

    private static String f(AssetManager assetManager, String str) {
        try {
            return Utils.streamToString(assetManager.open("bm_networks/" + str));
        } catch (Throwable th) {
            Logger.w(th);
            return null;
        }
    }
}
