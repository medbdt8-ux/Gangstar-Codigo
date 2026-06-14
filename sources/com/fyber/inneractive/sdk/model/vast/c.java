package com.fyber.inneractive.sdk.model.vast;

import com.fyber.inneractive.sdk.util.IAlog;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class c implements com.fyber.inneractive.sdk.response.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f16110a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public k f16111b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f16112c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f16113d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f16114e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f16115f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f16116g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f16117h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final HashMap f16118i = new HashMap();

    public c(i iVar, int i10, int i11, String str, int i12) {
        this.f16110a = iVar;
        this.f16112c = i10;
        this.f16113d = i11;
        this.f16114e = str;
        this.f16117h = i12;
    }

    public final void a(x xVar, String str) {
        List arrayList = (List) this.f16118i.get(xVar);
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.f16118i.put(xVar, arrayList);
        }
        if (arrayList.contains(str)) {
            return;
        }
        arrayList.add(str);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Companion:  w:");
        sb2.append(this.f16112c);
        sb2.append(" h:");
        sb2.append(this.f16113d);
        sb2.append(" type:");
        sb2.append(this.f16110a.toString());
        sb2.append(" creativeType: ");
        k kVar = this.f16111b;
        sb2.append(kVar != null ? kVar.mimeType : "none");
        sb2.append(" ctr:");
        sb2.append(this.f16116g);
        sb2.append(" events:");
        sb2.append(this.f16118i);
        return sb2.toString();
    }

    @Override // com.fyber.inneractive.sdk.response.i
    public final List a(x xVar) {
        if (xVar == null || this.f16118i.isEmpty()) {
            return null;
        }
        return (List) this.f16118i.get(xVar);
    }

    public final JSONObject a() {
        String str;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("w", this.f16112c);
            jSONObject.put("h", this.f16113d);
            jSONObject.put("type", this.f16110a.toString());
            k kVar = this.f16111b;
            if (kVar != null) {
                str = kVar.mimeType;
            } else {
                str = "none";
            }
            jSONObject.put("creativeType", str);
            jSONObject.put("content", this.f16115f);
        } catch (JSONException e10) {
            IAlog.a("Vast Parser: Failed creating Companion json object: %s", e10.getMessage());
        }
        return jSONObject;
    }
}
