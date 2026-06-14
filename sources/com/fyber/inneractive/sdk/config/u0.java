package com.fyber.inneractive.sdk.config;

import com.fyber.inneractive.sdk.config.enums.Vendor;
import com.fyber.inneractive.sdk.util.b1;
import com.fyber.inneractive.sdk.util.c1;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class u0 implements b1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Integer f15435a = 50;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Integer f15436b = 50;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Set f15437c = null;

    @Override // com.fyber.inneractive.sdk.util.b1
    public final JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        c1.a(jSONObject, "pausePct", this.f15435a);
        c1.a(jSONObject, "playPct", this.f15436b);
        JSONArray jSONArray = new JSONArray();
        Set<Vendor> set = this.f15437c;
        if (set != null) {
            for (Vendor vendor : set) {
                if (vendor != null) {
                    jSONArray.put(vendor);
                }
            }
        }
        c1.a(jSONObject, "vendor", jSONArray);
        return jSONObject;
    }
}
