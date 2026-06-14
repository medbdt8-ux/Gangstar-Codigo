package com.fyber.inneractive.sdk.network;

import android.util.Log;
import com.fyber.inneractive.sdk.config.IAConfigManager;
import com.fyber.inneractive.sdk.util.IAlog;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes5.dex */
public abstract class t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile boolean f16306a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f0 f16307b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final h f16308c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public p0 f16309d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public l f16310e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile i1 f16311f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f16312g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final com.fyber.inneractive.sdk.config.global.r f16313h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f16314i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f16315j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f16316k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f16317l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f16318m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Object f16319n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f16320o;

    public t0(f0 f0Var, h hVar, com.fyber.inneractive.sdk.config.global.r rVar) {
        this.f16306a = false;
        this.f16311f = i1.INITIAL;
        this.f16314i = 0L;
        this.f16315j = 0L;
        this.f16316k = 0;
        this.f16317l = false;
        this.f16318m = false;
        this.f16319n = new Object();
        this.f16320o = false;
        this.f16307b = f0Var;
        this.f16308c = hVar;
        this.f16312g = UUID.randomUUID().toString();
        this.f16313h = rVar;
    }

    public abstract o0 a(l lVar, Map map, int i10);

    public void a(o0 o0Var, String str, String str2) {
    }

    public void b(long j10) {
        synchronized (this.f16319n) {
            try {
                if (this.f16318m) {
                    this.f16316k = (int) ((j10 - this.f16314i) + ((long) this.f16316k));
                    this.f16318m = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void c() {
        this.f16306a = true;
    }

    public void d() {
        boolean z10;
        synchronized (this.f16319n) {
            z10 = this.f16317l;
        }
        if (z10) {
            a(System.currentTimeMillis());
        } else if (t()) {
            b(System.currentTimeMillis());
        }
    }

    public void e() {
        try {
            l lVar = this.f16310e;
            if (lVar != null) {
                lVar.a();
            }
            this.f16308c.getClass();
        } catch (Exception unused) {
        }
    }

    public byte[] f() {
        return null;
    }

    public abstract int g();

    public String h() {
        return null;
    }

    public a i() {
        return null;
    }

    public int j() {
        return this.f16316k;
    }

    public com.fyber.inneractive.sdk.config.global.r k() {
        return this.f16313h;
    }

    public Map l() {
        return null;
    }

    public abstract m0 m();

    public String n() {
        return "application/json; charset=utf-8";
    }

    public abstract g1 o();

    public l1 p() {
        IAConfigManager iAConfigManager = IAConfigManager.O;
        return new l1(iAConfigManager.f15250u.f15418b.a("connect_timeout", 5000, 1), iAConfigManager.f15250u.f15418b.a("read_timeout", 5000, 1));
    }

    public int q() {
        int i10;
        synchronized (this.f16319n) {
            i10 = this.f16316k;
        }
        return i10;
    }

    public abstract String r();

    public int s() {
        Integer numA;
        com.fyber.inneractive.sdk.config.global.r rVar = this.f16313h;
        if (rVar == null || (numA = ((com.fyber.inneractive.sdk.config.global.features.k) rVar.a(com.fyber.inneractive.sdk.config.global.features.k.class)).a("watchdog_buffer_time_ms")) == null) {
            return 500;
        }
        return numA.intValue();
    }

    public final boolean t() {
        boolean z10;
        synchronized (this.f16319n) {
            z10 = this.f16318m;
        }
        return z10;
    }

    public abstract boolean u();

    /* JADX WARN: Removed duplicated region for block: B:17:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean v() {
        /*
            r4 = this;
            boolean r0 = r4.f16320o
            r1 = 0
            if (r0 == 0) goto L39
            com.fyber.inneractive.sdk.config.IAConfigManager r0 = com.fyber.inneractive.sdk.config.IAConfigManager.O
            com.fyber.inneractive.sdk.config.global.r r0 = r0.M
            java.lang.Class<com.fyber.inneractive.sdk.config.global.features.k> r2 = com.fyber.inneractive.sdk.config.global.features.k.class
            com.fyber.inneractive.sdk.config.global.features.h r0 = r0.a(r2)
            com.fyber.inneractive.sdk.config.global.features.k r0 = (com.fyber.inneractive.sdk.config.global.features.k) r0
            java.lang.String r2 = "should_add_request_watchdog"
            java.lang.Boolean r2 = r0.c(r2)
            if (r2 == 0) goto L1e
            boolean r2 = r2.booleanValue()
            goto L1f
        L1e:
            r2 = r1
        L1f:
            r3 = 1
            if (r2 != 0) goto L35
            java.lang.String r2 = "should_report_request_watchdog"
            java.lang.Boolean r0 = r0.c(r2)
            if (r0 == 0) goto L2f
            boolean r0 = r0.booleanValue()
            goto L30
        L2f:
            r0 = r1
        L30:
            if (r0 == 0) goto L33
            goto L35
        L33:
            r0 = r1
            goto L36
        L35:
            r0 = r3
        L36:
            if (r0 == 0) goto L39
            r1 = r3
        L39:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fyber.inneractive.sdk.network.t0.v():boolean");
    }

    public l a(String str) throws Exception {
        try {
            p0 p0Var = this.f16309d;
            if (p0Var != null) {
                p0Var.a("sdkInitNetworkRequest");
            }
            this.f16310e = this.f16308c.a(this, com.fyber.inneractive.sdk.util.o.h(), str);
            p0 p0Var2 = this.f16309d;
            if (p0Var2 != null) {
                p0Var2.a("sdkGotServerResponse");
            }
            return this.f16310e;
        } catch (b e10) {
            IAlog.a("failed start network request", e10, new Object[0]);
            throw e10;
        } catch (q1 e11) {
            IAlog.a("failed read network response", e11, new Object[0]);
            throw e11;
        } catch (Exception e12) {
            IAlog.a("failed start network request", e12, new Object[0]);
            throw e12;
        }
    }

    public void c(long j10) {
        synchronized (this.f16319n) {
            try {
                if (!this.f16317l) {
                    this.f16317l = true;
                    this.f16315j = j10;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void d(long j10) {
        synchronized (this.f16319n) {
            try {
                if (!this.f16318m) {
                    this.f16318m = true;
                    this.f16314i = j10;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public t0(t0 t0Var) {
        this.f16306a = false;
        this.f16311f = i1.INITIAL;
        this.f16314i = 0L;
        this.f16315j = 0L;
        this.f16316k = 0;
        this.f16317l = false;
        this.f16318m = false;
        this.f16319n = new Object();
        this.f16320o = false;
        this.f16307b = t0Var.f16307b;
        this.f16308c = t0Var.f16308c;
        this.f16312g = UUID.randomUUID().toString();
        this.f16313h = t0Var.f16313h;
        this.f16316k = t0Var.f16316k;
        this.f16314i = t0Var.f16314i;
        this.f16315j = t0Var.f16315j;
    }

    public final void a(Object obj, Exception exc, boolean z10) {
        p0 p0Var;
        if (!z10) {
            i1 i1Var = i1.RESOLVED;
            this.f16311f = i1Var;
            if (i1Var == i1.QUEUED_FOR_RETRY && (p0Var = this.f16309d) != null) {
                p0Var.a("sdkRequestEndedButWillBeRetried");
            }
        }
        com.fyber.inneractive.sdk.util.r.f18828b.post(new s0(this, obj, exc, z10));
    }

    public final com.fyber.inneractive.sdk.response.e a(int i10, o oVar, com.fyber.inneractive.sdk.response.j jVar, com.fyber.inneractive.sdk.dv.j jVar2) throws n0 {
        try {
            com.fyber.inneractive.sdk.response.a aVarA = com.fyber.inneractive.sdk.response.a.a(i10);
            if (aVarA == null) {
                aVarA = com.fyber.inneractive.sdk.response.a.RETURNED_ADTYPE_MRAID;
            }
            com.fyber.inneractive.sdk.factories.f fVar = com.fyber.inneractive.sdk.factories.d.f15546a;
            com.fyber.inneractive.sdk.factories.e eVar = (com.fyber.inneractive.sdk.factories.e) fVar.f15547a.get(aVarA);
            com.fyber.inneractive.sdk.response.b bVarB = eVar != null ? eVar.b() : null;
            if (bVarB == null) {
                IAlog.f("Received ad type %s does not have an appropriate parser!", Integer.valueOf(i10));
                if (fVar.f15547a.size() == 0) {
                    Log.e("Inneractive_error", "Critical error raised while fetching an ad - please make sure you have added all the required fyber libraries (ia-mraid-kit, ia-video-kit) to your project");
                }
                throw new n0("Could not find parser for ad type " + i10);
            }
            IAlog.a("Received ad type %s - Got parser! %s", Integer.valueOf(i10), bVarB);
            if (jVar != null) {
                bVarB.f18644c = jVar;
            }
            bVarB.f18642a = bVarB.a();
            if (oVar != null) {
                bVarB.f18644c = new com.fyber.inneractive.sdk.response.k(oVar);
            }
            com.fyber.inneractive.sdk.response.e eVarA = bVarB.a(null);
            eVarA.K = j();
            if (jVar2 != null) {
                eVarA.f18673u = jVar2;
            }
            p0 p0Var = this.f16309d;
            if (p0Var != null) {
                p0Var.a("sdkParsedResponse");
            }
            return eVarA;
        } catch (Exception e10) {
            IAlog.a("failed parse ad network request", e10, new Object[0]);
            throw new n0(e10);
        }
    }

    public static int a(Map map) {
        List list = map != null ? (List) map.get("Content-Length") : null;
        if (list != null) {
            return com.fyber.inneractive.sdk.util.v.a((String) list.get(0), -1);
        }
        return -1;
    }

    public void a(long j10) {
        synchronized (this.f16319n) {
            try {
                if (this.f16317l) {
                    this.f16316k = (int) ((j10 - this.f16315j) + ((long) this.f16316k));
                    this.f16317l = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
