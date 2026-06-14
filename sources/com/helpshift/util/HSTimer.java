package com.helpshift.util;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class HSTimer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Map f31277a = new HashMap();

    public static long endTimer(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (Utils.isEmpty(str)) {
            return -1L;
        }
        Map map = f31277a;
        if (map.containsKey(str)) {
            return jCurrentTimeMillis - ((Long) map.remove(str)).longValue();
        }
        return -1L;
    }

    public static void setStartTime(String str) {
        f31277a.put(str, Long.valueOf(System.currentTimeMillis()));
    }
}
