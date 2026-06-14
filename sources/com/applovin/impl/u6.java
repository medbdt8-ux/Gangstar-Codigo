package com.applovin.impl;

import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.singular.sdk.internal.Constants;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class u6 extends v6 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final c3 f9610g;

    public u6(c3 c3Var, com.applovin.impl.sdk.k kVar) {
        super("TaskValidateMaxReward", kVar);
        this.f9610g = c3Var;
    }

    @Override // com.applovin.impl.q6
    protected void a(JSONObject jSONObject) {
        JsonUtils.putString(jSONObject, Constants.ADMON_AD_UNIT_ID, this.f9610g.getAdUnitId());
        JsonUtils.putString(jSONObject, "placement", this.f9610g.getPlacement());
        JsonUtils.putString(jSONObject, "custom_data", this.f9610g.e());
        JsonUtils.putString(jSONObject, "ad_format", this.f9610g.getFormat().getLabel());
        String strS0 = this.f9610g.s0();
        if (!StringUtils.isValidString(strS0)) {
            strS0 = "NO_MCODE";
        }
        JsonUtils.putString(jSONObject, "mcode", strS0);
        String strB = this.f9610g.B();
        if (!StringUtils.isValidString(strB)) {
            strB = "NO_BCODE";
        }
        JsonUtils.putString(jSONObject, "bcode", strB);
    }

    @Override // com.applovin.impl.q6
    protected String f() {
        return "2.0/mvr";
    }

    @Override // com.applovin.impl.v6
    protected boolean h() {
        return this.f9610g.w0();
    }

    @Override // com.applovin.impl.v6
    protected void a(o4 o4Var) {
        this.f9610g.a(o4Var);
    }

    @Override // com.applovin.impl.q6
    protected void a(int i10) {
        String str;
        super.a(i10);
        if (i10 >= 400 && i10 < 500) {
            str = "rejected";
        } else {
            str = "network_timeout";
        }
        this.f9610g.a(o4.a(str));
        this.f7608a.P().a(d2.f7138v0, this.f9610g, CollectionUtils.hashMap("error_message", str));
    }
}
