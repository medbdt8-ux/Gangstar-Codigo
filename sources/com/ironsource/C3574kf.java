package com.ironsource;

import com.ironsource.C3411b4;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.kf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public class C3574kf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final JSONObject f37516a;

    public C3574kf(JSONObject jSONObject) {
        this.f37516a = jSONObject == null ? new JSONObject() : jSONObject;
    }

    public boolean a() {
        return this.f37516a.optBoolean("uxt", false);
    }

    public boolean b() {
        return this.f37516a.optBoolean(C3411b4.a.f36538o, false);
    }

    public boolean c() {
        return this.f37516a.optBoolean(C3411b4.a.f36539p, false);
    }

    public boolean d() {
        return this.f37516a.optBoolean(C3411b4.a.f36535l, false);
    }

    public boolean e() {
        return this.f37516a.optBoolean(C3411b4.a.f36537n, false);
    }
}
