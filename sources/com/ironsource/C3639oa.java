package com.ironsource;

import com.ironsource.C3411b4;
import com.ironsource.mediationsdk.logger.IronLog;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.oa, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public class C3639oa {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f38584a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private JSONObject f38585b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f38586c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f38587d;

    public C3639oa(JSONObject jSONObject) {
        this.f38584a = jSONObject.optString(C3411b4.g.f36607b);
        this.f38585b = jSONObject.optJSONObject(C3411b4.g.f36608c);
        this.f38586c = jSONObject.optString("success");
        this.f38587d = jSONObject.optString(C3411b4.g.f36610e);
    }

    public String a() {
        return this.f38587d;
    }

    public String b() {
        return this.f38584a;
    }

    public JSONObject c() {
        return this.f38585b;
    }

    public String d() {
        return this.f38586c;
    }

    public JSONObject e() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(C3411b4.g.f36607b, this.f38584a);
            jSONObject.put(C3411b4.g.f36608c, this.f38585b);
            jSONObject.put("success", this.f38586c);
            jSONObject.put(C3411b4.g.f36610e, this.f38587d);
        } catch (JSONException e10) {
            C3633o4.d().a(e10);
            IronLog.INTERNAL.error(e10.toString());
        }
        return jSONObject;
    }
}
