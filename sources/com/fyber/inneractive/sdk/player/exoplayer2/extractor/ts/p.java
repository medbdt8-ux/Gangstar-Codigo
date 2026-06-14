package com.fyber.inneractive.sdk.player.exoplayer2.extractor.ts;

import android.util.Log;

/* JADX INFO: loaded from: classes5.dex */
public final class p implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.fyber.inneractive.sdk.player.exoplayer2.util.n f17497a = new com.fyber.inneractive.sdk.player.exoplayer2.util.n(10);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.fyber.inneractive.sdk.player.exoplayer2.extractor.r f17498b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f17499c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f17500d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f17501e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f17502f;

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.ts.h
    public final void a() {
        this.f17499c = false;
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.ts.h
    public final void b() {
        int i10;
        if (this.f17499c && (i10 = this.f17501e) != 0 && this.f17502f == i10) {
            this.f17498b.a(this.f17500d, 1, i10, 0, null);
            this.f17499c = false;
        }
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.ts.h
    public final void a(com.fyber.inneractive.sdk.player.exoplayer2.extractor.j jVar, e0 e0Var) {
        e0Var.a();
        e0Var.b();
        com.fyber.inneractive.sdk.player.exoplayer2.extractor.g gVarA = jVar.a(e0Var.f17385d, 4);
        this.f17498b = gVarA;
        e0Var.b();
        gVarA.a(com.fyber.inneractive.sdk.player.exoplayer2.o.a(e0Var.f17386e, "application/id3", (com.fyber.inneractive.sdk.player.exoplayer2.drm.d) null));
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.ts.h
    public final void a(boolean z10, long j10) {
        if (z10) {
            this.f17499c = true;
            this.f17500d = j10;
            this.f17501e = 0;
            this.f17502f = 0;
        }
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.ts.h
    public final void a(com.fyber.inneractive.sdk.player.exoplayer2.util.n nVar) {
        if (this.f17499c) {
            int i10 = nVar.f18068c - nVar.f18067b;
            int i11 = this.f17502f;
            if (i11 < 10) {
                int iMin = Math.min(i10, 10 - i11);
                System.arraycopy(nVar.f18066a, nVar.f18067b, this.f17497a.f18066a, this.f17502f, iMin);
                if (this.f17502f + iMin == 10) {
                    this.f17497a.e(0);
                    if (73 == this.f17497a.j() && 68 == this.f17497a.j() && 51 == this.f17497a.j()) {
                        com.fyber.inneractive.sdk.player.exoplayer2.util.n nVar2 = this.f17497a;
                        nVar2.e(nVar2.f18067b + 3);
                        this.f17501e = this.f17497a.i() + 10;
                    } else {
                        Log.w("Id3Reader", "Discarding invalid ID3 tag");
                        this.f17499c = false;
                        return;
                    }
                }
            }
            int iMin2 = Math.min(i10, this.f17501e - this.f17502f);
            this.f17498b.a(iMin2, nVar);
            this.f17502f += iMin2;
        }
    }
}
