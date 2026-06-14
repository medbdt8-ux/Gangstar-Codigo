package com.fyber.inneractive.sdk.util;

import com.google.android.gms.measurement.AppMeasurement;

/* JADX INFO: loaded from: classes5.dex */
public abstract class j1 {
    public static boolean a(String str) {
        int i10 = com.fyber.inneractive.sdk.config.k.f15345a;
        String property = System.getProperty("ia.testEnvironmentConfiguration.response");
        return property != null && property.trim().length() > 0 && str != null && str.toLowerCase().startsWith("fyberInternalTesting".toLowerCase()) && str.contains(AppMeasurement.CRASH_ORIGIN);
    }
}
