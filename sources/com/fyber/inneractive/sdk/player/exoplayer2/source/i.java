package com.fyber.inneractive.sdk.player.exoplayer2.source;

/* JADX INFO: loaded from: classes5.dex */
public final class i implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p f17783a;

    public i(p pVar) {
        this.f17783a = pVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        p pVar = this.f17783a;
        if (pVar.G || pVar.f17822s || pVar.f17820q == null || !pVar.f17821r) {
            return;
        }
        int size = pVar.f17818o.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (((com.fyber.inneractive.sdk.player.exoplayer2.extractor.g) pVar.f17818o.valueAt(i10)).e() == null) {
                return;
            }
        }
        com.fyber.inneractive.sdk.player.exoplayer2.util.e eVar = pVar.f17814k;
        synchronized (eVar) {
            eVar.f18039a = false;
        }
        y[] yVarArr = new y[size];
        pVar.f17829z = new boolean[size];
        pVar.f17828y = new boolean[size];
        pVar.f17827x = pVar.f17820q.c();
        int i11 = 0;
        while (true) {
            boolean z10 = true;
            if (i11 >= size) {
                pVar.f17826w = new z(yVarArr);
                pVar.f17822s = true;
                t tVar = pVar.f17809f;
                long j10 = pVar.f17827x;
                tVar.a(new x(j10, j10, 0L, 0L, pVar.f17820q.a(), false), null);
                ((com.fyber.inneractive.sdk.player.exoplayer2.l) pVar.f17819p).f17628f.obtainMessage(8, pVar).sendToTarget();
                return;
            }
            com.fyber.inneractive.sdk.player.exoplayer2.o oVarE = ((com.fyber.inneractive.sdk.player.exoplayer2.extractor.g) pVar.f17818o.valueAt(i11)).e();
            yVarArr[i11] = new y(oVarE);
            String str = oVarE.f17725f;
            if (!"video".equals(com.fyber.inneractive.sdk.player.exoplayer2.util.i.b(str)) && !"audio".equals(com.fyber.inneractive.sdk.player.exoplayer2.util.i.b(str))) {
                z10 = false;
            }
            pVar.f17829z[i11] = z10;
            pVar.A = z10 | pVar.A;
            i11++;
        }
    }
}
