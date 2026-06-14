package io.odeeo.internal.d;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Pair;
import androidx.annotation.CheckResult;
import androidx.annotation.Nullable;
import androidx.media3.exoplayer.MediaPeriodQueue;
import io.odeeo.internal.c0.r;
import io.odeeo.internal.c0.t;
import io.odeeo.internal.d.f0;
import io.odeeo.internal.d.k;
import io.odeeo.internal.d.m0;
import io.odeeo.internal.d.p0;
import io.odeeo.internal.d.y0;
import io.odeeo.internal.d.z;
import io.odeeo.internal.h.f;
import io.odeeo.internal.p0.k;
import io.odeeo.internal.u.a;
import io.odeeo.internal.w0.e3;
import io.odeeo.internal.w0.h1;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes10.dex */
public final class q implements Handler.Callback, r.a, k.a, f0.d, k.a, m0.a {
    public boolean A;
    public boolean B;
    public boolean C;
    public boolean D;
    public boolean E;
    public int F;
    public boolean G;
    public boolean H;
    public boolean I;
    public boolean J;
    public int K;

    @Nullable
    public h L;
    public long M;
    public int N;
    public boolean O;

    @Nullable
    public n P;
    public long Q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p0[] f71178a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Set<p0> f71179b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final q0[] f71180c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final io.odeeo.internal.p0.k f71181e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final io.odeeo.internal.p0.l f71182f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final y f71183g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final io.odeeo.internal.r0.d f71184h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final io.odeeo.internal.s0.n f71185i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final HandlerThread f71186j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Looper f71187k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final y0.d f71188l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final y0.b f71189m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final long f71190n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f71191o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final k f71192p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final ArrayList<d> f71193q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final io.odeeo.internal.s0.d f71194r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final f f71195s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final d0 f71196t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final f0 f71197u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final x f71198v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final long f71199w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public t0 f71200x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public j0 f71201y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public e f71202z;

    public class a implements p0.a {
        public a() {
        }

        @Override // io.odeeo.internal.d.p0.a
        public void onSleep(long j10) {
            if (j10 >= 2000) {
                q.this.I = true;
            }
        }

        @Override // io.odeeo.internal.d.p0.a
        public void onWakeup() {
            q.this.f71185i.sendEmptyMessage(2);
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final List<f0.c> f71204a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final io.odeeo.internal.c0.f0 f71205b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f71206c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final long f71207d;

        public /* synthetic */ b(List list, io.odeeo.internal.c0.f0 f0Var, int i10, long j10, a aVar) {
            this(list, f0Var, i10, j10);
        }

        public b(List<f0.c> list, io.odeeo.internal.c0.f0 f0Var, int i10, long j10) {
            this.f71204a = list;
            this.f71205b = f0Var;
            this.f71206c = i10;
            this.f71207d = j10;
        }
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f71208a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f71209b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f71210c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final io.odeeo.internal.c0.f0 f71211d;

        public c(int i10, int i11, int i12, io.odeeo.internal.c0.f0 f0Var) {
            this.f71208a = i10;
            this.f71209b = i11;
            this.f71210c = i12;
            this.f71211d = f0Var;
        }
    }

    public static final class d implements Comparable<d> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final m0 f71212a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f71213b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f71214c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @Nullable
        public Object f71215d;

        public d(m0 m0Var) {
            this.f71212a = m0Var;
        }

        public void setResolvedPosition(int i10, long j10, Object obj) {
            this.f71213b = i10;
            this.f71214c = j10;
            this.f71215d = obj;
        }

        @Override // java.lang.Comparable
        public int compareTo(d dVar) {
            Object obj = this.f71215d;
            if ((obj == null) != (dVar.f71215d == null)) {
                return obj != null ? -1 : 1;
            }
            if (obj == null) {
                return 0;
            }
            int i10 = this.f71213b - dVar.f71213b;
            return i10 != 0 ? i10 : io.odeeo.internal.s0.g0.compareLong(this.f71214c, dVar.f71214c);
        }
    }

    public static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f71216a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public j0 f71217b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f71218c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f71219d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f71220e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f71221f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f71222g;

        public e(j0 j0Var) {
            this.f71217b = j0Var;
        }

        public void incrementPendingOperationAcks(int i10) {
            this.f71216a |= i10 > 0;
            this.f71218c += i10;
        }

        public void setPlayWhenReadyChangeReason(int i10) {
            this.f71216a = true;
            this.f71221f = true;
            this.f71222g = i10;
        }

        public void setPlaybackInfo(j0 j0Var) {
            this.f71216a |= this.f71217b != j0Var;
            this.f71217b = j0Var;
        }

