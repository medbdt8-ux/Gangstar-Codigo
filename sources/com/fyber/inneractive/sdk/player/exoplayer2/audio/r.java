package com.fyber.inneractive.sdk.player.exoplayer2.audio;

import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioTrack;
import android.os.ConditionVariable;
import android.os.SystemClock;
import android.util.Log;
import com.fyber.inneractive.sdk.player.exoplayer2.util.z;
import com.ironsource.C3411b4;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes5.dex */
public final class r {
    public long A;
    public boolean B;
    public long C;
    public Method D;
    public int E;
    public long F;
    public long G;
    public int H;
    public long I;
    public long J;
    public int K;
    public int L;
    public long M;
    public long N;
    public long O;
    public float P;
    public c[] Q;
    public ByteBuffer[] R;
    public ByteBuffer S;
    public ByteBuffer T;
    public byte[] U;
    public int V;
    public int W;
    public boolean X;
    public boolean Y;
    public int Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s f16553a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public boolean f16554a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final x f16555b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public boolean f16556b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c[] f16557c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public long f16558c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final o f16559d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ConditionVariable f16560e = new ConditionVariable(true);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long[] f16561f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final k f16562g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final LinkedList f16563h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public AudioTrack f16564i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f16565j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f16566k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f16567l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f16568m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f16569n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f16570o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f16571p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f16572q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public com.fyber.inneractive.sdk.player.exoplayer2.s f16573r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public com.fyber.inneractive.sdk.player.exoplayer2.s f16574s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long f16575t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public long f16576u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public ByteBuffer f16577v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f16578w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f16579x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f16580y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public long f16581z;

