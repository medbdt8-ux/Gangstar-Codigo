package com.tapjoy.internal;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public final class r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f53410a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Long f53411b;

    public r0(JSONObject jSONObject) {
        this.f53410a = null;
        this.f53411b = null;
        this.f53410a = jSONObject.optString("url");
        this.f53411b = Long.valueOf(jSONObject.optLong("ttl"));
    }
}
