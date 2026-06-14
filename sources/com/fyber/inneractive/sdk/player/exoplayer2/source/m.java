package com.fyber.inneractive.sdk.player.exoplayer2.source;

import android.net.Uri;
import android.support.v4.media.session.PlaybackStateCompat;

/* JADX INFO: loaded from: classes5.dex */
public final class m implements com.fyber.inneractive.sdk.player.exoplayer2.upstream.z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Uri f17789a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.fyber.inneractive.sdk.player.exoplayer2.upstream.h f17790b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final n f17791c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.fyber.inneractive.sdk.player.exoplayer2.util.e f17792d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.fyber.inneractive.sdk.player.exoplayer2.extractor.o f17793e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile boolean f17794f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f17795g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f17796h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f17797i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ p f17798j;

    public m(p pVar, Uri uri, com.fyber.inneractive.sdk.player.exoplayer2.upstream.h hVar, n nVar, com.fyber.inneractive.sdk.player.exoplayer2.util.e eVar) {
        this.f17798j = pVar;
        uri.getClass();
        this.f17789a = uri;
        hVar.getClass();
        this.f17790b = hVar;
        nVar.getClass();
        this.f17791c = nVar;
        this.f17792d = eVar;
        this.f17793e = new com.fyber.inneractive.sdk.player.exoplayer2.extractor.o();
        this.f17795g = true;
        this.f17797i = -1L;
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.upstream.z
    public final boolean a() {
        return this.f17794f;
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.upstream.z
    public final void b() {
        this.f17794f = true;
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.upstream.z
    public final void load() throws Throwable {
        com.fyber.inneractive.sdk.player.exoplayer2.extractor.b bVar;
        int iA = 0;
        while (iA == 0 && !this.f17794f) {
            try {
                long j10 = this.f17793e.f17242a;
                long jA = this.f17790b.a(new com.fyber.inneractive.sdk.player.exoplayer2.upstream.k(this.f17789a, j10, j10, -1L, this.f17798j.f17811h, 0));
                this.f17797i = jA;
                if (jA != -1) {
                    this.f17797i = jA + j10;
                }
                com.fyber.inneractive.sdk.player.exoplayer2.upstream.h hVar = this.f17790b;
                bVar = new com.fyber.inneractive.sdk.player.exoplayer2.extractor.b(hVar, j10, this.f17797i);
                try {
                    n nVar = this.f17791c;
                    hVar.a();
                    com.fyber.inneractive.sdk.player.exoplayer2.extractor.i iVarA = nVar.a(bVar);
                    if (this.f17795g) {
                        iVarA.a(j10, this.f17796h);
                        this.f17795g = false;
                    }
                    long j11 = j10;
                    while (iA == 0 && !this.f17794f) {
                        com.fyber.inneractive.sdk.player.exoplayer2.util.e eVar = this.f17792d;
                        synchronized (eVar) {
                            while (!eVar.f18039a) {
                                eVar.wait();
                            }
                        }
                        iA = iVarA.a(bVar, this.f17793e);
                        long j12 = bVar.f16673c;
                        if (j12 > PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED + j11) {
                            this.f17792d.a();
                            p pVar = this.f17798j;
                            pVar.f17817n.post(pVar.f17816m);
                            j11 = j12;
                        }
                    }
                    if (iA == 1) {
                        iA = 0;
                    } else {
                        this.f17793e.f17242a = bVar.f16673c;
                    }
                    com.fyber.inneractive.sdk.player.exoplayer2.util.z.a(this.f17790b);
                } catch (Throwable th) {
                    th = th;
                    if (iA != 1 && bVar != null) {
                        this.f17793e.f17242a = bVar.f16673c;
                    }
                    com.fyber.inneractive.sdk.player.exoplayer2.util.z.a(this.f17790b);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                bVar = null;
            }
        }
    }
}
