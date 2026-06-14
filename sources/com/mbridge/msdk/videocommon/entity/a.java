package com.mbridge.msdk.videocommon.entity;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f47121a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f47122b;

    public a(String str, String str2) {
        this.f47121a = str;
        this.f47122b = str2;
    }

    public static a a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            return new a(jSONObject.optString("appId"), jSONObject.optString("placementId"));
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }
}
