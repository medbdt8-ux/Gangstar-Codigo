package com.ironsource;

import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
class Rc extends AbstractC3457e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f35680i = C3437cd.f36865a;

    Rc(int i10) {
        this.f36985g = i10;
    }

    @Override // com.ironsource.AbstractC3457e
    public String a() {
        return C3437cd.f36865a;
    }

    @Override // com.ironsource.AbstractC3457e
    public String c() {
        return "outcome";
    }

    @Override // com.ironsource.AbstractC3457e
    public String a(ArrayList<C3820z5> arrayList, JSONObject jSONObject) {
        if (jSONObject == null) {
            this.f36984f = new JSONObject();
        } else {
            this.f36984f = jSONObject;
        }
        JSONArray jSONArray = new JSONArray();
        if (arrayList != null && !arrayList.isEmpty()) {
            Iterator<C3820z5> it = arrayList.iterator();
            while (it.hasNext()) {
                JSONObject jSONObjectA = a(it.next());
                if (jSONObjectA != null) {
                    jSONArray.put(jSONObjectA);
                }
            }
        }
        return a(jSONArray);
    }
}
