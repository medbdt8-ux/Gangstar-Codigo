package com.applovin.impl;

import com.applovin.impl.sdk.utils.JsonUtils;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class a7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f6763a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Integer f6764b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f6765c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f6766d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Boolean f6767e;

    public enum a {
        TCF_VENDOR,
        ATP_NETWORK,
        OTHER;

        /* JADX INFO: Access modifiers changed from: private */
        public static a b(int i10) {
            return i10 != 0 ? i10 != 1 ? OTHER : ATP_NETWORK : TCF_VENDOR;
        }
    }

    public a7(JSONObject jSONObject, String str) {
        this.f6766d = str;
        this.f6763a = a.b(JsonUtils.getInt(jSONObject, "type", a.OTHER.ordinal()));
        this.f6764b = JsonUtils.getInteger(jSONObject, "id", null);
        this.f6765c = JsonUtils.getString(jSONObject, "name", null);
    }

    public void a(Boolean bool) {
        this.f6767e = bool;
    }

    public String b() {
        return this.f6766d;
    }

    public String c() {
        return this.f6765c;
    }

    public Integer d() {
        return this.f6764b;
    }

    public String e() {
        Boolean bool = this.f6767e;
        return "\n" + this.f6766d + " - " + (bool != null ? String.valueOf(bool) : p0.b().a(com.applovin.impl.sdk.k.o()));
    }

    public a f() {
        return this.f6763a;
    }

    public Boolean a() {
        return this.f6767e;
    }
}
