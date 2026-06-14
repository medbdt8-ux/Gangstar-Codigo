package io.odeeo.internal.d;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.Nullable;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes10.dex */
public final class m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f71095a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f71096b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final io.odeeo.internal.s0.d f71097c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final y0 f71098d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f71099e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public Object f71100f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Looper f71101g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f71102h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f71103i = -9223372036854775807L;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f71104j = true;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f71105k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f71106l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f71107m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f71108n;

    public interface a {
        void sendMessage(m0 m0Var);
    }

    public interface b {
        void handleMessage(int i10, @Nullable Object obj) throws n;
    }

    public m0(a aVar, b bVar, y0 y0Var, int i10, io.odeeo.internal.s0.d dVar, Looper looper) {
        this.f71096b = aVar;
        this.f71095a = bVar;
        this.f71098d = y0Var;
        this.f71101g = looper;
        this.f71097c = dVar;
        this.f71102h = i10;
    }

    public synchronized boolean blockUntilDelivered() throws InterruptedException {
        try {
            io.odeeo.internal.s0.a.checkState(this.f71105k);
            io.odeeo.internal.s0.a.checkState(this.f71101g.getThread() != Thread.currentThread());
            while (!this.f71107m) {
                wait();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f71106l;
    }

    public synchronized m0 cancel() {
        io.odeeo.internal.s0.a.checkState(this.f71105k);
        this.f71108n = true;
        markAsProcessed(false);
        return this;
    }

    public boolean getDeleteAfterDelivery() {
        return this.f71104j;
    }

    public Looper getLooper() {
        return this.f71101g;
    }

    public int getMediaItemIndex() {
        return this.f71102h;
    }

    @Nullable
    public Object getPayload() {
        return this.f71100f;
    }

    public long getPositionMs() {
        return this.f71103i;
    }

    public b getTarget() {
        return this.f71095a;
    }

    public y0 getTimeline() {
        return this.f71098d;
    }

    public int getType() {
        return this.f71099e;
    }

    public synchronized boolean isCanceled() {
        return this.f71108n;
    }

    public synchronized void markAsProcessed(boolean z10) {
        this.f71106l = z10 | this.f71106l;
        this.f71107m = true;
        notifyAll();
    }

    public m0 send() {
        io.odeeo.internal.s0.a.checkState(!this.f71105k);
        if (this.f71103i == -9223372036854775807L) {
            io.odeeo.internal.s0.a.checkArgument(this.f71104j);
        }
        this.f71105k = true;
        this.f71096b.sendMessage(this);
        return this;
    }

    public m0 setDeleteAfterDelivery(boolean z10) {
        io.odeeo.internal.s0.a.checkState(!this.f71105k);
        this.f71104j = z10;
        return this;
    }

    @Deprecated
    public m0 setHandler(Handler handler) {
        return setLooper(handler.getLooper());
    }

    public m0 setLooper(Looper looper) {
        io.odeeo.internal.s0.a.checkState(!this.f71105k);
        this.f71101g = looper;
        return this;
    }

    public m0 setPayload(@Nullable Object obj) {
        io.odeeo.internal.s0.a.checkState(!this.f71105k);
        this.f71100f = obj;
        return this;
    }

    public m0 setPosition(long j10) {
        io.odeeo.internal.s0.a.checkState(!this.f71105k);
        this.f71103i = j10;
        return this;
    }

    public m0 setType(int i10) {
        io.odeeo.internal.s0.a.checkState(!this.f71105k);
        this.f71099e = i10;
        return this;
    }

    public m0 setPosition(int i10, long j10) {
        io.odeeo.internal.s0.a.checkState(!this.f71105k);
        io.odeeo.internal.s0.a.checkArgument(j10 != -9223372036854775807L);
        if (i10 >= 0 && (this.f71098d.isEmpty() || i10 < this.f71098d.getWindowCount())) {
            this.f71102h = i10;
            this.f71103i = j10;
            return this;
        }
        throw new w(this.f71098d, i10, j10);
    }

    public synchronized boolean blockUntilDelivered(long j10) throws InterruptedException, TimeoutException {
        boolean z10;
        try {
            io.odeeo.internal.s0.a.checkState(this.f71105k);
            io.odeeo.internal.s0.a.checkState(this.f71101g.getThread() != Thread.currentThread());
            long jElapsedRealtime = this.f71097c.elapsedRealtime() + j10;
            while (true) {
                z10 = this.f71107m;
                if (z10 || j10 <= 0) {
                    break;
                }
                this.f71097c.onThreadBlocked();
                wait(j10);
                j10 = jElapsedRealtime - this.f71097c.elapsedRealtime();
            }
            if (!z10) {
                throw new TimeoutException("Message delivery timed out.");
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f71106l;
    }
}
