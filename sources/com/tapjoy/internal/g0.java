package com.tapjoy.internal;

import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public final class g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f53309a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f53310b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f53311c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f53312d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d2 f53313e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f53314f;

    public g0(String str, JSONObject jSONObject, JSONObject jSONObject2) {
        this.f53309a = str;
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            this.f53310b.put(next, jSONObject.optString(next));
        }
        this.f53311c = jSONObject2.optString("show");
        this.f53312d = jSONObject2.optString("error");
        this.f53313e = new d2();
    }
}
