package io.bidmachine.ads.networks.gam;

import android.text.TextUtils;
import io.bidmachine.core.Utils;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class t {
    static s a(String str, String str2, String str3, Map map) {
        return new s(str, Float.parseFloat(str2), Float.parseFloat(str3), map);
    }

    static s b(String str, Map map) {
        if (map.isEmpty()) {
            return null;
        }
        String str2 = (String) map.get("score");
        if (TextUtils.isEmpty(str2)) {
            return null;
        }
        String str3 = (String) map.get("price");
        if (TextUtils.isEmpty(str3)) {
            return null;
        }
        return a(str, str2, str3, map);
    }

    static s c(String str, JSONObject jSONObject) {
        try {
            return b(str, Utils.toMap(jSONObject));
        } catch (Throwable unused) {
            return null;
        }
    }
}
