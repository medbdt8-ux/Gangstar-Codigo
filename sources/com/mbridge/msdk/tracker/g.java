package com.mbridge.msdk.tracker;

import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.tools.q0;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes8.dex */
class g implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f45677a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final s f45678b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AtomicLong f45679c = new AtomicLong(0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long[] f45680d = new long[2];

    public g(c cVar, s sVar) {
        this.f45677a = cVar;
        this.f45678b = sVar;
    }

    @Override // com.mbridge.msdk.tracker.l
    public void a(e eVar) {
        try {
            long jIncrementAndGet = this.f45679c.incrementAndGet();
            this.f45680d[0] = System.currentTimeMillis();
            this.f45680d[1] = jIncrementAndGet;
        } catch (Exception e10) {
            if (MBridgeConstans.DEBUG) {
                q0.b("TrackManager", "notice error", e10);
            }
        }
    }

    @Override // com.mbridge.msdk.tracker.l
    public void b(e eVar) {
        try {
            i iVar = new i(eVar);
            iVar.a(1);
            iVar.b(0);
            iVar.a(System.currentTimeMillis() + eVar.k());
            this.f45677a.a(iVar);
            this.f45678b.k();
            this.f45678b.e();
            this.f45678b.a(eVar);
        } catch (Exception e10) {
            if (MBridgeConstans.DEBUG) {
                q0.b("TrackManager", "process error", e10);
            }
        }
    }

    @Override // com.mbridge.msdk.tracker.l
    public long[] a() {
        long[] jArr = this.f45680d;
        return jArr.length == 0 ? new long[]{0, 0} : jArr;
    }
}
