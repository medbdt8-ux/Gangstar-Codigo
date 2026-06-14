package com.fyber.inneractive.sdk.player.exoplayer2.upstream;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Log;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public final class y extends Handler implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final z f18023a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final x f18024b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f18025c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f18026d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public IOException f18027e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f18028f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public volatile Thread f18029g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile boolean f18030h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ b0 f18031i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(b0 b0Var, Looper looper, z zVar, x xVar, int i10, long j10) {
        super(looper);
        this.f18031i = b0Var;
        this.f18023a = zVar;
        this.f18024b = xVar;
        this.f18025c = i10;
        this.f18026d = j10;
    }

    public final void a(boolean z10) {
        this.f18030h = z10;
        this.f18027e = null;
        if (hasMessages(0)) {
            removeMessages(0);
            if (!z10) {
                sendEmptyMessage(1);
            }
        } else {
            this.f18023a.b();
            if (this.f18029g != null) {
                this.f18029g.interrupt();
            }
        }
        if (z10) {
            this.f18031i.f17876b = null;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            this.f18024b.a(this.f18023a, jElapsedRealtime, jElapsedRealtime - this.f18026d, true);
        }
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        if (this.f18030h) {
            return;
        }
        int i10 = message.what;
        if (i10 == 0) {
            this.f18027e = null;
            b0 b0Var = this.f18031i;
            b0Var.f17875a.execute(b0Var.f17876b);
            return;
        }
        if (i10 == 4) {
            throw ((Error) message.obj);
        }
        this.f18031i.f17876b = null;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j10 = jElapsedRealtime - this.f18026d;
        if (this.f18023a.a()) {
            this.f18024b.a(this.f18023a, jElapsedRealtime, j10, false);
            return;
        }
        int i11 = message.what;
        if (i11 == 1) {
            this.f18024b.a(this.f18023a, jElapsedRealtime, j10, false);
            return;
        }
        if (i11 == 2) {
            this.f18024b.a(this.f18023a, jElapsedRealtime, j10);
            return;
        }
        if (i11 != 3) {
            return;
        }
        IOException iOException = (IOException) message.obj;
        this.f18027e = iOException;
        int iA = this.f18024b.a(this.f18023a, jElapsedRealtime, j10, iOException);
        if (iA == 3) {
            this.f18031i.f17877c = this.f18027e;
            return;
        }
        if (iA != 2) {
            int i12 = iA == 1 ? 1 : this.f18028f + 1;
            this.f18028f = i12;
            long jMin = Math.min((i12 - 1) * 1000, 5000);
            b0 b0Var2 = this.f18031i;
            if (b0Var2.f17876b != null) {
                throw new IllegalStateException();
            }
            b0Var2.f17876b = this;
            if (jMin > 0) {
                sendEmptyMessageDelayed(0, jMin);
            } else {
                this.f18027e = null;
                b0Var2.f17875a.execute(this);
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f18029g = Thread.currentThread();
            if (!this.f18023a.a()) {
                com.fyber.inneractive.sdk.player.exoplayer2.util.w.a("load:".concat(this.f18023a.getClass().getSimpleName()));
                try {
                    this.f18023a.load();
                    com.fyber.inneractive.sdk.player.exoplayer2.util.w.a();
                } catch (Throwable th) {
                    com.fyber.inneractive.sdk.player.exoplayer2.util.w.a();
                    throw th;
                }
            }
            if (this.f18030h) {
                return;
            }
            sendEmptyMessage(2);
        } catch (IOException e10) {
            if (this.f18030h) {
                return;
            }
            obtainMessage(3, e10).sendToTarget();
        } catch (Error e11) {
            Log.e("LoadTask", "Unexpected error loading stream", e11);
            if (!this.f18030h) {
                obtainMessage(4, e11).sendToTarget();
            }
            throw e11;
        } catch (InterruptedException unused) {
            if (!this.f18023a.a()) {
                throw new IllegalStateException();
            }
            if (this.f18030h) {
                return;
            }
            sendEmptyMessage(2);
        } catch (Exception e12) {
            Log.e("LoadTask", "Unexpected exception loading stream", e12);
            if (this.f18030h) {
                return;
            }
            obtainMessage(3, new a0(e12)).sendToTarget();
        } catch (OutOfMemoryError e13) {
            Log.e("LoadTask", "OutOfMemory error loading stream", e13);
            if (this.f18030h) {
                return;
            }
            obtainMessage(3, new a0(e13)).sendToTarget();
        }
    }
}
