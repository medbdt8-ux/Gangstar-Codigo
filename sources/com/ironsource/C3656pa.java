package com.ironsource;

import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.pa, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public class C3656pa {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private InterfaceC3622na f38670a;

    public C3656pa(InterfaceC3622na interfaceC3622na) {
        this.f38670a = interfaceC3622na;
    }

    public void a(C3639oa c3639oa, JSONObject jSONObject) {
        this.f38670a.a(false, c3639oa.a(), jSONObject);
    }

    public void b(C3639oa c3639oa, JSONObject jSONObject) {
        this.f38670a.a(true, c3639oa.d(), jSONObject);
    }
}
