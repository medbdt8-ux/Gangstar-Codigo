package com.fyber.inneractive.sdk.config.global;

import com.fyber.inneractive.sdk.util.IAlog;
import com.ironsource.C3626ne;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f15327a = new HashMap();

    public static l a(JSONObject jSONObject) throws JSONException {
        l lVar = new l();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("features");
        for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
            JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i10);
            q qVar = new q();
            qVar.f15330b = jSONObject2.getString("id");
            JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("params");
            if (jSONObjectOptJSONObject != null) {
                qVar.f15329a = new o(jSONObjectOptJSONObject);
            } else {
                IAlog.a("RemoteFeature fromJson. feature %s has no params!", qVar.f15330b);
            }
            JSONArray jSONArrayOptJSONArray2 = jSONObject2.optJSONArray(C3626ne.f38499d);
            if (jSONArrayOptJSONArray2 != null) {
                for (int i11 = 0; i11 < jSONArrayOptJSONArray2.length(); i11++) {
                    JSONObject jSONObject3 = jSONArrayOptJSONArray2.getJSONObject(i11);
                    b bVar = new b();
                    bVar.f15301a = jSONObject3.getString("id");
                    bVar.f15302b = jSONObject3.optInt("perc", 10);
                    JSONArray jSONArray = jSONObject3.getJSONArray("variants");
                    for (int i12 = 0; i12 < jSONArray.length(); i12++) {
                        JSONObject jSONObject4 = jSONArray.getJSONObject(i12);
                        k kVar = new k();
                        kVar.f15325b = jSONObject4.getString("id");
                        kVar.f15326c = jSONObject4.getInt("perc");
                        JSONObject jSONObjectOptJSONObject2 = jSONObject4.optJSONObject("params");
                        if (jSONObjectOptJSONObject2 != null) {
                            kVar.f15329a = new o(jSONObjectOptJSONObject2);
                        }
                        bVar.f15303c.add(kVar);
                    }
                    b.a(bVar, jSONObject3.optJSONObject("include"), true);
                    b.a(bVar, jSONObject3.optJSONObject("exclude"), false);
                    qVar.f15331c.put(bVar.f15301a, bVar);
                }
            }
            lVar.f15327a.put(qVar.f15330b, qVar);
        }
        return lVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || l.class != obj.getClass()) {
            return false;
        }
        return this.f15327a.equals(((l) obj).f15327a);
    }

    public final int hashCode() {
        return this.f15327a.hashCode();
    }

    public final String toString() {
        return String.format("remoteConfig - features: %s", this.f15327a.values());
    }
}