        public void setPositionDiscontinuity(int i10) {
            if (this.f71219d && this.f71220e != 5) {
                io.odeeo.internal.s0.a.checkArgument(i10 == 5);
                return;
            }
            this.f71216a = true;
            this.f71219d = true;
            this.f71220e = i10;
        }
    }

    public interface f {
        void onPlaybackInfoUpdate(e eVar);
    }

    public static final class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final t.a f71223a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f71224b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f71225c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f71226d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f71227e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final boolean f71228f;

        public g(t.a aVar, long j10, long j11, boolean z10, boolean z11, boolean z12) {
            this.f71223a = aVar;
            this.f71224b = j10;
            this.f71225c = j11;
            this.f71226d = z10;
            this.f71227e = z11;
            this.f71228f = z12;
        }
    }

    public static final class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final y0 f71229a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f71230b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f71231c;

        public h(y0 y0Var, int i10, long j10) {
            this.f71229a = y0Var;
            this.f71230b = i10;
            this.f71231c = j10;
        }
    }

    public q(p0[] p0VarArr, io.odeeo.internal.p0.k kVar, io.odeeo.internal.p0.l lVar, y yVar, io.odeeo.internal.r0.d dVar, int i10, boolean z10, @Nullable io.odeeo.internal.e.a aVar, t0 t0Var, x xVar, long j10, boolean z11, Looper looper, io.odeeo.internal.s0.d dVar2, f fVar) {
        this.f71195s = fVar;
        this.f71178a = p0VarArr;
        this.f71181e = kVar;
        this.f71182f = lVar;
        this.f71183g = yVar;
        this.f71184h = dVar;
        this.F = i10;
        this.G = z10;
        this.f71200x = t0Var;
        this.f71198v = xVar;
        this.f71199w = j10;
        this.Q = j10;
        this.B = z11;
        this.f71194r = dVar2;
        this.f71190n = yVar.getBackBufferDurationUs();
        this.f71191o = yVar.retainBackBufferFromKeyframe();
        j0 j0VarCreateDummy = j0.createDummy(lVar);
        this.f71201y = j0VarCreateDummy;
        this.f71202z = new e(j0VarCreateDummy);
        this.f71180c = new q0[p0VarArr.length];
        for (int i11 = 0; i11 < p0VarArr.length; i11++) {
            p0VarArr[i11].setIndex(i11);
            this.f71180c[i11] = p0VarArr[i11].getCapabilities();
        }
        this.f71192p = new k(this, dVar2);
        this.f71193q = new ArrayList<>();
        this.f71179b = e3.newIdentityHashSet();
        this.f71188l = new y0.d();
        this.f71189m = new y0.b();
        kVar.init(this, dVar);
        this.O = true;
        Handler handler = new Handler(looper);
        this.f71196t = new d0(aVar, handler);
        this.f71197u = new f0(this, aVar, handler);
        HandlerThread handlerThread = new HandlerThread("ExoPlayer:Playback", -16);
        this.f71186j = handlerThread;
        handlerThread.start();
        Looper looper2 = handlerThread.getLooper();
        this.f71187k = looper2;
        this.f71185i = dVar2.createHandler(looper2, this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean j() {
        return Boolean.valueOf(this.A);
    }

    public final boolean A() {
        j0 j0Var = this.f71201y;
        return j0Var.f71045l && j0Var.f71046m == 0;
    }

    public final void B() throws n {
        this.D = false;
        this.f71192p.start();
        for (p0 p0Var : this.f71178a) {
            if (c(p0Var)) {
                p0Var.start();
            }
        }
    }

    public final void C() throws n {
        this.f71192p.stop();
        for (p0 p0Var : this.f71178a) {
            if (c(p0Var)) {
                b(p0Var);
            }
        }
    }

    public final void D() {
        b0 loadingPeriod = this.f71196t.getLoadingPeriod();
        boolean z10 = this.E || (loadingPeriod != null && loadingPeriod.f70894a.isLoading());
        j0 j0Var = this.f71201y;
        if (z10 != j0Var.f71040g) {
            this.f71201y = j0Var.copyWithIsLoading(z10);
        }
    }

    public final void E() throws n, IOException {
        if (this.f71201y.f71034a.isEmpty() || !this.f71197u.isPrepared()) {
            return;
        }
        m();
        o();
        p();
        n();
    }

    public final void F() throws n {
        b0 playingPeriod = this.f71196t.getPlayingPeriod();
        if (playingPeriod == null) {
            return;
        }
        long discontinuity = playingPeriod.f70897d ? playingPeriod.f70894a.readDiscontinuity() : -9223372036854775807L;
        if (discontinuity != -9223372036854775807L) {
            b(discontinuity);
            if (discontinuity != this.f71201y.f71052s) {
                j0 j0Var = this.f71201y;
                this.f71201y = a(j0Var.f71035b, discontinuity, j0Var.f71036c, discontinuity, true, 5);
            }
        } else {
            long jSyncAndGetPositionUs = this.f71192p.syncAndGetPositionUs(playingPeriod != this.f71196t.getReadingPeriod());
            this.M = jSyncAndGetPositionUs;
            long periodTime = playingPeriod.toPeriodTime(jSyncAndGetPositionUs);
            b(this.f71201y.f71052s, periodTime);
            this.f71201y.f71052s = periodTime;
        }
        this.f71201y.f71050q = this.f71196t.getLoadingPeriod().getBufferedPositionUs();
        this.f71201y.f71051r = f();
        j0 j0Var2 = this.f71201y;
        if (j0Var2.f71045l && j0Var2.f71038e == 3 && a(j0Var2.f71034a, j0Var2.f71035b) && this.f71201y.f71047n.f71061a == 1.0f) {
            float adjustedPlaybackSpeed = this.f71198v.getAdjustedPlaybackSpeed(d(), f());
            if (this.f71192p.getPlaybackParameters().f71061a != adjustedPlaybackSpeed) {
                this.f71192p.setPlaybackParameters(this.f71201y.f71047n.withSpeed(adjustedPlaybackSpeed));
                a(this.f71201y.f71047n, this.f71192p.getPlaybackParameters().f71061a, false, false);
            }
        }
    }

    public void addMediaSources(int i10, List<f0.c> list, io.odeeo.internal.c0.f0 f0Var) {
        this.f71185i.obtainMessage(18, i10, 0, new b(list, f0Var, -1, -9223372036854775807L, null)).sendToTarget();
    }

    public final void d(boolean z10) {
        if (z10 == this.J) {
            return;
        }
        this.J = z10;
        j0 j0Var = this.f71201y;
        int i10 = j0Var.f71038e;
        if (z10 || i10 == 4 || i10 == 1) {
            this.f71201y = j0Var.copyWithOffloadSchedulingEnabled(z10);
        } else {
            this.f71185i.sendEmptyMessage(2);
        }
    }

    public final void e(boolean z10) throws n {
        this.B = z10;
        x();
        if (!this.C || this.f71196t.getReadingPeriod() == this.f71196t.getPlayingPeriod()) {
            return;
        }
        c(true);
        a(false);
    }

    public void experimentalSetForegroundModeTimeoutMs(long j10) {
        this.Q = j10;
    }

    public void experimentalSetOffloadSchedulingEnabled(boolean z10) {
        this.f71185i.obtainMessage(24, z10 ? 1 : 0, 0).sendToTarget();
    }

    public final void f(boolean z10) throws n {
        this.G = z10;
        if (!this.f71196t.updateShuffleModeEnabled(this.f71201y.f71034a, z10)) {
            c(true);
        }
        a(false);
    }

    public final boolean g(boolean z10) {
        if (this.K == 0) {
            return i();
        }
        if (!z10) {
            return false;
        }
        j0 j0Var = this.f71201y;
        if (!j0Var.f71040g) {
            return true;
        }
        long targetLiveOffsetUs = a(j0Var.f71034a, this.f71196t.getPlayingPeriod().f70899f.f70924a) ? this.f71198v.getTargetLiveOffsetUs() : -9223372036854775807L;
        b0 loadingPeriod = this.f71196t.getLoadingPeriod();
        return (loadingPeriod.isFullyBuffered() && loadingPeriod.f70899f.f70932i) || (loadingPeriod.f70899f.f70924a.isAd() && !loadingPeriod.f70897d) || this.f71183g.shouldStartPlayback(f(), this.f71192p.getPlaybackParameters().f71061a, this.D, targetLiveOffsetUs);
    }

    public Looper getPlaybackLooper() {
        return this.f71187k;
    }

    public final boolean h() {
        b0 loadingPeriod = this.f71196t.getLoadingPeriod();
        return (loadingPeriod == null || loadingPeriod.getNextLoadPositionUs() == Long.MIN_VALUE) ? false : true;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) throws Throwable {
        b0 readingPeriod;
        try {
            switch (message.what) {
                case 0:
                    t();
                    break;
                case 1:
                    a(message.arg1 != 0, message.arg2, true, 1);
                    break;
                case 2:
                    b();
                    break;
                case 3:
                    a((h) message.obj);
                    break;
                case 4:
                    a((k0) message.obj);
                    break;
                case 5:
                    a((t0) message.obj);
                    break;
                case 6:
                    a(false, true);
                    break;
                case 7:
                    u();
                    return true;
                case 8:
                    b((io.odeeo.internal.c0.r) message.obj);
                    break;
                case 9:
                    a((io.odeeo.internal.c0.r) message.obj);
                    break;
                case 10:
                    w();
                    break;
                case 11:
                    a(message.arg1);
                    break;
                case 12:
                    f(message.arg1 != 0);
                    break;
                case 13:
                    a(message.arg1 != 0, (AtomicBoolean) message.obj);
                    break;
                case 14:
                    c((m0) message.obj);
                    break;
                case 15:
                    e((m0) message.obj);
                    break;
                case 16:
                    a((k0) message.obj, false);
                    break;
                case 17:
                    a((b) message.obj);
                    break;
                case 18:
                    a((b) message.obj, message.arg1);
                    break;
                case 19:
                    a((c) message.obj);
                    break;
                case 20:
                    a(message.arg1, message.arg2, (io.odeeo.internal.c0.f0) message.obj);
                    break;
                case 21:
                    a((io.odeeo.internal.c0.f0) message.obj);
                    break;
                case 22:
                    q();
                    break;
                case 23:
                    e(message.arg1 != 0);
                    break;
                case 24:
                    d(message.arg1 == 1);
                    break;
                case 25:
                    a();
                    break;
                default:
                    return false;
            }
        } catch (io.odeeo.internal.c0.b e10) {
            a(e10, 1002);
        } catch (g0 e11) {
            int i10 = e11.f70985b;
            if (i10 == 1) {
                i = e11.f70984a ? 3001 : 3003;
            } else if (i10 == 4) {
                i = e11.f70984a ? 3002 : 3004;
            }
            a(e11, i);
        } catch (n e12) {
            e = e12;
            if (e.f71110d == 1 && (readingPeriod = this.f71196t.getReadingPeriod()) != null) {
                e = e.a(readingPeriod.f70899f.f70924a);
            }
            if (e.f71116j && this.P == null) {
                io.odeeo.internal.s0.p.w("ExoPlayerImplInternal", "Recoverable renderer error", e);
                this.P = e;
                io.odeeo.internal.s0.n nVar = this.f71185i;
                nVar.sendMessageAtFrontOfQueue(nVar.obtainMessage(25, e));
            } else {
                n nVar2 = this.P;
                if (nVar2 != null) {
                    nVar2.addSuppressed(e);
                    e = this.P;
                }
                io.odeeo.internal.s0.p.e("ExoPlayerImplInternal", "Playback error", e);
                a(true, false);
                this.f71201y = this.f71201y.copyWithPlaybackError(e);
            }
        } catch (f.a e13) {
            a(e13, e13.f72280a);
        } catch (io.odeeo.internal.r0.j e14) {
            a(e14, e14.f74633a);
        } catch (IOException e15) {
            a(e15, 2000);
        } catch (RuntimeException e16) {
            n nVarCreateForUnexpected = n.createForUnexpected(e16, ((e16 instanceof IllegalStateException) || (e16 instanceof IllegalArgumentException)) ? 1004 : 1000);
            io.odeeo.internal.s0.p.e("ExoPlayerImplInternal", "Playback error", nVarCreateForUnexpected);
            a(true, false);
            this.f71201y = this.f71201y.copyWithPlaybackError(nVarCreateForUnexpected);
        }
        l();
        return true;
    }

    public final boolean i() {
        b0 playingPeriod = this.f71196t.getPlayingPeriod();
        long j10 = playingPeriod.f70899f.f70928e;
        return playingPeriod.f70897d && (j10 == -9223372036854775807L || this.f71201y.f71052s < j10 || !A());
    }

    public final void k() {
        boolean z10 = z();
        this.E = z10;
        if (z10) {
            this.f71196t.getLoadingPeriod().continueLoading(this.M);
        }
        D();
    }

    public final void l() {
        this.f71202z.setPlaybackInfo(this.f71201y);
        if (this.f71202z.f71216a) {
            this.f71195s.onPlaybackInfoUpdate(this.f71202z);
            this.f71202z = new e(this.f71201y);
        }
    }

    public final void m() throws n {
        c0 nextMediaPeriodInfo;
        this.f71196t.reevaluateBuffer(this.M);
        if (this.f71196t.shouldLoadNextMediaPeriod() && (nextMediaPeriodInfo = this.f71196t.getNextMediaPeriodInfo(this.M, this.f71201y)) != null) {
            b0 b0VarEnqueueNextMediaPeriodHolder = this.f71196t.enqueueNextMediaPeriodHolder(this.f71180c, this.f71181e, this.f71183g.getAllocator(), this.f71197u, nextMediaPeriodInfo, this.f71182f);
            b0VarEnqueueNextMediaPeriodHolder.f70894a.prepare(this, nextMediaPeriodInfo.f70925b);
            if (this.f71196t.getPlayingPeriod() == b0VarEnqueueNextMediaPeriodHolder) {
                b(nextMediaPeriodInfo.f70925b);
            }
            a(false);
        }
        if (!this.E) {
            k();
        } else {
            this.E = h();
            D();
        }
    }

    public void moveMediaSources(int i10, int i11, int i12, io.odeeo.internal.c0.f0 f0Var) {
        this.f71185i.obtainMessage(19, new c(i10, i11, i12, f0Var)).sendToTarget();
    }

    public final void n() throws n {
        boolean z10 = false;
        while (y()) {
            if (z10) {
                l();
            }
            b0 playingPeriod = this.f71196t.getPlayingPeriod();
            b0 b0VarAdvancePlayingPeriod = this.f71196t.advancePlayingPeriod();
            c0 c0Var = b0VarAdvancePlayingPeriod.f70899f;
            t.a aVar = c0Var.f70924a;
            long j10 = c0Var.f70925b;
            j0 j0VarA = a(aVar, j10, c0Var.f70926c, j10, true, 0);
            this.f71201y = j0VarA;
            y0 y0Var = j0VarA.f71034a;
            a(y0Var, b0VarAdvancePlayingPeriod.f70899f.f70924a, y0Var, playingPeriod.f70899f.f70924a, -9223372036854775807L);
            x();
            F();
            z10 = true;
        }
    }

    public final void o() {
        b0 readingPeriod = this.f71196t.getReadingPeriod();
        if (readingPeriod == null) {
            return;
        }
        int i10 = 0;
        if (readingPeriod.getNext() != null && !this.C) {
            if (g()) {
                if (readingPeriod.getNext().f70897d || this.M >= readingPeriod.getNext().getStartPositionRendererTime()) {
                    io.odeeo.internal.p0.l trackSelectorResult = readingPeriod.getTrackSelectorResult();
                    b0 b0VarAdvanceReadingPeriod = this.f71196t.advanceReadingPeriod();
                    io.odeeo.internal.p0.l trackSelectorResult2 = b0VarAdvanceReadingPeriod.getTrackSelectorResult();
                    if (b0VarAdvanceReadingPeriod.f70897d && b0VarAdvanceReadingPeriod.f70894a.readDiscontinuity() != -9223372036854775807L) {
                        c(b0VarAdvanceReadingPeriod.getStartPositionRendererTime());
                        return;
                    }
                    for (int i11 = 0; i11 < this.f71178a.length; i11++) {
                        boolean zIsRendererEnabled = trackSelectorResult.isRendererEnabled(i11);
                        boolean zIsRendererEnabled2 = trackSelectorResult2.isRendererEnabled(i11);
                        if (zIsRendererEnabled && !this.f71178a[i11].isCurrentStreamFinal()) {
                            boolean z10 = this.f71180c[i11].getTrackType() == -2;
                            r0 r0Var = trackSelectorResult.f73946b[i11];
                            r0 r0Var2 = trackSelectorResult2.f73946b[i11];
                            if (!zIsRendererEnabled2 || !r0Var2.equals(r0Var) || z10) {
                                a(this.f71178a[i11], b0VarAdvanceReadingPeriod.getStartPositionRendererTime());
                            }
                        }
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (!readingPeriod.f70899f.f70932i && !this.C) {
            return;
        }
        while (true) {
            p0[] p0VarArr = this.f71178a;
            if (i10 >= p0VarArr.length) {
                return;
            }
            p0 p0Var = p0VarArr[i10];
            io.odeeo.internal.c0.d0 d0Var = readingPeriod.f70896c[i10];
            if (d0Var != null && p0Var.getStream() == d0Var && p0Var.hasReadStreamToEnd()) {
                long j10 = readingPeriod.f70899f.f70928e;
                a(p0Var, (j10 == -9223372036854775807L || j10 == Long.MIN_VALUE) ? -9223372036854775807L : readingPeriod.getRendererOffset() + readingPeriod.f70899f.f70928e);
            }
            i10++;
        }
    }

    @Override // io.odeeo.internal.d.k.a
    public void onPlaybackParametersChanged(k0 k0Var) {
        this.f71185i.obtainMessage(16, k0Var).sendToTarget();
    }

    @Override // io.odeeo.internal.d.f0.d
    public void onPlaylistUpdateRequested() {
        this.f71185i.sendEmptyMessage(22);
    }

    @Override // io.odeeo.internal.c0.r.a
    public void onPrepared(io.odeeo.internal.c0.r rVar) {
        this.f71185i.obtainMessage(8, rVar).sendToTarget();
    }

    @Override // io.odeeo.internal.p0.k.a
    public void onTrackSelectionsInvalidated() {
        this.f71185i.sendEmptyMessage(10);
    }

    public final void p() throws n {
        b0 readingPeriod = this.f71196t.getReadingPeriod();
        if (readingPeriod == null || this.f71196t.getPlayingPeriod() == readingPeriod || readingPeriod.f70900g || !v()) {
            return;
        }
        c();
    }

    public void prepare() {
        this.f71185i.obtainMessage(0).sendToTarget();
    }

    public final void q() throws Throwable {
        a(this.f71197u.createTimeline(), true);
    }

    public final void r() {
        for (b0 playingPeriod = this.f71196t.getPlayingPeriod(); playingPeriod != null; playingPeriod = playingPeriod.getNext()) {
            for (io.odeeo.internal.p0.d dVar : playingPeriod.getTrackSelectorResult().f73947c) {
                if (dVar != null) {
                    dVar.onDiscontinuity();
                }
            }
        }
    }

    public synchronized boolean release() {
        if (!this.A && this.f71186j.isAlive()) {
            this.f71185i.sendEmptyMessage(7);
            a(new io.odeeo.internal.v0.b0() { // from class: za.m1
                @Override // io.odeeo.internal.v0.b0
                public final Object get() {
                    return this.f83606a.j();
                }
            }, this.f71199w);
            return this.A;
        }
        return true;
    }

    public void removeMediaSources(int i10, int i11, io.odeeo.internal.c0.f0 f0Var) {
        this.f71185i.obtainMessage(20, i10, i11, f0Var).sendToTarget();
    }

    public final void s() {
        for (b0 playingPeriod = this.f71196t.getPlayingPeriod(); playingPeriod != null; playingPeriod = playingPeriod.getNext()) {
            for (io.odeeo.internal.p0.d dVar : playingPeriod.getTrackSelectorResult().f73947c) {
                if (dVar != null) {
                    dVar.onRebuffer();
                }
            }
        }
    }

    public void seekTo(y0 y0Var, int i10, long j10) {
        this.f71185i.obtainMessage(3, new h(y0Var, i10, j10)).sendToTarget();
    }

    @Override // io.odeeo.internal.d.m0.a
    public synchronized void sendMessage(m0 m0Var) {
        if (!this.A && this.f71186j.isAlive()) {
            this.f71185i.obtainMessage(14, m0Var).sendToTarget();
            return;
        }
        io.odeeo.internal.s0.p.w("ExoPlayerImplInternal", "Ignoring messages sent after release.");
        m0Var.markAsProcessed(false);
    }

    public synchronized boolean setForegroundMode(boolean z10) {
        if (!this.A && this.f71186j.isAlive()) {
            if (z10) {
                this.f71185i.obtainMessage(13, 1, 0).sendToTarget();
                return true;
            }
            final AtomicBoolean atomicBoolean = new AtomicBoolean();
            this.f71185i.obtainMessage(13, 0, 0, atomicBoolean).sendToTarget();
            a(new io.odeeo.internal.v0.b0() { // from class: za.l1
                @Override // io.odeeo.internal.v0.b0
                public final Object get() {
                    return Boolean.valueOf(atomicBoolean.get());
                }
            }, this.Q);
            return atomicBoolean.get();
        }
        return true;
    }

    public void setMediaSources(List<f0.c> list, int i10, long j10, io.odeeo.internal.c0.f0 f0Var) {
        this.f71185i.obtainMessage(17, new b(list, f0Var, i10, j10, null)).sendToTarget();
    }

    public void setPauseAtEndOfWindow(boolean z10) {
        this.f71185i.obtainMessage(23, z10 ? 1 : 0, 0).sendToTarget();
    }

    public void setPlayWhenReady(boolean z10, int i10) {
        this.f71185i.obtainMessage(1, z10 ? 1 : 0, i10).sendToTarget();
    }

    public void setPlaybackParameters(k0 k0Var) {
        this.f71185i.obtainMessage(4, k0Var).sendToTarget();
    }

    public void setRepeatMode(int i10) {
        this.f71185i.obtainMessage(11, i10, 0).sendToTarget();
    }

    public void setSeekParameters(t0 t0Var) {
        this.f71185i.obtainMessage(5, t0Var).sendToTarget();
    }

    public void setShuffleModeEnabled(boolean z10) {
        this.f71185i.obtainMessage(12, z10 ? 1 : 0, 0).sendToTarget();
    }

    public void setShuffleOrder(io.odeeo.internal.c0.f0 f0Var) {
        this.f71185i.obtainMessage(21, f0Var).sendToTarget();
    }

    public void stop() {
        this.f71185i.obtainMessage(6).sendToTarget();
    }

    public final void t() {
        this.f71202z.incrementPendingOperationAcks(1);
        a(false, false, false, true);
        this.f71183g.onPrepared();
        b(this.f71201y.f71034a.isEmpty() ? 4 : 2);
        this.f71197u.prepare(this.f71184h.getTransferListener());
        this.f71185i.sendEmptyMessage(2);
    }

    public final void u() {
        a(true, false, true, false);
        this.f71183g.onReleased();
        b(1);
        this.f71186j.quit();
        synchronized (this) {
            this.A = true;
            notifyAll();
        }
    }

    public final boolean v() throws n {
        b0 readingPeriod = this.f71196t.getReadingPeriod();
        io.odeeo.internal.p0.l trackSelectorResult = readingPeriod.getTrackSelectorResult();
        int i10 = 0;
        boolean z10 = false;
        while (true) {
            p0[] p0VarArr = this.f71178a;
            if (i10 >= p0VarArr.length) {
                return !z10;
            }
            p0 p0Var = p0VarArr[i10];
            if (c(p0Var)) {
                boolean z11 = p0Var.getStream() != readingPeriod.f70896c[i10];
                if (!trackSelectorResult.isRendererEnabled(i10) || z11) {
                    if (!p0Var.isCurrentStreamFinal()) {
                        p0Var.replaceStream(a(trackSelectorResult.f73947c[i10]), readingPeriod.f70896c[i10], readingPeriod.getStartPositionRendererTime(), readingPeriod.getRendererOffset());
                    } else if (p0Var.isEnded()) {
                        a(p0Var);
                    } else {
                        z10 = true;
                    }
                }
            }
            i10++;
        }
    }

    public final void w() throws n {
        float f10 = this.f71192p.getPlaybackParameters().f71061a;
        b0 readingPeriod = this.f71196t.getReadingPeriod();
        boolean z10 = true;
        for (b0 playingPeriod = this.f71196t.getPlayingPeriod(); playingPeriod != null && playingPeriod.f70897d; playingPeriod = playingPeriod.getNext()) {
            io.odeeo.internal.p0.l lVarSelectTracks = playingPeriod.selectTracks(f10, this.f71201y.f71034a);
            if (!lVarSelectTracks.isEquivalent(playingPeriod.getTrackSelectorResult())) {
                if (z10) {
                    b0 playingPeriod2 = this.f71196t.getPlayingPeriod();
                    boolean zRemoveAfter = this.f71196t.removeAfter(playingPeriod2);
                    boolean[] zArr = new boolean[this.f71178a.length];
                    long jApplyTrackSelection = playingPeriod2.applyTrackSelection(lVarSelectTracks, this.f71201y.f71052s, zRemoveAfter, zArr);
                    j0 j0Var = this.f71201y;
                    boolean z11 = (j0Var.f71038e == 4 || jApplyTrackSelection == j0Var.f71052s) ? false : true;
                    j0 j0Var2 = this.f71201y;
                    this.f71201y = a(j0Var2.f71035b, jApplyTrackSelection, j0Var2.f71036c, j0Var2.f71037d, z11, 5);
                    if (z11) {
                        b(jApplyTrackSelection);
                    }
                    boolean[] zArr2 = new boolean[this.f71178a.length];
                    int i10 = 0;
                    while (true) {
                        p0[] p0VarArr = this.f71178a;
                        if (i10 >= p0VarArr.length) {
                            break;
                        }
                        p0 p0Var = p0VarArr[i10];
                        boolean zC = c(p0Var);
                        zArr2[i10] = zC;
                        io.odeeo.internal.c0.d0 d0Var = playingPeriod2.f70896c[i10];
                        if (zC) {
                            if (d0Var != p0Var.getStream()) {
                                a(p0Var);
                            } else if (zArr[i10]) {
                                p0Var.resetPosition(this.M);
                            }
                        }
                        i10++;
                    }
                    a(zArr2);
                } else {
                    this.f71196t.removeAfter(playingPeriod);
                    if (playingPeriod.f70897d) {
                        playingPeriod.applyTrackSelection(lVarSelectTracks, Math.max(playingPeriod.f70899f.f70925b, playingPeriod.toPeriodTime(this.M)), false);
                    }
                }
                a(true);
                if (this.f71201y.f71038e != 4) {
                    k();
                    F();
                    this.f71185i.sendEmptyMessage(2);
                    return;
                }
                return;
            }
            if (playingPeriod == readingPeriod) {
                z10 = false;
            }
        }
    }

    public final void x() {
        b0 playingPeriod = this.f71196t.getPlayingPeriod();
        this.C = playingPeriod != null && playingPeriod.f70899f.f70931h && this.B;
    }

    public final boolean y() {
        b0 playingPeriod;
        b0 next;
        return A() && !this.C && (playingPeriod = this.f71196t.getPlayingPeriod()) != null && (next = playingPeriod.getNext()) != null && this.M >= next.getStartPositionRendererTime() && next.f70900g;
    }

    public final boolean z() {
        if (!h()) {
            return false;
        }
        b0 loadingPeriod = this.f71196t.getLoadingPeriod();
        return this.f71183g.shouldContinueLoading(loadingPeriod == this.f71196t.getPlayingPeriod() ? loadingPeriod.toPeriodTime(this.M) : loadingPeriod.toPeriodTime(this.M) - loadingPeriod.f70899f.f70925b, a(loadingPeriod.getNextLoadPositionUs()), this.f71192p.getPlaybackParameters().f71061a);
    }

    public final void b(int i10) {
        j0 j0Var = this.f71201y;
        if (j0Var.f71038e != i10) {
            this.f71201y = j0Var.copyWithPlaybackState(i10);
        }
    }

    public final void c(boolean z10) throws n {
        t.a aVar = this.f71196t.getPlayingPeriod().f70899f.f70924a;
        long jA = a(aVar, this.f71201y.f71052s, true, false);
        if (jA != this.f71201y.f71052s) {
            j0 j0Var = this.f71201y;
            this.f71201y = a(aVar, jA, j0Var.f71036c, j0Var.f71037d, z10, 5);
        }
    }

    @Override // io.odeeo.internal.c0.r.a, io.odeeo.internal.c0.e0.a
    public void onContinueLoadingRequested(io.odeeo.internal.c0.r rVar) {
        this.f71185i.obtainMessage(9, rVar).sendToTarget();
    }

    public final void a(IOException iOException, int i10) {
        n nVarCreateForSource = n.createForSource(iOException, i10);
        b0 playingPeriod = this.f71196t.getPlayingPeriod();
        if (playingPeriod != null) {
            nVarCreateForSource = nVarCreateForSource.a(playingPeriod.f70899f.f70924a);
        }
        io.odeeo.internal.s0.p.e("ExoPlayerImplInternal", "Playback error", nVarCreateForSource);
        a(false, false);
        this.f71201y = this.f71201y.copyWithPlaybackError(nVarCreateForSource);
    }

    public final void b(boolean z10) {
        for (b0 playingPeriod = this.f71196t.getPlayingPeriod(); playingPeriod != null; playingPeriod = playingPeriod.getNext()) {
            for (io.odeeo.internal.p0.d dVar : playingPeriod.getTrackSelectorResult().f73947c) {
                if (dVar != null) {
                    dVar.onPlayWhenReadyChanged(z10);
                }
            }
        }
    }

    public final long f() {
        return a(this.f71201y.f71050q);
    }

    public final long d() {
        j0 j0Var = this.f71201y;
        return a(j0Var.f71034a, j0Var.f71035b.f70664a, j0Var.f71052s);
    }

    public final void e(final m0 m0Var) {
        Looper looper = m0Var.getLooper();
        if (!looper.getThread().isAlive()) {
            io.odeeo.internal.s0.p.w("TAG", "Trying to send message on a dead thread.");
            m0Var.markAsProcessed(false);
        } else {
            this.f71194r.createHandler(looper, null).post(new Runnable() { // from class: za.k1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f83599a.b(m0Var);
                }
            });
        }
    }

    public final void d(m0 m0Var) throws n {
        if (m0Var.getLooper() == this.f71187k) {
            a(m0Var);
            int i10 = this.f71201y.f71038e;
            if (i10 == 3 || i10 == 2) {
                this.f71185i.sendEmptyMessage(2);
                return;
            }
            return;
        }
        this.f71185i.obtainMessage(15, m0Var).sendToTarget();
    }

    public final void b() throws n, IOException {
        boolean z10;
        boolean z11;
        int i10;
        boolean z12;
        long jUptimeMillis = this.f71194r.uptimeMillis();
        E();
        int i11 = this.f71201y.f71038e;
        if (i11 != 1 && i11 != 4) {
            b0 playingPeriod = this.f71196t.getPlayingPeriod();
            if (playingPeriod == null) {
                c(jUptimeMillis, 10L);
                return;
            }
            io.odeeo.internal.s0.f0.beginSection("doSomeWork");
            F();
            if (playingPeriod.f70897d) {
                long jElapsedRealtime = SystemClock.elapsedRealtime() * 1000;
                playingPeriod.f70894a.discardBuffer(this.f71201y.f71052s - this.f71190n, this.f71191o);
                z10 = true;
                z11 = true;
                int i12 = 0;
                while (true) {
                    p0[] p0VarArr = this.f71178a;
                    if (i12 >= p0VarArr.length) {
                        break;
                    }
                    p0 p0Var = p0VarArr[i12];
                    if (c(p0Var)) {
                        p0Var.render(this.M, jElapsedRealtime);
                        z10 = z10 && p0Var.isEnded();
                        boolean z13 = playingPeriod.f70896c[i12] != p0Var.getStream();
                        boolean z14 = z13 || (!z13 && p0Var.hasReadStreamToEnd()) || p0Var.isReady() || p0Var.isEnded();
                        z11 = z11 && z14;
                        if (!z14) {
                            p0Var.maybeThrowStreamError();
                        }
                    }
                    i12++;
                }
            } else {
                playingPeriod.f70894a.maybeThrowPrepareError();
                z10 = true;
                z11 = true;
            }
            long j10 = playingPeriod.f70899f.f70928e;
            boolean z15 = z10 && playingPeriod.f70897d && (j10 == -9223372036854775807L || j10 <= this.f71201y.f71052s);
            if (z15 && this.C) {
                this.C = false;
                a(false, this.f71201y.f71046m, false, 5);
            }
            if (z15 && playingPeriod.f70899f.f70932i) {
                b(4);
                C();
            } else if (this.f71201y.f71038e == 2 && g(z11)) {
                b(3);
                this.P = null;
                if (A()) {
                    B();
                }
            } else if (this.f71201y.f71038e == 3 && (this.K != 0 ? !z11 : !i())) {
                this.D = A();
                b(2);
                if (this.D) {
                    s();
                    this.f71198v.notifyRebuffer();
                }
                C();
            }
            if (this.f71201y.f71038e == 2) {
                int i13 = 0;
                while (true) {
                    p0[] p0VarArr2 = this.f71178a;
                    if (i13 >= p0VarArr2.length) {
                        break;
                    }
                    if (c(p0VarArr2[i13]) && this.f71178a[i13].getStream() == playingPeriod.f70896c[i13]) {
                        this.f71178a[i13].maybeThrowStreamError();
                    }
                    i13++;
                }
                j0 j0Var = this.f71201y;
                if (!j0Var.f71040g && j0Var.f71051r < 500000 && h()) {
                    throw new IllegalStateException("Playback stuck buffering and not loading");
                }
            }
            boolean z16 = this.J;
            j0 j0Var2 = this.f71201y;
            if (z16 != j0Var2.f71048o) {
                this.f71201y = j0Var2.copyWithOffloadSchedulingEnabled(z16);
            }
            if ((A() && this.f71201y.f71038e == 3) || (i10 = this.f71201y.f71038e) == 2) {
                z12 = !a(jUptimeMillis, 10L);
            } else {
                if (this.K != 0 && i10 != 4) {
                    c(jUptimeMillis, 1000L);
                } else {
                    this.f71185i.removeMessages(2);
                }
                z12 = false;
            }
            j0 j0Var3 = this.f71201y;
            if (j0Var3.f71049p != z12) {
                this.f71201y = j0Var3.copyWithSleepingForOffload(z12);
            }
            this.I = false;
            io.odeeo.internal.s0.f0.endSection();
            return;
        }
        this.f71185i.removeMessages(2);
    }

    public final void c(long j10, long j11) {
        this.f71185i.removeMessages(2);
        this.f71185i.sendEmptyMessageAtTime(2, j10 + j11);
    }

    public final synchronized void a(io.odeeo.internal.v0.b0<Boolean> b0Var, long j10) {
        long jElapsedRealtime = this.f71194r.elapsedRealtime() + j10;
        boolean z10 = false;
        while (!b0Var.get().booleanValue() && j10 > 0) {
            try {
                this.f71194r.onThreadBlocked();
                wait(j10);
            } catch (InterruptedException unused) {
                z10 = true;
            }
            j10 = jElapsedRealtime - this.f71194r.elapsedRealtime();
        }
        if (z10) {
            Thread.currentThread().interrupt();
        }
    }

    public final void c(m0 m0Var) throws n {
        if (m0Var.getPositionMs() == -9223372036854775807L) {
            d(m0Var);
            return;
        }
        if (this.f71201y.f71034a.isEmpty()) {
            this.f71193q.add(new d(m0Var));
            return;
        }
        d dVar = new d(m0Var);
        y0 y0Var = this.f71201y.f71034a;
        if (a(dVar, y0Var, y0Var, this.F, this.G, this.f71188l, this.f71189m)) {
            this.f71193q.add(dVar);
            Collections.sort(this.f71193q);
        } else {
            m0Var.markAsProcessed(false);
        }
    }

    public final long e() {
        b0 readingPeriod = this.f71196t.getReadingPeriod();
        if (readingPeriod == null) {
            return 0L;
        }
        long rendererOffset = readingPeriod.getRendererOffset();
        if (!readingPeriod.f70897d) {
            return rendererOffset;
        }
        int i10 = 0;
        while (true) {
            p0[] p0VarArr = this.f71178a;
            if (i10 >= p0VarArr.length) {
                return rendererOffset;
            }
            if (c(p0VarArr[i10]) && this.f71178a[i10].getStream() == readingPeriod.f70896c[i10]) {
                long readingPositionUs = this.f71178a[i10].getReadingPositionUs();
                if (readingPositionUs == Long.MIN_VALUE) {
                    return Long.MIN_VALUE;
                }
                rendererOffset = Math.max(readingPositionUs, rendererOffset);
            }
            i10++;
        }
    }

    public final boolean g() {
        b0 readingPeriod = this.f71196t.getReadingPeriod();
        if (!readingPeriod.f70897d) {
            return false;
        }
        int i10 = 0;
        while (true) {
            p0[] p0VarArr = this.f71178a;
            if (i10 >= p0VarArr.length) {
                return true;
            }
            p0 p0Var = p0VarArr[i10];
            io.odeeo.internal.c0.d0 d0Var = readingPeriod.f70896c[i10];
            if (p0Var.getStream() != d0Var || (d0Var != null && !p0Var.hasReadStreamToEnd() && !a(p0Var, readingPeriod))) {
                break;
            }
            i10++;
        }
        return false;
    }

    public final void a(b bVar) throws Throwable {
        this.f71202z.incrementPendingOperationAcks(1);
        if (bVar.f71206c != -1) {
            this.L = new h(new n0(bVar.f71204a, bVar.f71205b), bVar.f71206c, bVar.f71207d);
        }
        a(this.f71197u.setMediaSources(bVar.f71204a, bVar.f71205b), false);
    }

    public final void c(long j10) {
        for (p0 p0Var : this.f71178a) {
            if (p0Var.getStream() != null) {
                a(p0Var, j10);
            }
        }
    }

    public final void c() throws n {
        a(new boolean[this.f71178a.length]);
    }

    public static boolean c(p0 p0Var) {
        return p0Var.getState() != 0;
    }

    public final void a(b bVar, int i10) throws Throwable {
        this.f71202z.incrementPendingOperationAcks(1);
        f0 f0Var = this.f71197u;
        if (i10 == -1) {
            i10 = f0Var.getSize();
        }
        a(f0Var.addMediaSources(i10, bVar.f71204a, bVar.f71205b), false);
    }

    public final void a(c cVar) throws Throwable {
        this.f71202z.incrementPendingOperationAcks(1);
        a(this.f71197u.moveMediaSourceRange(cVar.f71208a, cVar.f71209b, cVar.f71210c, cVar.f71211d), false);
    }

    public final void a(int i10, int i11, io.odeeo.internal.c0.f0 f0Var) throws Throwable {
        this.f71202z.incrementPendingOperationAcks(1);
        a(this.f71197u.removeMediaSourceRange(i10, i11, f0Var), false);
    }

    public final void a(io.odeeo.internal.c0.f0 f0Var) throws Throwable {
        this.f71202z.incrementPendingOperationAcks(1);
        a(this.f71197u.setShuffleOrder(f0Var), false);
    }

    public final void a(boolean z10, int i10, boolean z11, int i11) throws n {
        this.f71202z.incrementPendingOperationAcks(z11 ? 1 : 0);
        this.f71202z.setPlayWhenReadyChangeReason(i11);
        this.f71201y = this.f71201y.copyWithPlayWhenReady(z10, i10);
        this.D = false;
        b(z10);
        if (!A()) {
            C();
            F();
            return;
        }
        int i12 = this.f71201y.f71038e;
        if (i12 == 3) {
            B();
            this.f71185i.sendEmptyMessage(2);
        } else if (i12 == 2) {
            this.f71185i.sendEmptyMessage(2);
        }
    }

    public final void a(int i10) throws n {
        this.F = i10;
        if (!this.f71196t.updateRepeatMode(this.f71201y.f71034a, i10)) {
            c(true);
        }
        a(false);
    }

    public final void a() throws n {
        c(true);
    }

    public final long a(y0 y0Var, Object obj, long j10) {
        y0Var.getWindow(y0Var.getPeriodByUid(obj, this.f71189m).f71354c, this.f71188l);
        y0.d dVar = this.f71188l;
        if (dVar.f71372f != -9223372036854775807L && dVar.isLive()) {
            y0.d dVar2 = this.f71188l;
            if (dVar2.f71375i) {
                return io.odeeo.internal.s0.g0.msToUs(dVar2.getCurrentUnixTimeMs() - this.f71188l.f71372f) - (j10 + this.f71189m.getPositionInWindowUs());
            }
        }
        return -9223372036854775807L;
    }

    public final boolean a(y0 y0Var, t.a aVar) {
        if (aVar.isAd() || y0Var.isEmpty()) {
            return false;
        }
        y0Var.getWindow(y0Var.getPeriodByUid(aVar.f70664a, this.f71189m).f71354c, this.f71188l);
        if (!this.f71188l.isLive()) {
            return false;
        }
        y0.d dVar = this.f71188l;
        return dVar.f71375i && dVar.f71372f != -9223372036854775807L;
    }

    public final boolean a(long j10, long j11) {
        if (this.J && this.I) {
            return false;
        }
        c(j10, j11);
        return true;
    }

    public final void b(long j10) throws n {
        b0 playingPeriod = this.f71196t.getPlayingPeriod();
        long rendererTime = playingPeriod == null ? j10 + MediaPeriodQueue.INITIAL_RENDERER_POSITION_OFFSET_US : playingPeriod.toRendererTime(j10);
        this.M = rendererTime;
        this.f71192p.resetPosition(rendererTime);
        for (p0 p0Var : this.f71178a) {
            if (c(p0Var)) {
                p0Var.resetPosition(this.M);
            }
        }
        r();
    }

    public final void a(h hVar) throws Throwable {
        long j10;
        long j11;
        boolean z10;
        t.a aVar;
        long j12;
        long adjustedSeekPositionUs;
        long j13;
        j0 j0Var;
        int i10;
        this.f71202z.incrementPendingOperationAcks(1);
        Pair<Object, Long> pairA = a(this.f71201y.f71034a, hVar, true, this.F, this.G, this.f71188l, this.f71189m);
        if (pairA == null) {
            Pair<t.a, Long> pairA2 = a(this.f71201y.f71034a);
            aVar = (t.a) pairA2.first;
            long jLongValue = ((Long) pairA2.second).longValue();
            z10 = !this.f71201y.f71034a.isEmpty();
            j10 = jLongValue;
            j11 = -9223372036854775807L;
        } else {
            Object obj = pairA.first;
            long jLongValue2 = ((Long) pairA.second).longValue();
            long j14 = hVar.f71231c == -9223372036854775807L ? -9223372036854775807L : jLongValue2;
            t.a aVarResolveMediaPeriodIdForAds = this.f71196t.resolveMediaPeriodIdForAds(this.f71201y.f71034a, obj, jLongValue2);
            if (aVarResolveMediaPeriodIdForAds.isAd()) {
                this.f71201y.f71034a.getPeriodByUid(aVarResolveMediaPeriodIdForAds.f70664a, this.f71189m);
                jLongValue2 = this.f71189m.getFirstAdIndexToPlay(aVarResolveMediaPeriodIdForAds.f70665b) == aVarResolveMediaPeriodIdForAds.f70666c ? this.f71189m.getAdResumePositionUs() : 0L;
            } else if (hVar.f71231c != -9223372036854775807L) {
                j10 = jLongValue2;
                j11 = j14;
                z10 = false;
                aVar = aVarResolveMediaPeriodIdForAds;
            }
            j10 = jLongValue2;
            j11 = j14;
            aVar = aVarResolveMediaPeriodIdForAds;
            z10 = true;
        }
        try {
            if (this.f71201y.f71034a.isEmpty()) {
                this.L = hVar;
            } else if (pairA == null) {
                if (this.f71201y.f71038e != 1) {
                    b(4);
                }
                a(false, true, false, true);
            } else {
                if (aVar.equals(this.f71201y.f71035b)) {
                    b0 playingPeriod = this.f71196t.getPlayingPeriod();
                    adjustedSeekPositionUs = (playingPeriod == null || !playingPeriod.f70897d || j10 == 0) ? j10 : playingPeriod.f70894a.getAdjustedSeekPositionUs(j10, this.f71200x);
                    if (io.odeeo.internal.s0.g0.usToMs(adjustedSeekPositionUs) == io.odeeo.internal.s0.g0.usToMs(this.f71201y.f71052s) && ((i10 = (j0Var = this.f71201y).f71038e) == 2 || i10 == 3)) {
                        long j15 = j0Var.f71052s;
                        this.f71201y = a(aVar, j15, j11, j15, z10, 2);
                        return;
                    }
                } else {
                    adjustedSeekPositionUs = j10;
                }
                long jA = a(aVar, adjustedSeekPositionUs, this.f71201y.f71038e == 4);
                boolean z11 = (j10 != jA) | z10;
                try {
                    j0 j0Var2 = this.f71201y;
                    y0 y0Var = j0Var2.f71034a;
                    a(y0Var, aVar, y0Var, j0Var2.f71035b, j11);
                    z10 = z11;
                    j13 = jA;
                    this.f71201y = a(aVar, j13, j11, j13, z10, 2);
                } catch (Throwable th) {
                    th = th;
                    z10 = z11;
                    j12 = jA;
                    this.f71201y = a(aVar, j12, j11, j12, z10, 2);
                    throw th;
                }
            }
            j13 = j10;
            this.f71201y = a(aVar, j13, j11, j13, z10, 2);
        } catch (Throwable th2) {
            th = th2;
            j12 = j10;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(m0 m0Var) {
        try {
            a(m0Var);
        } catch (n e10) {
            io.odeeo.internal.s0.p.e("ExoPlayerImplInternal", "Unexpected error delivering message on external thread.", e10);
            throw new RuntimeException(e10);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:71:0x0045, code lost:
    
        r3 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0079, code lost:
    
        r3 = null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b(long r9, long r11) throws io.odeeo.internal.d.n {
        /*
            Method dump skipped, instruction units count: 253
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.odeeo.internal.d.q.b(long, long):void");
    }

    public final void b(p0 p0Var) throws n {
        if (p0Var.getState() == 2) {
            p0Var.stop();
        }
    }

    public final void b(io.odeeo.internal.c0.r rVar) throws n {
        if (this.f71196t.isLoading(rVar)) {
            b0 loadingPeriod = this.f71196t.getLoadingPeriod();
            loadingPeriod.handlePrepared(this.f71192p.getPlaybackParameters().f71061a, this.f71201y.f71034a);
            a(loadingPeriod.getTrackGroups(), loadingPeriod.getTrackSelectorResult());
            if (loadingPeriod == this.f71196t.getPlayingPeriod()) {
                b(loadingPeriod.f70899f.f70925b);
                c();
                j0 j0Var = this.f71201y;
                t.a aVar = j0Var.f71035b;
                long j10 = loadingPeriod.f70899f.f70925b;
                this.f71201y = a(aVar, j10, j0Var.f71036c, j10, false, 5);
            }
            k();
        }
    }

    public final long a(t.a aVar, long j10, boolean z10) throws n {
        return a(aVar, j10, this.f71196t.getPlayingPeriod() != this.f71196t.getReadingPeriod(), z10);
    }

    public final long a(t.a aVar, long j10, boolean z10, boolean z11) throws n {
        C();
        this.D = false;
        if (z11 || this.f71201y.f71038e == 3) {
            b(2);
        }
        b0 playingPeriod = this.f71196t.getPlayingPeriod();
        b0 next = playingPeriod;
        while (next != null && !aVar.equals(next.f70899f.f70924a)) {
            next = next.getNext();
        }
        if (z10 || playingPeriod != next || (next != null && next.toRendererTime(j10) < 0)) {
            for (p0 p0Var : this.f71178a) {
                a(p0Var);
            }
            if (next != null) {
                while (this.f71196t.getPlayingPeriod() != next) {
                    this.f71196t.advancePlayingPeriod();
                }
                this.f71196t.removeAfter(next);
                next.setRendererOffset(MediaPeriodQueue.INITIAL_RENDERER_POSITION_OFFSET_US);
                c();
            }
        }
        if (next != null) {
            this.f71196t.removeAfter(next);
            if (!next.f70897d) {
                next.f70899f = next.f70899f.copyWithStartPositionUs(j10);
            } else if (next.f70898e) {
                j10 = next.f70894a.seekToUs(j10);
                next.f70894a.discardBuffer(j10 - this.f71190n, this.f71191o);
            }
            b(j10);
            k();
        } else {
            this.f71196t.clear();
            b(j10);
        }
        a(false);
        this.f71185i.sendEmptyMessage(2);
        return j10;
    }

    public final void a(k0 k0Var) throws n {
        this.f71192p.setPlaybackParameters(k0Var);
        a(this.f71192p.getPlaybackParameters(), true);
    }

    public final void a(t0 t0Var) {
        this.f71200x = t0Var;
    }

    public final void a(boolean z10, @Nullable AtomicBoolean atomicBoolean) {
        if (this.H != z10) {
            this.H = z10;
            if (!z10) {
                for (p0 p0Var : this.f71178a) {
                    if (!c(p0Var) && this.f71179b.remove(p0Var)) {
                        p0Var.reset();
                    }
                }
            }
        }
        if (atomicBoolean != null) {
            synchronized (this) {
                atomicBoolean.set(true);
                notifyAll();
            }
        }
    }

    public final void a(boolean z10, boolean z11) {
        a(z10 || !this.H, false, true, false);
        this.f71202z.incrementPendingOperationAcks(z11 ? 1 : 0);
        this.f71183g.onStopped();
        b(1);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00a6 A[PHI: r4 r5 r7
      0x00a6: PHI (r4v3 io.odeeo.internal.c0.t$a) = (r4v2 io.odeeo.internal.c0.t$a), (r4v9 io.odeeo.internal.c0.t$a) binds: [B:30:0x0079, B:32:0x009e] A[DONT_GENERATE, DONT_INLINE]
      0x00a6: PHI (r5v2 long) = (r5v1 long), (r5v5 long) binds: [B:30:0x0079, B:32:0x009e] A[DONT_GENERATE, DONT_INLINE]
      0x00a6: PHI (r7v3 long) = (r7v2 long), (r7v5 long) binds: [B:30:0x0079, B:32:0x009e] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(boolean r30, boolean r31, boolean r32, boolean r33) {
        /*
            Method dump skipped, instruction units count: 263
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.odeeo.internal.d.q.a(boolean, boolean, boolean, boolean):void");
    }

    public final Pair<t.a, Long> a(y0 y0Var) {
        long adResumePositionUs = 0;
        if (y0Var.isEmpty()) {
            return Pair.create(j0.getDummyPeriodForEmptyTimeline(), 0L);
        }
        Pair<Object, Long> periodPosition = y0Var.getPeriodPosition(this.f71188l, this.f71189m, y0Var.getFirstWindowIndex(this.G), -9223372036854775807L);
        t.a aVarResolveMediaPeriodIdForAds = this.f71196t.resolveMediaPeriodIdForAds(y0Var, periodPosition.first, 0L);
        long jLongValue = ((Long) periodPosition.second).longValue();
        if (aVarResolveMediaPeriodIdForAds.isAd()) {
            y0Var.getPeriodByUid(aVarResolveMediaPeriodIdForAds.f70664a, this.f71189m);
            if (aVarResolveMediaPeriodIdForAds.f70666c == this.f71189m.getFirstAdIndexToPlay(aVarResolveMediaPeriodIdForAds.f70665b)) {
                adResumePositionUs = this.f71189m.getAdResumePositionUs();
            }
        } else {
            adResumePositionUs = jLongValue;
        }
        return Pair.create(aVarResolveMediaPeriodIdForAds, Long.valueOf(adResumePositionUs));
    }

    public final void a(m0 m0Var) throws n {
        if (m0Var.isCanceled()) {
            return;
        }
        try {
            m0Var.getTarget().handleMessage(m0Var.getType(), m0Var.getPayload());
        } finally {
            m0Var.markAsProcessed(true);
        }
    }

    public final void a(y0 y0Var, y0 y0Var2) {
        if (y0Var.isEmpty() && y0Var2.isEmpty()) {
            return;
        }
        for (int size = this.f71193q.size() - 1; size >= 0; size--) {
            if (!a(this.f71193q.get(size), y0Var, y0Var2, this.F, this.G, this.f71188l, this.f71189m)) {
                this.f71193q.get(size).f71212a.markAsProcessed(false);
                this.f71193q.remove(size);
            }
        }
        Collections.sort(this.f71193q);
    }

    public final void a(p0 p0Var) throws n {
        if (c(p0Var)) {
            this.f71192p.onRendererDisabled(p0Var);
            b(p0Var);
            p0Var.disable();
            this.K--;
        }
    }

    public final void a(float f10) {
        for (b0 playingPeriod = this.f71196t.getPlayingPeriod(); playingPeriod != null; playingPeriod = playingPeriod.getNext()) {
            for (io.odeeo.internal.p0.d dVar : playingPeriod.getTrackSelectorResult().f73947c) {
                if (dVar != null) {
                    dVar.onPlaybackSpeed(f10);
                }
            }
        }
    }

    public final void a(y0 y0Var, boolean z10) throws Throwable {
        int i10;
        int i11;
        boolean z11;
        g gVarA = a(y0Var, this.f71201y, this.L, this.f71196t, this.F, this.G, this.f71188l, this.f71189m);
        t.a aVar = gVarA.f71223a;
        long j10 = gVarA.f71225c;
        boolean z12 = gVarA.f71226d;
        long jA = gVarA.f71224b;
        boolean z13 = (this.f71201y.f71035b.equals(aVar) && jA == this.f71201y.f71052s) ? false : true;
        h hVar = null;
        try {
            if (gVarA.f71227e) {
                if (this.f71201y.f71038e != 1) {
                    b(4);
                }
                a(false, false, false, true);
            }
            try {
                if (!z13) {
                    try {
                        try {
                            i11 = 4;
                            z11 = false;
                            if (!this.f71196t.updateQueuedPeriods(y0Var, this.M, e())) {
                                c(false);
                            }
                        } catch (Throwable th) {
                            th = th;
                            i10 = 4;
                            hVar = null;
                            j0 j0Var = this.f71201y;
                            h hVar2 = hVar;
                            a(y0Var, aVar, j0Var.f71034a, j0Var.f71035b, gVarA.f71228f ? jA : -9223372036854775807L);
                            if (z13 || j10 != this.f71201y.f71036c) {
                                j0 j0Var2 = this.f71201y;
                                Object obj = j0Var2.f71035b.f70664a;
                                y0 y0Var2 = j0Var2.f71034a;
                                this.f71201y = a(aVar, jA, j10, this.f71201y.f71037d, z13 && z10 && !y0Var2.isEmpty() && !y0Var2.getPeriodByUid(obj, this.f71189m).f71357f, y0Var.getIndexOfPeriod(obj) == -1 ? i10 : 3);
                            }
                            x();
                            a(y0Var, this.f71201y.f71034a);
                            this.f71201y = this.f71201y.copyWithTimeline(y0Var);
                            if (!y0Var.isEmpty()) {
                                this.L = hVar2;
                            }
                            a(false);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        i10 = 4;
                    }
                } else {
                    i11 = 4;
                    z11 = false;
                    if (!y0Var.isEmpty()) {
                        for (b0 playingPeriod = this.f71196t.getPlayingPeriod(); playingPeriod != null; playingPeriod = playingPeriod.getNext()) {
                            if (playingPeriod.f70899f.f70924a.equals(aVar)) {
                                playingPeriod.f70899f = this.f71196t.getUpdatedMediaPeriodInfo(y0Var, playingPeriod.f70899f);
                                playingPeriod.updateClipping();
                            }
                        }
                        jA = a(aVar, jA, z12);
                    }
                }
                j0 j0Var3 = this.f71201y;
                a(y0Var, aVar, j0Var3.f71034a, j0Var3.f71035b, gVarA.f71228f ? jA : -9223372036854775807L);
                if (z13 || j10 != this.f71201y.f71036c) {
                    j0 j0Var4 = this.f71201y;
                    Object obj2 = j0Var4.f71035b.f70664a;
                    y0 y0Var3 = j0Var4.f71034a;
                    this.f71201y = a(aVar, jA, j10, this.f71201y.f71037d, (!z13 || !z10 || y0Var3.isEmpty() || y0Var3.getPeriodByUid(obj2, this.f71189m).f71357f) ? z11 : true, y0Var.getIndexOfPeriod(obj2) == -1 ? i11 : 3);
                }
                x();
                a(y0Var, this.f71201y.f71034a);
                this.f71201y = this.f71201y.copyWithTimeline(y0Var);
                if (!y0Var.isEmpty()) {
                    this.L = null;
                }
                a(z11);
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Throwable th4) {
            th = th4;
            i10 = 4;
        }
    }

    public final void a(y0 y0Var, t.a aVar, y0 y0Var2, t.a aVar2, long j10) {
        if (!y0Var.isEmpty() && a(y0Var, aVar)) {
            y0Var.getWindow(y0Var.getPeriodByUid(aVar.f70664a, this.f71189m).f71354c, this.f71188l);
            this.f71198v.setLiveConfiguration((z.g) io.odeeo.internal.s0.g0.castNonNull(this.f71188l.f71377k));
            if (j10 != -9223372036854775807L) {
                this.f71198v.setTargetLiveOffsetOverrideUs(a(y0Var, aVar.f70664a, j10));
                return;
            }
            if (io.odeeo.internal.s0.g0.areEqual(!y0Var2.isEmpty() ? y0Var2.getWindow(y0Var2.getPeriodByUid(aVar2.f70664a, this.f71189m).f71354c, this.f71188l).f71367a : null, this.f71188l.f71367a)) {
                return;
            }
            this.f71198v.setTargetLiveOffsetOverrideUs(-9223372036854775807L);
            return;
        }
        float f10 = this.f71192p.getPlaybackParameters().f71061a;
        k0 k0Var = this.f71201y.f71047n;
        if (f10 != k0Var.f71061a) {
            this.f71192p.setPlaybackParameters(k0Var);
        }
    }

    public final boolean a(p0 p0Var, b0 b0Var) {
        b0 next = b0Var.getNext();
        return b0Var.f70899f.f70929f && next.f70897d && ((p0Var instanceof io.odeeo.internal.f0.n) || p0Var.getReadingPositionUs() >= next.getStartPositionRendererTime());
    }

    public final void a(p0 p0Var, long j10) {
        p0Var.setCurrentStreamFinal();
        if (p0Var instanceof io.odeeo.internal.f0.n) {
            ((io.odeeo.internal.f0.n) p0Var).setFinalStreamEndPositionUs(j10);
        }
    }

    public final void a(io.odeeo.internal.c0.r rVar) {
        if (this.f71196t.isLoading(rVar)) {
            this.f71196t.reevaluateBuffer(this.M);
            k();
        }
    }

    public final void a(k0 k0Var, boolean z10) throws n {
        a(k0Var, k0Var.f71061a, true, z10);
    }

    public final void a(k0 k0Var, float f10, boolean z10, boolean z11) throws n {
        if (z10) {
            if (z11) {
                this.f71202z.incrementPendingOperationAcks(1);
            }
            this.f71201y = this.f71201y.copyWithPlaybackParameters(k0Var);
        }
        a(k0Var.f71061a);
        for (p0 p0Var : this.f71178a) {
            if (p0Var != null) {
                p0Var.setPlaybackSpeed(f10, k0Var.f71061a);
            }
        }
    }

    @CheckResult
    public final j0 a(t.a aVar, long j10, long j11, long j12, boolean z10, int i10) {
        List<io.odeeo.internal.u.a> listOf;
        io.odeeo.internal.c0.l0 l0Var;
        io.odeeo.internal.p0.l lVar;
        io.odeeo.internal.c0.l0 trackGroups;
        io.odeeo.internal.p0.l trackSelectorResult;
        this.O = (!this.O && j10 == this.f71201y.f71052s && aVar.equals(this.f71201y.f71035b)) ? false : true;
        x();
        j0 j0Var = this.f71201y;
        io.odeeo.internal.c0.l0 l0Var2 = j0Var.f71041h;
        io.odeeo.internal.p0.l lVar2 = j0Var.f71042i;
        List<io.odeeo.internal.u.a> list = j0Var.f71043j;
        if (this.f71197u.isPrepared()) {
            b0 playingPeriod = this.f71196t.getPlayingPeriod();
            if (playingPeriod == null) {
                trackGroups = io.odeeo.internal.c0.l0.f70616d;
            } else {
                trackGroups = playingPeriod.getTrackGroups();
            }
            if (playingPeriod == null) {
                trackSelectorResult = this.f71182f;
            } else {
                trackSelectorResult = playingPeriod.getTrackSelectorResult();
            }
            h1<io.odeeo.internal.u.a> h1VarA = a(trackSelectorResult.f73947c);
            if (playingPeriod != null) {
                c0 c0Var = playingPeriod.f70899f;
                if (c0Var.f70926c != j11) {
                    playingPeriod.f70899f = c0Var.copyWithRequestedContentPositionUs(j11);
                }
            }
            l0Var = trackGroups;
            lVar = trackSelectorResult;
            listOf = h1VarA;
        } else if (aVar.equals(this.f71201y.f71035b)) {
            listOf = list;
            l0Var = l0Var2;
            lVar = lVar2;
        } else {
            l0Var = io.odeeo.internal.c0.l0.f70616d;
            lVar = this.f71182f;
            listOf = h1.of();
        }
        if (z10) {
            this.f71202z.setPositionDiscontinuity(i10);
        }
        return this.f71201y.copyWithNewPosition(aVar, j10, j11, j12, f(), l0Var, lVar, listOf);
    }

    public final h1<io.odeeo.internal.u.a> a(io.odeeo.internal.p0.d[] dVarArr) {
        h1.a aVar = new h1.a();
        boolean z10 = false;
        for (io.odeeo.internal.p0.d dVar : dVarArr) {
            if (dVar != null) {
                io.odeeo.internal.u.a aVar2 = dVar.getFormat(0).f71246j;
                if (aVar2 == null) {
                    aVar.add(new io.odeeo.internal.u.a(new a.b[0]));
                } else {
                    aVar.add(aVar2);
                    z10 = true;
                }
            }
        }
        return z10 ? aVar.build() : h1.of();
    }

    public final void a(boolean[] zArr) throws n {
        b0 readingPeriod = this.f71196t.getReadingPeriod();
        io.odeeo.internal.p0.l trackSelectorResult = readingPeriod.getTrackSelectorResult();
        for (int i10 = 0; i10 < this.f71178a.length; i10++) {
            if (!trackSelectorResult.isRendererEnabled(i10) && this.f71179b.remove(this.f71178a[i10])) {
                this.f71178a[i10].reset();
            }
        }
        for (int i11 = 0; i11 < this.f71178a.length; i11++) {
            if (trackSelectorResult.isRendererEnabled(i11)) {
                a(i11, zArr[i11]);
            }
        }
        readingPeriod.f70900g = true;
    }

    public final void a(int i10, boolean z10) throws n {
        p0 p0Var = this.f71178a[i10];
        if (c(p0Var)) {
            return;
        }
        b0 readingPeriod = this.f71196t.getReadingPeriod();
        boolean z11 = readingPeriod == this.f71196t.getPlayingPeriod();
        io.odeeo.internal.p0.l trackSelectorResult = readingPeriod.getTrackSelectorResult();
        r0 r0Var = trackSelectorResult.f73946b[i10];
        t[] tVarArrA = a(trackSelectorResult.f73947c[i10]);
        boolean z12 = A() && this.f71201y.f71038e == 3;
        boolean z13 = !z10 && z12;
        this.K++;
        this.f71179b.add(p0Var);
        p0Var.enable(r0Var, tVarArrA, readingPeriod.f70896c[i10], this.M, z13, z11, readingPeriod.getStartPositionRendererTime(), readingPeriod.getRendererOffset());
        p0Var.handleMessage(11, new a());
        this.f71192p.onRendererEnabled(p0Var);
        if (z12) {
            p0Var.start();
        }
    }

    public final void a(boolean z10) {
        long bufferedPositionUs;
        b0 loadingPeriod = this.f71196t.getLoadingPeriod();
        t.a aVar = loadingPeriod == null ? this.f71201y.f71035b : loadingPeriod.f70899f.f70924a;
        boolean zEquals = this.f71201y.f71044k.equals(aVar);
        if (!zEquals) {
            this.f71201y = this.f71201y.copyWithLoadingMediaPeriodId(aVar);
        }
        j0 j0Var = this.f71201y;
        if (loadingPeriod == null) {
            bufferedPositionUs = j0Var.f71052s;
        } else {
            bufferedPositionUs = loadingPeriod.getBufferedPositionUs();
        }
        j0Var.f71050q = bufferedPositionUs;
        this.f71201y.f71051r = f();
        if ((!zEquals || z10) && loadingPeriod != null && loadingPeriod.f70897d) {
            a(loadingPeriod.getTrackGroups(), loadingPeriod.getTrackSelectorResult());
        }
    }

    public final long a(long j10) {
        b0 loadingPeriod = this.f71196t.getLoadingPeriod();
        if (loadingPeriod == null) {
            return 0L;
        }
        return Math.max(0L, j10 - loadingPeriod.toPeriodTime(this.M));
    }

    public final void a(io.odeeo.internal.c0.l0 l0Var, io.odeeo.internal.p0.l lVar) {
        this.f71183g.onTracksSelected(this.f71178a, l0Var, lVar.f73947c);
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01b2 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01d8 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01e1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static io.odeeo.internal.d.q.g a(io.odeeo.internal.d.y0 r30, io.odeeo.internal.d.j0 r31, @androidx.annotation.Nullable io.odeeo.internal.d.q.h r32, io.odeeo.internal.d.d0 r33, int r34, boolean r35, io.odeeo.internal.d.y0.d r36, io.odeeo.internal.d.y0.b r37) {
        /*
            Method dump skipped, instruction units count: 525
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.odeeo.internal.d.q.a(io.odeeo.internal.d.y0, io.odeeo.internal.d.j0, io.odeeo.internal.d.q$h, io.odeeo.internal.d.d0, int, boolean, io.odeeo.internal.d.y0$d, io.odeeo.internal.d.y0$b):io.odeeo.internal.d.q$g");
    }

    public static boolean a(j0 j0Var, y0.b bVar) {
        t.a aVar = j0Var.f71035b;
        y0 y0Var = j0Var.f71034a;
        return y0Var.isEmpty() || y0Var.getPeriodByUid(aVar.f70664a, bVar).f71357f;
    }

    public static boolean a(d dVar, y0 y0Var, y0 y0Var2, int i10, boolean z10, y0.d dVar2, y0.b bVar) {
        Object obj = dVar.f71215d;
        if (obj == null) {
            Pair<Object, Long> pairA = a(y0Var, new h(dVar.f71212a.getTimeline(), dVar.f71212a.getMediaItemIndex(), dVar.f71212a.getPositionMs() == Long.MIN_VALUE ? -9223372036854775807L : io.odeeo.internal.s0.g0.msToUs(dVar.f71212a.getPositionMs())), false, i10, z10, dVar2, bVar);
            if (pairA == null) {
                return false;
            }
            dVar.setResolvedPosition(y0Var.getIndexOfPeriod(pairA.first), ((Long) pairA.second).longValue(), pairA.first);
            if (dVar.f71212a.getPositionMs() == Long.MIN_VALUE) {
                a(y0Var, dVar, dVar2, bVar);
            }
            return true;
        }
        int indexOfPeriod = y0Var.getIndexOfPeriod(obj);
        if (indexOfPeriod == -1) {
            return false;
        }
        if (dVar.f71212a.getPositionMs() == Long.MIN_VALUE) {
            a(y0Var, dVar, dVar2, bVar);
            return true;
        }
        dVar.f71213b = indexOfPeriod;
        y0Var2.getPeriodByUid(dVar.f71215d, bVar);
        if (bVar.f71357f && y0Var2.getWindow(bVar.f71354c, dVar2).f71381o == y0Var2.getIndexOfPeriod(dVar.f71215d)) {
            Pair<Object, Long> periodPosition = y0Var.getPeriodPosition(dVar2, bVar, y0Var.getPeriodByUid(dVar.f71215d, bVar).f71354c, dVar.f71214c + bVar.getPositionInWindowUs());
            dVar.setResolvedPosition(y0Var.getIndexOfPeriod(periodPosition.first), ((Long) periodPosition.second).longValue(), periodPosition.first);
        }
        return true;
    }

    public static void a(y0 y0Var, d dVar, y0.d dVar2, y0.b bVar) {
        int i10 = y0Var.getWindow(y0Var.getPeriodByUid(dVar.f71215d, bVar).f71354c, dVar2).f71382p;
        Object obj = y0Var.getPeriod(i10, bVar, true).f71353b;
        long j10 = bVar.f71355d;
        dVar.setResolvedPosition(i10, j10 != -9223372036854775807L ? j10 - 1 : Long.MAX_VALUE, obj);
    }

    @Nullable
    public static Pair<Object, Long> a(y0 y0Var, h hVar, boolean z10, int i10, boolean z11, y0.d dVar, y0.b bVar) {
        Pair<Object, Long> periodPosition;
        Object objA;
        y0 y0Var2 = hVar.f71229a;
        if (y0Var.isEmpty()) {
            return null;
        }
        y0 y0Var3 = y0Var2.isEmpty() ? y0Var : y0Var2;
        try {
            periodPosition = y0Var3.getPeriodPosition(dVar, bVar, hVar.f71230b, hVar.f71231c);
        } catch (IndexOutOfBoundsException unused) {
        }
        if (y0Var.equals(y0Var3)) {
            return periodPosition;
        }
        if (y0Var.getIndexOfPeriod(periodPosition.first) != -1) {
            return (y0Var3.getPeriodByUid(periodPosition.first, bVar).f71357f && y0Var3.getWindow(bVar.f71354c, dVar).f71381o == y0Var3.getIndexOfPeriod(periodPosition.first)) ? y0Var.getPeriodPosition(dVar, bVar, y0Var.getPeriodByUid(periodPosition.first, bVar).f71354c, hVar.f71231c) : periodPosition;
        }
        if (z10 && (objA = a(dVar, bVar, i10, z11, periodPosition.first, y0Var3, y0Var)) != null) {
            return y0Var.getPeriodPosition(dVar, bVar, y0Var.getPeriodByUid(objA, bVar).f71354c, -9223372036854775807L);
        }
        return null;
    }

    @Nullable
    public static Object a(y0.d dVar, y0.b bVar, int i10, boolean z10, Object obj, y0 y0Var, y0 y0Var2) {
        int indexOfPeriod = y0Var.getIndexOfPeriod(obj);
        int periodCount = y0Var.getPeriodCount();
        int nextPeriodIndex = indexOfPeriod;
        int indexOfPeriod2 = -1;
        for (int i11 = 0; i11 < periodCount && indexOfPeriod2 == -1; i11++) {
            nextPeriodIndex = y0Var.getNextPeriodIndex(nextPeriodIndex, bVar, dVar, i10, z10);
            if (nextPeriodIndex == -1) {
                break;
            }
            indexOfPeriod2 = y0Var2.getIndexOfPeriod(y0Var.getUidOfPeriod(nextPeriodIndex));
        }
        if (indexOfPeriod2 == -1) {
            return null;
        }
        return y0Var2.getUidOfPeriod(indexOfPeriod2);
    }

    public static t[] a(io.odeeo.internal.p0.d dVar) {
        int length = dVar != null ? dVar.length() : 0;
        t[] tVarArr = new t[length];
        for (int i10 = 0; i10 < length; i10++) {
            tVarArr[i10] = dVar.getFormat(i10);
        }
        return tVarArr;
    }
}
