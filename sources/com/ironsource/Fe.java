package com.ironsource;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class Fe {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f34938a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f34939b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private JSONObject f34940c;

    public Fe(String str, String str2, JSONObject jSONObject) {
        this.f34938a = str;
        this.f34939b = str2;
        this.f34940c = jSONObject;
    }

    public JSONObject a() {
        return this.f34940c;
    }

    public String b() {
        return this.f34939b;
    }

    public String c() {
        return this.f34938a;
    }
}