    public r(c[] cVarArr, u uVar) {
        this.f16559d = uVar;
        if (z.f18094a >= 18) {
            try {
                this.D = AudioTrack.class.getMethod("getLatency", null);
            } catch (NoSuchMethodException unused) {
            }
        }
        if (z.f18094a >= 19) {
            this.f16562g = new l();
        } else {
            this.f16562g = new k();
        }
        s sVar = new s();
        this.f16553a = sVar;
        x xVar = new x();
        this.f16555b = xVar;
        c[] cVarArr2 = new c[cVarArr.length + 3];
        this.f16557c = cVarArr2;
        cVarArr2[0] = new v();
        cVarArr2[1] = sVar;
        System.arraycopy(cVarArr, 0, cVarArr2, 2, cVarArr.length);
        cVarArr2[cVarArr.length + 2] = xVar;
        this.f16561f = new long[10];
        this.P = 1.0f;
        this.L = 0;
        this.f16569n = 3;
        this.Z = 0;
        this.f16574s = com.fyber.inneractive.sdk.player.exoplayer2.s.f17747d;
        this.W = -1;
        this.Q = new c[0];
        this.R = new ByteBuffer[0];
        this.f16563h = new LinkedList();
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x009c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(int r10, int r11, int r12, int[] r13) throws com.fyber.inneractive.sdk.player.exoplayer2.audio.m {
        /*
            Method dump skipped, instruction units count: 294
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fyber.inneractive.sdk.player.exoplayer2.audio.r.a(int, int, int, int[]):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00cf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b(java.nio.ByteBuffer r8, long r9) throws com.fyber.inneractive.sdk.player.exoplayer2.audio.q {
        /*
            Method dump skipped, instruction units count: 275
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fyber.inneractive.sdk.player.exoplayer2.audio.r.b(java.nio.ByteBuffer, long):void");
    }

    public final boolean c() {
        return d() && (b() > this.f16562g.a() || (e() && this.f16564i.getPlayState() == 2 && this.f16564i.getPlaybackHeadPosition() == 0));
    }

    public final boolean d() {
        return this.f16564i != null;
    }

    public final boolean e() {
        int i10;
        return z.f18094a < 23 && ((i10 = this.f16568m) == 5 || i10 == 6);
    }

    public final void f() {
        this.Y = true;
        if (d()) {
            this.N = System.nanoTime() / 1000;
            this.f16564i.play();
        }
    }

    public final void g() {
        if (d()) {
            this.F = 0L;
            this.G = 0L;
            this.I = 0L;
            this.J = 0L;
            this.K = 0;
            com.fyber.inneractive.sdk.player.exoplayer2.s sVar = this.f16573r;
            if (sVar != null) {
                this.f16574s = sVar;
                this.f16573r = null;
            } else if (!this.f16563h.isEmpty()) {
                this.f16574s = ((p) this.f16563h.getLast()).f16550a;
            }
            this.f16563h.clear();
            this.f16575t = 0L;
            this.f16576u = 0L;
            this.S = null;
            this.T = null;
            int i10 = 0;
            while (true) {
                c[] cVarArr = this.Q;
                if (i10 >= cVarArr.length) {
                    break;
                }
                c cVar = cVarArr[i10];
                cVar.flush();
                this.R[i10] = cVar.a();
                i10++;
            }
            this.X = false;
            this.W = -1;
            this.f16577v = null;
            this.f16578w = 0;
            this.L = 0;
            this.O = 0L;
            this.f16581z = 0L;
            this.f16580y = 0;
            this.f16579x = 0;
            this.A = 0L;
            this.B = false;
            this.C = 0L;
            if (this.f16564i.getPlayState() == 3) {
                this.f16564i.pause();
            }
            AudioTrack audioTrack = this.f16564i;
            this.f16564i = null;
            this.f16562g.a(null, false);
            this.f16560e.close();
            new j(this, audioTrack).start();
        }
    }

    public final void h() {
        ArrayList arrayList = new ArrayList();
        for (c cVar : this.f16557c) {
            if (cVar.d()) {
                arrayList.add(cVar);
            } else {
                cVar.flush();
            }
        }
        int size = arrayList.size();
        this.Q = (c[]) arrayList.toArray(new c[size]);
        this.R = new ByteBuffer[size];
        for (int i10 = 0; i10 < size; i10++) {
            c cVar2 = this.Q[i10];
            cVar2.flush();
            this.R[i10] = cVar2.a();
        }
    }

    public final void i() {
        if (d()) {
            if (z.f18094a >= 21) {
                this.f16564i.setVolume(this.P);
                return;
            }
            AudioTrack audioTrack = this.f16564i;
            float f10 = this.P;
            audioTrack.setStereoVolume(f10, f10);
        }
    }

    public final boolean a(ByteBuffer byteBuffer, long j10) throws q, n {
        int i10;
        int i11;
        ByteBuffer byteBuffer2 = this.S;
        if (byteBuffer2 != null && byteBuffer != byteBuffer2) {
            throw new IllegalArgumentException();
        }
        if (!d()) {
            this.f16560e.block();
            if (this.f16554a0) {
                this.f16564i = new AudioTrack(new AudioAttributes.Builder().setUsage(1).setContentType(3).setFlags(16).build(), new AudioFormat.Builder().setChannelMask(this.f16566k).setEncoding(this.f16568m).setSampleRate(this.f16565j).build(), this.f16571p, 1, this.Z);
            } else if (this.Z == 0) {
                this.f16564i = new AudioTrack(this.f16569n, this.f16565j, this.f16566k, this.f16568m, this.f16571p, 1);
            } else {
                this.f16564i = new AudioTrack(this.f16569n, this.f16565j, this.f16566k, this.f16568m, this.f16571p, 1, this.Z);
            }
            int state = this.f16564i.getState();
            if (state == 1) {
                int audioSessionId = this.f16564i.getAudioSessionId();
                if (this.Z != audioSessionId) {
                    this.Z = audioSessionId;
                    u uVar = (u) this.f16559d;
                    uVar.f16593a.P.audioSessionId(audioSessionId);
                    uVar.f16593a.getClass();
                }
                this.f16562g.a(this.f16564i, e());
                i();
                this.f16556b0 = false;
                if (this.Y) {
                    f();
                }
            } else {
                try {
                    this.f16564i.release();
                } catch (Exception unused) {
                } catch (Throwable th) {
                    this.f16564i = null;
                    throw th;
                }
                this.f16564i = null;
                throw new n(state, this.f16565j, this.f16566k, this.f16571p);
            }
        }
        if (e()) {
            if (this.f16564i.getPlayState() == 2) {
                this.f16556b0 = false;
                return false;
            }
            if (this.f16564i.getPlayState() == 1 && this.f16562g.a() != 0) {
                return false;
            }
        }
        boolean z10 = this.f16556b0;
        boolean zC = c();
        this.f16556b0 = zC;
        if (z10 && !zC && this.f16564i.getPlayState() != 1) {
            long jElapsedRealtime = SystemClock.elapsedRealtime() - this.f16558c0;
            u uVar2 = (u) this.f16559d;
            uVar2.f16593a.P.audioTrackUnderrun(this.f16571p, com.fyber.inneractive.sdk.player.exoplayer2.b.a(this.f16572q), jElapsedRealtime);
            uVar2.f16593a.getClass();
        }
        if (this.S == null) {
            if (!byteBuffer.hasRemaining()) {
                return true;
            }
            if (this.f16570o && this.K == 0) {
                int i12 = this.f16568m;
                if (i12 == 7 || i12 == 8) {
                    int iPosition = byteBuffer.position();
                    i11 = ((((byteBuffer.get(iPosition + 5) & 252) >> 2) | ((byteBuffer.get(iPosition + 4) & 1) << 6)) + 1) * 32;
                } else if (i12 == 5) {
                    i11 = 1536;
                } else if (i12 == 6) {
                    i11 = (((byteBuffer.get(byteBuffer.position() + 4) & 192) >> 6) != 3 ? a.f16512a[(byteBuffer.get(byteBuffer.position() + 4) & 48) >> 4] : 6) * 256;
                } else {
                    throw new IllegalStateException(com.fyber.inneractive.sdk.player.exoplayer2.m.a("Unexpected audio encoding: ", i12));
                }
                this.K = i11;
            }
            if (this.f16573r != null) {
                if (!a()) {
                    return false;
                }
                this.f16563h.add(new p(this.f16573r, Math.max(0L, j10), (b() * 1000000) / ((long) this.f16565j)));
                this.f16573r = null;
                h();
            }
            int i13 = this.L;
            if (i13 == 0) {
                this.M = Math.max(0L, j10);
                this.L = 1;
            } else {
                long j11 = (((this.f16570o ? this.G : this.F / ((long) this.E)) * 1000000) / ((long) this.f16565j)) + this.M;
                if (i13 != 1 || Math.abs(j11 - j10) <= 200000) {
                    i10 = 2;
                } else {
                    Log.e("AudioTrack", "Discontinuity detected [expected " + j11 + ", got " + j10 + C3411b4.j.f36702e);
                    i10 = 2;
                    this.L = 2;
                }
                if (this.L == i10) {
                    this.M = (j10 - j11) + this.M;
                    this.L = 1;
                    u uVar3 = (u) this.f16559d;
                    uVar3.f16593a.getClass();
                    uVar3.f16593a.V = true;
                }
            }
            if (this.f16570o) {
                this.G += (long) this.K;
            } else {
                this.F += (long) byteBuffer.remaining();
            }
            this.S = byteBuffer;
        }
        if (this.f16570o) {
            b(this.S, j10);
        } else {
            a(j10);
        }
        if (this.S.hasRemaining()) {
            return false;
        }
        this.S = null;
        return true;
    }

    public final long b() {
        return this.f16570o ? this.J : this.I / ((long) this.H);
    }

    public final void a(long j10) throws q {
        ByteBuffer byteBuffer;
        int length = this.Q.length;
        int i10 = length;
        while (i10 >= 0) {
            if (i10 > 0) {
                byteBuffer = this.R[i10 - 1];
            } else {
                byteBuffer = this.S;
                if (byteBuffer == null) {
                    byteBuffer = c.f16518a;
                }
            }
            if (i10 == length) {
                b(byteBuffer, j10);
            } else {
                c cVar = this.Q[i10];
                cVar.a(byteBuffer);
                ByteBuffer byteBufferA = cVar.a();
                this.R[i10] = byteBufferA;
                if (byteBufferA.hasRemaining()) {
                    i10++;
                }
            }
            if (byteBuffer.hasRemaining()) {
                return;
            } else {
                i10--;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0038  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0032 -> B:9:0x0012). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean a() throws com.fyber.inneractive.sdk.player.exoplayer2.audio.q {
        /*
            r9 = this;
            int r0 = r9.W
            r1 = 1
            r2 = 0
            r3 = -1
            if (r0 != r3) goto L14
            boolean r0 = r9.f16570o
            if (r0 == 0) goto Lf
            com.fyber.inneractive.sdk.player.exoplayer2.audio.c[] r0 = r9.Q
            int r0 = r0.length
            goto L10
        Lf:
            r0 = r2
        L10:
            r9.W = r0
        L12:
            r0 = r1
            goto L15
        L14:
            r0 = r2
        L15:
            int r4 = r9.W
            com.fyber.inneractive.sdk.player.exoplayer2.audio.c[] r5 = r9.Q
            int r6 = r5.length
            r7 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r4 >= r6) goto L38
            r4 = r5[r4]
            if (r0 == 0) goto L28
            r4.b()
        L28:
            r9.a(r7)
            boolean r0 = r4.c()
            if (r0 != 0) goto L32
            return r2
        L32:
            int r0 = r9.W
            int r0 = r0 + r1
            r9.W = r0
            goto L12
        L38:
            java.nio.ByteBuffer r0 = r9.T
            if (r0 == 0) goto L44
            r9.b(r0, r7)
            java.nio.ByteBuffer r0 = r9.T
            if (r0 == 0) goto L44
            return r2
        L44:
            r9.W = r3
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fyber.inneractive.sdk.player.exoplayer2.audio.r.a():boolean");
    }

    public final com.fyber.inneractive.sdk.player.exoplayer2.s a(com.fyber.inneractive.sdk.player.exoplayer2.s sVar) {
        if (this.f16570o) {
            com.fyber.inneractive.sdk.player.exoplayer2.s sVar2 = com.fyber.inneractive.sdk.player.exoplayer2.s.f17747d;
            this.f16574s = sVar2;
            return sVar2;
        }
        x xVar = this.f16555b;
        float f10 = sVar.f17748a;
        xVar.getClass();
        int i10 = z.f18094a;
        float fMax = Math.max(0.1f, Math.min(f10, 8.0f));
        xVar.f16627e = fMax;
        x xVar2 = this.f16555b;
        float f11 = sVar.f17749b;
        xVar2.getClass();
        xVar2.f16628f = Math.max(0.1f, Math.min(f11, 8.0f));
        com.fyber.inneractive.sdk.player.exoplayer2.s sVar3 = new com.fyber.inneractive.sdk.player.exoplayer2.s(fMax, f11);
        com.fyber.inneractive.sdk.player.exoplayer2.s sVar4 = this.f16573r;
        if (sVar4 == null) {
            if (!this.f16563h.isEmpty()) {
                sVar4 = ((p) this.f16563h.getLast()).f16550a;
            } else {
                sVar4 = this.f16574s;
            }
        }
        if (!sVar3.equals(sVar4)) {
            if (d()) {
                this.f16573r = sVar3;
            } else {
                this.f16574s = sVar3;
            }
        }
        return this.f16574s;
    }

    /* JADX WARN: Removed duplicated region for block: B:78:0x0243  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long a(boolean r23) {
        /*
            Method dump skipped, instruction units count: 598
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fyber.inneractive.sdk.player.exoplayer2.audio.r.a(boolean):long");
    }
}
