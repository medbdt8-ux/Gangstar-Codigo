package com.ironsource;

import android.content.Context;
import android.text.TextUtils;
import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.mediationsdk.adquality.AdQualityBridge;
import com.ironsource.mediationsdk.config.ConfigFile;
import com.ironsource.mediationsdk.logger.IronLog;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class O6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC3805y7 f35520a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ConcurrentHashMap<String, Object> f35521b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AtomicBoolean f35522c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final AtomicBoolean f35523d;

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f35524a;

        a(Context context) {
            this.f35524a = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                O6.this.e(this.f35524a);
            } catch (Exception e10) {
                C3633o4.d().a(e10);
                IronLog.INTERNAL.error(e10.toString());
            }
            O6.this.f35522c.set(false);
        }
    }

    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static volatile O6 f35526a = new O6();

        private b() {
        }
    }

    private void d(Context context) {
        if (context == null || this.f35523d.getAndSet(true)) {
            return;
        }
        a("auid", this.f35520a.d(context));
        a("model", this.f35520a.l());
        a(N6.f35436t, this.f35520a.q());
        a(N6.F, this.f35520a.f());
        a(N6.f35424p, this.f35520a.L(context));
        String adQualitySdkVersion = AdQualityBridge.getAdQualitySdkVersion();
        if (!TextUtils.isEmpty(adQualitySdkVersion)) {
            a(N6.C1, adQualitySdkVersion);
        }
        String strI = this.f35520a.i();
        if (strI != null) {
            a(N6.G, strI.replaceAll("[^0-9/.]", ""));
            a(N6.J, strI);
        }
        a(N6.f35379a, String.valueOf(this.f35520a.e()));
        String strU = this.f35520a.u(context);
        if (!TextUtils.isEmpty(strU)) {
            a(N6.Q0, strU);
        }
        String strE = B1.e(context);
        if (!TextUtils.isEmpty(strE)) {
            a(N6.f35421o, strE);
        }
        String strR = this.f35520a.r(context);
        if (!TextUtils.isEmpty(strR)) {
            a(N6.f35446w0, strR);
        }
        a("bid", context.getPackageName());
        a("mem", String.valueOf(this.f35520a.q(context)));
        a(N6.f35383b0, "2.0");
        a(N6.f35386c0, Long.valueOf(B1.f(context)));
        a(N6.f35380a0, Long.valueOf(B1.d(context)));
        a(N6.f35388d, B1.b(context));
        a(N6.O, Integer.valueOf(X3.f(context)));
        a(N6.Y, X3.g(context));
        a("stid", Yc.d(context));
        a(N6.H, "android");
        a(N6.f35454z, this.f35520a.t());
        a("mThreshold", this.f35520a.a(this.f35520a.n(context)));
        a(N6.f35401h0, kotlin.e.f77732g.toString());
        a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e(Context context) {
        if (context == null) {
            return;
        }
        try {
            String strI = this.f35520a.I(context);
            if (!TextUtils.isEmpty(strI)) {
                a(N6.V0, strI);
            }
            String strB = this.f35520a.b(context);
            if (TextUtils.isEmpty(strB)) {
                return;
            }
            a(N6.f35433s, Boolean.valueOf(Boolean.parseBoolean(strB)));
        } catch (Exception e10) {
            C3633o4.d().a(e10);
            IronLog.INTERNAL.error(e10.toString());
        }
    }

    private void f(Context context) {
        if (context == null) {
            return;
        }
        a(context);
        String strY = this.f35520a.y(context);
        if (!TextUtils.isEmpty(strY)) {
            a("asid", strY);
        } else if (a("asid")) {
            b("asid");
        }
        a("idfi", this.f35520a.i(context));
        String strC = this.f35520a.c(context);
        if (!TextUtils.isEmpty(strC)) {
            a(N6.f35427q, strC.toUpperCase(Locale.getDefault()));
        }
        a(N6.f35430r, this.f35520a.A(context));
        String strD = this.f35520a.d();
        if (!TextUtils.isEmpty(strD)) {
            a("tz", strD);
        }
        String strB = Y3.b(context);
        if (!TextUtils.isEmpty(strB) && !strB.equals("none")) {
            a(N6.f35406j, strB);
        }
        String strD2 = Y3.d(context);
        if (!TextUtils.isEmpty(strD2)) {
            a(N6.f35409k, strD2);
        }
        a("vpn", Boolean.valueOf(Y3.e(context)));
        String strG = this.f35520a.G(context);
        if (!TextUtils.isEmpty(strG)) {
            a("icc", strG);
        }
        int iS = this.f35520a.s(context);
        if (iS >= 0) {
            a(N6.f35411k1, Integer.valueOf(iS));
        }
        a(N6.f35414l1, this.f35520a.v(context));
        a(N6.f35417m1, this.f35520a.F(context));
        a(N6.f35404i0, Float.valueOf(this.f35520a.E(context)));
        a(N6.f35415m, String.valueOf(this.f35520a.h()));
        a(N6.R, Integer.valueOf(this.f35520a.k()));
        a(N6.Q, Integer.valueOf(this.f35520a.c()));
        a(N6.Y0, String.valueOf(this.f35520a.a()));
        a(N6.f35402h1, String.valueOf(this.f35520a.m()));
        a("mcc", Integer.valueOf(X3.b(context)));
        a("mnc", Integer.valueOf(X3.c(context)));
        a(N6.T, Boolean.valueOf(this.f35520a.j()));
        a(N6.f35397g, Boolean.valueOf(this.f35520a.C(context)));
        a(N6.f35400h, Integer.valueOf(this.f35520a.D(context)));
        a(N6.f35382b, Boolean.valueOf(this.f35520a.e(context)));
        a(N6.K, Boolean.valueOf(this.f35520a.h(context)));
        a("rt", Boolean.valueOf(this.f35520a.p()));
        a(N6.Z, String.valueOf(this.f35520a.r()));
        a(N6.f35391e, Integer.valueOf(this.f35520a.k(context)));
        a(N6.Z0, Boolean.valueOf(this.f35520a.J(context)));
        a(N6.f35385c, this.f35520a.m(context));
        a(N6.f35389d0, this.f35520a.s());
        C3797y c3797y = new C3797y(Ib.U().s());
        HashMap map = new HashMap();
        c3797y.a(map);
        a(N6.E0, map);
        a(N6.L, ConfigFile.getConfigFile().getPluginType());
        a(N6.M, ConfigFile.getConfigFile().getPluginVersion());
        a(N6.N, ConfigFile.getConfigFile().getPluginFrameworkVersion());
    }

    protected void c(Context context) {
        try {
            d(context);
            f(context);
        } catch (Exception e10) {
            C3633o4.d().a(e10);
            IronLog.INTERNAL.error(e10.toString());
        }
    }

    private O6() {
        this.f35522c = new AtomicBoolean(false);
        this.f35523d = new AtomicBoolean(false);
        this.f35520a = Ib.U().i();
        this.f35521b = new ConcurrentHashMap<>();
    }

    static O6 b() {
        return b.f35526a;
    }

    protected void a(Map<String, Object> map) {
        if (map == null) {
            return;
        }
        try {
            for (String str : map.keySet()) {
                if (map.containsKey(str)) {
                    a(str, map.get(str));
                }
            }
        } catch (Exception e10) {
            C3633o4.d().a(e10);
            IronLog.INTERNAL.error(e10.toString());
        }
    }

    protected void b(String str, Object obj) {
        a(str, obj);
    }

    protected void b(String str) {
        if (str == null) {
            return;
        }
        try {
            this.f35521b.remove(str);
        } catch (Exception e10) {
            C3633o4.d().a(e10);
            IronLog.INTERNAL.error(e10.toString());
        }
    }

    protected JSONObject b(Context context) throws JSONException {
        f(context);
        return new JSONObject(Q6.a(this.f35521b));
    }

    protected void a(String str, JSONArray jSONArray) {
        if (jSONArray == null) {
            return;
        }
        try {
            Object obj = this.f35521b.get(str);
            if (!(obj instanceof JSONArray)) {
                a(str, (Object) jSONArray);
                return;
            }
            JSONArray jSONArray2 = (JSONArray) obj;
            for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                jSONArray2.put(jSONArray.get(i10));
            }
            a(str, (Object) jSONArray2);
        } catch (Exception e10) {
            C3633o4.d().a(e10);
            IronLog.INTERNAL.error(e10.toString());
        }
    }

    protected void a(String str, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            Object obj = this.f35521b.get(str);
            if (!(obj instanceof JSONObject)) {
                a(str, (Object) jSONObject);
                return;
            }
            JSONObject jSONObject2 = (JSONObject) obj;
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                jSONObject2.putOpt(next, jSONObject.opt(next));
            }
            a(str, (Object) jSONObject2);
        } catch (Exception e10) {
            C3633o4.d().a(e10);
            IronLog.INTERNAL.error(e10.toString());
        }
    }

    private void a(String str, Object obj) {
        if (str == null || obj == null) {
            return;
        }
        try {
            if (obj instanceof Boolean) {
                obj = Integer.valueOf(((Boolean) obj).booleanValue() ? 1 : 0);
            }
            this.f35521b.put(str, obj);
        } catch (Exception e10) {
            C3633o4.d().a(e10);
            IronLog.INTERNAL.error(e10.toString());
        }
    }

    private boolean a(String str) {
        return str != null && this.f35521b.containsKey(str);
    }

    private void a(Context context) {
        if (this.f35522c.get()) {
            return;
        }
        try {
            this.f35522c.set(true);
            IronSourceThreadManager.INSTANCE.postMediationBackgroundTask(new a(context));
        } catch (Exception e10) {
            C3633o4.d().a(e10);
            IronLog.INTERNAL.error(e10.toString());
            this.f35522c.set(false);
        }
    }

    private void a() {
        String strA = Vf.f35926a.a();
        if (strA != null) {
            HashMap map = new HashMap();
            map.put("sdk", strA);
            HashMap map2 = new HashMap();
            map2.put(N6.H1, map);
            Map<String, Object> map3 = new HashMap<>();
            map3.put(N6.E1, map2);
            a(map3);
        }
    }
}
