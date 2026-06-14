package com.applovin.impl;

import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.singular.sdk.internal.Constants;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class n6 extends o6 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final c3 f8420g;

    public n6(c3 c3Var, com.applovin.impl.sdk.k kVar) {
        super("TaskReportMaxReward", kVar);
        this.f8420g = c3Var;
    }

    @Override // com.applovin.impl.q6
    protected void a(JSONObject jSONObject) {
        JsonUtils.putString(jSONObject, Constants.ADMON_AD_UNIT_ID, this.f8420g.getAdUnitId());
        JsonUtils.putString(jSONObject, "placement", this.f8420g.getPlacement());
        JsonUtils.putString(jSONObject, "custom_data", this.f8420g.e());
        String strS0 = this.f8420g.s0();
        if (!StringUtils.isValidString(strS0)) {
            strS0 = "NO_MCODE";
        }
        JsonUtils.putString(jSONObject, "mcode", strS0);
        String strB = this.f8420g.B();
        if (!StringUtils.isValidString(strB)) {
            strB = "NO_BCODE";
        }
        JsonUtils.putString(jSONObject, "bcode", strB);
    }

    @Override // com.applovin.impl.o6
    protected void b(JSONObject jSONObject) {
        if (com.applovin.impl.sdk.o.a()) {
            this.f7610c.a(this.f7609b, "Reported reward successfully for mediated ad: " + this.f8420g);
        }
    }

    @Override // com.applovin.impl.q6
    protected String f() {
        return "2.0/mcr";
    }

    @Override // com.applovin.impl.o6
    protected o4 h() {
        return this.f8420g.o0();
    }

    @Override // com.applovin.impl.o6
    protected void i() {
        if (com.applovin.impl.sdk.o.a()) {
            this.f7610c.b(this.f7609b, "No reward result was found for mediated ad: " + this.f8420g);
        }
    }

    @Override // com.applovin.impl.q6
    protected void a(int i10) {
        super.a(i10);
        if (com.applovin.impl.sdk.o.a()) {
            this.f7610c.a(this.f7609b, "Failed to report reward for mediated ad: " + this.f8420g + " - error code: " + i10);
        }
        this.f7608a.P().a(d2.f7136u0, this.f8420g);
    }
}
