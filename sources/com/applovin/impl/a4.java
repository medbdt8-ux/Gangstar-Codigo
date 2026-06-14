package com.applovin.impl;

import com.applovin.impl.sdk.utils.JsonUtils;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class a4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f6757a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f6758b;

    public a4(JSONObject jSONObject, com.applovin.impl.sdk.k kVar) {
        this.f6757a = JsonUtils.getString(jSONObject, "id", "");
        this.f6758b = JsonUtils.getString(jSONObject, "price", null);
    }

    public String a() {
        return this.f6757a;
    }

    public String b() {
        return this.f6758b;
    }
}
