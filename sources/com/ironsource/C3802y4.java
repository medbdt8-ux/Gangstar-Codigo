package com.ironsource;

import android.content.Context;
import android.text.TextUtils;
import com.ironsource.sdk.utils.Logger;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.y4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public class C3802y4 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f39873c = "y4";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f39874d = "setSharedSignal";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f39875e = "getSharedSignal";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f39876f = "functionName";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f39877g = "functionParams";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f39878h = "success";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f39879i = "fail";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f39880a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    C3785x4 f39881b;

    /* JADX INFO: renamed from: com.ironsource.y4$a */
    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        String f39882a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        JSONObject f39883b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        String f39884c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        String f39885d;

        private a() {
        }

        public static a a(JSONObject jSONObject) {
            a aVar = new a();
            aVar.f39882a = jSONObject.optString("functionName");
            aVar.f39883b = jSONObject.optJSONObject("functionParams");
            aVar.f39884c = jSONObject.optString("success");
            aVar.f39885d = jSONObject.optString("fail");
            return aVar;
        }
    }

    public C3802y4(Context context, C3785x4 c3785x4) {
        this.f39880a = context;
        this.f39881b = c3785x4;
    }

    private a a(String str) throws JSONException {
        return a.a(new JSONObject(str));
    }

    private void b(Context context, a aVar, InterfaceC3622na interfaceC3622na) {
        Yd yd = new Yd();
        JSONObject jSONObject = aVar.f39883b;
        this.f39881b.a(context, EnumC3768w4.a(jSONObject.optString("source")), jSONObject.optString("key"), jSONObject.optString("data"));
        interfaceC3622na.a(true, aVar.f39884c, yd);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(java.lang.String r6, com.ironsource.InterfaceC3622na r7) throws java.lang.Exception {
        /*
            r5 = this;
            com.ironsource.y4$a r0 = r5.a(r6)
            java.lang.String r1 = r0.f39882a     // Catch: java.lang.Exception -> L20
            int r2 = r1.hashCode()     // Catch: java.lang.Exception -> L20
            r3 = 576059875(0x2255f9e3, float:2.8999172E-18)
            r4 = 1
            if (r2 == r3) goto L22
            r3 = 1486812399(0x589ef4ef, float:1.3981986E15)
            if (r2 == r3) goto L16
            goto L2c
        L16:
            java.lang.String r2 = "setSharedSignal"
            boolean r1 = r1.equals(r2)     // Catch: java.lang.Exception -> L20
            if (r1 == 0) goto L2c
            r1 = 0
            goto L2d
        L20:
            r6 = move-exception
            goto L54
        L22:
            java.lang.String r2 = "getSharedSignal"
            boolean r1 = r1.equals(r2)     // Catch: java.lang.Exception -> L20
            if (r1 == 0) goto L2c
            r1 = r4
            goto L2d
        L2c:
            r1 = -1
        L2d:
            if (r1 == 0) goto L4e
            if (r1 != r4) goto L37
            android.content.Context r6 = r5.f39880a     // Catch: java.lang.Exception -> L20
            r5.a(r6, r0, r7)     // Catch: java.lang.Exception -> L20
            goto L57
        L37:
            java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException     // Catch: java.lang.Exception -> L20
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L20
            r2.<init>()     // Catch: java.lang.Exception -> L20
            java.lang.String r3 = "unsupported API: "
            r2.append(r3)     // Catch: java.lang.Exception -> L20
            r2.append(r6)     // Catch: java.lang.Exception -> L20
            java.lang.String r6 = r2.toString()     // Catch: java.lang.Exception -> L20
            r1.<init>(r6)     // Catch: java.lang.Exception -> L20
            throw r1     // Catch: java.lang.Exception -> L20
        L4e:
            android.content.Context r6 = r5.f39880a     // Catch: java.lang.Exception -> L20
            r5.b(r6, r0, r7)     // Catch: java.lang.Exception -> L20
            goto L57
        L54:
            r5.a(r0, r7, r6)
        L57:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.C3802y4.a(java.lang.String, com.ironsource.na):void");
    }

    private void a(Context context, a aVar, InterfaceC3622na interfaceC3622na) {
        Yd yd = new Yd();
        JSONObject jSONObject = aVar.f39883b;
        yd.b("data", this.f39881b.a(context, EnumC3768w4.a(jSONObject.optString("source")), jSONObject.optString("key")));
        interfaceC3622na.a(true, aVar.f39884c, yd);
    }

    private void a(a aVar, InterfaceC3622na interfaceC3622na, Exception exc) {
        C3633o4.d().a(exc);
        String message = exc.getMessage();
        Logger.i(f39873c, aVar.f39882a + " exception " + message);
        Yd yd = new Yd();
        if (TextUtils.isEmpty(message)) {
            message = "Unknown error";
        }
        yd.b("error", message);
        interfaceC3622na.a(false, aVar.f39885d, yd);
    }
}
