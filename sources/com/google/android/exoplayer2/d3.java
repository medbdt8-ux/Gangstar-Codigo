package com.google.android.exoplayer2;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.Assertions;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes5.dex */
public final class d3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f21763a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f21764b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.exoplayer2.util.b f21765c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final s3 f21766d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f21767e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Object f21768f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Looper f21769g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f21770h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f21771i = -9223372036854775807L;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f21772j = true;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f21773k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f21774l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f21775m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f21776n;

    public interface a {
        void sendMessage(d3 d3Var);
    }

    public interface b {
        void handleMessage(int i10, @Nullable Object obj) throws ExoPlaybackException;
    }

    public d3(a aVar, b bVar, s3 s3Var, int i10, com.google.android.exoplayer2.util.b bVar2, Looper looper) {
        this.f21764b = aVar;
        this.f21763a = bVar;
        this.f21766d = s3Var;
        this.f21769g = looper;
        this.f21765c = bVar2;
        this.f21770h = i10;
    }

    public synchronized boolean blockUntilDelivered() throws InterruptedException {
        try {
            Assertions.checkState(this.f21773k);
            Assertions.checkState(this.f21769g.getThread() != Thread.currentThread());
            while (!this.f21775m) {
                wait();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f21774l;
    }

    public synchronized d3 cancel() {
        Assertions.checkState(this.f21773k);
        this.f21776n = true;
        markAsProcessed(false);
        return this;
    }

    public boolean getDeleteAfterDelivery() {
        return this.f21772j;
    }

    public Looper getLooper() {
        return this.f21769g;
    }

    public int getMediaItemIndex() {
        return this.f21770h;
    }

    @Nullable
    public Object getPayload() {
        return this.f21768f;
    }

    public long getPositionMs() {
        return this.f21771i;
    }

    public b getTarget() {
        return this.f21763a;
    }

    public s3 getTimeline() {
        return this.f21766d;
    }

    public int getType() {
        return this.f21767e;
    }

    public synchronized boolean isCanceled() {
        return this.f21776n;
    }

    public synchronized void markAsProcessed(boolean z10) {
        this.f21774l = z10 | this.f21774l;
        this.f21775m = true;
        notifyAll();
    }

    public d3 send() {
        Assertions.checkState(!this.f21773k);
        if (this.f21771i == -9223372036854775807L) {
            Assertions.checkArgument(this.f21772j);
        }
        this.f21773k = true;
        this.f21764b.sendMessage(this);
        return this;
    }

    public d3 setDeleteAfterDelivery(boolean z10) {
        Assertions.checkState(!this.f21773k);
        this.f21772j = z10;
        return this;
    }

    @Deprecated
    public d3 setHandler(Handler handler) {
        return setLooper(handler.getLooper());
    }

    public d3 setLooper(Looper looper) {
        Assertions.checkState(!this.f21773k);
        this.f21769g = looper;
        return this;
    }

    public d3 setPayload(@Nullable Object obj) {
        Assertions.checkState(!this.f21773k);
        this.f21768f = obj;
        return this;
    }

    public d3 setPosition(long j10) {
        Assertions.checkState(!this.f21773k);
        this.f21771i = j10;
        return this;
    }

    public d3 setType(int i10) {
        Assertions.checkState(!this.f21773k);
        this.f21767e = i10;
        return this;
    }

    public d3 setPosition(int i10, long j10) {
        Assertions.checkState(!this.f21773k);
        Assertions.checkArgument(j10 != -9223372036854775807L);
        if (i10 >= 0 && (this.f21766d.isEmpty() || i10 < this.f21766d.getWindowCount())) {
            this.f21770h = i10;
            this.f21771i = j10;
            return this;
        }
        throw new IllegalSeekPositionException(this.f21766d, i10, j10);
    }

    public synchronized boolean blockUntilDelivered(long j10) throws InterruptedException, TimeoutException {
        boolean z10;
        try {
            Assertions.checkState(this.f21773k);
            Assertions.checkState(this.f21769g.getThread() != Thread.currentThread());
            long jElapsedRealtime = this.f21765c.elapsedRealtime() + j10;
            while (true) {
                z10 = this.f21775m;
                if (z10 || j10 <= 0) {
                    break;
                }
                this.f21765c.onThreadBlocked();
                wait(j10);
                j10 = jElapsedRealtime - this.f21765c.elapsedRealtime();
            }
            if (!z10) {
                throw new TimeoutException("Message delivery timed out.");
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f21774l;
    }
}
