package com.fyber.inneractive.sdk.player.exoplayer2;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.os.SystemClock;
import android.util.Log;
import android.util.Pair;
import com.fyber.inneractive.sdk.player.exoplayer2.audio.MediaCodecAudioRenderer;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public final class l implements Handler.Callback, com.fyber.inneractive.sdk.player.exoplayer2.source.r, com.fyber.inneractive.sdk.player.exoplayer2.source.t {
    public h A;
    public h B;
    public x C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a[] f17623a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a[] f17624b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.fyber.inneractive.sdk.player.exoplayer2.trackselection.i f17625c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c f17626d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.fyber.inneractive.sdk.player.exoplayer2.util.u f17627e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Handler f17628f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final HandlerThread f17629g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Handler f17630h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final w f17631i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final v f17632j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public i f17633k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public s f17634l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public a f17635m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public com.fyber.inneractive.sdk.player.exoplayer2.util.h f17636n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public com.fyber.inneractive.sdk.player.exoplayer2.source.u f17637o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public a[] f17638p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f17639q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f17640r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f17641s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f17642t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f17643u = 1;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public long f17644v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f17645w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public j f17646x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public long f17647y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public h f17648z;

    public l(a[] aVarArr, com.fyber.inneractive.sdk.player.exoplayer2.trackselection.d dVar, c cVar, boolean z10, f fVar, i iVar, g gVar) {
        this.f17623a = aVarArr;
        this.f17625c = dVar;
        this.f17626d = cVar;
        this.f17640r = z10;
        this.f17630h = fVar;
        this.f17633k = iVar;
        this.f17624b = new a[aVarArr.length];
        for (int i10 = 0; i10 < aVarArr.length; i10++) {
            a aVar = aVarArr[i10];
            aVar.getClass();
            this.f17624b[i10] = aVar;
        }
        this.f17627e = new com.fyber.inneractive.sdk.player.exoplayer2.util.u();
        this.f17638p = new a[0];
        this.f17631i = new w();
        this.f17632j = new v();
        this.f17634l = s.f17747d;
        HandlerThread handlerThread = new HandlerThread("ExoPlayerImplInternal:Handler", -16);
        this.f17629g = handlerThread;
        handlerThread.start();
        this.f17628f = new Handler(handlerThread.getLooper(), this);
    }

    public static void a(a aVar) {
        int i10 = aVar.f16507c;
        if (i10 == 2) {
            if (i10 != 2) {
                throw new IllegalStateException();
            }
            aVar.f16507c = 1;
            aVar.j();
        }
    }

    public final void b(boolean z10) {
        if (this.f17642t != z10) {
            this.f17642t = z10;
            this.f17630h.obtainMessage(2, z10 ? 1 : 0, 0).sendToTarget();
        }
    }

    public final void c(boolean z10) {
        this.f17641s = false;
        this.f17640r = z10;
        if (!z10) {
            g();
            h();
            a(false);
            return;
        }
        int i10 = this.f17643u;
        if (i10 != 3) {
            if (i10 == 2) {
                this.f17628f.sendEmptyMessage(2);
                return;
            }
            return;
        }
        this.f17641s = false;
        com.fyber.inneractive.sdk.player.exoplayer2.util.u uVar = this.f17627e;
        if (!uVar.f18086a) {
            uVar.f18088c = SystemClock.elapsedRealtime();
            uVar.f18086a = true;
        }
        for (a aVar : this.f17638p) {
            if (aVar.f16507c != 1) {
                throw new IllegalStateException();
            }
            aVar.f16507c = 2;
            aVar.i();
        }
        this.f17628f.sendEmptyMessage(2);
    }

    public final synchronized void d() {
        if (this.f17639q) {
            return;
        }
        this.f17628f.sendEmptyMessage(6);
        while (!this.f17639q) {
            try {
                wait();
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        }
        this.f17629g.quit();
    }

    public final void e() {
        a(true);
        this.f17626d.a(true);
        a(1);
        synchronized (this) {
            this.f17639q = true;
            notifyAll();
        }
    }

    public final void f() throws d {
        h hVar = this.B;
        if (hVar == null) {
            return;
        }
        boolean z10 = true;
        while (hVar != null && hVar.f17602i) {
            com.fyber.inneractive.sdk.player.exoplayer2.trackselection.j jVarA = hVar.f17609p.a(hVar.f17608o, hVar.f17594a.a());
            com.fyber.inneractive.sdk.player.exoplayer2.trackselection.j jVar = hVar.f17612s;
            if (jVar != null) {
                for (int i10 = 0; i10 < jVarA.f17870b.f17866a; i10++) {
                    if (jVarA.a(jVar, i10)) {
                    }
                }
                if (hVar == this.A) {
                    z10 = false;
                }
                hVar = hVar.f17604k;
            }
            hVar.f17606m = jVarA;
            if (z10) {
                h hVar2 = this.A;
                h hVar3 = this.B;
                boolean z11 = hVar2 != hVar3;
                for (h hVar4 = hVar3.f17604k; hVar4 != null; hVar4 = hVar4.f17604k) {
                    hVar4.a();
                }
                h hVar5 = this.B;
                hVar5.f17604k = null;
                this.f17648z = hVar5;
                this.A = hVar5;
                boolean[] zArr = new boolean[this.f17623a.length];
                long jA = hVar5.a(this.f17633k.f17615c, z11, zArr);
                if (jA != this.f17633k.f17615c) {
                    this.f17633k.f17615c = jA;
                    a(jA);
                }
                boolean[] zArr2 = new boolean[this.f17623a.length];
                int i11 = 0;
                int i12 = 0;
                while (true) {
                    a[] aVarArr = this.f17623a;
                    if (i11 >= aVarArr.length) {
                        break;
                    }
                    a aVar = aVarArr[i11];
                    boolean z12 = aVar.f16507c != 0;
                    zArr2[i11] = z12;
                    com.fyber.inneractive.sdk.player.exoplayer2.source.v vVar = this.B.f17596c[i11];
                    if (vVar != null) {
                        i12++;
                    }
                    if (z12) {
                        if (vVar != aVar.f16508d) {
                            if (aVar == this.f17635m) {
                                if (vVar == null) {
                                    com.fyber.inneractive.sdk.player.exoplayer2.util.u uVar = this.f17627e;
                                    com.fyber.inneractive.sdk.player.exoplayer2.util.h hVar6 = this.f17636n;
                                    uVar.getClass();
                                    uVar.a(hVar6.b());
                                    uVar.f18089d = hVar6.a();
                                }
                                this.f17636n = null;
                                this.f17635m = null;
                            }
                            a(aVar);
                            aVar.c();
                        } else if (zArr[i11]) {
                            long j10 = this.f17647y;
                            aVar.f16511g = false;
                            aVar.f16510f = false;
                            aVar.a(false, j10);
                        }
                    }
                    i11++;
                }
                this.f17630h.obtainMessage(3, hVar.f17606m).sendToTarget();
                a(zArr2, i12);
            } else {
                this.f17648z = hVar;
                for (h hVar7 = hVar.f17604k; hVar7 != null; hVar7 = hVar7.f17604k) {
                    hVar7.a();
                }
                h hVar8 = this.f17648z;
                hVar8.f17604k = null;
                if (hVar8.f17602i) {
                    long j11 = hVar8.f17600g;
                    long jMax = Math.max(j11, Math.abs(this.f17647y - (hVar8.f17598e - j11)));
                    h hVar9 = this.f17648z;
                    hVar9.a(jMax, false, new boolean[hVar9.f17607n.length]);
                }
            }
            b();
            h();
            this.f17628f.sendEmptyMessage(2);
            return;
        }
    }

    public final void g() {
        com.fyber.inneractive.sdk.player.exoplayer2.util.u uVar = this.f17627e;
        if (uVar.f18086a) {
            uVar.a(uVar.b());
            uVar.f18086a = false;
        }
        for (a aVar : this.f17638p) {
            a(aVar);
        }
    }

    public final void h() {
        h hVar = this.B;
        if (hVar == null) {
            return;
        }
        long jG = hVar.f17594a.g();
        if (jG != -9223372036854775807L) {
            a(jG);
        } else {
            a aVar = this.f17635m;
            if (aVar == null || aVar.e()) {
                this.f17647y = this.f17627e.b();
            } else {
                long jB = this.f17636n.b();
                this.f17647y = jB;
                this.f17627e.a(jB);
            }
            h hVar2 = this.B;
            jG = Math.abs(this.f17647y - (hVar2.f17598e - hVar2.f17600g));
        }
        this.f17633k.f17615c = jG;
        this.f17644v = SystemClock.elapsedRealtime() * 1000;
        long jC = this.f17638p.length == 0 ? Long.MIN_VALUE : this.B.f17594a.c();
        i iVar = this.f17633k;
        if (jC == Long.MIN_VALUE) {
            long j10 = this.C.a(this.B.f17599f, this.f17632j, false).f18105d;
        }
        iVar.getClass();
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        try {
            switch (message.what) {
                case 0:
                    a((com.fyber.inneractive.sdk.player.exoplayer2.source.u) message.obj, message.arg1 != 0);
                    return true;
                case 1:
                    c(message.arg1 != 0);
                    return true;
                case 2:
                    a();
                    return true;
                case 3:
                    b((j) message.obj);
                    return true;
                case 4:
                    a((s) message.obj);
                    return true;
                case 5:
                    a(true);
                    this.f17626d.a(true);
                    a(1);
                    return true;
                case 6:
                    e();
                    return true;
                case 7:
                    a((Pair) message.obj);
                    return true;
                case 8:
                    a((com.fyber.inneractive.sdk.player.exoplayer2.source.s) message.obj);
                    return true;
                case 9:
                    com.fyber.inneractive.sdk.player.exoplayer2.source.s sVar = (com.fyber.inneractive.sdk.player.exoplayer2.source.s) message.obj;
                    h hVar = this.f17648z;
                    if (hVar != null && hVar.f17594a == sVar) {
                        b();
                    }
                    return true;
                case 10:
                    f();
                    return true;
                case 11:
                    a((e[]) message.obj);
                    return true;
                default:
                    return false;
            }
        } catch (d e10) {
            Log.e("ExoPlayerImplInternal", "Renderer error.", e10);
            this.f17630h.obtainMessage(8, e10).sendToTarget();
            a(true);
            this.f17626d.a(true);
            a(1);
            return true;
        } catch (IOException e11) {
            Log.e("ExoPlayerImplInternal", "Source error.", e11);
            this.f17630h.obtainMessage(8, new d(e11)).sendToTarget();
            a(true);
            this.f17626d.a(true);
            a(1);
            return true;
        } catch (RuntimeException e12) {
            Log.e("ExoPlayerImplInternal", "Internal runtime error.", e12);
            this.f17630h.obtainMessage(8, new d(e12)).sendToTarget();
            a(true);
            this.f17626d.a(true);
            a(1);
            return true;
        }
    }

    public final void b(j jVar) {
        if (this.C == null) {
            this.f17645w++;
            this.f17646x = jVar;
            return;
        }
        Pair pairA = a(jVar);
        if (pairA == null) {
            i iVar = new i(0, 0L);
            this.f17633k = iVar;
            this.f17630h.obtainMessage(4, 1, 0, iVar).sendToTarget();
            this.f17633k = new i(0, -9223372036854775807L);
            a(4);
            a(false);
            return;
        }
        int i10 = jVar.f17618c == -9223372036854775807L ? 1 : 0;
        int iIntValue = ((Integer) pairA.first).intValue();
        long jLongValue = ((Long) pairA.second).longValue();
        try {
            i iVar2 = this.f17633k;
            if (iIntValue == iVar2.f17613a && jLongValue / 1000 == iVar2.f17615c / 1000) {
                return;
            }
            long jA = a(iIntValue, jLongValue);
            int i11 = i10 | (jLongValue == jA ? 0 : 1);
            i iVar3 = new i(iIntValue, jA);
            this.f17633k = iVar3;
            this.f17630h.obtainMessage(4, i11, 0, iVar3).sendToTarget();
        } finally {
            i iVar4 = new i(iIntValue, jLongValue);
            this.f17633k = iVar4;
            this.f17630h.obtainMessage(4, i10, 0, iVar4).sendToTarget();
        }
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.source.t
    public final void a(com.fyber.inneractive.sdk.player.exoplayer2.source.x xVar, com.fyber.inneractive.sdk.player.exoplayer2.extractor.hls.g gVar) {
        this.f17628f.obtainMessage(7, Pair.create(xVar, gVar)).sendToTarget();
    }

    public final void a(int i10) {
        if (this.f17643u != i10) {
            this.f17643u = i10;
            this.f17630h.obtainMessage(1, i10, 0).sendToTarget();
        }
    }

    public final void a(com.fyber.inneractive.sdk.player.exoplayer2.source.u uVar, boolean z10) {
        this.f17630h.sendEmptyMessage(0);
        a(true);
        this.f17626d.a(false);
        if (z10) {
            this.f17633k = new i(0, -9223372036854775807L);
        }
        this.f17637o = uVar;
        uVar.a(this);
        a(2);
        this.f17628f.sendEmptyMessage(2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0397  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x039c  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x03a8  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x03c7  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x03ce  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0438  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x044c  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0454  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x0463  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x0469  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0180 A[LOOP:3: B:72:0x0180->B:76:0x0190, LOOP_START] */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v1, types: [int] */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v78 */
    /* JADX WARN: Type inference failed for: r1v8, types: [int] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [int] */
    /* JADX WARN: Type inference failed for: r5v51 */
    /* JADX WARN: Type inference failed for: r5v52 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9, types: [int] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a() throws com.fyber.inneractive.sdk.player.exoplayer2.d {
        /*
            Method dump skipped, instruction units count: 1138
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fyber.inneractive.sdk.player.exoplayer2.l.a():void");
    }

    public final void c() {
        h hVar = this.f17648z;
        if (hVar == null || hVar.f17602i) {
            return;
        }
        h hVar2 = this.A;
        if (hVar2 == null || hVar2.f17604k == hVar) {
            for (a aVar : this.f17638p) {
                if (!aVar.f16510f) {
                    return;
                }
            }
            this.f17648z.f17594a.d();
        }
    }

    public final void b() {
        int i10;
        h hVar = this.f17648z;
        long jF = !hVar.f17602i ? 0L : hVar.f17594a.f();
        if (jF == Long.MIN_VALUE) {
            b(false);
            return;
        }
        h hVar2 = this.f17648z;
        long jAbs = Math.abs(this.f17647y - (hVar2.f17598e - hVar2.f17600g));
        long j10 = jF - jAbs;
        c cVar = this.f17626d;
        char c10 = j10 > cVar.f16639c ? (char) 0 : j10 < cVar.f16638b ? (char) 2 : (char) 1;
        com.fyber.inneractive.sdk.player.exoplayer2.upstream.l lVar = cVar.f16637a;
        synchronized (lVar) {
            i10 = lVar.f17976c * 65536;
        }
        boolean z10 = c10 == 2 || (c10 == 1 && cVar.f16643g && !(i10 >= cVar.f16642f));
        cVar.f16643g = z10;
        b(z10);
        if (z10) {
            h hVar3 = this.f17648z;
            hVar3.f17605l = false;
            hVar3.f17594a.b(jAbs);
            return;
        }
        this.f17648z.f17605l = true;
    }

    public final void a(long j10, long j11) {
        this.f17628f.removeMessages(2);
        long jElapsedRealtime = (j10 + j11) - SystemClock.elapsedRealtime();
        if (jElapsedRealtime <= 0) {
            this.f17628f.sendEmptyMessage(2);
        } else {
            this.f17628f.sendEmptyMessageDelayed(2, jElapsedRealtime);
        }
    }

    public final long a(int i10, long j10) throws d {
        h hVar;
        g();
        this.f17641s = false;
        a(2);
        h hVar2 = this.B;
        if (hVar2 == null) {
            h hVar3 = this.f17648z;
            if (hVar3 != null) {
                hVar3.a();
            }
            hVar = null;
        } else {
            hVar = null;
            while (hVar2 != null) {
                if (hVar2.f17599f == i10 && hVar2.f17602i) {
                    hVar = hVar2;
                } else {
                    hVar2.a();
                }
                hVar2 = hVar2.f17604k;
            }
        }
        h hVar4 = this.B;
        if (hVar4 != hVar || hVar4 != this.A) {
            for (a aVar : this.f17638p) {
                aVar.c();
            }
            this.f17638p = new a[0];
            this.f17636n = null;
            this.f17635m = null;
            this.B = null;
        }
        if (hVar != null) {
            hVar.f17604k = null;
            this.f17648z = hVar;
            this.A = hVar;
            a(hVar);
            h hVar5 = this.B;
            if (hVar5.f17603j) {
                j10 = hVar5.f17594a.a(j10);
            }
            a(j10);
            b();
        } else {
            this.f17648z = null;
            this.A = null;
            this.B = null;
            a(j10);
        }
        this.f17628f.sendEmptyMessage(2);
        return j10;
    }

    public final void a(long j10) {
        h hVar = this.B;
        long j11 = hVar == null ? j10 + 60000000 : j10 + (hVar.f17598e - hVar.f17600g);
        this.f17647y = j11;
        this.f17627e.a(j11);
        for (a aVar : this.f17638p) {
            long j12 = this.f17647y;
            aVar.f16511g = false;
            aVar.f16510f = false;
            aVar.a(false, j12);
        }
    }

    public final void a(s sVar) {
        s sVarA;
        com.fyber.inneractive.sdk.player.exoplayer2.util.h hVar = this.f17636n;
        if (hVar != null) {
            sVarA = hVar.a(sVar);
        } else {
            sVarA = this.f17627e.a(sVar);
        }
        this.f17634l = sVarA;
        this.f17630h.obtainMessage(7, sVarA).sendToTarget();
    }

    public final void a(boolean z10) {
        this.f17628f.removeMessages(2);
        this.f17641s = false;
        com.fyber.inneractive.sdk.player.exoplayer2.util.u uVar = this.f17627e;
        if (uVar.f18086a) {
            uVar.a(uVar.b());
            uVar.f18086a = false;
        }
        this.f17636n = null;
        this.f17635m = null;
        this.f17647y = 60000000L;
        for (a aVar : this.f17638p) {
            try {
                a(aVar);
                aVar.c();
            } catch (d | RuntimeException e10) {
                Log.e("ExoPlayerImplInternal", "Stop failed.", e10);
            }
        }
        this.f17638p = new a[0];
        h hVar = this.B;
        if (hVar == null) {
            hVar = this.f17648z;
        }
        while (hVar != null) {
            hVar.a();
            hVar = hVar.f17604k;
        }
        this.f17648z = null;
        this.A = null;
        this.B = null;
        b(false);
        if (z10) {
            com.fyber.inneractive.sdk.player.exoplayer2.source.u uVar2 = this.f17637o;
            if (uVar2 != null) {
                uVar2.b();
                this.f17637o = null;
            }
            this.C = null;
        }
    }

    public final void a(e[] eVarArr) {
        try {
            for (e eVar : eVarArr) {
                eVar.f16664a.a(eVar.f16665b, eVar.f16666c);
            }
            if (this.f17637o != null) {
                this.f17628f.sendEmptyMessage(2);
            }
            synchronized (this) {
                notifyAll();
            }
        } catch (Throwable th) {
            synchronized (this) {
                notifyAll();
                throw th;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00cc  */
    /* JADX WARN: Type inference failed for: r0v15, types: [com.fyber.inneractive.sdk.player.exoplayer2.x] */
    /* JADX WARN: Type inference failed for: r12v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r16v0, types: [com.fyber.inneractive.sdk.player.exoplayer2.l] */
    /* JADX WARN: Type inference failed for: r2v0, types: [com.fyber.inneractive.sdk.player.exoplayer2.x] */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(android.util.Pair r17) {
        /*
            Method dump skipped, instruction units count: 613
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fyber.inneractive.sdk.player.exoplayer2.l.a(android.util.Pair):void");
    }

    public final Pair a(j jVar) {
        x xVar = jVar.f17616a;
        if (xVar.c()) {
            xVar = this.C;
        }
        try {
            Pair pairA = a(xVar, jVar.f17617b, jVar.f17618c, 0L);
            x xVar2 = this.C;
            if (xVar2 == xVar) {
                return pairA;
            }
            int iA = xVar2.a(xVar.a(((Integer) pairA.first).intValue(), this.f17632j, true).f18103b);
            if (iA != -1) {
                return Pair.create(Integer.valueOf(iA), (Long) pairA.second);
            }
            int iIntValue = ((Integer) pairA.first).intValue();
            x xVar3 = this.C;
            int iA2 = -1;
            while (iA2 == -1 && iIntValue < xVar.a() - 1) {
                iIntValue++;
                iA2 = xVar3.a(xVar.a(iIntValue, this.f17632j, true).f18103b);
            }
            if (iA2 == -1) {
                return null;
            }
            int i10 = this.C.a(iA2, this.f17632j, false).f18104c;
            return a(this.C, 0, -9223372036854775807L, 0L);
        } catch (IndexOutOfBoundsException unused) {
            throw new q();
        }
    }

    public final Pair a(x xVar, int i10, long j10, long j11) {
        int iB = xVar.b();
        if (i10 >= 0 && i10 < iB) {
            xVar.a(i10, this.f17631i, j11);
            if (j10 == -9223372036854775807L) {
                j10 = this.f17631i.f18180e;
                if (j10 == -9223372036854775807L) {
                    return null;
                }
            }
            w wVar = this.f17631i;
            int i11 = wVar.f18178c;
            long j12 = wVar.f18182g + j10;
            long j13 = xVar.a(i11, this.f17632j, false).f18105d;
            while (j13 != -9223372036854775807L && j12 >= j13 && i11 < this.f17631i.f18179d) {
                j12 -= j13;
                i11++;
                j13 = xVar.a(i11, this.f17632j, false).f18105d;
            }
            return Pair.create(Integer.valueOf(i11), Long.valueOf(j12));
        }
        throw new IndexOutOfBoundsException();
    }

    public final void a(com.fyber.inneractive.sdk.player.exoplayer2.source.s sVar) throws d {
        com.fyber.inneractive.sdk.player.exoplayer2.source.s sVar2;
        h hVar = this.f17648z;
        if (hVar == null || (sVar2 = hVar.f17594a) != sVar) {
            return;
        }
        hVar.f17602i = true;
        com.fyber.inneractive.sdk.player.exoplayer2.trackselection.j jVarA = hVar.f17609p.a(hVar.f17608o, sVar2.a());
        com.fyber.inneractive.sdk.player.exoplayer2.trackselection.j jVar = hVar.f17612s;
        if (jVar != null) {
            for (int i10 = 0; i10 < jVarA.f17870b.f17866a; i10++) {
                if (!jVarA.a(jVar, i10)) {
                    hVar.f17606m = jVarA;
                    break;
                }
            }
        } else {
            hVar.f17606m = jVarA;
            break;
        }
        hVar.f17600g = hVar.a(hVar.f17600g, false, new boolean[hVar.f17607n.length]);
        if (this.B == null) {
            h hVar2 = this.f17648z;
            this.A = hVar2;
            a(hVar2.f17600g);
            a(this.A);
        }
        b();
    }

    public final void a(h hVar) throws d {
        if (this.B == hVar) {
            return;
        }
        boolean[] zArr = new boolean[this.f17623a.length];
        int i10 = 0;
        int i11 = 0;
        while (true) {
            a[] aVarArr = this.f17623a;
            if (i10 < aVarArr.length) {
                a aVar = aVarArr[i10];
                boolean z10 = aVar.f16507c != 0;
                zArr[i10] = z10;
                com.fyber.inneractive.sdk.player.exoplayer2.trackselection.b bVar = hVar.f17606m.f17870b.f17867b[i10];
                if (bVar != null) {
                    i11++;
                }
                if (z10 && (bVar == null || (aVar.f16511g && aVar.f16508d == this.B.f17596c[i10]))) {
                    if (aVar == this.f17635m) {
                        com.fyber.inneractive.sdk.player.exoplayer2.util.u uVar = this.f17627e;
                        com.fyber.inneractive.sdk.player.exoplayer2.util.h hVar2 = this.f17636n;
                        uVar.getClass();
                        uVar.a(hVar2.b());
                        uVar.f18089d = hVar2.a();
                        this.f17636n = null;
                        this.f17635m = null;
                    }
                    a(aVar);
                    aVar.c();
                }
                i10++;
            } else {
                this.B = hVar;
                this.f17630h.obtainMessage(3, hVar.f17606m).sendToTarget();
                a(zArr, i11);
                return;
            }
        }
    }

    public final void a(boolean[] zArr, int i10) throws d {
        int i11;
        this.f17638p = new a[i10];
        int i12 = 0;
        int i13 = 0;
        while (true) {
            a[] aVarArr = this.f17623a;
            if (i12 >= aVarArr.length) {
                return;
            }
            a aVar = aVarArr[i12];
            com.fyber.inneractive.sdk.player.exoplayer2.trackselection.j jVar = this.B.f17606m;
            com.fyber.inneractive.sdk.player.exoplayer2.trackselection.b bVar = jVar.f17870b.f17867b[i12];
            if (bVar != null) {
                int i14 = i13 + 1;
                this.f17638p[i13] = aVar;
                if (aVar.f16507c == 0) {
                    t tVar = jVar.f17872d[i12];
                    boolean z10 = this.f17640r && this.f17643u == 3;
                    boolean z11 = !zArr[i12] && z10;
                    int length = bVar.f17859c.length;
                    o[] oVarArr = new o[length];
                    for (int i15 = 0; i15 < length; i15++) {
                        oVarArr[i15] = bVar.f17860d[i15];
                    }
                    h hVar = this.B;
                    com.fyber.inneractive.sdk.player.exoplayer2.source.v vVar = hVar.f17596c[i12];
                    long j10 = this.f17647y;
                    i11 = i12;
                    long j11 = hVar.f17598e - hVar.f17600g;
                    if (aVar.f16507c == 0) {
                        aVar.f16506b = tVar;
                        aVar.f16507c = 1;
                        aVar.h();
                        if (!aVar.f16511g) {
                            aVar.f16508d = vVar;
                            aVar.f16510f = false;
                            aVar.f16509e = j11;
                            aVar.a(oVarArr);
                            aVar.a(z11, j10);
                            com.fyber.inneractive.sdk.player.exoplayer2.util.h hVarD = aVar.d();
                            if (hVarD != null) {
                                if (this.f17636n == null) {
                                    this.f17636n = hVarD;
                                    this.f17635m = aVar;
                                    ((MediaCodecAudioRenderer) hVarD).Q.a(this.f17634l);
                                } else {
                                    throw new d(new IllegalStateException("Multiple renderer media clocks enabled."));
                                }
                            }
                            if (z10) {
                                if (aVar.f16507c == 1) {
                                    aVar.f16507c = 2;
                                    aVar.i();
                                } else {
                                    throw new IllegalStateException();
                                }
                            }
                        } else {
                            throw new IllegalStateException();
                        }
                    } else {
                        throw new IllegalStateException();
                    }
                } else {
                    i11 = i12;
                }
                i13 = i14;
            } else {
                i11 = i12;
            }
            i12 = i11 + 1;
        }
    }
}
