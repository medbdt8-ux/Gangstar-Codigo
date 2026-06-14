package com.applovin.impl;

import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.mediation.MaxAdFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f8455a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f8456b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final k8 f8457c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List f8458d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List f8459e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f8460f = false;

    o(JSONObject jSONObject, Map map, MaxAdFormat maxAdFormat, com.applovin.impl.sdk.k kVar) {
        this.f8455a = JsonUtils.getString(jSONObject, "name", "");
        this.f8456b = JsonUtils.getString(jSONObject, "experiment", null);
        this.f8457c = a(jSONObject);
        this.f8458d = a("bidders", jSONObject, map, maxAdFormat, kVar);
        this.f8459e = a(com.ironsource.mediationsdk.d.f37856h, jSONObject, map, maxAdFormat, kVar);
    }

    public List a() {
        return this.f8458d;
    }

    public String b() {
        return this.f8456b;
    }

    public String c() {
        return this.f8455a;
    }

    public k8 d() {
        return this.f8457c;
    }

    public List e() {
        return this.f8459e;
    }

    public boolean f() {
        return this.f8460f;
    }

    private k8 a(JSONObject jSONObject) {
        return new k8(JsonUtils.getJSONObject(jSONObject, "targeting"));
    }

    private List a(String str, JSONObject jSONObject, Map map, MaxAdFormat maxAdFormat, com.applovin.impl.sdk.k kVar) {
        e3 e3Var;
        ArrayList arrayList = new ArrayList();
        JSONArray jSONArray = JsonUtils.getJSONArray(jSONObject, str, new JSONArray());
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            JSONObject jSONObject2 = JsonUtils.getJSONObject(jSONArray, i10, (JSONObject) null);
            if (jSONObject2 != null && (e3Var = (e3) map.get(JsonUtils.getString(jSONObject2, "adapter_class", ""))) != null) {
                if (e3Var.C()) {
                    this.f8460f = true;
                }
                arrayList.add(new i8(jSONObject2, maxAdFormat, e3Var, kVar));
            }
        }
        return arrayList;
    }
}
