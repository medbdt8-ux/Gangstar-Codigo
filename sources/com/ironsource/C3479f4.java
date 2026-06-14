package com.ironsource;

import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.f4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public class C3479f4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f37124a = "SSA_CORE.SDKController.runFunction";

    public static String a(C3496g4 c3496g4) {
        return String.format("%1$s('%2$s%3$s'%4$s)", f37124a, c3496g4.b(), a(c3496g4.c()), b(c3496g4));
    }

    private static String b(C3496g4 c3496g4) {
        return (c3496g4.d() == null || c3496g4.a() == null) ? "" : String.format(", '%1$s', '%2$s'", c3496g4.d(), c3496g4.a());
    }

    private static String a(JSONObject jSONObject) {
        if (jSONObject != null && jSONObject.length() != 0) {
            return jSONObject.toString();
        }
        return "";
    }
}
