package com.fyber.inneractive.sdk.player.exoplayer2;

import android.os.Looper;
import android.util.Log;
import com.fyber.inneractive.sdk.player.controller.b0;
import com.fyber.inneractive.sdk.player.exoplayer2.util.z;
import com.ironsource.C3411b4;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: classes5.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.fyber.inneractive.sdk.player.exoplayer2.trackselection.i f17575a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.fyber.inneractive.sdk.player.exoplayer2.trackselection.h f17576b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f f17577c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final l f17578d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final CopyOnWriteArraySet f17579e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final w f17580f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final v f17581g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f17582h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f17583i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f17584j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f17585k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f17586l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public x f17587m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Object f17588n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public com.fyber.inneractive.sdk.player.exoplayer2.trackselection.h f17589o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public s f17590p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public i f17591q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f17592r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public long f17593s;

    public g(a[] aVarArr, com.fyber.inneractive.sdk.player.exoplayer2.trackselection.d dVar, c cVar) {
        Log.i("ExoPlayerImpl", "Init ExoPlayerLib/2.4.4 [" + z.f18098e + C3411b4.j.f36702e);
        if (aVarArr.length <= 0) {
            throw new IllegalStateException();
        }
        this.f17575a = dVar;
        this.f17583i = false;
        this.f17584j = 1;
        this.f17579e = new CopyOnWriteArraySet();
        com.fyber.inneractive.sdk.player.exoplayer2.trackselection.h hVar = new com.fyber.inneractive.sdk.player.exoplayer2.trackselection.h(new com.fyber.inneractive.sdk.player.exoplayer2.trackselection.b[aVarArr.length]);
        this.f17576b = hVar;
        this.f17587m = x.f18183a;
        this.f17580f = new w();
        this.f17581g = new v();
        int i10 = com.fyber.inneractive.sdk.player.exoplayer2.source.z.f17848d;
        this.f17589o = hVar;
        this.f17590p = s.f17747d;
        f fVar = new f(this, Looper.myLooper() != null ? Looper.myLooper() : Looper.getMainLooper());
        this.f17577c = fVar;
        i iVar = new i(0, 0L);
        this.f17591q = iVar;
        this.f17578d = new l(aVarArr, dVar, cVar, this.f17583i, fVar, iVar, this);
    }

    public final void a(boolean z10) {
        if (this.f17583i != z10) {
            this.f17583i = z10;
            this.f17578d.f17628f.obtainMessage(1, z10 ? 1 : 0, 0).sendToTarget();
            Iterator it = this.f17579e.iterator();
            while (it.hasNext()) {
                ((b0) it.next()).a(this.f17584j, z10);
            }
        }
    }

    public final void a(int i10, long j10) {
        if (i10 >= 0 && (this.f17587m.c() || i10 < this.f17587m.b())) {
            this.f17585k++;
            this.f17592r = i10;
            if (!this.f17587m.c()) {
                this.f17587m.a(i10, this.f17580f, 0L);
                long j11 = j10 == -9223372036854775807L ? this.f17580f.f18180e : j10;
                w wVar = this.f17580f;
                int i11 = wVar.f18178c;
                long j12 = wVar.f18182g;
                int i12 = b.f16635a;
                long j13 = (j11 == -9223372036854775807L ? -9223372036854775807L : j11 * 1000) + j12;
                long j14 = this.f17587m.a(i11, this.f17581g, false).f18105d;
                while (j14 != -9223372036854775807L && j13 >= j14 && i11 < this.f17580f.f18179d) {
                    j13 -= j14;
                    i11++;
                    j14 = this.f17587m.a(i11, this.f17581g, false).f18105d;
                }
            }
            if (j10 == -9223372036854775807L) {
                this.f17593s = 0L;
                this.f17578d.f17628f.obtainMessage(3, new j(this.f17587m, i10, -9223372036854775807L)).sendToTarget();
                return;
            }
            this.f17593s = j10;
            l lVar = this.f17578d;
            x xVar = this.f17587m;
            int i13 = b.f16635a;
            lVar.f17628f.obtainMessage(3, new j(xVar, i10, j10 != -9223372036854775807L ? j10 * 1000 : -9223372036854775807L)).sendToTarget();
            Iterator it = this.f17579e.iterator();
            while (it.hasNext()) {
                ((b0) it.next()).getClass();
            }
            return;
        }
        throw new q();
    }

    public final void a(e... eVarArr) {
        l lVar = this.f17578d;
        if (lVar.f17639q) {
            Log.w("ExoPlayerImplInternal", "Ignoring messages sent after release.");
        } else {
            lVar.f17628f.obtainMessage(11, eVarArr).sendToTarget();
        }
    }

    public final int a() {
        if (!this.f17587m.c() && this.f17585k <= 0) {
            return this.f17587m.a(this.f17591q.f17613a, this.f17581g, false).f18104c;
        }
        return this.f17592r;
    }
}
