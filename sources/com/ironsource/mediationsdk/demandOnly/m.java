package com.ironsource.mediationsdk.demandOnly;

import android.text.TextUtils;
import com.ironsource.C3408b1;
import com.ironsource.C3633o4;
import com.ironsource.Z9;
import com.ironsource.adapters.ironsource.IronSourceLoadParameters;
import com.ironsource.mediationsdk.AbstractAdapter;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceLogger;
import com.ironsource.mediationsdk.logger.IronSourceLoggerManager;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected AbstractAdapter f38008a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected C3408b1 f38009b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected JSONObject f38010c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private a f38011d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Timer f38012e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    long f38013f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected String f38014g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected JSONObject f38015h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected List<String> f38016i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected String f38017j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Object f38018k = new Object();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Object f38019l = new Object();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    protected final IronSource.a f38020m;

    protected enum a {
        NOT_LOADED,
        LOAD_IN_PROGRESS,
        LOADED,
        SHOW_IN_PROGRESS
    }

    public m(C3408b1 c3408b1, AbstractAdapter abstractAdapter) {
        this.f38009b = c3408b1;
        this.f38020m = c3408b1.b();
        this.f38008a = abstractAdapter;
        JSONObject jSONObjectC = c3408b1.c();
        this.f38010c = jSONObjectC;
        try {
            jSONObjectC.put(IronSourceLoadParameters.Constants.DEMAND_ONLY, true);
        } catch (JSONException e10) {
            C3633o4.d().a(e10);
        }
        this.f38011d = a.NOT_LOADED;
        this.f38012e = null;
        this.f38014g = "";
        this.f38015h = null;
        this.f38016i = new ArrayList();
    }

    boolean a(a aVar, a aVar2) {
        synchronized (this.f38018k) {
            try {
                if (this.f38011d != aVar) {
                    return false;
                }
                b(aVar2);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void b(a aVar) {
        IronLog.INTERNAL.verbose("DemandOnlySmash " + this.f38009b.f() + ": current state=" + this.f38011d + ", new state=" + aVar);
        synchronized (this.f38018k) {
            this.f38011d = aVar;
        }
    }

    public C3408b1 f() {
        return this.f38009b;
    }

    public String g() {
        return this.f38014g;
    }

    public String h() {
        return this.f38009b.f();
    }

    public int i() {
        return this.f38009b.d();
    }

    public Map<String, Object> j() {
        HashMap map = new HashMap();
        try {
            AbstractAdapter abstractAdapter = this.f38008a;
            map.put(IronSourceConstants.EVENTS_PROVIDER_ADAPTER_VERSION, abstractAdapter != null ? abstractAdapter.getVersion() : "");
            AbstractAdapter abstractAdapter2 = this.f38008a;
            map.put(IronSourceConstants.EVENTS_PROVIDER_SDK_VERSION, abstractAdapter2 != null ? abstractAdapter2.getCoreSDKVersion() : "");
            map.put("spId", this.f38009b.i());
            map.put(IronSourceConstants.EVENTS_PROVIDER, this.f38009b.a());
            map.put(IronSourceConstants.EVENTS_DEMAND_ONLY, 1);
            map.put("instanceType", Integer.valueOf(this.f38009b.d()));
            if (!TextUtils.isEmpty(this.f38014g)) {
                map.put("auctionId", this.f38014g);
            }
            JSONObject jSONObject = this.f38015h;
            if (jSONObject != null && jSONObject.length() > 0) {
                map.put("genericParams", this.f38015h);
            }
            if (!TextUtils.isEmpty(this.f38017j)) {
                map.put("dynamicDemandSource", this.f38017j);
            }
            if (o()) {
                map.put("isOneFlow", 1);
            }
        } catch (Exception e10) {
            C3633o4.d().a(e10);
            IronSourceLoggerManager.getLogger().logException(IronSourceLogger.IronSourceTag.NATIVE, "getProviderEventData " + h() + ")", e10);
        }
        return map;
    }

    String k() {
        a aVar = this.f38011d;
        return aVar == null ? "null" : aVar.toString();
    }

    public String l() {
        return this.f38009b.i();
    }

    public List<String> m() {
        return this.f38016i;
    }

    public boolean n() {
        return this.f38009b.j();
    }

    public boolean o() {
        return this.f38010c.optBoolean("isOneFlow", false);
    }

    void p() {
        synchronized (this.f38019l) {
            try {
                Timer timer = this.f38012e;
                if (timer != null) {
                    timer.cancel();
                    this.f38012e = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    a a(a[] aVarArr, a aVar) {
        a aVar2;
        synchronized (this.f38018k) {
            try {
                aVar2 = this.f38011d;
                if (Arrays.asList(aVarArr).contains(this.f38011d)) {
                    b(aVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return aVar2;
    }

    public void b(String str) {
        this.f38017j = com.ironsource.mediationsdk.d.b().c(str);
    }

    boolean a(a aVar) {
        boolean z10;
        synchronized (this.f38018k) {
            z10 = this.f38011d == aVar;
        }
        return z10;
    }

    public void a(boolean z10) {
        try {
            this.f38010c.put("isOneFlow", z10);
        } catch (Exception e10) {
            C3633o4.d().a(e10);
            IronLog.INTERNAL.verbose("Can't set isOneFlow = " + z10 + ". Error: " + e10.getMessage());
        }
    }

    void a(TimerTask timerTask) {
        synchronized (this.f38019l) {
            p();
            Timer timer = new Timer();
            this.f38012e = timer;
            timer.schedule(timerTask, this.f38013f);
        }
    }

    public void a(String str) {
        this.f38014g = str;
    }

    public void a(JSONObject jSONObject) {
        this.f38015h = jSONObject;
    }

    protected void a(List<String> list, String str, int i10, String str2, String str3) {
        Iterator it = ((List) Z9.a((ArrayList) list, new ArrayList())).iterator();
        while (it.hasNext()) {
            com.ironsource.mediationsdk.d.b().a(str3, str, com.ironsource.mediationsdk.d.b().a((String) it.next(), str, i10, str2, "", "", "", ""));
        }
    }
}
