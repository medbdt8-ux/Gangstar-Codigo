package com.mbridge.msdk.tracker;

import android.util.Log;
import com.mbridge.msdk.tracker.network.b0;
import com.mbridge.msdk.tracker.network.t;
import com.mbridge.msdk.tracker.network.v;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes8.dex */
class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private r f45860a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f45861b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p f45862c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final w f45863d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f45864e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private com.mbridge.msdk.tracker.network.u f45865f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Executor f45866g;

    class a implements ThreadFactory {
        a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, "MBridgeReportResponseThread");
        }
    }

    private static final class b implements v.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final r f45868a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final t f45869b;

        public b(r rVar, t tVar) {
            this.f45868a = rVar;
            this.f45869b = tVar;
        }

        @Override // com.mbridge.msdk.tracker.network.v.a
        public void a(b0 b0Var) {
            int iD;
            int iG;
            String message;
            if (y.a(this.f45868a)) {
                if (b0Var != null) {
                    try {
                        iD = b0Var.d();
                        iG = b0Var.g();
                        message = b0Var.getMessage();
                    } catch (Exception e10) {
                        if (com.mbridge.msdk.tracker.a.f45661a) {
                            Log.e("TrackManager", "onErrorResponse error", e10);
                            return;
                        }
                        return;
                    }
                } else {
                    message = "";
                    iD = 0;
                    iG = 0;
                }
                this.f45868a.a(this.f45869b, 0, String.format("volleyError:%s,responseCode:%s,errorMessage:%s", Integer.valueOf(iD), Integer.valueOf(iG), message));
            }
        }
    }

    private static final class c implements v.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final r f45870a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final t f45871b;

        public c(r rVar, t tVar) {
            this.f45870a = rVar;
            this.f45871b = tVar;
        }

        @Override // com.mbridge.msdk.tracker.network.v.b
        public void a(Object obj) {
            if (y.a(this.f45870a)) {
                try {
                    this.f45870a.a(this.f45871b);
                } catch (Exception e10) {
                    if (com.mbridge.msdk.tracker.a.f45661a) {
                        Log.e("TrackManager", "onResponse error", e10);
                    }
                }
            }
        }
    }

    public o(int i10, p pVar, w wVar, int i11) {
        this.f45861b = i10;
        this.f45862c = pVar;
        this.f45863d = wVar;
        this.f45864e = i11;
        this.f45866g = new ThreadPoolExecutor(i10, i10, 20L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new a(), new ThreadPoolExecutor.DiscardPolicy());
    }

    public void a(r rVar) {
        this.f45860a = rVar;
    }

    public void b(t tVar, Map<String, String> map, boolean z10) {
        if (y.b(map)) {
            r rVar = this.f45860a;
            if (rVar != null) {
                try {
                    rVar.a(tVar, 0, "params is null");
                    return;
                } catch (Exception e10) {
                    if (com.mbridge.msdk.tracker.a.f45661a) {
                        Log.e("TrackManager", "send error", e10);
                        return;
                    }
                    return;
                }
            }
            return;
        }
        try {
            a();
            this.f45865f.a(a(tVar, map, z10));
        } catch (Exception e11) {
            if (com.mbridge.msdk.tracker.a.f45661a) {
                Log.e("TrackManager", "send error", e11);
            }
            if (y.a(this.f45860a)) {
                this.f45860a.a(tVar, 0, e11.getMessage());
            }
        }
    }

    private v<Object> a(t tVar, Map<String, String> map, boolean z10) {
        v<Object> vVar = this.f45864e == 1 ? new v<>(this.f45862c.c(), 1, this.f45862c.a()) : new v<>(this.f45862c.c(), 1);
        vVar.a(map);
        vVar.a(false);
        vVar.c(true);
        vVar.b(true);
        vVar.a(this.f45863d);
        vVar.a(z10 ? t.a.HIGH : t.a.NORMAL);
        vVar.a((v.b<Object>) new c(this.f45860a, tVar));
        vVar.a((v.a) new b(this.f45860a, tVar));
        return vVar;
    }

    private void a() {
        if (y.a(this.f45865f)) {
            return;
        }
        com.mbridge.msdk.tracker.network.u uVarA = com.mbridge.msdk.tracker.network.toolbox.o.a(new com.mbridge.msdk.tracker.network.toolbox.b(this.f45862c.b()), new com.mbridge.msdk.tracker.network.f(this.f45866g), this.f45861b, null);
        this.f45865f = uVarA;
        uVarA.b();
    }
}
