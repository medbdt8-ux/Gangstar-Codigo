package okio;

import android.support.v4.media.session.PlaybackStateCompat;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class Throttler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f81126a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f81127b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f81128c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f81129d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ReentrantLock f81130e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Condition f81131f;

    public static final class a extends i {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Throttler f81132b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(x xVar, Throttler throttler) {
            super(xVar);
            this.f81132b = throttler;
        }

        @Override // okio.i, okio.x
        public void write(@NotNull Buffer source, long j10) throws IOException {
            Intrinsics.checkNotNullParameter(source, "source");
            while (j10 > 0) {
                try {
                    long jTake$okio = this.f81132b.take$okio(j10);
                    super.write(source, jTake$okio);
                    j10 -= jTake$okio;
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                    throw new InterruptedIOException("interrupted");
                }
            }
        }
    }

    public static final class b extends j {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Throttler f81133b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(z zVar, Throttler throttler) {
            super(zVar);
            this.f81133b = throttler;
        }

        @Override // okio.j, okio.z
        public long read(@NotNull Buffer sink, long j10) throws InterruptedIOException {
            Intrinsics.checkNotNullParameter(sink, "sink");
            try {
                return super.read(sink, this.f81133b.take$okio(j10));
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
                throw new InterruptedIOException("interrupted");
            }
        }
    }

    public Throttler(long j10) {
        this.f81126a = j10;
        this.f81128c = PlaybackStateCompat.ACTION_PLAY_FROM_URI;
        this.f81129d = PlaybackStateCompat.ACTION_SET_REPEAT_MODE;
        ReentrantLock reentrantLock = new ReentrantLock();
        this.f81130e = reentrantLock;
        Condition conditionNewCondition = reentrantLock.newCondition();
        Intrinsics.checkNotNullExpressionValue(conditionNewCondition, "newCondition(...)");
        this.f81131f = conditionNewCondition;
    }

    private final long a(long j10) {
        return (j10 * 1000000000) / this.f81127b;
    }

    private final long b(long j10) {
        return (j10 * this.f81127b) / 1000000000;
    }

    public static /* synthetic */ void bytesPerSecond$default(Throttler throttler, long j10, long j11, long j12, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            j11 = throttler.f81128c;
        }
        long j13 = j11;
        if ((i10 & 4) != 0) {
            j12 = throttler.f81129d;
        }
        throttler.bytesPerSecond(j10, j13, j12);
    }

    public final long byteCountOrWaitNanos$okio(long j10, long j11) {
        if (this.f81127b == 0) {
            return j11;
        }
        long jMax = Math.max(this.f81126a - j10, 0L);
        long jB = this.f81129d - b(jMax);
        if (jB >= j11) {
            this.f81126a = j10 + jMax + a(j11);
            return j11;
        }
        long j12 = this.f81128c;
        if (jB >= j12) {
            this.f81126a = j10 + a(this.f81129d);
            return jB;
        }
        long jMin = Math.min(j12, j11);
        long jA = jMax + a(jMin - this.f81129d);
        if (jA != 0) {
            return -jA;
        }
        this.f81126a = j10 + a(this.f81129d);
        return jMin;
    }

    public final void bytesPerSecond(long j10) {
        bytesPerSecond$default(this, j10, 0L, 0L, 6, null);
    }

    @NotNull
    public final Condition getCondition() {
        return this.f81131f;
    }

    @NotNull
    public final ReentrantLock getLock() {
        return this.f81130e;
    }

    @NotNull
    public final x sink(@NotNull x sink) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        return new a(sink, this);
    }

    @NotNull
    public final z source(@NotNull z source) {
        Intrinsics.checkNotNullParameter(source, "source");
        return new b(source, this);
    }

    public final long take$okio(long j10) {
        if (j10 <= 0) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        ReentrantLock reentrantLock = this.f81130e;
        reentrantLock.lock();
        while (true) {
            try {
                long jByteCountOrWaitNanos$okio = byteCountOrWaitNanos$okio(System.nanoTime(), j10);
                if (jByteCountOrWaitNanos$okio >= 0) {
                    return jByteCountOrWaitNanos$okio;
                }
                this.f81131f.awaitNanos(-jByteCountOrWaitNanos$okio);
            } finally {
                reentrantLock.unlock();
            }
        }
    }

    public final void bytesPerSecond(long j10, long j11) {
        bytesPerSecond$default(this, j10, j11, 0L, 4, null);
    }

    public final void bytesPerSecond(long j10, long j11, long j12) {
        ReentrantLock reentrantLock = this.f81130e;
        reentrantLock.lock();
        try {
            if (j10 < 0) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            if (j11 <= 0) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            if (j12 >= j11) {
                this.f81127b = j10;
                this.f81128c = j11;
                this.f81129d = j12;
                this.f81131f.signalAll();
                kotlin.m mVar = kotlin.m.f77947a;
                return;
            }
            throw new IllegalArgumentException("Failed requirement.");
        } finally {
            reentrantLock.unlock();
        }
    }

    public Throttler() {
        this(System.nanoTime());
    }
}
