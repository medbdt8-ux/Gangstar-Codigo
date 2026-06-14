package com.applovin.impl;

import com.applovin.impl.sdk.l;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinSdkUtils;
import java.util.Collections;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class f7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.applovin.impl.sdk.k f7392a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f7393b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List f7394c;

    public f7(com.applovin.impl.sdk.k kVar) {
        this.f7392a = kVar;
        z4 z4Var = z4.I;
        this.f7393b = ((Boolean) kVar.a(z4Var, Boolean.FALSE)).booleanValue() || y.a(com.applovin.impl.sdk.k.o()).a("applovin.sdk.is_test_environment") || AppLovinSdkUtils.isEmulator() || kVar.A().U();
        kVar.c(z4Var);
    }

    private void e() {
        com.applovin.impl.sdk.j jVarT = this.f7392a.t();
        if (this.f7393b) {
            jVarT.b(this.f7394c);
        } else {
            jVarT.a(this.f7394c);
        }
    }

    public void a(String str) {
        if (StringUtils.isValidString(str)) {
            a(Collections.singletonList(str));
        } else {
            a((List) null);
        }
    }

    public List b() {
        return this.f7394c;
    }

    public boolean c() {
        return this.f7393b;
    }

    public boolean d() {
        List list = this.f7394c;
        return (list == null || list.isEmpty()) ? false : true;
    }

    public void a(List list) {
        if (list == null && this.f7394c == null) {
            return;
        }
        if (list == null || !list.equals(this.f7394c)) {
            this.f7394c = list;
            e();
        }
    }

    public void a() {
        this.f7392a.b(z4.I, Boolean.TRUE);
    }

    public void a(JSONObject jSONObject) {
        if (this.f7393b) {
            return;
        }
        JSONArray jSONArray = JsonUtils.getJSONArray(jSONObject, "test_mode_idfas", new JSONArray());
        com.applovin.impl.sdk.l lVarA = this.f7392a.A();
        boolean zU = lVarA.U();
        String strA = lVarA.f().a();
        l.b bVarH = lVarA.H();
        this.f7393b = zU || JsonUtils.containsCaseInsensitiveString(strA, jSONArray) || JsonUtils.containsCaseInsensitiveString(bVarH != null ? bVarH.f9287a : null, jSONArray);
    }
}
