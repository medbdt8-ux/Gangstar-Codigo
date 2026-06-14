package com.fyber.inneractive.sdk.player.exoplayer2;

import android.util.Log;
import com.fyber.inneractive.sdk.player.exoplayer2.source.z;
import com.mbridge.msdk.playercommon.exoplayer2.C;

/* JADX INFO: loaded from: classes5.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.fyber.inneractive.sdk.player.exoplayer2.source.s f17594a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f17595b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.fyber.inneractive.sdk.player.exoplayer2.source.v[] f17596c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean[] f17597d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f17598e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f17599f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f17600g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f17601h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f17602i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f17603j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public h f17604k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f17605l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public com.fyber.inneractive.sdk.player.exoplayer2.trackselection.j f17606m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final a[] f17607n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final a[] f17608o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final com.fyber.inneractive.sdk.player.exoplayer2.trackselection.i f17609p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final c f17610q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final com.fyber.inneractive.sdk.player.exoplayer2.source.u f17611r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public com.fyber.inneractive.sdk.player.exoplayer2.trackselection.j f17612s;

    public h(a[] aVarArr, a[] aVarArr2, long j10, com.fyber.inneractive.sdk.player.exoplayer2.trackselection.i iVar, c cVar, com.fyber.inneractive.sdk.player.exoplayer2.source.u uVar, Object obj, int i10, boolean z10, long j11) {
        this.f17607n = aVarArr;
        this.f17608o = aVarArr2;
        this.f17598e = j10;
        this.f17609p = iVar;
        this.f17610q = cVar;
        this.f17611r = uVar;
        obj.getClass();
        this.f17595b = obj;
        this.f17599f = i10;
        this.f17601h = z10;
        this.f17600g = j11;
        this.f17596c = new com.fyber.inneractive.sdk.player.exoplayer2.source.v[aVarArr.length];
        this.f17597d = new boolean[aVarArr.length];
        this.f17594a = uVar.a(i10, cVar.f16637a, j11);
    }

    public final long a(long j10, boolean z10, boolean[] zArr) {
        int i10;
        com.fyber.inneractive.sdk.player.exoplayer2.trackselection.h hVar = this.f17606m.f17870b;
        for (int i11 = 0; i11 < hVar.f17866a; i11++) {
            this.f17597d[i11] = !z10 && this.f17606m.a(this.f17612s, i11);
        }
        long jA = this.f17594a.a((com.fyber.inneractive.sdk.player.exoplayer2.trackselection.b[]) hVar.f17867b.clone(), this.f17597d, this.f17596c, zArr, j10);
        this.f17612s = this.f17606m;
        this.f17603j = false;
        int i12 = 0;
        while (true) {
            com.fyber.inneractive.sdk.player.exoplayer2.source.v[] vVarArr = this.f17596c;
            if (i12 >= vVarArr.length) {
                c cVar = this.f17610q;
                a[] aVarArr = this.f17607n;
                z zVar = this.f17606m.f17869a;
                cVar.f16642f = 0;
                for (int i13 = 0; i13 < aVarArr.length; i13++) {
                    if (hVar.f17867b[i13] != null) {
                        int i14 = cVar.f16642f;
                        int i15 = aVarArr[i13].f16505a;
                        int i16 = com.fyber.inneractive.sdk.player.exoplayer2.util.z.f18094a;
                        if (i15 == 0) {
                            i10 = 16777216;
                        } else if (i15 == 1) {
                            i10 = C.DEFAULT_AUDIO_BUFFER_SIZE;
                        } else if (i15 == 2) {
                            i10 = 13107200;
                        } else {
                            if (i15 != 3 && i15 != 4) {
                                throw new IllegalStateException();
                            }
                            i10 = 131072;
                        }
                        cVar.f16642f = i14 + i10;
                    }
                }
                cVar.f16637a.a(cVar.f16642f);
                return jA;
            }
            if (vVarArr[i12] != null) {
                if (hVar.f17867b[i12] == null) {
                    throw new IllegalStateException();
                }
                this.f17603j = true;
            } else if (hVar.f17867b[i12] != null) {
                throw new IllegalStateException();
            }
            i12++;
        }
    }

    public final void a() {
        try {
            this.f17611r.a(this.f17594a);
        } catch (RuntimeException e10) {
            Log.e("ExoPlayerImplInternal", "Period release failed.", e10);
        }
    }
}
