package com.applovin.impl;

import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.u4;
import com.facebook.devicerequests.internal.DeviceRequestsHelper;
import com.ironsource.N6;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
class j5 extends i5 {
    j5(com.applovin.impl.sdk.k kVar) {
        super("TaskApiSubmitData", kVar);
    }

    private void b(JSONObject jSONObject) {
        com.applovin.impl.sdk.l lVarA = this.f7608a.A();
        Map mapP = lVarA.p();
        n7.a(N6.H, "type", mapP);
        n7.a("api_level", "sdk_version", mapP);
        JsonUtils.putObject(jSONObject, DeviceRequestsHelper.DEVICE_INFO_PARAM, new JSONObject(mapP));
        Map mapG = lVarA.G();
        n7.a("sdk_version", "applovin_sdk_version", mapG);
        n7.a("ia", "installed_at", mapG);
        JsonUtils.putObject(jSONObject, "app_info", new JSONObject(mapG));
    }

    @Override // java.lang.Runnable
    public void run() {
        if (com.applovin.impl.sdk.o.a()) {
            this.f7610c.d(this.f7609b, "Submitting user data...");
        }
        Map mapC = r0.c(this.f7608a);
        JSONObject jSONObject = new JSONObject();
        b(jSONObject);
        if (((Boolean) this.f7608a.a(x4.F5)).booleanValue() || ((Boolean) this.f7608a.a(x4.f10012z5)).booleanValue()) {
            JsonUtils.putAll(jSONObject, (Map<String, ?>) mapC);
            mapC = null;
        }
        a(mapC, jSONObject);
    }

    class a extends l6 {
        a(com.applovin.impl.sdk.network.a aVar, com.applovin.impl.sdk.k kVar) {
            super(aVar, kVar);
        }

        @Override // com.applovin.impl.l6, com.applovin.impl.q0.e
        public void a(String str, JSONObject jSONObject, int i10) {
            j5.this.a(jSONObject);
        }

        @Override // com.applovin.impl.l6, com.applovin.impl.q0.e
        public void a(String str, int i10, String str2, JSONObject jSONObject) {
            r0.a(i10, this.f7608a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(JSONObject jSONObject) {
        JSONObject jSONObject2 = JsonUtils.getJSONObject(JsonUtils.getJSONArray(jSONObject, "results", new JSONArray()), 0, new JSONObject());
        this.f7608a.o0().a(x4.f9839f, JsonUtils.getString(jSONObject2, "device_id", ""));
        this.f7608a.o0().a(x4.f9875j, JsonUtils.getString(jSONObject2, "device_token", ""));
        r0.a(jSONObject2, this.f7608a);
    }

    private void a(Map map, JSONObject jSONObject) {
        a aVar = new a(com.applovin.impl.sdk.network.a.a(this.f7608a).b(r0.b("2.0/device", this.f7608a)).a(r0.a("2.0/device", this.f7608a)).b(map).a(jSONObject).c("POST").b(((Boolean) this.f7608a.a(x4.M5)).booleanValue()).a((Object) new JSONObject()).a(((Integer) this.f7608a.a(x4.Z2)).intValue()).a(u4.a.a(((Integer) this.f7608a.a(x4.f9988w5)).intValue())).a(), this.f7608a);
        aVar.c(x4.f9911n0);
        aVar.b(x4.f9919o0);
        this.f7608a.q0().a(aVar);
    }
}
