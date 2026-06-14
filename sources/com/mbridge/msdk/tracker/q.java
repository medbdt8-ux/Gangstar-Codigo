package com.mbridge.msdk.tracker;

import android.util.Log;

/* JADX INFO: loaded from: classes8.dex */
class q implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g f45875a;

    public q(g gVar) {
        this.f45875a = gVar;
    }

    @Override // com.mbridge.msdk.tracker.l
    public void a(e eVar) {
        if (y.b(this.f45875a)) {
            return;
        }
        this.f45875a.a(eVar);
    }

    @Override // com.mbridge.msdk.tracker.l
    public void b(e eVar) {
        if (y.b(this.f45875a)) {
            return;
        }
        try {
            h hVarJ = eVar.j();
            if (y.a(hVarJ)) {
                eVar.a(hVarJ.a(eVar));
            }
            this.f45875a.b(eVar);
        } catch (Exception e10) {
            if (a.f45661a) {
                Log.e("TrackManager", "process event error", e10);
            }
        }
    }

    @Override // com.mbridge.msdk.tracker.l
    public long[] a() {
        if (y.b(this.f45875a)) {
            return new long[]{0, 0};
        }
        return this.f45875a.a();
    }
}
