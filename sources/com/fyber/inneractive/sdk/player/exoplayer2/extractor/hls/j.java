package com.fyber.inneractive.sdk.player.exoplayer2.extractor.hls;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import com.fyber.inneractive.sdk.player.controller.b0;
import com.fyber.inneractive.sdk.player.exoplayer2.source.s;
import com.fyber.inneractive.sdk.player.exoplayer2.source.t;
import com.fyber.inneractive.sdk.player.exoplayer2.source.u;
import com.fyber.inneractive.sdk.player.exoplayer2.upstream.d0;
import com.fyber.inneractive.sdk.player.exoplayer2.upstream.y;
import java.io.IOException;
import java.util.Iterator;

/* JADX INFO: loaded from: classes5.dex */
public final class j implements u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Uri f16802a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f16803b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.fyber.inneractive.sdk.player.exoplayer2.source.f f16804c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.fyber.inneractive.sdk.player.exoplayer2.extractor.hls.playlist.k f16805d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public t f16806e;

    public j(Uri uri, com.fyber.inneractive.sdk.player.exoplayer2.upstream.g gVar, Handler handler, b0 b0Var) {
        b bVar = new b(gVar);
        this.f16802a = uri;
        this.f16803b = bVar;
        this.f16804c = new com.fyber.inneractive.sdk.player.exoplayer2.source.f(handler, b0Var);
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.source.u
    public final void a(t tVar) {
        if (this.f16805d != null) {
            throw new IllegalStateException();
        }
        Uri uri = this.f16802a;
        b bVar = this.f16803b;
        com.fyber.inneractive.sdk.player.exoplayer2.extractor.hls.playlist.k kVar = new com.fyber.inneractive.sdk.player.exoplayer2.extractor.hls.playlist.k(uri, bVar, this.f16804c, this);
        this.f16805d = kVar;
        this.f16806e = tVar;
        d0 d0Var = new d0(bVar.f16743a.a(), uri, kVar.f16912b);
        com.fyber.inneractive.sdk.player.exoplayer2.upstream.b0 b0Var = kVar.f16918h;
        b0Var.getClass();
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper == null) {
            throw new IllegalStateException();
        }
        y yVar = new y(b0Var, looperMyLooper, d0Var, kVar, 3, SystemClock.elapsedRealtime());
        if (b0Var.f17876b != null) {
            throw new IllegalStateException();
        }
        b0Var.f17876b = yVar;
        yVar.f18027e = null;
        b0Var.f17875a.execute(yVar);
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.source.u
    public final void b() {
        com.fyber.inneractive.sdk.player.exoplayer2.extractor.hls.playlist.k kVar = this.f16805d;
        if (kVar != null) {
            kVar.f16918h.a(null);
            Iterator it = kVar.f16914d.values().iterator();
            while (it.hasNext()) {
                ((com.fyber.inneractive.sdk.player.exoplayer2.extractor.hls.playlist.h) it.next()).f16901b.a(null);
            }
            kVar.f16915e.removeCallbacksAndMessages(null);
            kVar.f16914d.clear();
            this.f16805d = null;
        }
        this.f16806e = null;
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.source.u
    public final void a() throws IOException {
        com.fyber.inneractive.sdk.player.exoplayer2.extractor.hls.playlist.k kVar = this.f16805d;
        kVar.f16918h.b();
        com.fyber.inneractive.sdk.player.exoplayer2.extractor.hls.playlist.a aVar = kVar.f16921k;
        if (aVar != null) {
            com.fyber.inneractive.sdk.player.exoplayer2.extractor.hls.playlist.h hVar = (com.fyber.inneractive.sdk.player.exoplayer2.extractor.hls.playlist.h) kVar.f16914d.get(aVar);
            hVar.f16901b.b();
            IOException iOException = hVar.f16909j;
            if (iOException != null) {
                throw iOException;
            }
        }
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.source.u
    public final s a(int i10, com.fyber.inneractive.sdk.player.exoplayer2.upstream.b bVar, long j10) {
        if (i10 == 0) {
            return new i(this.f16805d, this.f16803b, this.f16804c, bVar, j10);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.source.u
    public final void a(s sVar) {
        i iVar = (i) sVar;
        iVar.f16786a.f16917g.remove(iVar);
        iVar.f16793h.removeCallbacksAndMessages(null);
        n[] nVarArr = iVar.f16799n;
        if (nVarArr != null) {
            for (n nVar : nVarArr) {
                int size = nVar.f16819j.size();
                for (int i10 = 0; i10 < size; i10++) {
                    ((com.fyber.inneractive.sdk.player.exoplayer2.extractor.g) nVar.f16819j.valueAt(i10)).b();
                }
                nVar.f16816g.a(null);
                nVar.f16822m.removeCallbacksAndMessages(null);
                nVar.f16828s = true;
            }
        }
    }
}
