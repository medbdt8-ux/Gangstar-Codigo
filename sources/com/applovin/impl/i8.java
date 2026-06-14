package com.applovin.impl;

import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.mediation.MaxAdFormat;
import com.ironsource.C3589ld;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class i8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final u2 f7631a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a4 f7632b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f7633c;

    public i8(JSONObject jSONObject, MaxAdFormat maxAdFormat, e3 e3Var, com.applovin.impl.sdk.k kVar) {
        JSONObject jSONObject2 = JsonUtils.getJSONObject(jSONObject, "bidder_placement", (JSONObject) null);
        if (jSONObject2 != null) {
            this.f7632b = new a4(jSONObject2, kVar);
        } else {
            this.f7632b = null;
        }
        this.f7631a = new u2(JsonUtils.getString(jSONObject, "name", ""), JsonUtils.getString(jSONObject, "display_name", ""), jSONObject2 != null, e3Var);
        JSONArray jSONArray = JsonUtils.getJSONArray(jSONObject, C3589ld.f37599c, new JSONArray());
        this.f7633c = new ArrayList(jSONArray.length());
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            JSONObject jSONObject3 = JsonUtils.getJSONObject(jSONArray, i10, (JSONObject) null);
            if (jSONObject3 != null) {
                this.f7633c.add(new a4(jSONObject3, kVar));
            }
        }
    }

    public a4 a() {
        return this.f7632b;
    }

    public u2 b() {
        return this.f7631a;
    }

    public List c() {
        return this.f7633c;
    }

    public boolean d() {
        return this.f7632b != null;
    }
}
