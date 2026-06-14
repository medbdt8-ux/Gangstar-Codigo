package com.bytedance.sdk.component.qdl;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes4.dex */
class exc {
    private static boolean qdl;

    static String qdl(Throwable th) {
        StringBuilder sb2 = new StringBuilder("{\"code\":");
        sb2.append(th instanceof jtx ? ((jtx) th).qdl : 0);
        sb2.append("}");
        return sb2.toString();
    }

    static String qdl(String str, boolean z10) {
        if (TextUtils.isEmpty(str)) {
            return "{\"code\":1}";
        }
        String strSubstring = (!qdl || z10) ? "" : str.substring(1, str.length() - 1);
        String strConcat = "{\"code\":1,\"__data\":".concat(String.valueOf(str));
        if (strSubstring.isEmpty()) {
            return strConcat + "}";
        }
        return strConcat + "," + strSubstring + "}";
    }

    static String qdl() {
        return "";
    }

    static void qdl(boolean z10) {
        qdl = z10;
    }
}
