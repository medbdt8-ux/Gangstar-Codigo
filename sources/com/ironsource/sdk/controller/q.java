package com.ironsource.sdk.controller;

import android.content.Context;
import com.ironsource.B1;
import com.ironsource.C3633o4;
import com.ironsource.InterfaceC3622na;
import com.ironsource.Yd;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.sdk.utils.Logger;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f39256b = "q";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f39257c = "getPermissions";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f39258d = "isPermissionGranted";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f39259e = "permissions";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f39260f = "permission";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f39261g = "status";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f39262h = "functionName";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f39263i = "functionParams";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f39264j = "success";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f39265k = "fail";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f39266l = "unhandledPermission";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f39267a;

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        String f39268a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        JSONObject f39269b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        String f39270c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        String f39271d;

        private a() {
        }
    }

    public q(Context context) {
        this.f39267a = context;
    }

    private a a(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject(str);
        a aVar = new a();
        aVar.f39268a = jSONObject.optString("functionName");
        aVar.f39269b = jSONObject.optJSONObject("functionParams");
        aVar.f39270c = jSONObject.optString("success");
        aVar.f39271d = jSONObject.optString("fail");
        return aVar;
    }

    public void b(JSONObject jSONObject, a aVar, InterfaceC3622na interfaceC3622na) {
        Yd yd = new Yd();
        try {
            String string = jSONObject.getString("permission");
            yd.b("permission", string);
            if (B1.d(this.f39267a, string)) {
                yd.b("status", String.valueOf(B1.c(this.f39267a, string)));
                interfaceC3622na.a(true, aVar.f39270c, yd);
            } else {
                yd.b("status", f39266l);
                interfaceC3622na.a(false, aVar.f39271d, yd);
            }
        } catch (Exception e10) {
            C3633o4.d().a(e10);
            IronLog.INTERNAL.error(e10.toString());
            yd.b("errMsg", e10.getMessage());
            interfaceC3622na.a(false, aVar.f39271d, yd);
        }
    }

    void a(String str, InterfaceC3622na interfaceC3622na) throws Exception {
        a aVarA = a(str);
        if (f39257c.equals(aVarA.f39268a)) {
            a(aVarA.f39269b, aVarA, interfaceC3622na);
            return;
        }
        if (f39258d.equals(aVarA.f39268a)) {
            b(aVarA.f39269b, aVarA, interfaceC3622na);
            return;
        }
        Logger.i(f39256b, "PermissionsJSAdapter unhandled API request " + str);
    }

    public void a(JSONObject jSONObject, a aVar, InterfaceC3622na interfaceC3622na) {
        Yd yd = new Yd();
        try {
            yd.a("permissions", B1.a(this.f39267a, jSONObject.getJSONArray("permissions")));
            interfaceC3622na.a(true, aVar.f39270c, yd);
        } catch (Exception e10) {
            C3633o4.d().a(e10);
            IronLog.INTERNAL.error(e10.toString());
            Logger.i(f39256b, "PermissionsJSAdapter getPermissions JSON Exception when getting permissions parameter " + e10.getMessage());
            yd.b("errMsg", e10.getMessage());
            interfaceC3622na.a(false, aVar.f39271d, yd);
        }
    }
}
