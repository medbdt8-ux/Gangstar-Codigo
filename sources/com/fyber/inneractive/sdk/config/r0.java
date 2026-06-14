package com.fyber.inneractive.sdk.config;

import com.fyber.inneractive.sdk.util.c1;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class r0 implements s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f15367a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f15368b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public l0 f15369c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public o0 f15370d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public p0 f15371e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public t0 f15372f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public u0 f15373g;

    public final String toString() {
        JSONObject jSONObject = new JSONObject();
        c1.a(jSONObject, "id", this.f15367a);
        c1.a(jSONObject, "spotId", this.f15368b);
        c1.a(jSONObject, "display", this.f15369c);
        c1.a(jSONObject, "monitor", this.f15370d);
        c1.a(jSONObject, "native", this.f15371e);
        c1.a(jSONObject, "video", this.f15372f);
        c1.a(jSONObject, "viewability", this.f15373g);
        return jSONObject.toString();
    }
}
