package com.ironsource.sdk.controller;

import android.content.Context;
import com.ironsource.C3588lc;
import com.ironsource.C3633o4;
import com.ironsource.InterfaceC3622na;
import com.ironsource.Qf;
import com.ironsource.Yd;
import com.ironsource.environment.StringUtils;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.sdk.utils.Logger;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class u {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f39278d = "u";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f39279e = "updateToken";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f39280f = "getToken";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f39281g = "functionName";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f39282h = "functionParams";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f39283i = "success";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f39284j = "fail";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f39286b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private C3588lc f39285a = new C3588lc();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Qf f39287c = new Qf();

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        String f39288a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        JSONObject f39289b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        String f39290c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        String f39291d;

        private a() {
        }
    }

    public u(Context context) {
        this.f39286b = context;
    }

    private a a(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject(str);
        a aVar = new a();
        aVar.f39288a = jSONObject.optString("functionName");
        aVar.f39289b = jSONObject.optJSONObject("functionParams");
        aVar.f39290c = jSONObject.optString("success");
        aVar.f39291d = jSONObject.optString("fail");
        return aVar;
    }

    void a(String str, InterfaceC3622na interfaceC3622na) throws Exception {
        a aVarA = a(str);
        if (f39279e.equals(aVarA.f39288a)) {
            a(aVarA.f39289b, aVarA, interfaceC3622na);
            return;
        }
        if (f39280f.equals(aVarA.f39288a)) {
            a(aVarA, interfaceC3622na);
            return;
        }
        Logger.i(f39278d, "unhandled API request " + str);
    }

    public void a(JSONObject jSONObject, a aVar, InterfaceC3622na interfaceC3622na) {
        Yd yd = new Yd();
        try {
            this.f39285a.a(jSONObject);
            interfaceC3622na.a(true, aVar.f39290c, yd);
        } catch (Exception e10) {
            C3633o4.d().a(e10);
            IronLog.INTERNAL.error(e10.toString());
            Logger.i(f39278d, "updateToken exception " + e10.getMessage());
            interfaceC3622na.a(false, aVar.f39291d, yd);
        }
    }

    private void a(a aVar, InterfaceC3622na interfaceC3622na) {
        try {
            JSONObject jSONObjectA = this.f39287c.a();
            Iterator<String> itKeys = jSONObjectA.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Object obj = jSONObjectA.get(next);
                if (obj instanceof String) {
                    jSONObjectA.put(next, StringUtils.encodeURI((String) obj));
                }
            }
            interfaceC3622na.a(true, aVar.f39290c, jSONObjectA);
        } catch (Exception e10) {
            C3633o4.d().a(e10);
            interfaceC3622na.a(false, aVar.f39291d, e10.getMessage());
        }
    }
}
