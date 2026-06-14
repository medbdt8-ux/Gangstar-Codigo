package com.mbridge.msdk.advanced.common;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Map<String, Boolean> f40108a = new HashMap();

    public static void a(String str, boolean z10) {
        f40108a.put(str, Boolean.valueOf(z10));
    }

    public static void b(String str) {
        f40108a.remove(str);
    }

    public static boolean a(String str) {
        if (f40108a.containsKey(str)) {
            return f40108a.get(str).booleanValue();
        }
        return false;
    }
}
