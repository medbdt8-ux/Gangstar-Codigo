package com.ironsource.sdk.controller;

import android.content.Context;
import com.ironsource.C3411b4;
import com.ironsource.Ib;
import com.ironsource.InterfaceC3622na;
import com.ironsource.InterfaceC3805y7;
import com.ironsource.Yd;
import com.ironsource.sdk.utils.Logger;
import com.ironsource.sdk.utils.SDKUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class i {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f39163c = "i";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f39164d = "getDeviceData";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f39165e = "deviceDataFunction";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f39166f = "deviceDataParams";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f39167g = "success";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f39168h = "fail";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f39169a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InterfaceC3805y7 f39170b = Ib.U().i();

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        String f39171a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        JSONObject f39172b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        String f39173c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        String f39174d;

        private a() {
        }
    }

    public i(Context context) {
        this.f39169a = context;
    }

    void a(String str, InterfaceC3622na interfaceC3622na) throws Exception {
        a aVarA = a(str);
        if (f39164d.equals(aVarA.f39171a)) {
            interfaceC3622na.a(true, aVarA.f39173c, a());
            return;
        }
        Logger.i(f39163c, "unhandled API request " + str);
    }

    private Yd a() {
        Yd yd = new Yd();
        yd.b(SDKUtils.encodeString(C3411b4.j.f36711i0), SDKUtils.encodeString(String.valueOf(this.f39170b.j())));
        yd.b(SDKUtils.encodeString(C3411b4.j.f36713j0), SDKUtils.encodeString(String.valueOf(this.f39170b.q(this.f39169a))));
        yd.b(SDKUtils.encodeString(C3411b4.j.f36715k0), SDKUtils.encodeString(String.valueOf(this.f39170b.C(this.f39169a))));
        yd.b(SDKUtils.encodeString(C3411b4.j.f36717l0), SDKUtils.encodeString(String.valueOf(this.f39170b.D(this.f39169a))));
        yd.b(SDKUtils.encodeString(C3411b4.j.f36719m0), SDKUtils.encodeString(String.valueOf(this.f39170b.e(this.f39169a))));
        yd.b(SDKUtils.encodeString(C3411b4.j.f36721n0), SDKUtils.encodeString(String.valueOf(this.f39170b.h(this.f39169a))));
        return yd;
    }

    private a a(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject(str);
        a aVar = new a();
        aVar.f39171a = jSONObject.optString(f39165e);
        aVar.f39172b = jSONObject.optJSONObject(f39166f);
        aVar.f39173c = jSONObject.optString("success");
        aVar.f39174d = jSONObject.optString("fail");
        return aVar;
    }
}
