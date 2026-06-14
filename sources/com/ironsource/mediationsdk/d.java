package com.ironsource.mediationsdk;

import android.os.Build;
import android.security.NetworkSecurityPolicy;
import android.text.TextUtils;
import androidx.media3.common.C;
import com.ironsource.A5;
import com.ironsource.C3409b2;
import com.ironsource.C3417ba;
import com.ironsource.C3477f2;
import com.ironsource.C3536ia;
import com.ironsource.C3595m2;
import com.ironsource.C3633o4;
import com.ironsource.C3820z5;
import com.ironsource.Ib;
import com.ironsource.InterfaceC3805y7;
import com.ironsource.N6;
import com.ironsource.U1;
import com.ironsource.U9;
import com.ironsource.W0;
import com.ironsource.environment.ContextProvider;
import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.demandOnly.p;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class d {
    public static final boolean A = false;
    private static d B = new d();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f37851c = "auctionId";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f37852d = "armData";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f37853e = "larmData";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f37854f = "isAdUnitCapped";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f37855g = "settings";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String f37856h = "waterfall";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String f37857i = "genericParams";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final String f37858j = "configurations";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final String f37859k = "instances";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final String f37860l = "${AUCTION_LOSS}";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final String f37861m = "${AUCTION_MBR}";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final String f37862n = "${AUCTION_PRICE}";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final String f37863o = "${DYNAMIC_DEMAND_SOURCE}";

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final String f37864p = "${INSTANCE}";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final String f37865q = "${INSTANCE_TYPE}";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final String f37866r = "${PLACEMENT_NAME}";

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final String f37867s = "adMarkup";

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final String f37868t = "dynamicDemandSource";

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final String f37869u = "params";

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final String f37870v = "dlpl";

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final String f37871w = "adUnit";

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final String f37872x = "parallelLoad";

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final String f37873y = "bidderExclusive";

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final String f37874z = "showPriorityEnabled";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicBoolean f37875a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InterfaceC3805y7 f37876b = Ib.U().i();

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f37877a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private List<C3595m2> f37878b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private C3595m2 f37879c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private JSONObject f37880d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private JSONObject f37881e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f37882f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private String f37883g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private U1 f37884h;

        public a(String str) {
            this.f37877a = str;
        }

        public String a() {
            return this.f37877a;
        }

        public JSONObject b() {
            return this.f37881e;
        }

        public int c() {
            return this.f37882f;
        }

        public String d() {
            return this.f37883g;
        }

        public C3595m2 e() {
            return this.f37879c;
        }

        public JSONObject f() {
            return this.f37880d;
        }

        public U1 g() {
            return this.f37884h;
        }

        public List<C3595m2> h() {
            return this.f37878b;
        }

        public com.ironsource.mediationsdk.demandOnly.p a(String str) {
            U1 u12 = this.f37884h;
            if (u12 != null) {
                return u12.a(str);
            }
            return new p.b();
        }
    }

    static class b implements Runnable {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final int f37885d = 15000;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f37886a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f37887b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f37888c;

        public b(String str, String str2, String str3) {
            this.f37886a = str;
            this.f37887b = str2;
            this.f37888c = str3;
        }

        @Override // java.lang.Runnable
        public void run() {
            String str = this.f37886a + ";" + this.f37887b + ";" + this.f37888c;
            try {
                HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(this.f37888c).openConnection();
                httpURLConnection.setRequestMethod("GET");
                httpURLConnection.setReadTimeout(15000);
                httpURLConnection.setConnectTimeout(15000);
                httpURLConnection.connect();
                int responseCode = httpURLConnection.getResponseCode();
                String responseMessage = httpURLConnection.getResponseMessage();
                httpURLConnection.disconnect();
                Ib.U().q().a(new C3820z5(responseCode == 200 || responseCode == 204 ? A5.TROUBLESHOOTING_SEND_AUCTION_URL_SUCCESS : A5.TROUBLESHOOTING_FAILED_TO_SEND_AUCTION_URL, new JSONObject().put(IronSourceConstants.EVENTS_PROVIDER, "Mediation").put(IronSourceConstants.EVENTS_PROGRAMMATIC, 1).put(IronSourceConstants.EVENTS_EXT1, str).put(IronSourceConstants.EVENTS_ERROR_CODE, responseCode).put("reason", responseMessage)));
            } catch (Exception e10) {
                C3633o4.d().a(e10);
                IronLog.INTERNAL.error("Send auction url failed with params - " + str + ";" + e10.getMessage());
            }
        }
    }

    private enum c {
        NOT_SECURE,
        SECURE
    }

    public static d b() {
        return B;
    }

    public a a(JSONObject jSONObject) throws JSONException {
        String strOptString = jSONObject.optString("auctionId");
        if (TextUtils.isEmpty(strOptString)) {
            throw new JSONException("Invalid auction response - auction id is missing");
        }
        a aVar = new a(strOptString);
        if (jSONObject.has("settings")) {
            JSONObject jSONObject2 = jSONObject.getJSONObject("settings");
            aVar.f37879c = new C3595m2(jSONObject2);
            jSONObjectOptJSONObject = jSONObject2.has(f37852d) ? jSONObject2.optJSONObject(f37852d) : null;
            if (jSONObject2.has("genericParams")) {
                aVar.f37880d = jSONObject2.optJSONObject("genericParams");
            }
            if (jSONObject2.has("configurations")) {
                aVar.f37881e = jSONObject2.optJSONObject("configurations");
            }
            if (jSONObject2.has(f37859k)) {
                aVar.f37884h = new U1.a(jSONObject2.optJSONObject(f37859k));
            }
        }
        aVar.f37878b = new ArrayList();
        if (jSONObject.has(f37856h)) {
            JSONArray jSONArray = jSONObject.getJSONArray(f37856h);
            for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                C3595m2 c3595m2 = new C3595m2(jSONArray.getJSONObject(i10), i10, jSONObjectOptJSONObject);
                if (!c3595m2.n()) {
                    aVar.f37882f = 1002;
                    aVar.f37883g = "waterfall " + i10;
                    IronLog.INTERNAL.verbose("AuctionResponseItem " + i10 + " not valid - parsing error");
                    throw new JSONException("invalid response");
                }
                aVar.f37878b.add(c3595m2);
            }
        }
        return aVar;
    }

    public String c(String str) {
        String string = "";
        try {
            if (TextUtils.isEmpty(str) || !C3536ia.a(str)) {
                return "";
            }
            JSONObject jSONObject = new JSONObject(str);
            if (!jSONObject.has("params")) {
                return "";
            }
            JSONObject jSONObject2 = jSONObject.getJSONObject("params");
            IronLog ironLog = IronLog.INTERNAL;
            ironLog.verbose("parameters = " + jSONObject2);
            if (!jSONObject2.has("dynamicDemandSource")) {
                return "";
            }
            string = jSONObject2.getString("dynamicDemandSource");
            ironLog.verbose("demand source = " + string);
            return string;
        } catch (JSONException e10) {
            C3633o4.d().a(e10);
            IronLog.INTERNAL.error("exception " + e10.getMessage());
            return string;
        }
    }

    public Map<String, String> b(String str) {
        HashMap map = new HashMap();
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("params")) {
                JSONObject jSONObject2 = jSONObject.getJSONObject("params");
                Iterator<String> itKeys = jSONObject2.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    Object obj = jSONObject2.get(next);
                    if (obj instanceof String) {
                        map.put(next, (String) obj);
                    }
                }
            }
        } catch (JSONException e10) {
            C3633o4.d().a(e10);
            IronLog.INTERNAL.error("exception " + e10.getMessage());
        }
        return map;
    }

    private c a() {
        c cVar = c.SECURE;
        return Build.VERSION.SDK_INT >= 28 ? NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted() ? c.NOT_SECURE : cVar : (ContextProvider.getInstance().getApplicationContext().getApplicationInfo().flags & C.BUFFER_FLAG_FIRST_SAMPLE) != 0 ? c.NOT_SECURE : cVar;
    }

    JSONObject a(i iVar) throws JSONException {
        boolean z10;
        boolean z11;
        ISBannerSize iSBannerSize;
        IronSource.a aVarC = iVar.c();
        boolean zT = iVar.t();
        Map<String, Object> mapH = iVar.h();
        List<String> listL = iVar.l();
        h hVarE = iVar.e();
        int iO = iVar.o();
        ISBannerSize iSBannerSizeF = iVar.f();
        C3417ba c3417baN = iVar.n();
        boolean zP = iVar.p();
        boolean zQ = iVar.q();
        ArrayList<C3477f2> arrayListK = iVar.k();
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        Iterator<String> it = mapH.keySet().iterator();
        while (true) {
            z10 = zP;
            z11 = zT;
            String strA = "";
            iSBannerSize = iSBannerSizeF;
            if (!it.hasNext()) {
                break;
            }
            String next = it.next();
            Iterator<String> it2 = it;
            JSONObject jSONObject3 = new JSONObject();
            C3417ba c3417ba = c3417baN;
            jSONObject3.put(N6.f35452y0, 2);
            jSONObject3.put(N6.f35425p0, new JSONObject((Map) mapH.get(next)));
            if (hVarE != null) {
                strA = hVarE.a(next);
            }
            jSONObject3.put(N6.B0, strA);
            jSONObject3.put("ts", zQ ? 1 : 0);
            jSONObject2.put(next, jSONObject3);
            zP = z10;
            zT = z11 ? 1 : 0;
            iSBannerSizeF = iSBannerSize;
            it = it2;
            c3417baN = c3417ba;
        }
        C3417ba c3417ba2 = c3417baN;
        int i10 = 2;
        for (String str : listL) {
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put(N6.f35452y0, 1);
            jSONObject4.put(N6.B0, hVarE != null ? hVarE.a(str) : "");
            jSONObject2.put(str, jSONObject4);
        }
        for (C3477f2 c3477f2 : arrayListK) {
            JSONObject jSONObject5 = new JSONObject();
            jSONObject5.put(N6.f35452y0, c3477f2.e() ? i10 : 1);
            Map<String, Object> mapF = c3477f2.f();
            if (!mapF.isEmpty()) {
                jSONObject5.put(N6.f35425p0, new JSONObject(mapF));
            }
            jSONObject5.put(N6.B0, hVarE != null ? hVarE.a(c3477f2.g()) : "");
            jSONObject5.put("ts", zQ ? 1 : 0);
            if (!c3477f2.h().isEmpty()) {
                jSONObject5.put(f37870v, c3477f2.h());
            }
            jSONObject2.put(c3477f2.g(), jSONObject5);
            i10 = 2;
        }
        jSONObject.put(N6.f35449x0, jSONObject2);
        if (iVar.v()) {
            jSONObject.put(N6.f35450x1, 1);
        }
        if (iVar.s()) {
            jSONObject.put("do", 1);
        }
        new U9().b(ContextProvider.getInstance().getApplicationContext());
        JSONObject jSONObjectA = new C3409b2(W0.a(aVarC)).a();
        a(jSONObjectA, false);
        jSONObjectA.put(N6.f35455z0, iO);
        jSONObjectA.put(N6.A0, a().ordinal());
        if (c3417ba2 != null) {
            jSONObjectA.put(N6.f35408j1, c3417ba2.i());
        }
        jSONObject.put(N6.f35440u0, jSONObjectA);
        if (iSBannerSize != null) {
            JSONObject jSONObject6 = new JSONObject();
            jSONObject6.put(N6.f35431r0, iSBannerSize.getDescription());
            jSONObject6.put(N6.f35437t0, iSBannerSize.getWidth());
            jSONObject6.put(N6.f35434s0, iSBannerSize.getHeight());
            jSONObject.put(N6.f35428q0, jSONObject6);
        }
        jSONObject.put(N6.f35413l0, aVarC.toString());
        if (iVar.b() != null) {
            jSONObject.put("adf", iVar.b());
        }
        if (iVar.d() != null) {
            jSONObject.put("mediationAdUnitId", iVar.d());
        }
        if (iVar.u() != null) {
            jSONObject.put(N6.f35422o0, iVar.u());
        }
        jSONObject.put(N6.f35443v0, !z11 ? 1 : 0);
        if (iVar.g() != null) {
            jSONObject.put(N6.f35438t1, new JSONObject().put(N6.f35441u1, iVar.g()));
        } else {
            Object objRemove = jSONObjectA.remove(N6.f35438t1);
            if (objRemove != null) {
                jSONObject.put(N6.f35438t1, objRemove);
            }
        }
        if (z10) {
            jSONObject.put(N6.f35432r1, 1);
        }
        return jSONObject;
    }

    public String a(String str, String str2, int i10, String str3, String str4, String str5, String str6, String str7) {
        return str.replace(f37862n, str4).replace(f37860l, str6).replace(f37861m, str5).replace(f37864p, str2).replace(f37865q, Integer.toString(i10)).replace(f37863o, str3).replace(f37866r, str7);
    }

    public String a(String str, int i10, C3595m2 c3595m2, String str2, String str3, String str4) {
        String strI = c3595m2.i();
        return a(str, c3595m2.c(), i10, b().c(c3595m2.k()), strI, b().a(strI, str2), str3, str4);
    }

    public void a(String str, String str2, String str3) {
        IronSourceThreadManager.INSTANCE.postMediationBackgroundTask(new b(str, str2, str3));
    }

    public String a(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return str;
            }
            JSONObject jSONObject = new JSONObject(str);
            return jSONObject.has("adMarkup") ? jSONObject.getString("adMarkup") : str;
        } catch (JSONException e10) {
            C3633o4.d().a(e10);
            IronLog.INTERNAL.error("exception " + e10.getMessage());
            return str;
        }
    }

    private String a(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return "";
        }
        double d10 = Double.parseDouble(str);
        return Double.parseDouble(str2) == 0.0d ? "" : String.valueOf(Math.round((d10 / r7) * 1000.0d) / 1000.0d);
    }

    public void a(JSONObject jSONObject, boolean z10) {
        if (jSONObject == null || jSONObject.length() <= 0 || TextUtils.isEmpty(jSONObject.optString(N6.f35414l1)) || !this.f37875a.compareAndSet(false, true)) {
            return;
        }
        Ib.U().q().a(new C3820z5(A5.TROUBLESHOOTING_MEDIATION_TCS_CALCULATED, IronSourceUtils.a(z10, true, -1)));
    }
}
