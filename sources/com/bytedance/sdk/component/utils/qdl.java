package com.bytedance.sdk.component.utils;

import android.os.Build;
import android.text.TextUtils;
import java.security.SecureRandom;
import java.util.Random;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class qdl {

    /* JADX INFO: renamed from: com.bytedance.sdk.component.utils.qdl$qdl, reason: collision with other inner class name */
    static class C0205qdl {
        static final Random qdl = qdl.lnr();
    }

    public static String lnr(String str) {
        if (TextUtils.isEmpty(str) || str.length() < 49) {
            return str;
        }
        String strQdl = qdl(str.substring(1, 33), 32);
        String strSubstring = str.substring(33, 49);
        return (strSubstring == null || strQdl == null) ? str : com.bytedance.sdk.component.mml.qdl.ud(str.substring(49), strSubstring, strQdl);
    }

    public static JSONObject qdl(JSONObject jSONObject) {
        return jSONObject == null ? new JSONObject() : qdl(jSONObject.toString());
    }

    public static String ud(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        String strQdl = qdl();
        String strQdl2 = qdl(strQdl, 32);
        String strUd = ud();
        return 3 + strQdl + strUd + ((strQdl2 == null || strUd == null) ? null : com.bytedance.sdk.component.mml.qdl.qdl(str, strUd, strQdl2));
    }

    public static JSONObject qdl(String str) {
        JSONObject jSONObject = new JSONObject();
        if (TextUtils.isEmpty(str)) {
            return jSONObject;
        }
        try {
            try {
                String strUd = ud(str);
                if (!TextUtils.isEmpty(strUd)) {
                    jSONObject.put("message", strUd);
                    jSONObject.put("cypher", 3);
                } else {
                    jSONObject.put("message", str);
                    jSONObject.put("cypher", 0);
                }
            } catch (Throwable th) {
                th.getMessage();
            }
        } catch (Throwable unused) {
            jSONObject.put("message", str);
            jSONObject.put("cypher", 0);
        }
        return jSONObject;
    }

    public static Random lnr() {
        if (Build.VERSION.SDK_INT >= 26) {
            try {
                return SecureRandom.getInstanceStrong();
            } catch (Throwable unused) {
                return new SecureRandom();
            }
        }
        return new SecureRandom();
    }

    public static String ud() {
        String strQdl = qdl(8);
        if (strQdl == null || strQdl.length() != 16) {
            return null;
        }
        return strQdl;
    }

    public static String qdl() {
        String strQdl = qdl(16);
        if (strQdl == null || strQdl.length() != 32) {
            return null;
        }
        return strQdl;
    }

    public static String qdl(String str, int i10) {
        if (str == null || str.length() != i10) {
            return null;
        }
        int i11 = i10 / 2;
        return str.substring(i11, i10) + str.substring(0, i11);
    }

    public static String qdl(int i10) {
        try {
            byte[] bArr = new byte[i10];
            C0205qdl.qdl.nextBytes(bArr);
            return mzz.qdl(bArr);
        } catch (Exception unused) {
            return null;
        }
    }
}
