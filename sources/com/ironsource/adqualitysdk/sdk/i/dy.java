package com.ironsource.adqualitysdk.sdk.i;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public final class dy {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static Map<String, String> f1887 = new HashMap();

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static String m6705(String str) {
        String str2 = f1887.get(str);
        if (str2 != null) {
            return str2;
        }
        f1887.put(str, str);
        return str;
    }
}
