package com.ironsource.sdk.utils;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class IronSourceQaProperties {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static IronSourceQaProperties f39428a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Map<String, String> f39429b = new HashMap();

    private IronSourceQaProperties() {
    }

    public static IronSourceQaProperties getInstance() {
        if (f39428a == null) {
            f39428a = new IronSourceQaProperties();
        }
        return f39428a;
    }

    public static boolean isInitialized() {
        return f39428a != null;
    }

    public Map<String, String> getParameters() {
        return f39429b;
    }

    public void setQaParameter(String str, String str2) {
        if (str == null || str2 == null) {
            return;
        }
        f39429b.put(str, str2);
    }
}
