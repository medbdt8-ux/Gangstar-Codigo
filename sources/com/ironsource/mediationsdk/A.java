package com.ironsource.mediationsdk;

import android.text.TextUtils;
import com.ironsource.C3408b1;
import com.ironsource.C3627nf;
import com.ironsource.C3633o4;
import com.ironsource.L8;
import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceLogger;
import com.ironsource.mediationsdk.logger.IronSourceLoggerManager;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public abstract class A implements L8.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected AbstractAdapter f37772a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected C3408b1 f37773b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f37774c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected JSONObject f37775d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected String f37776e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected int f37777f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected Long f37778g = null;

    A(C3408b1 c3408b1, AbstractAdapter abstractAdapter) {
        this.f37773b = c3408b1;
        this.f37772a = abstractAdapter;
        this.f37775d = c3408b1.c();
    }

    public void a(boolean z10) {
        this.f37774c = z10;
    }

    @Override // com.ironsource.L8.b
    public int b() {
        return this.f37773b.e();
    }

    @Override // com.ironsource.L8.b
    public String c() {
        return this.f37773b.f();
    }

    public abstract IronSource.a d();

    public Long e() {
        return this.f37778g;
    }

    public String f() {
        return String.format("%s %s", i(), Integer.valueOf(hashCode()));
    }

    public int g() {
        return this.f37773b.d();
    }

    public boolean h() {
        return this.f37774c;
    }

    public String i() {
        return this.f37773b.h().isMultipleInstances() ? this.f37773b.h().getProviderTypeForReflection() : this.f37773b.h().getProviderName();
    }

    public String j() {
        return this.f37773b.g();
    }

    public abstract String k();

    public int l() {
        return 1;
    }

    public Map<String, Object> m() {
        HashMap map = new HashMap();
        try {
            AbstractAdapter abstractAdapter = this.f37772a;
            map.put(IronSourceConstants.EVENTS_PROVIDER_ADAPTER_VERSION, abstractAdapter != null ? abstractAdapter.getVersion() : "");
            AbstractAdapter abstractAdapter2 = this.f37772a;
            map.put(IronSourceConstants.EVENTS_PROVIDER_SDK_VERSION, abstractAdapter2 != null ? abstractAdapter2.getCoreSDKVersion() : "");
            map.put("spId", this.f37773b.i());
            map.put(IronSourceConstants.EVENTS_PROVIDER, this.f37773b.a());
            map.put("instanceType", Integer.valueOf(p() ? 2 : 1));
            map.put(IronSourceConstants.EVENTS_PROGRAMMATIC, Integer.valueOf(l()));
            if (!TextUtils.isEmpty(this.f37776e)) {
                map.put("dynamicDemandSource", this.f37776e);
            }
        } catch (Throwable th) {
            C3633o4.d().a(th);
            IronSourceLoggerManager.getLogger().logException(IronSourceLogger.IronSourceTag.NATIVE, "getProviderEventData " + c() + ")", th);
        }
        return map;
    }

    public int n() {
        return this.f37777f;
    }

    public boolean o() {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose();
        try {
            if (ContextProvider.getInstance().getCurrentActiveActivity() != null || !this.f37772a.isUsingActivityBeforeImpression(C3627nf.a(d()))) {
                return false;
            }
            ironLog.verbose(c() + " - is using activity before impression and activity is null");
            return true;
        } catch (Throwable th) {
            C3633o4.d().a(th);
            b("Exception while calling adapter.isUsingActivityBeforeImpression() - " + th.getLocalizedMessage());
            return true;
        }
    }

    public boolean p() {
        return this.f37773b.j();
    }

    public void q() {
        this.f37772a = null;
    }

    public boolean r() {
        if (o()) {
            return false;
        }
        return p() || s();
    }

    public boolean s() {
        return this.f37773b.k();
    }

    public void a(String str) {
        a(str, 0);
    }

    public void b(String str) {
        a(str, 3);
    }

    public void c(String str) {
        this.f37776e = d.b().c(str);
    }

    private void a(String str, int i10) {
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, k() + " " + c() + " : " + str, i10);
    }
}
