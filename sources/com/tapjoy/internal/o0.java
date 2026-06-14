package com.tapjoy.internal;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public final class o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f53391a;

    public o0(JSONObject jSONObject) {
        this.f53391a = null;
        jSONObject.optString("currency_id");
        this.f53391a = jSONObject.optString("currency_type");
    }
}
