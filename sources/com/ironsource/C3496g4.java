package com.ironsource;

import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.g4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public class C3496g4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f37185a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private JSONObject f37186b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f37187c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f37188d;

    public C3496g4(String str) {
        this.f37185a = str;
    }

    public String a() {
        return this.f37188d;
    }

    public String b() {
        return this.f37185a;
    }

    public JSONObject c() {
        return this.f37186b;
    }

    public String d() {
        return this.f37187c;
    }

    public C3496g4(String str, JSONObject jSONObject) {
        this.f37185a = str;
        this.f37186b = jSONObject;
    }

    public C3496g4(String str, String str2, String str3) {
        this.f37185a = str;
        this.f37187c = str2;
        this.f37188d = str3;
    }

    public C3496g4(String str, JSONObject jSONObject, String str2, String str3) {
        this.f37185a = str;
        this.f37186b = jSONObject;
        this.f37187c = str2;
        this.f37188d = str3;
    }
}
