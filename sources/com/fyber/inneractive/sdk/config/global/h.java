package com.fyber.inneractive.sdk.config.global;

import android.text.TextUtils;
import java.util.HashSet;
import java.util.Iterator;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes5.dex */
public final class h implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashSet f15319a = new HashSet();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f15320b;

    public h(JSONArray jSONArray, boolean z10) {
        if (jSONArray != null) {
            for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                String strOptString = jSONArray.optString(i10);
                if (!TextUtils.isEmpty(strOptString)) {
                    this.f15319a.add(strOptString);
                }
            }
        }
        this.f15320b = z10;
    }

    @Override // com.fyber.inneractive.sdk.config.global.d
    public final boolean a(e eVar) {
        if (this.f15319a.isEmpty() || eVar.f15309c == null) {
            return false;
        }
        Iterator it = this.f15319a.iterator();
        while (it.hasNext()) {
            if (((String) it.next()).equals(eVar.f15309c.value())) {
                return !this.f15320b;
            }
        }
        return this.f15320b;
    }

    public final String toString() {
        return String.format("%s - %s include: %b", "placement_type", this.f15319a, Boolean.valueOf(this.f15320b));
    }
}
