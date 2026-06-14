package com.mbridge.msdk.config.component.nori.monitor;

import com.ironsource.C3411b4;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.tools.m0;
import com.mbridge.msdk.foundation.tools.q0;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes7.dex */
public class a {
    private static boolean H = MBridgeConstans.DEBUG;
    private static final AtomicInteger I = new AtomicInteger(0);
    private static final AtomicInteger J = new AtomicInteger(0);
    private Map<String, Object> F;
    private Map<String, Integer> G;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f41045a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f41046b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f41047c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f41048d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f41049e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f41050f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f41051g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f41052h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f41053i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f41054j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f41055k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f41056l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f41057m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f41058n = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f41059o = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f41060p = 0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f41061q = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f41062r = 0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f41063s = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long f41064t = 0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private long f41065u = 0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f41066v = 0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private long f41067w = 0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private long f41068x = 0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private long f41069y = 0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private long f41070z = 0;
    private long A = 0;
    private long B = 0;
    private long C = 0;
    private long D = 0;
    private long E = 0;

    public void a(int i10, int i11, int i12) {
        if (this.f41045a) {
            return;
        }
        HashMap map = new HashMap();
        this.G = map;
        map.put("threadPoolSize", Integer.valueOf(i10));
        this.G.put("activeThreads", Integer.valueOf(i11));
        this.G.put("queuedTasks", Integer.valueOf(i12));
    }

    public void b() {
        if (this.f41045a) {
            return;
        }
        l();
    }

    public void c() {
        if (this.f41045a) {
            return;
        }
        this.f41051g = (System.nanoTime() - this.f41061q) / 1000000;
    }

    public void d() {
    }

    public void e() {
        if (this.f41045a) {
            return;
        }
        this.f41061q = System.nanoTime();
    }

    public void f() {
    }

    public void g() {
    }

    public void h() {
        if (this.f41045a) {
            return;
        }
        this.f41050f = (System.nanoTime() - this.f41059o) / 1000000;
    }

    public void i() {
        if (this.f41045a) {
            return;
        }
        this.f41059o = System.nanoTime();
    }

    public Map<String, Object> j() {
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        map2.put("isRetry", Boolean.valueOf(this.f41045a));
        map2.put("retryCount", Integer.valueOf(this.f41046b));
        map2.put("requestBodySize", Long.valueOf(this.f41047c));
        map2.put("responseBodySize", Long.valueOf(this.f41048d));
        map.put("basicInfo", map2);
        HashMap map3 = new HashMap();
        map3.put("totalTime", Long.valueOf(this.f41049e));
        map3.put("dnsTime", Long.valueOf(this.f41050f));
        map3.put("connectionTime", Long.valueOf(this.f41051g));
        map3.put("requestTime", Long.valueOf(this.f41052h));
        map3.put("serverTime", Long.valueOf(this.f41053i));
        map3.put("responseTime", Long.valueOf(this.f41054j));
        map3.put("queueTime", Long.valueOf(this.f41055k));
        map3.put("parsingTime", Long.valueOf(this.f41056l));
        map.put("timingInfo", map3);
        map.put(C3411b4.j.f36709h0, this.F);
        map.put("threadPoolInfo", this.G);
        return map;
    }

    public void k() {
        if (this.f41045a) {
            return;
        }
        this.f41049e = (System.nanoTime() - this.f41057m) / 1000000;
    }

    public void l() {
        if (this.f41045a) {
            return;
        }
        this.f41055k = (System.nanoTime() - this.f41057m) / 1000000;
    }

    public void m() {
        if (this.f41045a) {
            return;
        }
        this.f41057m = System.nanoTime();
    }

    public void n() {
        if (this.f41045a) {
            return;
        }
        this.f41067w = System.nanoTime();
    }

    public void o() {
        if (this.f41045a) {
            return;
        }
        this.f41066v = System.nanoTime();
    }

    public void p() {
        if (this.f41045a) {
            return;
        }
        this.f41065u = System.nanoTime();
    }

    public void q() {
        if (this.f41045a) {
            return;
        }
        this.A = System.nanoTime();
    }

    public void r() {
        if (this.f41045a) {
            return;
        }
        this.f41070z = System.nanoTime();
    }

    public void s() {
        if (this.f41045a) {
            return;
        }
        long jNanoTime = System.nanoTime();
        this.f41069y = jNanoTime;
        this.f41053i = (jNanoTime - this.f41068x) / 1000000;
    }

    public void t() {
        if (this.f41045a) {
            return;
        }
        this.f41063s = System.nanoTime();
    }

    public void u() {
        if (this.f41045a) {
            return;
        }
        this.f41062r = System.nanoTime();
    }

    public void b(long j10) {
        if (this.f41045a) {
            return;
        }
        this.f41054j = (System.nanoTime() - this.f41069y) / 1000000;
        this.f41048d = j10;
    }

    public void a(boolean z10) {
        this.f41045a = z10;
        if (z10) {
            this.f41046b++;
        }
    }

    public void a(long j10) {
        if (this.f41045a) {
            return;
        }
        this.f41052h = (System.nanoTime() - this.f41065u) / 1000000;
        this.f41047c = j10;
    }

    public void a() {
        if (this.f41045a) {
            return;
        }
        k();
    }

    public void a(IOException iOException) {
        if (this.f41045a) {
            return;
        }
        k();
    }

    public void a(String str) {
        if (H) {
            try {
                int iH = m0.h();
                int iV = m0.v();
                HashMap map = new HashMap();
                map.put("reason", str);
                map.put("timestamp", Long.valueOf(System.currentTimeMillis()));
                map.put("available_memory_mb", Integer.valueOf(iH));
                map.put("total_memory_mb", Integer.valueOf(iV));
                j().put("task_rejection", map);
            } catch (Exception e10) {
                q0.b("NetworkRequestMonitor", "Failed to record task rejection: " + e10.getMessage());
            }
        }
    }
}
