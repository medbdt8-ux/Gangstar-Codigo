package io.bidmachine.media3.exoplayer;

import android.os.Looper;
import androidx.annotation.Nullable;
import io.bidmachine.media3.common.IllegalSeekPositionException;
import io.bidmachine.media3.common.Timeline;
import io.bidmachine.media3.common.util.Assertions;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes9.dex */
public final class h4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f59481a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f59482b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final io.bidmachine.media3.common.util.f f59483c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Timeline f59484d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f59485e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Object f59486f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Looper f59487g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f59488h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f59489i = -9223372036854775807L;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f59490j = true;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f59491k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f59492l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f59493m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f59494n;

    public interface a {
        void sendMessage(h4 h4Var);
    }

    public interface b {
        void handleMessage(int i10, @Nullable Object obj) throws ExoPlaybackException;
    }

    public h4(a aVar, b bVar, Timeline timeline, int i10, io.bidmachine.media3.common.util.f fVar, Looper looper) {
        this.f59482b = aVar;
        this.f59481a = bVar;
        this.f59484d = timeline;
        this.f59487g = looper;
        this.f59483c = fVar;
        this.f59488h = i10;
    }

    public synchronized boolean blockUntilDelivered() throws InterruptedException {
        try {
            Assertions.checkState(this.f59491k);
            Assertions.checkState(this.f59487g.getThread() != Thread.currentThread());
            while (!this.f59493m) {
                wait();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f59492l;
    }

    public synchronized h4 cancel() {
        Assertions.checkState(this.f59491k);
        this.f59494n = true;
        markAsProcessed(false);
        return this;
    }

    public boolean getDeleteAfterDelivery() {
        return this.f59490j;
    }

    public Looper getLooper() {
        return this.f59487g;
    }

    public int getMediaItemIndex() {
        return this.f59488h;
    }

    @Nullable
    public Object getPayload() {
        return this.f59486f;
    }

    public long getPositionMs() {
        return this.f59489i;
    }

    public b getTarget() {
        return this.f59481a;
    }

    public Timeline getTimeline() {
        return this.f59484d;
    }

    public int getType() {
        return this.f59485e;
    }

    public synchronized boolean isCanceled() {
        return this.f59494n;
    }

    public synchronized void markAsProcessed(boolean z10) {
        this.f59492l = z10 | this.f59492l;
        this.f59493m = true;
        notifyAll();
    }

    public h4 send() {
        Assertions.checkState(!this.f59491k);
        if (this.f59489i == -9223372036854775807L) {
            Assertions.checkArgument(this.f59490j);
        }
        this.f59491k = true;
        this.f59482b.sendMessage(this);
        return this;
    }

    public h4 setDeleteAfterDelivery(boolean z10) {
        Assertions.checkState(!this.f59491k);
        this.f59490j = z10;
        return this;
    }

    public h4 setLooper(Looper looper) {
        Assertions.checkState(!this.f59491k);
        this.f59487g = looper;
        return this;
    }

    public h4 setPayload(@Nullable Object obj) {
        Assertions.checkState(!this.f59491k);
        this.f59486f = obj;
        return this;
    }

    public h4 setPosition(long j10) {
        Assertions.checkState(!this.f59491k);
        this.f59489i = j10;
        return this;
    }

    public h4 setType(int i10) {
        Assertions.checkState(!this.f59491k);
        this.f59485e = i10;
        return this;
    }

    public h4 setPosition(int i10, long j10) {
        Assertions.checkState(!this.f59491k);
        Assertions.checkArgument(j10 != -9223372036854775807L);
        if (i10 >= 0 && (this.f59484d.isEmpty() || i10 < this.f59484d.getWindowCount())) {
            this.f59488h = i10;
            this.f59489i = j10;
            return this;
        }
        throw new IllegalSeekPositionException(this.f59484d, i10, j10);
    }

    public synchronized boolean blockUntilDelivered(long j10) throws InterruptedException, TimeoutException {
        boolean z10;
        try {
            Assertions.checkState(this.f59491k);
            Assertions.checkState(this.f59487g.getThread() != Thread.currentThread());
            long jElapsedRealtime = this.f59483c.elapsedRealtime() + j10;
            while (true) {
                z10 = this.f59493m;
                if (z10 || j10 <= 0) {
                    break;
                }
                this.f59483c.onThreadBlocked();
                wait(j10);
                j10 = jElapsedRealtime - this.f59483c.elapsedRealtime();
            }
            if (!z10) {
                throw new TimeoutException("Message delivery timed out.");
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f59492l;
    }
}
